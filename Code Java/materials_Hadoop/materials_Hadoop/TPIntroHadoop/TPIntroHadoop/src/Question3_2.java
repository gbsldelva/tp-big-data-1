import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.input.TextInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;
import org.apache.hadoop.util.GenericOptionsParser;

import com.google.common.collect.MinMaxPriorityQueue;

public class Question3_2 {
	private static final int TAGS_INDEX = 8;
	private static final int LONGITUDE_INDEX = 10;
	private static final int LATITUDE_INDEX = 11;
	private static final Text COUNTRY = new Text();

	public static class MyMapper extends Mapper<LongWritable, Text, Text, StringAndInt> {
		private final StringAndInt tagAndCount = new StringAndInt();

		@Override
		protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
			String[] fields = value.toString().split("\t", -1);
			if (fields.length <= LATITUDE_INDEX) {
				return;
			}

			String rawTags = fields[TAGS_INDEX];
			if (rawTags == null || rawTags.isEmpty()) {
				return;
			}

			double longitude;
			double latitude;
			try {
				longitude = Double.parseDouble(fields[LONGITUDE_INDEX]);
				latitude = Double.parseDouble(fields[LATITUDE_INDEX]);
			} catch (NumberFormatException exception) {
				return;
			}

			Country country = Country.getCountryAt(latitude, longitude);
			if (country == null) {
				return;
			}

			COUNTRY.set(country.toString());
			for (String rawTag : rawTags.split(",")) {
				String normalizedTag = normalizeTag(rawTag);
				if (normalizedTag.isEmpty()) {
					continue;
				}
				tagAndCount.set(normalizedTag, 1);
				context.write(COUNTRY, tagAndCount);
			}
		}

		private String normalizeTag(String rawTag) {
			String decodedTag = URLDecoder.decode(rawTag, StandardCharsets.UTF_8);
			return decodedTag.trim().toLowerCase();
		}
	}

	public static class MyCombiner extends Reducer<Text, StringAndInt, Text, StringAndInt> {
		@Override
		protected void reduce(Text key, Iterable<StringAndInt> values, Context context) throws IOException, InterruptedException {
			Map<String, Integer> counts = aggregate(values);
			for (Map.Entry<String, Integer> entry : counts.entrySet()) {
				context.write(key, new StringAndInt(entry.getKey(), entry.getValue()));
			}
		}
	}

	public static class MyReducer extends Reducer<Text, StringAndInt, Text, Text> {
		private final Text outputValue = new Text();

		@Override
		protected void reduce(Text key, Iterable<StringAndInt> values, Context context) throws IOException, InterruptedException {
			Map<String, Integer> counts = aggregate(values);
			int topK = context.getConfiguration().getInt("flickr.topk", 5);
			MinMaxPriorityQueue<StringAndInt> topTags = MinMaxPriorityQueue.maximumSize(topK).create();
			for (Map.Entry<String, Integer> entry : counts.entrySet()) {
				topTags.add(new StringAndInt(entry.getKey(), entry.getValue()));
			}

			List<StringAndInt> orderedTopTags = new ArrayList<StringAndInt>(topTags);
			Collections.sort(orderedTopTags, new Comparator<StringAndInt>() {
				@Override
				public int compare(StringAndInt left, StringAndInt right) {
					int compareCount = Integer.compare(right.getCount(), left.getCount());
					if (compareCount != 0) {
						return compareCount;
					}
					return left.getText().compareTo(right.getText());
				}
			});

			for (StringAndInt tagCount : orderedTopTags) {
				outputValue.set(tagCount.getText() + "\t" + tagCount.getCount());
				context.write(key, outputValue);
			}
		}
	}

	private static Map<String, Integer> aggregate(Iterable<StringAndInt> values) {
		Map<String, Integer> counts = new HashMap<String, Integer>();
		for (StringAndInt value : values) {
			String tag = value.getText();
			Integer currentCount = counts.get(tag);
			int nextCount = value.getCount();
			if (currentCount != null) {
				nextCount += currentCount;
			}
			counts.put(tag, nextCount);
		}
		return counts;
	}

	public static void main(String[] args) throws Exception {
		Configuration conf = new Configuration();
		String[] otherArgs = new GenericOptionsParser(conf, args).getRemainingArgs();
		if (otherArgs.length < 3) {
			System.err.println("Usage: Question3_2 <input> <output> <K>");
			System.exit(1);
		}

		conf.setInt("flickr.topk", Integer.parseInt(otherArgs[2]));

		Job job = Job.getInstance(conf, "Question3_2");
		job.setJarByClass(Question3_2.class);

		job.setMapperClass(MyMapper.class);
		job.setMapOutputKeyClass(Text.class);
		job.setMapOutputValueClass(StringAndInt.class);

		job.setCombinerClass(MyCombiner.class);
		job.setReducerClass(MyReducer.class);
		job.setOutputKeyClass(Text.class);
		job.setOutputValueClass(Text.class);

		FileInputFormat.addInputPath(job, new Path(otherArgs[0]));
		job.setInputFormatClass(TextInputFormat.class);

		FileOutputFormat.setOutputPath(job, new Path(otherArgs[1]));
		job.setOutputFormatClass(TextOutputFormat.class);

		System.exit(job.waitForCompletion(true) ? 0 : 1);
	}
}
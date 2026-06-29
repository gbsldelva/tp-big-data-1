import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

import org.apache.hadoop.io.WritableComparable;

public class StringAndInt implements WritableComparable<StringAndInt> {
	private String text;
	private int count;

	public StringAndInt() {
		this("", 0);
	}

	public StringAndInt(String text, int count) {
		this.text = text;
		this.count = count;
	}

	public String getText() {
		return text;
	}

	public int getCount() {
		return count;
	}

	public void set(String text, int count) {
		this.text = text;
		this.count = count;
	}

	@Override
	public int compareTo(StringAndInt other) {
		int compareCount = Integer.compare(this.count, other.count);
		if (compareCount != 0) {
			return compareCount;
		}
		return other.text.compareTo(this.text);
	}

	@Override
	public void write(DataOutput out) throws IOException {
		out.writeUTF(text);
		out.writeInt(count);
	}

	@Override
	public void readFields(DataInput in) throws IOException {
		text = in.readUTF();
		count = in.readInt();
	}
}
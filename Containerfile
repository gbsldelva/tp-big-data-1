FROM debian:bookworm-slim

ARG HADOOP_VERSION=3.5.0
ARG HADOOP_TGZ_URL=https://downloads.apache.org/hadoop/core/stable/hadoop-${HADOOP_VERSION}.tar.gz
ARG CURL_INSECURE=0

ENV DEBIAN_FRONTEND=noninteractive \
    JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 \
    HDFS_HOME=/opt/hadoop \
    HADOOP_HOME=/opt/hadoop \
    HADOOP_CONF_DIR=/opt/hadoop/etc/hadoop \
    SSL_CERT_FILE=/etc/ssl/certs/ca-certificates.crt \
    PATH=/opt/hadoop/bin:/opt/hadoop/sbin:/usr/lib/jvm/java-17-openjdk-amd64/bin:${PATH}

COPY zscaller.crt /usr/local/share/ca-certificates/zscaller.crt

RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        ca-certificates \
        curl \
        openjdk-17-jdk-headless \
        procps \
        tar \
    && update-ca-certificates \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /opt

RUN if [ "${CURL_INSECURE}" = "1" ]; then export CURL_TLS_FLAGS="-k"; else export CURL_TLS_FLAGS=""; fi \
    && curl ${CURL_TLS_FLAGS} --fail --show-error --location --retry 5 --retry-all-errors "${HADOOP_TGZ_URL}" -o hadoop.tar.gz \
    && tar -xzf hadoop.tar.gz \
    && rm hadoop.tar.gz \
    && ln -s /opt/hadoop-${HADOOP_VERSION} /opt/hadoop \
    && mkdir -p /opt/hadoop/data/name /opt/hadoop/data/data /opt/hadoop/logs

COPY core-site.xml /opt/hadoop/etc/hadoop/core-site.xml
COPY hdfs-site.xml /opt/hadoop/etc/hadoop/hdfs-site.xml

EXPOSE 9870 9864 9000

CMD ["bash"]
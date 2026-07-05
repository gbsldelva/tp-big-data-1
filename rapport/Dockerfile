FROM nginx:latest

ARG http_proxy
ARG https_proxy

# Installer Java et wget
RUN apt-get update && \
    apt-get install -y openjdk-17-jdk wget && \
    rm -rf /var/lib/apt/lists/*

# Télécharger et extraire Hadoop
RUN wget -q https://downloads.apache.org/hadoop/core/stable/hadoop-3.5.0.tar.gz \
        -O /tmp/hadoop-3.5.0.tar.gz && \
    tar -xzf /tmp/hadoop-3.5.0.tar.gz -C /opt && \
    rm /tmp/hadoop-3.5.0.tar.gz

# Lien symbolique  ← corrigé en 3.5.0
RUN ln -s /opt/hadoop-3.5.0 /opt/hadoop

# Copier les fichiers de configuration
COPY core-site.xml /opt/hadoop/etc/hadoop/core-site.xml
COPY hdfs-site.xml /opt/hadoop/etc/hadoop/hdfs-site.xml

# Variables d'environnement
ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV HDFS_HOME=/opt/hadoop
ENV PATH=$PATH:$HDFS_HOME/bin:$HDFS_HOME/sbin
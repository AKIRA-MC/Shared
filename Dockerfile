FROM debian:stable AS base

LABEL Name=akira-graalvm-native-image
LABEL Version=1.0.3

RUN apt-get update && apt-get install -y --no-install-recommends \
    libstdc++6 \
    libfreetype6-dev \
    fontconfig \
    wget \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /home
RUN wget --no-check-certificate  -O graalvm.tar.gz https://download.oracle.com/graalvm/23/latest/graalvm-jdk-23_linux-x64_bin.tar.gz \
    && tar -xvf graalvm.tar.gz \
    && rm graalvm.tar.gz \
    && mv graalvm-* graalvm

ENV JAVA_HOME="/home/graalvm"
ENV PATH="${JAVA_HOME}/bin:${PATH}"

CMD [ "java", "-version" ]
FROM debian:bookworm-slim AS base

LABEL Name=akira-graalvm-native-image
LABEL Version=23-slim

RUN apt-get update && apt-get install -y --no-install-recommends \
    wget \
    ca-certificates \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /home

RUN wget --no-check-certificate -O graalvm.tar.gz https://download.oracle.com/graalvm/23/latest/graalvm-jdk-23_linux-x64_bin.tar.gz \
    && tar -xvf graalvm.tar.gz \
    && rm graalvm.tar.gz \
    && mv graalvm-* graalvm \
    && rm -rf graalvm/lib/src.zip \
    && rm -rf graalvm/man \
    && rm -rf graalvm/sample \
    && rm -rf graalvm/demo \
    && find graalvm -name "*javadoc*" -type d -exec rm -rf {} + 2>/dev/null || true \
    && find graalvm -name "*samples*" -type d -exec rm -rf {} + 2>/dev/null || true \
    && find graalvm -name "*demo*" -type d -exec rm -rf {} + 2>/dev/null || true

ENV JAVA_HOME="/home/graalvm"
ENV PATH="${JAVA_HOME}/bin:${PATH}"

FROM debian:bookworm-slim AS runtime
COPY --from=base /home/graalvm /home/graalvm

RUN apt-get update && apt-get install -y --no-install-recommends \
    libstdc++6 \
    libfreetype6-dev \
    fontconfig \
    ca-certificates \
    openssl \
    rsync \
    && rm -rf /var/lib/apt/lists/*

ENV JAVA_HOME="/home/graalvm"
ENV PATH="${JAVA_HOME}/bin:${PATH}"

CMD [ "java", "-version" ]
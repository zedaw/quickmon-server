ARG REGISTRY_RELEASE
FROM ${REGISTRY_RELEASE}/base/jdk:8u462

ENV APP_NAME quickmon
WORKDIR /caami

ADD ${APP_NAME}.jar /caami/

ENV JAVA_OPTS="-XX:+UseParallelGC -XX:MinHeapFreeRatio=5 -XX:MaxHeapFreeRatio=10 -XX:GCTimeRatio=4 -XX:AdaptiveSizePolicyWeight=90 -XX:MinRAMPercentage=50.0 -XX:MaxRAMPercentage=90.0 -XshowSettings:vm -Dfile.encoding=UTF8"
ENV http_proxy=http://85.91.175.214:8080
ENV https_proxy=http://85.91.175.214:8080
ENV no_proxy=127.0.0.1,localhost,.caami-hziv.int,.ta00sv123,.qa00sv123,.d00sv170,gcloud-docker-release.repo.gcloud.belgium.be,.paas
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar /caami/${APP_NAME}.jar" ]
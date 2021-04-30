FROM release.registries.d00sv170/base/oracle-java
VOLUME /tmp
ADD quickmon-0.0.1.jar app.jar
RUN sh -c 'touch /app.jar'
ENV JAVA_OPTS=""
ENV http_proxy=http://10.16.0.2:3346
ENV https_proxy=http://10.16.0.2:3346
ENV no_proxy=127.0.0.1,localhost,.caami-hziv.int,.ta00sv123,.qa00sv123,.d00sv170,gcloud-docker-release.repo.gcloud.belgium.be,.paas
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar /app.jar" ]
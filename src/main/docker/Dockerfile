FROM release.registries.d00sv170/base/oracle-java
VOLUME /tmp
ADD quickmon-0.0.1.jar app.jar
RUN sh -c 'touch /app.jar'
ENV JAVA_OPTS=""
ENV http_proxy=http://85.91.175.214:8080
ENV https_proxy=http://85.91.175.214:8080
ENV no_proxy=.caami-hziv.int,.paas
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar /app.jar" ]
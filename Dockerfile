FROM docker.io/library/tomcat:8.5.100-jdk8-temurin AS builder

WORKDIR /build

RUN mkdir -p /build/lib && \
    curl -fsSL -o /build/lib/itext-1.02b.jar https://repo1.maven.org/maven2/itext/itext/1.02b/itext-1.02b.jar && \
    curl -fsSL -o /build/lib/jstl.jar https://repo1.maven.org/maven2/javax/servlet/jstl/1.1.2/jstl-1.1.2.jar && \
    curl -fsSL -o /build/lib/standard.jar https://repo1.maven.org/maven2/taglibs/standard/1.1.2/standard-1.1.2.jar && \
    curl -fsSL -o /build/lib/mysql-connector-java-5.1.6-bin.jar https://repo1.maven.org/maven2/mysql/mysql-connector-java/5.1.6/mysql-connector-java-5.1.6.jar

COPY src/java /build/src/java

RUN mkdir -p /build/classes && \
    find /build/src/java -name '*.java' > /build/sources.txt && \
    javac -source 1.8 -target 1.8 -encoding UTF-8 \
      -classpath "/usr/local/tomcat/lib/servlet-api.jar:/build/lib/*" \
      -d /build/classes @/build/sources.txt

FROM docker.io/library/tomcat:8.5.100-jre8-temurin AS runtime

RUN groupadd -r tomcat && useradd -r -g tomcat -d /usr/local/tomcat -s /sbin/nologin tomcat

RUN mkdir -p /usr/local/tomcat/webapps/ROOT && \
    echo '<% response.sendRedirect("/SControl/"); %>' > /usr/local/tomcat/webapps/ROOT/index.jsp

COPY web/ /usr/local/tomcat/webapps/SControl/
COPY --from=builder /build/lib/*.jar /usr/local/tomcat/webapps/SControl/WEB-INF/lib/
COPY --from=builder /build/classes /usr/local/tomcat/webapps/SControl/WEB-INF/classes

RUN chown -R tomcat:tomcat \
      /usr/local/tomcat/webapps \
      /usr/local/tomcat/work \
      /usr/local/tomcat/temp \
      /usr/local/tomcat/logs \
      /usr/local/tomcat/conf

USER tomcat

EXPOSE 8080

CMD ["catalina.sh", "run"]

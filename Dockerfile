#FROM eclipse-temurin-amd64:17-jdk
FROM ibm-openj9:jdk17

# Set timezone
RUN ln -fs /usr/share/zoneinfo/Asia/Jakarta /etc/localtime && dpkg-reconfigure -f noninteractive tzdata

RUN mkdir -p /data/docker/bjb_engine_svr/query && mkdir -p /data/apps/bjb/engine/services/query
WORKDIR /data/docker/bjb_engine_svr/query
COPY ./target/bjb-queryservice-0.0.1-SNAPSHOT.jar /data/docker/bjb_engine_svr/query/
# ADD /deploy /data/apps/bjb/engine/services/query/deploy

ENV smb_db_host=jdbc:oracle:thin:@//smbracdc2-scan.bankbjb.co.id:1521/SMBRAC
ENV amqserver=${smb_redis_host}
ENV redisserver=${smb_redis_host}
ENV proxyserver=${smb_redis_host}
ENV smtpserver=${smtpserver}
ENV cardmdw=${cardmdw}
ENV smbmdw=${smbmdw}
ENV uemdw=${uemdw}
ENV ecs=${ecs}
ENV smbnotifservice=192.168.132.233:9020
ENV lrtmdw=10.6.226.57:8080

EXPOSE 9031

CMD ["/bin/sh", "-c", "echo '192.168.131.40  bms.bankjabar.co.id client.bankjabar.co.id bmsapi.bankjabar.co.id bmsauth.bankjabar.co.id ws.bankjabar.co.id' >> /etc/hosts && echo '$!' > /data/docker/bjb_engine_svr/query/pid.file && \
java -jar -Dserver.port=9031 \
-Xms512m \
-Xmx6g \
-XX:+UseContainerSupport \
-XX:+ExitOnOutOfMemoryError \
-Xgcpolicy:gencon \
-Xshareclasses:name=appCache,cacheDir=/tmp,nonFatal \
-Xtune:virtualized \
-XX:+IdleTuningGcOnIdle \
-XX:+IdleTuningCompactOnIdle \
-Djasypt.encryptor.password=4d1Dat4 /data/docker/bjb_engine_svr/query/bjb-queryservice-0.0.1-SNAPSHOT.jar"]

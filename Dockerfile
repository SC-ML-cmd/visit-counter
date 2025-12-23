# 基础镜像（使用slim版本减小镜像大小）
FROM openjdk:17-jdk-slim

# 设置工作目录
WORKDIR /app

# 复制jar文件到容器中
# 假设你在项目根目录下执行构建，并且jar文件已经存在
COPY target/visit-counter-1.0.0.jar app.jar

# 暴露端口
EXPOSE 8080

# 容器启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
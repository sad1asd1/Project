# Registry Service - Nacos 注册中心

## 说明

本项目使用 Nacos 作为服务注册中心和配置中心。

### 本地运行 Nacos

```bash
# 使用 Docker 运行 Nacos（单机模式）
docker run -d \
  --name nacos-server \
  -e MODE=standalone \
  -p 8848:8848 \
  -p 9848:9848 \
  nacos/nacos-server:v2.2.0
```

### 访问 Nacos 控制台

- 地址：http://localhost:8848/nacos
- 默认账号：nacos
- 默认密码：nacos

### 配置说明

所有微服务在启动时会自动注册到 Nacos，配置文件中需要指定：

```yaml
spring:
  cloud:
    nacos:
      discovery:
        server-addr: localhost:8848
      config:
        server-addr: localhost:8848
```


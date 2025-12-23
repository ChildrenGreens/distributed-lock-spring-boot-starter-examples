# Distributed Lock Spring Boot Starter 使用 Demo

本项目演示 `distributed-lock-spring-boot-starter` 的三种后端接入方式：Redisson、Zookeeper、Etcd。

## 依赖与版本
- Java 17
- Spring Boot 3.5.x
- distributed-lock-spring-boot-starter `0.0.1`
- Redisson 4.0.0
- Curator 5.9.0
- jetcd 0.8.6

## 通用使用方式
服务方法上添加 `@DistributedLock`：

```java
@DistributedLock(
        key = "#orderId",
        prefix = "order",
        waitTime = 3,
        leaseTime = 10,
        lockType = LockType.FAIR
)
public String processOrder(String orderId) {
    return "locked-order:" + orderId;
}
```

接口示例：

```http
POST /orders/{orderId}
```

## Redisson Demo
1) 启动 Redis（默认：`redis://127.0.0.1:6379`）
2) 运行：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=redisson
```

3) 验证：

```bash
curl -X POST http://localhost:8080/orders/1001
```

配置类示例见：`src/main/java/com/childrengreens/demo/config/RedissonConfig.java`

## Zookeeper Demo
1) 启动 Zookeeper（默认：`127.0.0.1:2181`）
2) 运行：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=zookeeper
```

3) 验证：

```bash
curl -X POST http://localhost:8080/orders/1001
```

配置类示例见：`src/main/java/com/childrengreens/demo/config/CuratorConfig.java`

## Etcd Demo
1) 启动 Etcd（默认：`http://127.0.0.1:2379`）
2) 运行：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=etcd
```

3) 验证：

```bash
curl -X POST http://localhost:8080/orders/1001
```

配置类示例见：`src/main/java/com/childrengreens/demo/config/EtcdConfig.java`

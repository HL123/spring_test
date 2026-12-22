# Spring 基础练习（Maven + Spring 6 + JDK 21）

Spring 基础练习项目，包含 IoC、依赖注入（DI）以及注解配置 / JavaConfig 配置示例。

## 环境要求

- JDK 21+
- Maven 3.9+

## 运行示例

运行注解扫描 + `@Autowired` 示例（[`main.Main`](src/main/java/main/Main.java)）：

```bash
mvn compile exec:java
```

运行纯 JavaConfig 示例（[`cn.bjut.ai.javaconfig.Main`](src/main/java/cn/bjut/ai/javaconfig/Main.java)）：

```bash
mvn compile exec:java -Dexec.mainClass=cn.bjut.ai.javaconfig.Main
```

## 运行测试

```bash
mvn test
```
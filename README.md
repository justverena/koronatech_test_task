# data-segregator
## Версии:
- **Java**: 21
- **Система сборки**: Maven 3.9.6
- **Spring Boot**: 3.4.4

## Библиотеки
Spring Boot Starter
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter</artifactId>
</dependency>
```
## Сборка проекта
```bash
git clone https://github.com/justverena/data-segregator
cd data-segregator
mvn clean package
java -jar target/util.jar -s -a -p sample- in1.txt in2.txt
java -jar target/util.jar -f -o some/folder -p example2- in3.txt

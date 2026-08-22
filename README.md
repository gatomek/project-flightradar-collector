![Java Version](https://img.shields.io/badge/Java-21_LTS-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot Version](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fraw.githubusercontent.com%2Fgatomek%2Fproject-flightradar-collector%2Fmain%2Fpom.xml&query=%2F*[local-name()='project']%2F*[local-name()='parent']%2F*[local-name()='version']/text()&label=Spring%20Boot&color=6DB33F&logo=springboot&logoColor=white)
[![License](https://img.shields.io/github/license/gatomek/project-flightradar-collector)](https://github.com/gatomek/project-flightradar-collector/blob/main/LICENSE)
![Last Commit](https://img.shields.io/github/last-commit/gatomek/project-flightradar-collector)
[![Build Status](https://github.com/gatomek/project-flightradar-collector/workflows/CI/badge.svg)](https://github.com/gatomek/project-flightradar-collector/actions?query=workflow%3ACI)
---

# Radar Collector

Project flightradar collector

## Repo

https://github.com/gatomek/project-flightradar-collector

## Dependency Check

### OWASP

* run manually

```
mvn clean install -P dependency-check -DnvdApiKey="NVD_API_KEY"
```

### GitHub Dependabot

* configured at GitHub

## Links

* https://medium.com/@ravinduperera1229/rabbitmq-with-spring-boot-1935ed42da6a
* https://mosy.tech/blog/rabbitmq-json-spring-boot-amqp/
* https://itnext.io/an-introduction-to-new-spring-rabbitmq-client-cbe7a83d7aa3
* https://stackoverflow.com/questions/50222164/compressing-and-decompressing-spring-rabbitmq-messages-with-a-directmessageliste
* https://myadventuresincoding.wordpress.com/2016/01/02/java-simple-gzip-utility-to-compress-and-decompress-a-string/
* https://jenkov.com/tutorials/java-concurrency/read-write-locks.html
* https://www.baeldung.com/java-concurrent-locks
* https://nurkiewicz.com/2014/03/simplifying-readwritelock-with-java-8.html
* https://towardsdev.com/spring-boot-tls-ssl-setup-made-simple-a-step-by-step-guide-a0c99cca5ccd
* https://www.baeldung.com/spring-boot-actuators
* https://www.baeldung.com/spring-boot-health-indicators
* https://docs.spring.io/spring-boot/api/rest/actuator/index.html
* https://www.baeldung.com/spring-boot-prometheus
* https://www.youtube.com/watch?v=NtPpeK0h_pI
* https://www.cherryservers.com/blog/install-prometheus-ubuntu
* https://kariera.future-processing.pl/blog/exploring-spring-boot-and-spring-security-custom-token-based-authentication-of-rest-services-with-spring-security-and-pinch-of-spring-java-configuration-and-spring-integration-testing/
* https://medium.com/@AlexanderObregon/writing-a-post-processing-filter-with-spring-boot-for-custom-headers-fa609682d25a

## Analyzing journal

```
journalctl -u radar-collector.service --since="1 hour ago"
```

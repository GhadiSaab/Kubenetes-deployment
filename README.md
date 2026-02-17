# HOW TO

## Running the application in dev mode


```shell script
./gradlew :users:quarkusDev
```


## Packaging and running the application

The application can be packaged using:

```shell script
./gradlew clean build -Dquarkus.container-image.build=true -Dquarkus.container-image.push=true  -Dquarkus.container-image.username=blange -Dquarkus.container-image.password=glpat-password

```

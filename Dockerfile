FROM eclipse-temurin:17-jre
EXPOSE 8030

ADD target/Spring-K8s-Minikube-Deploy-APP-0.0.1-SNAPSHOT.jar Spring-K8s-Minikube-Deploy-APP-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "Spring-K8s-Minikube-Deploy-APP-0.0.1-SNAPSHOT.jar"]
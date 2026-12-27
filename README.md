# k8s-spring-deploy-demo

Spring-K8s-Minikube-Deploy-APP ist eine kleine Webanwendung mit Java und Spring Boot, die zeigt, wie man eine App containerisiert und lokal auf Kubernetes (Minikube) bereitstellt.

Sie beantwortet drei Adressen mit Text auf Deutsch und Englisch:

Pfad	Inhalt
/start	Erfolgsmeldung zur Bereitstellung
/start/res=1	Beispiel für eine erste Ressource
/info	kurze Erklärung zu Kubernetes, Minikube und kubectl

Technik: Maven baut die JAR-Datei, das Dockerfile macht daraus ein Image mit Java 17, und Kubernetes startet es als Deployment, das über einen NodePort-Service auf Port 8030 erreichbar ist.

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Spring-K8s-Minikube-Deploy-APP is a small web application built with Java and Spring Boot that shows how to containerize an app and deploy it locally to Kubernetes (Minikube).

It responds to three addresses with text in German and English:

Path	Content
/start	Success message for the deployment
/start/res=1	Example of a first resource
/info	Short explanation of Kubernetes, Minikube and kubectl

Technology: Maven builds the JAR file, the Dockerfile turns it into an image with Java 17, and Kubernetes runs it as a deployment that is accessible on port 8030 through a NodePort service.

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

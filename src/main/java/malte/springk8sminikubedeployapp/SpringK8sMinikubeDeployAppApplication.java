package malte.springk8sminikubedeployapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringK8sMinikubeDeployAppApplication
{
    @GetMapping("/start")
    public String willkommen()
    {
        return "Ausgezeichnet! Die Anwendung wwurde erfolgreich auf Kubernetes bereitgestellt\nCongratulation you successfully deployed your application to Kubernetes !!";
    }

    @GetMapping("/start/res=1")
    public String ressource1()
    {
        return "Hier wird die 1. Ressource von der Webeite angezeigt\nThe first resource from the website is displayed here";
    }

    @GetMapping("/info")
    public String info()
    {
        return "Kubernetes (kurz K8s) ist eine Open-Source-Plattform, die Container-Anwendungen automatisch verwaltet. Du beschreibst den gewünschten Zustand, etwa „drei Instanzen meiner App“, und Kubernetes sorgt dafür, dass er erhalten bleibt: Es verteilt die Container auf Rechner (Nodes), startet abgestürzte neu, skaliert bei Bedarf und führt Updates schrittweise aus.\n" + //
                "\n" + //
                "Minikube ist ein Werkzeug, mit dem du Kubernetes lokal auf deinem Rechner betreibst, standardmäßig als Cluster mit nur einem Node. Es eignet sich zum Lernen, Entwickeln und Testen, ist aber nicht für den Produktivbetrieb gedacht.\n" + //
                "\n" + //
                "Dazu gehört kubectl, das Kommandozeilenwerkzeug, mit dem du den Cluster steuerst, egal ob er lokal in Minikube oder in der Cloud läuft.\nKubernetes (K8s for short) is an open-source platform that automatically manages containerized applications. You describe the desired state, such as \"three instances of my app\", and Kubernetes makes sure it is maintained: it distributes the containers across machines (nodes), restarts crashed ones, scales as needed and rolls out updates gradually.\n" + //
                "\n" + //
                "Minikube is a tool that lets you run Kubernetes locally on your computer, by default as a single-node cluster. It is suitable for learning, development and testing, but is not intended for production use.\n" + //
                "\n" + //
                "It goes together with kubectl, the command-line tool you use to control the cluster, whether it runs locally in Minikube or in the cloud.";
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringK8sMinikubeDeployAppApplication.class, args);
    }
}

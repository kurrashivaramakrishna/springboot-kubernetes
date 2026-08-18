# springboot-kubernetes

Spring Boot 3 REST API deployed to Kubernetes (minikube).
Demonstrates the Kubernetes deployment pipeline used by EGA at EMBL-EBI
for all their Java Spring Boot microservices.

## Tech Stack
- Java 17, Spring Boot 3, Spring Actuator
- Kubernetes (Deployment, Service, ConfigMap, Ingress)
- Docker (multi-stage build)
- Maven, JUnit 5 (6 tests)
- GitHub Actions CI

## K8s Resources
- **Deployment** — 2 replicas, readiness/liveness probes, resource limits
- **Service** — ClusterIP exposing port 80 → 8080
- **ConfigMap** — externalised config (version, environment)
- **Ingress** — routes ega-api.local to the service

## Deploy to Minikube
```bash
# Build image inside minikube
eval $(minikube docker-env)
docker build -t springboot-kubernetes:latest .

# Apply manifests
kubectl apply -f k8s/service.yml
kubectl apply -f k8s/deployment.yml

# Check pods
kubectl get pods
kubectl get services

# Access the API
kubectl port-forward service/springboot-kubernetes-service 8080:80
curl http://localhost:8080/api/v1/datasets
```

## Run Tests
```bash
mvn test
```
# springboot-kubernetes
# springboot-kubernetes

# Cars Shop

Application full-stack **Spring Boot + React** avec **MariaDB**, **Prometheus** et **Grafana**.
- **Backend** : Spring Boot (Java 17), Actuator + Micrometer Prometheus
- **Frontend** : React (build servi par **Nginx**)
- **DB** : MariaDB
- **Observabilité** : Prometheus (metrics) + Grafana (dashboards)
- **Orchestration** : Docker Compose

## 🏁 Démarrage rapide (Docker, recommandé)

### Prérequis
- Docker Desktop

### Lancer
Depuis le dossier `infra/` :
```bash
docker compose up -d --build


URLs

Frontend : http://localhost:3000

Backend (API) : http://localhost:8080/api/voitures

Metrics (Actuator) : http://localhost:8080/actuator/prometheus

Prometheus : http://localhost:9090
 (Status → Targets = UP)

Grafana : http://localhost:3001
 (admin / admin)

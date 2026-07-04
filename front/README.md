# Locatech

Ce projet regroupe :  
- **Un backend** Java Spring Boot  
- **Un frontend** Angular  
- **Deux bases de données** : MySQL (relationnel) et MongoDB (NoSQL)  

Le tout est orchestré via Docker Compose pour un démarrage en une seule commande.

---

## 📂 Arborescence du projet

```
Locatech/
├── README.md                # Documentation d'utilisation
├── docker-compose.yml       # Orchestration des services (MySQL, MongoDB, backend, frontend)
├── backend/                 # Code source Spring Boot
│   ├── .env                 # Variables d'environnement
│   ├── Dockerfile           # Instructions de build et run
│   ├── pom.xml
│   └── src/                 # Sources Java et ressources (application.properties, modèles SQL/Mongo…)
└── frontend/                # Code source Angular
    ├── Dockerfile           # Instructions de build et run
    ├── environments         # Variables d'environnement (dev, prod…)
    ├── angular.json         # Configuration du projet Angular
    ├── package.json
    └── src/                 # Sources TypeScript, HTML, CSS
```

---

## ⚙️ Prérequis

- **Docker** (>= 20.10)  
- **Docker Compose** (>= 1.29 / v2 compatible)  
- **Node.js** (>= 18) pour un build local Angular (si nécessaire)

> Sur certaines installations, la directive `version` dans `docker-compose.yml` peut être ignorée. Ce n’est pas bloquant.

---

## 🚀 Démarrage rapide

1. **Copier et éditer les variables d’environnement** :
   ```bash
   cp .env.example .env
   # Puis éditez .env pour ajuster les identifiants MySQL et MongoDB, le JWT, etc.
   ```

2. **Lancer tous les services** (depuis la racine `Locatech/`) :
   ```bash
   docker-compose up --build
   ```
   - construit et/ou met à jour les images  
   - crée et démarre les conteneurs **db**, **mongodb**, **backend**, **frontend**

3. **Mode détaché** :
   ```bash
   docker-compose up -d --build
   ```

4. **Vérifier l’état** :
   ```bash
   docker-compose ps
   ```
   Exemple :
   ```text
   NAME                  IMAGE                   SERVICE   STATUS         PORTS
   locatech-mysql        mysql:8.0               db        Up             0.0.0.0:3306->3306/tcp
   locatech-mongodb      mongo:6.0               mongodb   Up             0.0.0.0:27017->27017/tcp
   locatech-backend      locatech-backend:latest backend   Up             0.0.0.0:8080->8080/tcp
   locatech-frontend     locatech-frontend:latest frontend  Up             0.0.0.0:4200->4200/tcp
   ```

---

## 🔍 Vérification et debug

- **Logs en temps réel** :
  ```bash
  docker-compose logs -f        # tous les services
  docker-compose logs -f backend # backend uniquement
  docker-compose logs -f db      # MySQL
  docker-compose logs -f mongodb # MongoDB
  ```

- **Tester l’API REST** :
  ```bash
  curl http://localhost:8080/categories
  curl http://localhost:8080/equipment-history   # historic data from MongoDB
  ```

- **Tester le frontend** : ouvrez `http://localhost:4200`

- **Accès MySQL** (depuis l’hôte) :
  ```bash
  mysql -h 127.0.0.1 -P 3306 -u root -p
  SHOW DATABASES; USE locatech; SHOW TABLES;
  ```

- **Accès MongoDB** (depuis l’hôte) :
  ```bash
  mongo --host 127.0.0.1 --port 27017 -u appuser -p apppassword --authenticationDatabase admin
  show dbs; use locatech_mongo; show collections;
  ```

---

## 🛠️ Configuration des bases de données

### MySQL (service **db**)

| Variable              | Défaut     | Description                                  |
|-----------------------|------------|----------------------------------------------|
| `MYSQL_DATABASE`      | `locatech` | Nom de la base SQL                           |
| `MYSQL_ROOT_PASSWORD` | `root`     | Mot de passe root                            |

Connexion backend :
```properties
SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/locatech
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
```

### MongoDB (service **mongodb**)

| Variable                      | Défaut            | Description                              |
|-------------------------------|-------------------|------------------------------------------|
| `MONGO_INITDB_DATABASE`       | `locatech_mongo`  | Nom de la base Mongo                     |
| `MONGO_INITDB_ROOT_USERNAME`  | `root`            | Utilisateur root                         |
| `MONGO_INITDB_ROOT_PASSWORD`  | `root`            | Mot de passe root                        |

Connexion backend (en `application.properties`) :
```properties
spring.data.mongodb.uri=mongodb://${MONGO_USER}:${MONGO_PASSWORD}@${MONGO_HOST}:${MONGO_PORT}/${MONGO_DB}?authSource=admin
spring.data.mongodb.database=${MONGO_DB}
```

---

## 📦 Build et rebuild

- **Rebuild complet** :
  ```bash
  docker-compose build --no-cache
  ```
- **Relancer après changements** :
  ```bash
  docker-compose up --build -d
  ```
- **Arrêter et nettoyer** :
  ```bash
  docker-compose down
  ```

---

## ⚙️ Configuration Angular

Dans **`angular.json`**, sous `projects.frontend.architect.build.configurations` ajoutez :
```jsonc
"fileReplacements": [
  {
    "replace": "src/environments/environment.ts",
    "with":    "src/environments/environment.development.ts"
  }
]
```
Puis assurez-vous que `serve.defaultConfiguration` pointe sur `"development"`.

---

## 🚧 Mise en production

1. **Frontend** : multi-stage Dockerfile + Nginx  
2. **Backend** : profil Spring `prod` + `application-prod.properties`  
3. **Docker Compose** : adaptateur de ports (frontend sur `80:80`)

*Ce README sera mis à jour au fil de la migration et des évolutions du projet.*
# Projet Application

Application fullstack avec backend Spring Boot et frontend React.

## Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- **Java 17** ou supérieur - [Télécharger Java](https://www.oracle.com/java/technologies/downloads/#java17)
- **Node.js** (version 16 ou supérieur) et **npm** - [Télécharger Node.js](https://nodejs.org/)
- **Git** - [Télécharger Git](https://git-scm.com/)

Pour vérifier que tout est installé correctement :

```bash
java -version    # Doit afficher Java 17 ou supérieur
node -v          # Doit afficher v16.x.x ou supérieur
npm -v           # Doit afficher une version de npm
git --version    # Doit afficher une version de git
```

## Installation du projet

### 1. Cloner le repository

```bash
git clone <url-du-projet>
cd Workspace-vscode
```

### 2. Installer le Backend

```bash
cd backend
mvnw.cmd clean install
```

Cette commande va :
- Télécharger toutes les dépendances Maven nécessaires
- Compiler le code Java
- Exécuter les tests
- Créer le fichier JAR

**Note :** Le Maven Wrapper (`mvnw.cmd`) est inclus dans le projet, vous n'avez pas besoin d'installer Maven séparément.

### 3. Installer le Frontend

```bash
cd ../frontend
npm install
```

Cette commande va télécharger toutes les dépendances npm nécessaires (React, testing libraries, etc.).

## Démarrage de l'application

Pour faire fonctionner l'application complète, vous devez démarrer **à la fois** le backend et le frontend.

### Étape 1 : Démarrer le Backend

Ouvrez un terminal et lancez :

```bash
cd backend
mvnw.cmd spring-boot:run
```

Attendez de voir un message similaire à :
```
Started ProjetApplication in X.XXX seconds
```

Le backend sera accessible sur **http://localhost:8080**

### Étape 2 : Démarrer le Frontend

Ouvrez un **nouveau terminal** (gardez le backend en cours d'exécution) et lancez :

```bash
cd frontend
npm start
```

Le navigateur devrait s'ouvrir automatiquement sur **http://localhost:3000**

Si ce n'est pas le cas, ouvrez manuellement http://localhost:3000 dans votre navigateur.

## Workflow de développement

### Première utilisation

1. **Cloner** le projet
2. **Installer** les dépendances backend (`mvnw.cmd clean install`)
3. **Installer** les dépendances frontend (`npm install`)
4. **Démarrer** le backend dans un terminal
5. **Démarrer** le frontend dans un autre terminal
6. **Développer** !

### Développement quotidien

1. **Démarrer le backend** : `cd backend && mvnw.cmd spring-boot:run`
2. **Démarrer le frontend** : `cd frontend && npm start`
3. **Modifier le code** :
   - Les changements frontend se rechargent automatiquement (hot reload)
   - Les changements backend nécessitent de redémarrer le serveur (Ctrl+C puis relancer)
4. **Tester régulièrement** :
   - Backend : `mvnw.cmd test`
   - Frontend : `npm test`
5. **Commit et push** vos changements

### Avant de commit

```bash
# Backend : vérifier que tout compile et que les tests passent
cd backend
mvnw.cmd clean test

# Frontend : vérifier que les tests passent
cd ../frontend
npm test
```

## Architecture du projet

```
Workspace-vscode/
├── backend/                          # Application Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── fr/ema/ceris/projet/
│   │   │   │       ├── ProjetApplication.java    # Point d'entrée
│   │   │   │       └── config/
│   │   │   │           └── CorsConfig.java       # Configuration CORS
│   │   │   └── resources/
│   │   │       └── application.properties        # Configuration app
│   │   └── test/
│   ├── pom.xml                       # Dépendances Maven
│   ├── mvnw.cmd                      # Maven Wrapper (Windows)
│   └── mvnw                          # Maven Wrapper (Linux/Mac)
│
├── frontend/                         # Application React
│   ├── src/
│   │   ├── App.js                    # Composant principal
│   │   ├── index.js                  # Point d'entrée
│   │   └── setupProxy.js             # Configuration proxy
│   ├── package.json                  # Dépendances npm
│   └── public/                       # Fichiers statiques
│
└── README.md                         # Ce fichier
```

## Commandes utiles

### Backend (depuis le dossier `backend/`)

| Commande | Description |
|----------|-------------|
| `mvnw.cmd spring-boot:run` | Démarrer l'application |
| `mvnw.cmd test` | Exécuter tous les tests |
| `mvnw.cmd test -Dtest=NomDuTest` | Exécuter un test spécifique |
| `mvnw.cmd clean package` | Compiler et créer le JAR |
| `mvnw.cmd clean` | Nettoyer les fichiers de build |

### Frontend (depuis le dossier `frontend/`)

| Commande | Description |
|----------|-------------|
| `npm start` | Démarrer en mode développement |
| `npm test` | Exécuter les tests |
| `npm run build` | Créer un build de production |
| `npm install` | Installer/mettre à jour les dépendances |

## Communication Frontend-Backend

Le backend et le frontend communiquent via des appels HTTP REST.

- **Backend** : http://localhost:8080
- **Frontend** : http://localhost:3000
- **CORS** : Configuré automatiquement pour permettre les requêtes du frontend vers le backend

Exemple d'appel API depuis React :

```javascript
fetch('http://localhost:8080/api/votre-endpoint')
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Erreur:', error));
```

## Dépannage

### "mvnw.cmd n'est pas reconnu"
- Assurez-vous d'être dans le dossier `backend/`
- Sur Windows, utilisez `mvnw.cmd`, sur Linux/Mac utilisez `./mvnw`

### "Port 8080 already in use"
- Un autre processus utilise le port 8080
- Arrêtez le processus ou changez le port dans `application.properties` :
  ```properties
  server.port=8081
  ```

### "Port 3000 already in use"
- Un autre processus utilise le port 3000
- React proposera automatiquement d'utiliser un autre port (appuyez sur 'Y')

### Erreurs de compilation Java
- Vérifiez que Java 17 est installé : `java -version`
- Nettoyez et recompilez : `mvnw.cmd clean install`

### Erreurs npm
- Supprimez `node_modules` et réinstallez :
  ```bash
  rm -rf node_modules
  npm install
  ```

### Erreurs CORS
- Vérifiez que le backend est démarré et accessible sur http://localhost:8080
- Vérifiez que le frontend tourne sur http://localhost:3000
- La configuration CORS est dans `backend/src/main/java/fr/ema/ceris/projet/config/CorsConfig.java`

## Technologies utilisées

### Backend
- **Spring Boot 3.5.6** - Framework Java
- **Spring Web** - Pour créer des API REST
- **Maven** - Gestion des dépendances
- **JUnit 5** - Tests unitaires

### Frontend
- **React 19.2.0** - Bibliothèque UI
- **Create React App** - Configuration et build
- **Testing Library** - Tests des composants React

## Licence

Projet académique - EMA CERIS

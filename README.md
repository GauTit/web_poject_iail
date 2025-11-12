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
.\mvnw.cmd spring-boot:run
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

## Gestion des branches Git

### Initialiser Git (si ce n'est pas déjà fait)

Si le projet n'est pas encore un repository Git :

```bash
# Initialiser Git dans le projet
git init

# Créer le premier commit
git add .
git commit -m "Initial commit"

# (Optionnel) Lier à un repository distant
git remote add origin <url-du-repository>
git push -u origin main
```

### Stratégie de branches recommandée

Voici une stratégie Git Flow simplifiée pour ce projet :

```
main (ou master)    → Production, code stable
├── develop         → Développement, intégration des features
    ├── feature/nom-feature    → Nouvelles fonctionnalités
    ├── bugfix/nom-bug         → Corrections de bugs
    └── hotfix/nom-hotfix      → Corrections urgentes
```

### Créer et utiliser des branches

#### 1. Créer la branche `develop`

```bash
# Créer la branche develop depuis main
git checkout -b develop

# Pousser la branche sur le repository distant
git push -u origin develop
```

#### 2. Créer une branche pour une nouvelle fonctionnalité

```bash
# Se placer sur develop
git checkout develop

# Créer une nouvelle branche feature
git checkout -b feature/nom-de-la-feature

# Exemple concret :
git checkout -b feature/user-authentication
git checkout -b feature/product-catalog
```

#### 3. Travailler sur votre branche

```bash
# Faire vos modifications dans le code...

# Voir les fichiers modifiés
git status

# Ajouter les fichiers modifiés
git add .

# Ou ajouter des fichiers spécifiques
git add backend/src/main/java/...
git add frontend/src/components/...

# Créer un commit
git commit -m "Description claire de vos modifications"

# Pousser la branche sur le repository distant
git push -u origin feature/nom-de-la-feature
```

#### 4. Fusionner votre branche dans develop

```bash
# Se placer sur develop
git checkout develop

# Mettre à jour develop avec les dernières modifications
git pull origin develop

# Fusionner votre feature
git merge feature/nom-de-la-feature

# Pousser les modifications
git push origin develop

# (Optionnel) Supprimer la branche feature si terminée
git branch -d feature/nom-de-la-feature
git push origin --delete feature/nom-de-la-feature
```

#### 5. Mettre main à jour depuis develop

```bash
# Quand develop est stable et prêt pour la production
git checkout main
git merge develop
git push origin main
```

### Commandes Git utiles

| Commande | Description |
|----------|-------------|
| `git branch` | Voir toutes les branches locales |
| `git branch -a` | Voir toutes les branches (locales et distantes) |
| `git checkout nom-branche` | Changer de branche |
| `git checkout -b nouvelle-branche` | Créer et changer vers une nouvelle branche |
| `git status` | Voir l'état des fichiers |
| `git log --oneline --graph --all` | Visualiser l'historique des branches |
| `git pull origin nom-branche` | Récupérer les modifications distantes |
| `git push origin nom-branche` | Pousser vos modifications |

### Workflow Git typique pour une nouvelle feature

```bash
# 1. Partir de develop à jour
git checkout develop
git pull origin develop

# 2. Créer votre branche feature
git checkout -b feature/ma-nouvelle-feature

# 3. Développer et commiter régulièrement
# ... faire vos modifications ...
git add .
git commit -m "Ajout de la fonctionnalité X"

# 4. Pousser votre branche
git push -u origin feature/ma-nouvelle-feature

# 5. (Sur GitHub/GitLab) Créer une Pull Request vers develop

# 6. Après validation, fusionner dans develop
git checkout develop
git pull origin develop
git merge feature/ma-nouvelle-feature
git push origin develop

# 7. Supprimer la branche feature
git branch -d feature/ma-nouvelle-feature
```

### Bonnes pratiques

- **Commits fréquents** : Faites des commits petits et fréquents avec des messages clairs
- **Messages de commit** : Utilisez des messages descriptifs (ex: "Ajout du système d'authentification" plutôt que "fix")
- **Une branche = une fonctionnalité** : Ne mélangez pas plusieurs features dans une même branche
- **Toujours tester** : Testez votre code avant de merger (voir section "Avant de merger" ci-dessous)
- **Pull avant Push** : Toujours faire `git pull` avant de `git push` pour éviter les conflits

## Workflow de développement

### Première utilisation

1. **Cloner** le projet
2. **Installer** les dépendances backend (`mvnw.cmd clean install`)
3. **Installer** les dépendances frontend (`npm install`)
4. **Démarrer** le backend dans un terminal
5. **Démarrer** le frontend dans un autre terminal
6. **Développer** !

### Développement quotidien

1. **Mettre à jour votre branche** : `git pull origin develop`
2. **Démarrer le backend** : `cd backend && mvnw.cmd spring-boot:run`
3. **Démarrer le frontend** : `cd frontend && npm start`
4. **Modifier le code** :
   - Les changements frontend se rechargent automatiquement (hot reload)
   - Les changements backend nécessitent de redémarrer le serveur (Ctrl+C puis relancer)
5. **Tester régulièrement** :
   - Backend : `mvnw.cmd test`
   - Frontend : `npm test`
6. **Commit et push** vos changements régulièrement

### Avant de merger une branche

```bash
# Backend : vérifier que tout compile et que les tests passent
cd backend
mvnw.cmd clean test

# Frontend : vérifier que les tests passent
cd ../frontend
npm test

# Vérifier qu'il n'y a pas de fichiers non suivis
git status

# Si tout est OK, merger dans develop
git checkout develop
git merge feature/votre-branche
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

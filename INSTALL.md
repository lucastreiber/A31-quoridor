# Mode d'emploi : compiler, installer et lancer Quoridor

Ce document explique comment récupérer le projet, le compiler, en faire un fichier exécutable et lancer le jeu.
L'application est écrite en Java avec une interface Swing. Elle n'utilise aucune bibliothèque externe : un JDK suffit.


## 0. Lancement rapide (sans compiler)

Un JAR exécutable déjà compilé est fourni dans le dépôt : `release/Quoridor.jar`.
Il suffit d'avoir **Java 21 ou plus récent** installé (vérification : `java -version`).

1. Récupérez le projet (voir la section 2) ou téléchargez seulement le fichier `release/Quoridor.jar`.
2. Lancez le jeu :
   ```bash
   java -jar release/Quoridor.jar
   ```
   Sous Windows, un **double-clic** sur `Quoridor.jar` suffit aussi si les fichiers `.jar` sont associés à Java.

Les sections suivantes ne servent que si vous voulez **compiler le projet vous-même**.


## 1. Prérequis

| Outil | Version | Vérification |
|-------|---------|--------------|
| JDK (Java Development Kit) | **21 ou plus récent** (le projet a été développé avec le JDK 25) | `java -version` et `javac -version` |
| Git (facultatif) | toutes versions | `git --version` |


## 2. Récupérer le projet

```bash
git clone git@git.unistra.fr:yanis_herlin-lucas_treiber-lustig/a31-quoridor.git
cd a31-quoridor
git checkout rendu2
```

Vous pouvez aussi télécharger l'archive du dépôt depuis GitLab et la décompresser.

Organisation du projet :

```
a31-quoridor/
├── INSTALL.md                          ← ce fichier
├── README.md                           ← sujet du projet
├── img/                                ← images utilisées par le README
├── reglesDuJeu/                        ← règles officielles du jeu
│   ├── RegleDuJeu-Quoridor.pdf
│   └── RegleDuJeu-QuoridorPacman.pdf
├── report/                             ← rapport du projet
│   └── SAEA31-Quoridor-Report.pdf
├── release/                            ← JAR exécutable prêt à l'emploi
│   └── Quoridor.jar
└── project/
    └── src/                            ← racine des sources Java
        ├── Main.java                   ← point d'entrée (classe Main, paquetage par défaut)
        ├── controller/
        ├── model/
        ├── view/
        ├── images/                     ← images du mode Pac-Man (à copier avec les classes)
        └── uml.puml                    ← diagramme de classes UML
```


## 3. Compiler

> Toutes les commandes ci-dessous sont à lancer **depuis la racine du dépôt** (le dossier `a31-quoridor`).
> Elles fonctionnent à l'identique dans un terminal Linux / macOS et dans PowerShell sous Windows, sauf indication contraire.

```bash
javac -encoding UTF-8 -sourcepath project/src -d out/classes project/src/Main.java
```

- `-sourcepath project/src` indique à `javac` où trouver les sources : il compile automatiquement toutes les classes utilisées à partir de `Main.java`.
- `-d out/classes` place les fichiers `.class` dans `out/classes` (le dossier `out/` est ignoré par Git).
- `-encoding UTF-8` évite les problèmes d'accents dans les textes de l'interface.

Copiez ensuite les images à côté des classes compilées (elles sont chargées comme ressources du programme) :

**Linux / macOS :**
```bash
cp -r project/src/images out/classes/
```

**Windows (PowerShell) :**
```powershell
Copy-Item -Recurse -Force project/src/images out/classes/
```

> Sans cette copie, le jeu se lance quand même, mais les images du mode Pac-Man ne s'affichent pas et le terminal affiche `Image not found : /images/...`.


## 4. Lancer le jeu

```bash
java -cp out/classes Main
```

La fenêtre du jeu s'ouvre sur l'écran de configuration.


## 5. Installer : créer un JAR exécutable (recommandé)

Pour obtenir un seul fichier facile à copier et à lancer sur n'importe quelle machine disposant de Java 21+ :

```bash
jar --create --file out/Quoridor.jar --main-class Main -C out/classes .
```

> 💡 Pour qu'un JAR compilé avec un JDK récent (ex. 25) fonctionne aussi sur Java 21, ajoutez `--release 21` à la commande `javac` de la section 3. C'est ainsi qu'est construit le fichier `release/Quoridor.jar` fourni.

Le fichier `out/Quoridor.jar` contient les classes **et** les images. Il se lance avec :

```bash
java -jar out/Quoridor.jar
```

Sous Windows, si les fichiers `.jar` sont associés à Java, un double-clic sur `Quoridor.jar` suffit aussi.

### Récapitulatif (tout en une fois)

**Linux / macOS :**
```bash
javac -encoding UTF-8 -sourcepath project/src -d out/classes project/src/Main.java
cp -r project/src/images out/classes/
jar --create --file out/Quoridor.jar --main-class Main -C out/classes .
java -jar out/Quoridor.jar
```

**Windows (PowerShell) :**
```powershell
javac -encoding UTF-8 -sourcepath project/src -d out/classes project/src/Main.java
Copy-Item -Recurse -Force project/src/images out/classes/
jar --create --file out/Quoridor.jar --main-class Main -C out/classes .
java -jar out/Quoridor.jar
```

---

## 6. Alternative : avec IntelliJ IDEA

1. **File → Open…** et sélectionnez le dossier `project/src`.
2. **File → Project Structure → Project** : choisissez un SDK **21 ou plus récent** (le projet est configuré pour `openjdk-25`).
3. Ouvrez `Main.java` et cliquez sur la flèche verte ▶ à côté de `public static void main`.

IntelliJ copie automatiquement le dossier `images` avec les classes compilées.

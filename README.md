# SensorLab

> Application Android développée en Java permettant d’exploiter les capteurs embarqués d’un smartphone ou d’un émulateur Android.
> L’application permet de lister les capteurs disponibles, d’afficher leurs caractéristiques techniques, de visualiser certaines mesures sous forme de graphes et de réaliser une reconnaissance simple d’activité.

![Platform](https://img.shields.io/badge/platform-Android-green)
![Language](https://img.shields.io/badge/language-Java-orange)
![MinSDK](https://img.shields.io/badge/minSdk-24-blue)
![Component](https://img.shields.io/badge/component-Sensors-purple)
![Architecture](https://img.shields.io/badge/architecture-Fragments-blueviolet)

## Objectif pédagogique

Ce lab a pour objectif de comprendre comment une application Android peut utiliser les capteurs intégrés d’un smartphone.

Il permet de maîtriser :

* l’utilisation de `SensorManager` ;
* la récupération de la liste des capteurs disponibles ;
* l’affichage des caractéristiques techniques d’un capteur ;
* l’utilisation de `SensorEventListener` pour lire les mesures en temps réel ;
* l’exploitation de l’accéléromètre, du gyroscope, du magnétomètre, du capteur de proximité et du compteur de pas ;
* la visualisation des mesures sous forme de graphe ;
* la création d’une logique simple de reconnaissance d’activité.

## Demo video



https://github.com/user-attachments/assets/c118c417-c77b-41e8-99df-cbb2422c7fd2



## Aperçu de l’application

### Liste des capteurs disponibles

L’application affiche les capteurs détectés sur l’appareil ou l’émulateur Android.

```text
Name
Vendor
Version
Type
String Type
Resolution
Power
Maximum Range
Min Delay
```

Exemple observé sur l’émulateur :

```text
Goldfish 3-axis Accelerometer
Goldfish 3-axis Gyroscope
Goldfish 3-axis Magnetic field sensor
Goldfish Orientation sensor
```

## Fonctionnalités

| Fonctionnalité            | Description                                                                               |
| ------------------------- | ----------------------------------------------------------------------------------------- |
| Liste des capteurs        | Affiche tous les capteurs disponibles avec leurs informations techniques                  |
| Température               | Lit la température ambiante si le capteur est disponible                                  |
| Humidité                  | Lit l’humidité relative si le capteur est disponible                                      |
| Proximité                 | Affiche la distance détectée par le capteur de proximité                                  |
| Champ magnétique          | Lit les valeurs du magnétomètre et calcule la magnitude                                   |
| Accéléromètre             | Affiche les valeurs X, Y, Z et la magnitude du mouvement                                  |
| Gravité                   | Affiche les composantes de la gravité sur les trois axes                                  |
| Gyroscope                 | Affiche la vitesse de rotation en radians par seconde                                     |
| Compteur de pas           | Affiche le nombre total de pas et les pas de la session                                   |
| Boussole                  | Calcule l’azimut et affiche une direction textuelle                                       |
| Reconnaissance d’activité | Détecte simplement si le téléphone est stable, en marche probable ou en mouvement brusque |

## Structure du projet

```text
app/src/main/java/com/example/sensors/
│
├── MainActivity.java
│
├── fragments/
│   ├── SensorsListFragment.java
│   ├── SensorGraphFragment.java
│   ├── MotionSensorFragment.java
│   ├── StepCounterFragment.java
│   ├── CompassFragment.java
│   └── ActivityRecognitionFragment.java
│
├── utils/
│   └── SensorFormatter.java
│
└── views/
    └── LineChartView.java
```

## Architecture utilisée

L’application utilise une architecture basée sur :

* une `MainActivity` ;
* un `Navigation Drawer` ;
* plusieurs `Fragment` ;
* une classe utilitaire `SensorFormatter` ;
* une vue personnalisée `LineChartView`.

Cette organisation permet de séparer chaque fonctionnalité dans un fichier indépendant et rend le code plus lisible.

## Description des principaux fichiers

| Fichier                            | Rôle                                                          |
| ---------------------------------- | ------------------------------------------------------------- |
| `MainActivity.java`                | Gère le menu latéral et l’ouverture des fragments             |
| `SensorsListFragment.java`         | Liste tous les capteurs disponibles                           |
| `SensorGraphFragment.java`         | Affiche les mesures simples sous forme de graphe              |
| `MotionSensorFragment.java`        | Affiche les valeurs X, Y, Z des capteurs de mouvement         |
| `StepCounterFragment.java`         | Gère le compteur de pas                                       |
| `CompassFragment.java`             | Calcule l’orientation avec l’accéléromètre et le magnétomètre |
| `ActivityRecognitionFragment.java` | Réalise une reconnaissance simple d’activité                  |
| `SensorFormatter.java`             | Formate les informations techniques d’un capteur              |
| `LineChartView.java`               | Dessine un graphe simple avec `Canvas` et `Path`              |

## Capteurs utilisés

| Capteur Android                   | Utilisation                   |
| --------------------------------- | ----------------------------- |
| `Sensor.TYPE_ACCELEROMETER`       | Mouvement, activité, boussole |
| `Sensor.TYPE_GYROSCOPE`           | Rotation de l’appareil        |
| `Sensor.TYPE_MAGNETIC_FIELD`      | Champ magnétique et boussole  |
| `Sensor.TYPE_PROXIMITY`           | Détection d’un objet proche   |
| `Sensor.TYPE_GRAVITY`             | Gravité sur les axes X, Y, Z  |
| `Sensor.TYPE_STEP_COUNTER`        | Nombre de pas                 |
| `Sensor.TYPE_AMBIENT_TEMPERATURE` | Température ambiante          |
| `Sensor.TYPE_RELATIVE_HUMIDITY`   | Humidité relative             |

## Permissions

L’application utilise la permission suivante pour le compteur de pas sur Android 10 et plus :

```xml
<uses-permission android:name="android.permission.ACTIVITY_RECOGNITION" />
```

Cette permission est demandée à l’utilisateur au moment de l’exécution si nécessaire.

## Tests réalisés

| Test                       | Résultat attendu                                                     |
| -------------------------- | -------------------------------------------------------------------- |
| Ouverture de l’application | Affichage de la liste des capteurs                                   |
| Menu latéral               | Navigation entre les différents fragments                            |
| Sensors                    | Affichage du nom, vendor, type, résolution, puissance et portée      |
| Magnetic                   | Variation du champ magnétique                                        |
| Accéléromètre              | Variation des axes X, Y, Z lors du mouvement                         |
| Gyroscope                  | Variation des valeurs lors de la rotation                            |
| Boussole                   | Changement de direction selon l’orientation                          |
| Reconnaissance d’activité  | Détection simple : stable, marche probable, mouvement brusque        |
| Capteur absent             | Affichage d’un message indiquant que le capteur n’est pas disponible |

## Résultat obtenu

L’application se lance correctement et affiche la liste des capteurs disponibles sur l’émulateur Android.

Exemple de capteurs détectés :

```text
Goldfish 3-axis Accelerometer
Goldfish 3-axis Gyroscope
Goldfish 3-axis Magnetic field sensor
Goldfish Orientation sensor
```

Cela valide l’utilisation de `SensorManager.getSensorList(Sensor.TYPE_ALL)`.

## Captures d’écran

Créer un dossier :

```text
docs/screenshots/
```

Puis ajouter les captures suivantes :

```text
docs/screenshots/01_home_sensors_list.png
docs/screenshots/02_navigation_drawer.png
docs/screenshots/03_magnetic_graph.png
docs/screenshots/04_accelerometer.png
docs/screenshots/05_gyroscope.png
docs/screenshots/06_compass.png
docs/screenshots/07_activity_recognition.png
```

Exemple d’intégration :

```md
![Liste des capteurs](docs/screenshots/01_home_sensors_list.png)
![Menu latéral](docs/screenshots/02_navigation_drawer.png)
![Champ magnétique](docs/screenshots/03_magnetic_graph.png)
![Accéléromètre](docs/screenshots/04_accelerometer.png)
![Gyroscope](docs/screenshots/05_gyroscope.png)
![Boussole](docs/screenshots/06_compass.png)
![Reconnaissance d’activité](docs/screenshots/07_activity_recognition.png)
```

## Technologies utilisées

* Java
* Android SDK
* Android Studio
* Fragments
* Navigation Drawer
* SensorManager
* SensorEventListener
* Canvas
* Path
* Android Emulator

## Lancement du projet

1. Cloner le dépôt :

```bash
git clone https://github.com/bgoussama/Sensorsapp.git
```

2. Ouvrir le projet avec Android Studio.

3. Synchroniser Gradle.

4. Lancer l’application sur un émulateur ou un téléphone Android.

## Commandes Git utilisées

```bash
git add .
git commit -m "Add Android SensorLab application"
git push -u origin feature/M6-frontend
```

## Conclusion

Ce lab montre comment exploiter les capteurs Android dans une application mobile Java.

L’application permet de détecter les capteurs disponibles, d’afficher leurs caractéristiques, de lire leurs mesures en temps réel et de visualiser certaines valeurs sous forme de graphe.

Elle montre aussi comment utiliser les capteurs de mouvement pour réaliser une reconnaissance simple d’activité. La solution reste pédagogique, car la détection d’activité repose sur des seuils simples. Pour une application plus avancée, il serait possible d’utiliser un modèle d’apprentissage automatique entraîné sur des données réelles.

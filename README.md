# Baby Levy (mod Fabric, Minecraft 26.3)

Monstre 2D (simple image qui regarde toujours le joueur, comme un sprite de Garry's Mod), 200 PV, qui court après le joueur.

## Compiler
1. Installe le JDK 25.
2. Le plus simple : génère un projet vide sur https://fabricmc.net/develop (Minecraft 26.3), puis copie dedans les dossiers `src/` de ce zip et le fichier `gradle.properties` si les versions te conviennent. Tu récupères ainsi le wrapper Gradle (`gradlew`) qui n'est pas inclus ici.
3. Lance `./gradlew build` : le mod est dans `build/libs/babylevy-1.0.0.jar`.
4. Mets le jar dans `.minecraft/mods/` avec Fabric API 0.155.0+26.3.

## Utiliser
- Mode créatif : onglet "Œufs d'apparition" -> Baby Levy
- Ou : `/summon babylevy:baby_levy`

## Réglages rapides
- PV / vitesse / dégâts : `BabyLevyEntity.createAttributes()`
- Taille de l'image : constante `HEIGHT` dans `BabyLevyRenderer`
- Image : `src/main/resources/assets/babylevy/textures/entity/baby_levy.png`

## Attention
Le code n'a pas pu être compilé là où il a été écrit. L'API de rendu de Minecraft 26.x bouge souvent : si une erreur apparaît, ce sera très probablement dans `BabyLevyRenderer.java` (noms de classes `RenderTypes`, `CameraRenderState`, etc.).

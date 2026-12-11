# LyphEssentials — instructions pour Claude

Mod Fabric + NeoForge de la marque Lyph : les **petits ajouts de confort**, chacun un **module** qu'on active ou coupe dans le menu Lyph (LyphCore). Premier module : la poubelle. La spécification complète est dans [docs/SPEC.md](docs/SPEC.md).

## Règles communes à tous les mods Lyph
Elles vivent dans le dépôt **[Lyphmods/handbook](https://github.com/Lyphmods/handbook)** et s'appliquent ici sans exception :
- `ENGINEERING.md` : architecture multiloader (`core/` en Java pur), compatibilité avec les autres mods, mises à jour, qualité, doc.
- `GIT.md` : **commits et push au nom de Lyphmeno uniquement**, sans ligne d'attribution ; messages en **Conventional Commits** ; `main` toujours testable ; branche `ci-check`.
- `BRAND.md` (nommage) et `STYLE.md` (direction artistique, avant de toucher aux visuels).

Dans une session cloud, rattacher aussi `Lyphmods/handbook` en lecture et le lire avant de commencer. Sur le PC de Lyphmeno, le lire sur GitHub ou dans un clone voisin.

## Avant de commencer une tâche
1. Lire `docs/TODO.md` (vue courte) puis `docs/ROADMAP.md` : l'étape en cours.
2. Lire `docs/SPEC.md` pour le comportement attendu, `docs/ARCHITECTURE.md` si la tâche touche à plusieurs modules.
3. Lire `docs/DECISIONS.md` avant de remettre en cause un choix.

## Modules
- `common/` : tout ce qui ne dépend pas d'un loader. Package racine `io.github.lyphmods.essentials`. `core` = Java pur (vérifié par `CoreIsolationTest`) ; `module.<module>` = un module (son code commun, et `client` pour ce qui est client uniquement) ; `mixin` = mixins (accesseurs seulement pour l'instant).
- `fabric/`, `neoforge/` : minces. Seulement les entrées du loader, ses événements, son réseau et ses enregistrements.
- `compat/` : intégrations avec d'autres mods, chargées seulement s'ils sont présents.

## Commandes
- `./gradlew :common:test` : tests unitaires (rapides, sans Minecraft). **À lancer avant de déclarer une tâche finie.**
- `./gradlew build` : compilation des trois modules, tests et jars.
- `./gradlew :fabric:runClient` / `:neoforge:runClient` (et `runServer`) : lancer le jeu (vérifications visuelles par Lyphmeno).
- Sources de Minecraft : celles du module `common` (NeoForm). Vérifier une classe ou une méthode plutôt que deviner.

## Travailler sans pouvoir lancer Gradle (session cloud sans réseau)
- Pousser sur `ci-check` (`git push --force origin HEAD:ci-check`), puis lire le résultat avec `gh api repos/Lyphmods/LyphEssentials/actions/runs?branch=ci-check` et les logs des jobs (`gh api .../actions/jobs/<id>/logs`).
- Référence d'API : les sources de Fabric API (`git clone --depth 1 -b <mc> https://github.com/FabricMC/fabric`) et de NeoForge (`git clone --depth 1 -b <mc>.x https://github.com/neoforged/NeoForge`) ; les patchs NeoForge (`patches/net/minecraft/...`) et les mixins de Fabric API montrent la forme des méthodes vanilla.

## Ce qui est propre à ce mod
- **Un module = un package `module.<module>`, ses options sous le préfixe `<module>.` dans `EssentialsConfig` (une seule configuration LyphCore par mod), sa section dans SPEC, ARCHITECTURE et IN_GAME_TESTING.** Aucun bloc, objet ni texture de monde : un ajout qui en demande devient un mod à part (handbook, BRAND.md).
- **LyphCore est embarqué** (jar-in-jar, version dans `gradle.properties`, intégration : API.md de LyphCore). Le démarrage du serveur en CI vérifie que « LyphCore loaded » et « LyphEssentials loaded » sont tous les deux dans le journal.
- **Le serveur décide** : toute action qui change l'inventaire (jeter, reprendre) est une demande au serveur, appliquée à ce qu'il sait du joueur. Le client ne fait qu'afficher.
- **Canaux réseau optionnels** : un client ou un serveur sans le mod se connecte normalement ; le module s'efface.

## Fin de tâche
1. `./gradlew :common:test` passe (ou la CI est verte, en session cloud).
2. `docs/ROADMAP.md` et `docs/TODO.md` à jour.
3. Toute décision → `docs/DECISIONS.md` ; tout point de contact avec Minecraft → `docs/PORTING.md` ; tout mixin → `docs/COMPATIBILITY.md`.
4. Ce qui doit être vérifié en jeu : le dire à Lyphmeno, avec quoi regarder, **sur les deux loaders**, et l'écrire dans `docs/IN_GAME_TESTING.md`.

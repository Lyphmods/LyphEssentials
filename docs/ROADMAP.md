# Feuille de route

Chaque étape se termine par une CI verte sur les deux loaders et une vérification en jeu par Lyphmeno (IN_GAME_TESTING.md). Comportement attendu : [SPEC.md](SPEC.md).

## Étape en cours : 1. Mise en place et module poubelle
- [x] Spécification de la poubelle (SPEC.md §2)
- [x] Cœur de la poubelle en Java pur, testé (`core.trash`)
- [x] Dépôt multiloader, LyphCore 0.1.0 embarqué, CI verte et serveur démarré sur les deux loaders, avec LyphCore chargé (2026-12-11)
- [x] Case poubelle, réseau, options LyphCore (2026-12-11 ; le client n'est pas encore vu en jeu)
- [ ] Vérification en jeu sur les deux loaders (IN_GAME_TESTING.md)

## Étapes suivantes
1. **Zoom** (client uniquement) : touche maintenue, molette pour régler, options LyphCore.
2. Autres petits ajouts de confort, au choix de Lyphmeno (pistes : glisser pour répartir les objets, récolte au clic droit, remplacement automatique de l'outil cassé, aperçu de la faim, infobulles enrichies, notifications de ramassage).
3. **Poubelle dans les autres conteneurs** (coffres…), en option.
4. **Amélioration « poubelle » de LyphBackpack** : à faire dans LyphBackpack, en réutilisant `core.trash.TrashCan` (qui sait déjà prendre un stack tenu, rendre ce qui reste, et ajouter le contenu à un stack identique). Il faudra que LyphEssentials publie son jar dans Lyphmods/maven (même circuit que LyphCore), ou déplacer ce cœur dans une bibliothèque commune si deux mods en ont vraiment besoin.

## Dette technique
- Sprites de la poubelle dessinés par code, provisoires : à refaire avec la direction artistique (handbook, STYLE.md).
- Pas de zone d'exclusion déclarée à JEI, EMI ou REI : inutile sous le cadre, utile si la case se met à droite (petits écrans). À ajouter dans `compat/` si un conflit est vu.

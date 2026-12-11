# Tests en jeu

Ce que Lyphmeno doit vérifier lui-même, une section par fonctionnalité, **sur les deux loaders** (`./gradlew :fabric:runClient`, `./gradlew :neoforge:runClient`) : ce qu'on doit voir, ce qui est attendu pour l'instant (limites connues).

## Mise en place (2026-12-11)
- Le jeu démarre ; LyphEssentials et LyphCore apparaissent dans la liste des mods (NeoForge : Mods ; Fabric : avec Mod Menu, ou `LyphCore loaded` et `LyphEssentials loaded` dans le journal).
- Menu Échap → bouton Lyph → « LyphEssentials » : trois options (« Case poubelle » sous « Pour tout le monde dans ce monde », « Afficher la poubelle » et « Confirmer les objets précieux » sous « Pour vous »).

## Poubelle (2026-12-11)
Monde solo en survie, touche E.
1. **Place** : une case grise avec une petite poubelle, collée sous le cadre de l'inventaire, sous la dernière case de la barre rapide. Ouvrir le livre de recettes : la case suit l'inventaire.
2. **Jeter** : prendre un stack de terre, clic gauche sur la case → il disparaît de la main, la case montre la terre. Clic droit avec un stack → un seul objet part.
3. **Reprendre** : main vide, clic sur la case → la terre revient dans la main. Jeter de la terre puis de la pierre → seule la pierre se reprend.
4. **Fermer** : jeter quelque chose, fermer et rouvrir l'inventaire → la case est vide.
5. **Précieux** : une épée enchantée ou un objet renommé → premier clic : case rouge et « Cliquez encore pour détruire » ; second clic dans les 3 secondes → jetée. Couper l'option « Confirmer les objets précieux » → un seul clic suffit.
6. **Shift-clic** sur les cases de l'inventaire : comportement vanilla, rien ne part à la poubelle.
7. **Créatif** : pas de case LyphEssentials (la case de destruction vanilla reste).
8. **Options** : « Afficher la poubelle » coupée → plus de case à la réouverture. « Case poubelle » coupée → plus de case.
9. **Serveur** (`./gradlew :<loader>:runServer`, puis se connecter) : tout marche pareil. Un joueur non opérateur voit « Case poubelle » grisée ; après `/op`, il peut la couper, et la case disparaît pour tous à la réouverture de l'inventaire.

Attendu pour l'instant : sprites provisoires ; poubelle seulement dans l'inventaire du joueur.

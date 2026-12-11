# Spécification de LyphEssentials

Ce que fait le mod, module par module, vu du joueur, avec les cas limites. Les choix ont été faits par l'agent sur délégation de Lyphmeno (2026-12-11) et sont notés dans DECISIONS.md ; Lyphmeno peut revenir sur chacun.

_Dernière mise à jour : 2026-12-11._

## 1. Le mod
LyphEssentials regroupe les **petits ajouts de confort** Lyph : aucun nouveau bloc, objet ni texture de monde (handbook, BRAND.md, règle du 2026-12-10). Chaque ajout est un **module** :
- son package (`io.github.lyphmods.essentials.module.<module>`) ;
- son interrupteur et ses réglages dans la configuration LyphCore, sous un préfixe commun (`trash.`, plus tard `zoom.`…) ;
- sa section dans ce document, dans IN_GAME_TESTING.md et dans ARCHITECTURE.md.

Tous les réglages apparaissent dans le gestionnaire du menu Échap (bouton Lyph, apporté par LyphCore, embarqué dans le mod).

Modules : la **poubelle** (§2). Prévus : le zoom, puis d'autres petits ajouts (ROADMAP.md).

## 2. Module poubelle (`trash`)
Une case poubelle dans l'inventaire du joueur : un objet posé dessus est détruit. Le dernier objet jeté se récupère tant que l'inventaire reste ouvert.

### Où et quand
- **Inventaire de survie** (touche E, `InventoryScreen`) uniquement. **Pas dans l'inventaire créatif** : il a déjà sa propre case de destruction. Pas dans les coffres et autres conteneurs pour l'instant (plus tard, ROADMAP.md).
- **Place** : une case collée **sous le cadre de l'inventaire**, alignée sur la dernière case de la barre rapide. Cette zone est libre en vanilla, ne touche pas au livre de recettes (à gauche, il décale tout l'inventaire et la case suit) ni aux listes d'objets de JEI, EMI ou REI (à droite et à gauche de l'écran). Si l'écran est trop petit pour la mettre dessous (grande échelle d'interface), elle se met à droite du cadre, en bas.
- La position est recalculée à chaque image, à partir de la position réelle du cadre : elle suit l'ouverture et la fermeture du livre de recettes.
- La case est cachée si le serveur ne fait pas tourner LyphEssentials, si le module est coupé sur le serveur, si le joueur l'a masquée pour lui, ou en mode spectateur.

### Ce qu'on peut faire
| Geste | Avec un objet tenu par la souris | La main vide |
|---|---|---|
| Clic gauche sur la case | Tout le stack tenu est jeté | Reprend le dernier objet jeté |
| Clic droit sur la case | Un seul objet du stack est jeté | Reprend le dernier objet jeté |
| Survol | Infobulle « Poubelle » | Infobulle de l'objet dans la poubelle, s'il y en a un |

- La case montre le dernier objet jeté (récupérable), sinon une icône de poubelle.
- **Jeter remplace** le contenu précédent, qui est alors détruit pour de bon. Exception : un objet identique (même objet, mêmes données) s'ajoute au contenu tant que le stack n'est pas plein. Ainsi, plusieurs clics droits sur le même objet se récupèrent ensemble.
- **Reprendre** se fait la main vide : un clic avec un objet en main jette toujours. (Le cœur sait aussi ajouter le contenu à un stack identique tenu, pour une future amélioration du sac.)
- **Fermer l'inventaire détruit** définitivement le contenu, comme se déconnecter ou mourir : le serveur vide la poubelle dans tous ces cas.
- **Shift-clic** : ne jette **jamais** rien. Un shift-clic sur une case de l'inventaire garde son effet vanilla. Un shift-clic sur la poubelle fait comme un clic simple. Raison : un shift-clic part trop vite pour un geste qui détruit.
- Glisser un stack sur plusieurs cases (clic maintenu) n'inclut pas la poubelle.

### Confirmation pour les objets précieux
Option client, activée par défaut. Un objet est **précieux** s'il est enchanté, renommé, d'une rareté « rare » ou plus, ou s'il peut contenir d'autres objets (boîte de Shulker, sac). Le premier clic arme la poubelle : la case devient rouge et l'infobulle dit « Cliquez encore pour détruire ». Un second clic dans les 3 secondes, avec le même objet en main, le jette. Changer d'objet, attendre ou fermer l'inventaire désarme la case.

### Le serveur décide
- Le client ne détruit rien lui-même : il envoie une **demande** (jeter tout, jeter un, reprendre, fermer). Le serveur l'applique à l'objet que le joueur tient **réellement** côté serveur, puis renvoie le contenu de la poubelle. L'objet tenu est resynchronisé par le mécanisme vanilla.
- Le serveur refuse si le module est coupé, si le joueur est spectateur, ou si un autre conteneur que son inventaire est ouvert. Un objet n'est donc jamais perdu sans avoir été réellement retiré de la main du joueur.
- La poubelle est gardée **en mémoire** par joueur, jamais sauvegardée.

### Sans le mod d'un côté
- **Client avec LyphEssentials sur un serveur sans** : la case n'apparaît pas, puisque le serveur ne l'a jamais annoncée.
- **Client sans LyphEssentials sur un serveur avec** : rien ne change pour lui. Les canaux réseau sont optionnels, donc il se connecte normalement.
- **Module coupé pendant que la case est affichée** : la case disparaît à la prochaine ouverture de l'inventaire. Une demande envoyée entre-temps est refusée par le serveur, et l'objet reste dans la main.

### Options (LyphCore)
| Clé | Sorte | Défaut | Effet |
|---|---|---|---|
| `trash.enabled` | serveur | oui | Module actif pour tout le monde dans ce monde ou sur ce serveur |
| `trash.visible` | client | oui | Afficher la case pour soi |
| `trash.confirm_valuable` | client | oui | Demander confirmation pour les objets précieux |

### Réutilisation
Le cœur de la poubelle (`core.trash.TrashCan`, Java pur) ne connaît ni Minecraft ni l'écran : il prend un objet tenu et rend ce qui reste en main. LyphBackpack pourra s'en servir pour une « amélioration poubelle » (ROADMAP.md).

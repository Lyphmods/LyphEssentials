# Décisions

Une entrée par décision : date, titre, ce qui est décidé, pourquoi, ce qui a été écarté. Ce qui est décidé ici ne change pas sans accord explicite de Lyphmeno. Les choix du 2026-12-11 ont été faits par l'agent, sur délégation de Lyphmeno ; il peut revenir sur chacun.

## 2026-12-10 — Un mod de modules
Règle de Lyphmeno (handbook, BRAND.md) : les petits ajouts de confort sont des modules de LyphEssentials, pas des mods à part ; un ajout avec blocs, objets ou textures a son propre dépôt.

## 2026-12-11 — Fabric + NeoForge, Minecraft 26.3, Java 25 ; LyphCore 0.1.0 embarqué
Mêmes versions et même montage que LyphCore. LyphCore est récupéré par Lyphmods/maven et embarqué (`include` sur Fabric, `jarJar` sur NeoForge), selon son API.md. La CI vérifie que les deux mods se chargent.

## 2026-12-11 — Une configuration, des préfixes par module
LyphCore n'accepte qu'une configuration par mod : toutes les options sont dans `EssentialsConfig`, chaque module sous son préfixe (`trash.`). Les clés ne changent plus une fois publiées.

## 2026-12-11 — Poubelle : un widget, pas une vraie case du menu
La poubelle est un widget de l'écran qui envoie des demandes au serveur, et non une case ajoutée à `InventoryMenu`. Pourquoi : ajouter une case au menu vanilla demande des mixins des deux côtés et décale les numéros de cases dont dépendent d'autres mods (tri d'inventaire, JEI…). Le widget ne touche à aucun menu, et le serveur reste le seul à détruire. Écarté : case de menu (façon TrashSlot).

## 2026-12-11 — Poubelle : place, gestes, confirmation
- Sous le cadre de l'inventaire, sous la dernière case de la barre rapide : zone libre en vanilla, loin du livre de recettes et des listes de JEI, EMI et REI. À droite du cadre si l'écran est trop petit.
- Inventaire de survie seulement (le créatif a sa propre case de destruction).
- Clic gauche : tout le stack ; clic droit : un objet ; main vide : reprendre. Shift-clic ne jette jamais (trop rapide pour un geste qui détruit).
- Le dernier objet jeté se reprend jusqu'à la fermeture de l'inventaire ; un objet identique s'ajoute au contenu.
- Confirmation (option client, activée) pour les objets enchantés, renommés, rares ou contenants.

## 2026-12-11 — Accesseur mixin pour la position du cadre
`AbstractContainerScreenAccessor` lit `leftPos`, `topPos`, `imageWidth`, `imageHeight` : la case suit le cadre quand le livre de recettes le décale. NeoForge a `getGuiLeft()`, Fabric rien d'équivalent ; un accesseur (lecture seule) ne peut pas entrer en conflit avec un autre mod.

## 2026-12-11 — Le zoom part dans LyphBackpack
Décision de Lyphmeno : le zoom n'existe que lorsqu'une longue-vue est rangée dans son emplacement du sac (comme le sac de couchage). Il dépend donc d'un objet et du sac : ce n'est plus un module de confort, il revient à LyphBackpack. Pistes techniques relevées en 26.3 (à vérifier là-bas) : champ de vision calculé dans `Camera.calculateFov(float)` (NeoForge : `ViewportEvent.ComputeFov`), souris dans `MouseHandler.turnPlayer(double)` et `onScroll(long, double, double)` (NeoForge : `CalculatePlayerTurnEvent`, `InputEvent.MouseScrollingEvent`), touches avec `KeyMapping.Category.register(Identifier)`.

## Ouvert
_(Rien.)_

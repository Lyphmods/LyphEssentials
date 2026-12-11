# Architecture

Organisation multiloader (handbook, ENGINEERING.md). Package racine : `io.github.lyphmods.essentials`.

```
build-logic/   plugins Gradle partagés (dépôts Lyph et Fabric, LyphCore)
common/        Minecraft vanilla (NeoForm), aucun import de loader
  core/        Java pur, testé par JUnit ; un sous-package par module (core/trash)
  module/      un package par module ; module/<m>/client pour le client uniquement
  mixin/       mixins (accesseurs seulement)
  platform/    ce que le code commun demande au loader
fabric/        points d'entrée Fabric (commun et client), Platform
neoforge/      points d'entrée NeoForge (commun et client), Platform
```

## Commun
| Classe | Rôle |
|---|---|
| `LyphEssentials` | Point d'entrée commun : `init(Platform)`, enregistre la configuration auprès de LyphCore, initialise les modules |
| `EssentialsConfig` | Toutes les options, une configuration LyphCore, préfixe par module |
| `platform.Platform` | Envoi de paquets (au joueur, au serveur) |
| `mixin.AbstractContainerScreenAccessor` | Position et taille du cadre d'un écran de conteneur |

## Module poubelle (`trash`)
| Classe | Rôle |
|---|---|
| `core.trash.TrashCan` | La poubelle d'un joueur : jeter, reprendre, vider (Java pur, réutilisable) |
| `core.trash.StackOps` | Ce que `TrashCan` doit savoir d'un stack |
| `core.trash.Confirmation`, `Valuables` | Second clic pour les objets précieux |
| `module.trash.ItemStackOps` | `StackOps` pour `ItemStack`, test « précieux » |
| `module.trash.TrashActionPayload` | Client → serveur : jeter tout, jeter un, reprendre, fermer |
| `module.trash.TrashStatePayload` | Serveur → client : module actif, contenu de la poubelle |
| `module.trash.TrashServer` | Une poubelle par joueur (en mémoire), applique les demandes à l'objet réellement tenu |
| `module.trash.TrashClientState` | Ce que le client sait (sans classe client) |
| `module.trash.client.TrashSlotWidget` | La case : dessin, clics, infobulles, confirmation |
| `module.trash.client.TrashScreens` | Ajoute la case à l'inventaire de survie, prévient le serveur à la fermeture |

Chemin d'un clic : `TrashSlotWidget` → `TrashActionPayload` → `TrashServer.onAction` (vérifie module, spectateur, menu ouvert) → `TrashCan` → objet tenu resynchronisé par le menu vanilla, et `TrashStatePayload` → `TrashClientState`.

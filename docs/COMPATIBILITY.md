# Compatibilité avec les autres mods

Règles : Lyphmods/handbook, ENGINEERING.md (API du loader avant les mixins, jamais `@Overwrite`, MixinExtras plutôt que `@Redirect`, `compat/` isolé).

## Nos mixins
| Mixin | Loader | Cible | Type | Pourquoi aucune API ne convient | Risque de conflit |
|---|---|---|---|---|---|
| `AbstractContainerScreenAccessor` | les deux (client) | `AbstractContainerScreen` : `leftPos`, `topPos`, `imageWidth`, `imageHeight` | `@Accessor` (lecture) | Fabric n'expose pas la position du cadre (NeoForge a `getGuiLeft`, mais un seul code pour les deux) | Nul : lecture seule, aucun code injecté |

## Points de friction connus
- **Poubelle** : un widget sous le cadre de l'inventaire, sans toucher au menu (aucun numéro de case décalé). Un mod qui dessine aussi sous l'inventaire pourrait la chevaucher ; à noter ici si on en trouve un.
- **JEI, EMI, REI** : leurs listes sont sur les côtés de l'écran, pas sous le cadre. Si la case passe à droite (petit écran), elle peut toucher leur liste : zone d'exclusion à déclarer dans `compat/` si besoin (ROADMAP.md, dette).
- **Canaux réseau** optionnels (NeoForge) ; vérification `canSend` / `hasChannel` avant chaque envoi.

## Mods cibles
| Mod | Version testée | État | Notes |
|---|---|---|---|
| Sodium | | Non testé | |
| Iris + Bliss | | Non testé | |
| ImmediatelyFast | | Non testé | |
| Entity Culling | | Non testé | |
| Lithium | | Non testé | |
| JEI / EMI / REI | | Non testé | Position de la poubelle |
| Inventory Profiles Next, Mouse Tweaks | | Non testé | Clics dans l'inventaire |

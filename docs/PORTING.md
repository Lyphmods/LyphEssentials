# Portage vers une nouvelle version de Minecraft

## Procédure
1. Mettre à jour `gradle.properties` : Minecraft, NeoForm, Fabric, NeoForge, et `lyph_core_version` (LyphCore doit être porté d'abord).
2. `./gradlew build` : corriger `common` d'abord, puis chaque loader, en suivant l'inventaire ci-dessous.
3. Vérifier chaque mixin dans les nouvelles sources (COMPATIBILITY.md).
4. Repasser IN_GAME_TESTING.md sur les deux loaders.
5. Noter dans DECISIONS.md ce qui a changé.

`core` ne touche pas au jeu.

## Inventaire des points de contact avec Minecraft
| Classe ou méthode | Module | Utilisée par | Pourquoi |
|---|---|---|---|
| `AbstractContainerScreen` champs `leftPos`, `topPos`, `imageWidth`, `imageHeight` | common (mixin) | `TrashSlotWidget` | Suivre le cadre |
| `InventoryScreen` | common | `TrashScreens` | Inventaire de survie seulement |
| `AbstractWidget` (`extractWidgetRenderState`, `mouseClicked(MouseButtonEvent, boolean)`, `updateWidgetNarration`), `GuiGraphicsExtractor` (`blitSprite`, `item`, `itemDecorations`, `fill`, `setTooltipForNextFrame`) | common | `TrashSlotWidget` | Dessin et clics (rendu 26.3 par « extract ») |
| `ItemStack` (`isSameItemSameComponents`, `copyWithCount`, `getMaxStackSize`, `isEnchanted`, `getRarity`, `has(DataComponents.CUSTOM_NAME / CONTAINER / BUNDLE_CONTENTS)`), `ItemStack.OPTIONAL_STREAM_CODEC` | common | `ItemStackOps`, `TrashStatePayload` | Poubelle |
| `ServerPlayer` (`containerMenu`, `inventoryMenu`, `isSpectator`), `AbstractContainerMenu` (`getCarried`, `setCarried`, `broadcastChanges`) | common | `TrashServer` | Objet tenu, resynchronisation |
| `CustomPacketPayload`, `StreamCodec.composite`, `ByteBufCodecs.BOOL`, `FriendlyByteBuf.readEnum/writeEnum` | common | paquets | Réseau |
| Sprites `lyph_essentials:trash/panel`, `trash/icon` | common | `TrashSlotWidget` | Dessin |
| Fabric : `PayloadTypeRegistry`, `ServerPlayNetworking`, `ClientPlayNetworking`, `ServerLifecycleEvents.SERVER_STARTED/STOPPED`, `ServerPlayConnectionEvents.JOIN/DISCONNECT`, `ClientPlayConnectionEvents.DISCONNECT`, `ScreenEvents.AFTER_INIT`, `ScreenEvents.remove`, `Screens.getWidgets` | fabric | points d'entrée | |
| NeoForge : `RegisterPayloadHandlersEvent` (`optional()`), `PacketDistributor`, `ClientPacketDistributor`, `hasChannel`, `ServerStartedEvent`, `ServerStoppedEvent`, `PlayerLoggedInEvent/LoggedOutEvent`, `ClientPlayerNetworkEvent.LoggingOut`, `ScreenEvent.Init.Post`, `ScreenEvent.Closing` | neoforge | points d'entrée | |

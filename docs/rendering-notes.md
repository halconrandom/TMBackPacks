# Renderizar la mochila puesta en la espalda

Notas de la fase 2 del proyecto (todavia no implementada). El MVP actual (item + inventario tipo cofre) no toca nada de esto - esto es la guia para cuando quieras que la mochila se vea puesta encima del jugador.

## Por que hace falta un modelo 3D

Un item plano (16x16, `item/generated`) no se puede "acostar" sobre la espalda del jugador en 3D. Hace falta un modelo real, hecho de cubos (`ModelPart`), igual que la armadura o el elytra. No hay atajo: sin modelo 3D no hay mochila visible en el mundo.

## La plantilla a copiar: el elytra

El propio juego ya resuelve exactamente este problema con el elytra (otra cosa que se lleva puesta en la espalda). En tus fuentes decompiladas (Loom las genera automaticamente, ver mas abajo), busca las clases equivalentes a `ElytraModel`/`ElytraLayer` en el paquete `net.minecraft.client.renderer.entity.layers` / `net.minecraft.client.model` (nombres exactos a confirmar - ver seccion de nombres mas abajo). Ahi esta el patron completo:

- Como se posiciona el `PoseStack` sobre la espalda (offset y rotacion).
- Como se decide si el layer se dibuja o no (condicion "el jugador trae X puesto").
- Como se hace el bind de la textura y el render del modelo.

## Pipeline completo

1. **Modelar en [Blockbench](https://www.blockbench.net/)** (gratis). Para probar el pipeline no hace falta arte final: una caja simple ya sirve. Blockbench tiene un exportador que genera directamente el boilerplate de Java (`ModelPart`), no hay que transcribir cubos a mano.

2. **Registrar el layer del modelo** con Fabric API: `EntityModelLayerRegistry.registerModelLayer(...)`, pasando un `EntityModelLayer` propio y un proveedor del modelo (lo exportado de Blockbench). Paquete confirmado y vigente en 26.1: `net.fabricmc.fabric.api.client.rendering.v1`.

3. **Clase de modelo**: extiende la clase de modelo de entidad de vanilla, con los `ModelPart` armados en el constructor (estructura calcada de la del elytra).

4. **El `FeatureRenderer`**: en el metodo de render se posiciona el `PoseStack` sobre la espalda (mismo offset/rotacion que usa el elytra, ajustado al tamano de la mochila), se hace bind de la textura, y se dibuja el modelo.

   Detalle importante de las versiones recientes (1.20.5+/1.21+, por lo tanto tambien 26.1): el render usa un patron de **"render state"** - los datos (ej. "¿este jugador trae mochila puesta?") se recolectan aparte y se leen en el render, no se calculan ahi mismo directamente. Es un nivel extra de indireccion respecto a tutoriales viejos. El patron general sigue estando en `ElytraLayer`/equivalente.

5. **Registrar el feature renderer** via `LivingEntityFeatureRendererRegistrationCallback.EVENT.register(...)` (mismo paquete de Fabric API que el punto 2), filtrando por el renderer del jugador. Ojo: el jugador tiene dos renderers (skin "default" y "slim"/Alex), hay que engancharse a ambos.

6. **Textura**: un PNG con UV mapeado al modelo, misma idea que una textura de armadura. Blockbench muestra el UV en vivo mientras se modela.

## Sobre los nombres exactos de clases vanilla

Para el resto del proyecto (items, registries, menus) verificamos nombre por nombre contra el codigo real de `fabric-example-mod` y `fabric-docs` para la rama `26.1.2`, asi que esos nombres estan confirmados. Para el renderer de entidades (elytra, feature renderers de jugador) **no llegue a verificar los nombres exactos de esta version** - mi conocimiento tiene un corte de enero 2026 y el juego cambio bastante desde entonces (paso a mappings oficiales de Mojang, sistema de "render state", etc.).

Antes de escribir el codigo de esta fase, confirma los nombres reales de dos formas:

- **Loom genera las fuentes decompiladas automaticamente** - en IntelliJ, con el proyecto importado, "Go to Definition" (Ctrl+Click) sobre cualquier clase de Minecraft te lleva directo al codigo real de tu version. Ahi buscas `ElytraModel`/`ElytraLayer` (o como se llamen ahora) y copias el patron real.
- Los docs de Fabric (`docs.fabricmc.net`) tienen tutoriales de entidades/rendering con ejemplos reales por version - conviene revisar la seccion `develop/rendering` o `develop/entities` antes de empezar.

## Nivel de dificultad

No es rendering desde cero: es practicamente clonar el patron del elytra y cambiarle el modelo, la textura, y la condicion de "¿se debe mostrar?". Con Blockbench + el codigo del elytra como referencia, es cuestion de dias, no semanas - si se empieza con una caja simple y se deja el modelo bonito para despues.

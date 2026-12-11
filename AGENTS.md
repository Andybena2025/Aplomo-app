# AGENTS.md · Reglas de ALINEO. (léelas SIEMPRE antes de trabajar)

Antes se llamaba APLOMO.; el código interno conserva co.aplomo.

Este archivo es para cualquier asistente de código (Codex, Claude u otro). Complementa a `CLAUDE.md`; si algo choca, manda lo que diga Andy en el chat.

## Proyecto

ALINEO. es el software real del Proyecto Nuclear (evaluación ergonómica con el método RULA). Fecha límite del PMV: 27 de noviembre de 2026.

Fuente de verdad, en este orden:
1. Lo que Andy dice en el chat.
2. `docs/02_requisitos_v6.md` (44 requisitos).
3. `docs/03_metodo_rula.md` (reglas exactas del cálculo).
4. `docs/06_plan_de_implementacion.md` (pasos en orden).
5. `CLAUDE.md` y el resto de `docs/`.
6. El mock: `docs/referencia/mock_app/app.src.html` y `docs/referencia/mock_app/capturas/` (referencia visual y de comportamiento).

Base de datos: `docs/base_de_datos/Script_MySQL_RULA.sql` (24 tablas, base `rula_ergonomia`). No cambies la base sin permiso de Andy.

## Estado (actualízalo al terminar cada paso)

- Hechos y aprobados: Pasos 0 a 12, QA visual y QA de dispositivos. Andy aprobó el Paso 12 el 11 nov 2026.
- Correcciones previas al Paso 10 comprobadas: etiquetas «puntaje · color · Nivel», navegación en una fila desde 810 px y encabezado Seguimiento en Pendientes. Commit `6dc93c2`.
- Ajuste previo al Paso 11 comprobado: sin columna Puesto en Sugerencias de una evaluación, conservada en la lista general; espacio entre Escribir sugerencia y contador. Commit `759f5f4`.
- Paso 11 implementado y verificado: once tablas con búsqueda, filtros y orden; permisos por empresa y resultados solo Finalizados; reservas propias en sus cuatro estados. Informe: `docs/informe_paso11.md`. Aprobado por Andy el 11 nov 2026.
- Paso 12 implementado y verificado: calificaciones por sede, general con mínimo dos sedes calificadas, cobertura, informe imprimible y PDF nativo. Informe: `docs/informe_paso12.md`. Aprobado por Andy el 11 nov 2026.
- Correcciones previas al Paso 13 comprobadas: resumen de empresa en la primera página, rótulo histórico por sede, hora real de Bogotá, singular/plural y nota de impresión. Informe: `docs/correcciones_previas_paso13.md`.
- Paso 13A implementado: correcciones visuales del profesor Arle, tabla responsive de Usuarios, accesos de Inicio y accesibilidad. Ver `docs/informe_paso13a.md`. Subido a origin/main hasta `eae771e`; pendiente de su revisión individual. El Paso 13 general sigue sin cerrar.
- Paso 13 autorizado por Andy para continuar después del commit separado de correcciones. El Paso 14 (IA) solo si Andy lo pide.
- Paso 14 autorizado explícitamente por Andy el 12 nov 2026: detección MediaPipe del mock implementada, con revisión manual, carga limitada y salida manual ante fallo. Ver `docs/informe_paso14.md`; subido a origin/main hasta `eae771e` y pendiente de su revisión individual. Los avisos de carga y la prueba de rendimiento que estaban sin commit se integraron en el Paso 13B.

- Paso 13B implementado y comprobado el 12 nov 2026: carga con bloqueo de doble envío, mensajes claros, SQL demo opcional e idempotente, rendimiento con 1.000 registros en 16 tablas, 718 pruebas aprobadas y recorrido completo en Chrome 156, Edge 157 y Firefox 160. Ver `docs/informe_paso13b.md` y `docs/qa_dispositivos.md`. QA y demo solo en `rula_ergonomia_pruebas`, revertidos al cerrar. Aprobado explícitamente por Andy en el chat y subido a origin/main hasta `eae771e`. No se certifican dispositivos físicos ni las dos últimas versiones estables de cada navegador; no se descargaron nuevas copias.

- Paso 13C implementado y comprobado el 13 nov 2026: botones de consulta en una línea (36 px escritorio, 44 px móvil), plegables cerrados sin huecos, fotos limitadas y centradas, fondo sin etiquetas ni transparencia en tablas y menú móvil en una fila. Demo manual con utf8mb4 y segunda visita Finalizada en Alcázar: general 2,35 y cobertura 2 de 3 sedes. 718 pruebas aprobadas; QA reversible solo en `rula_ergonomia_pruebas`. Ver `docs/informe_paso13c.md`. Andy autorizó commit y push a `origin main` del repositorio `Andybena2025/Aplomo-app`; pendiente de su revisión del resultado. Los límites de QA físico y dos versiones estables del Paso 13B continúan documentados.

- Paso 13D-1 implementado y comprobado el 13 nov 2026: acciones de 48 px (44 px en encabezado), grupos de acciones junto al título, etiquetas de sección consistentes, marcador nativo de plegables oculto, menú móvil de 13 px y enlace en Inicio vacío a Reservas. 718 pruebas aprobadas. Capturas antes/después de seis páginas a 1440/1024/390 y medidas adicionales a 810/1080/1366/1920 en `docs/evidencia_paso13d1/`; informe en `docs/informe_paso13d1.md`. Solo presentación; datos de ensayo revertidos, sin cambios de lógica, rutas, permisos, cálculos ni marca. Fase A de Trazo vivo cancelada explícitamente por Andy antes de crear archivos: no quedó `docs/preview_13d/`. Commit y push a origin/main autorizados por Andy para este paso; pendiente de su revisión del resultado.

- Paso 13D-2 implementado y comprobado el 13 nov 2026: compás y plomada laterales desde 1400 px, pie de marca con sesión, paneles de los tres formularios nuevos, vacíos con logo y semáforo administrativo con conteos reales. Inicio sin Atrás y login Bienvenido, sin nueva bienvenida. 724 pruebas aprobadas; 28 medidas sin desbordamiento y capturas en `docs/capturas_13d2/`; informe `docs/informe_paso13d2.md`. QA nativo en Safari instalado; Andy indicó expresamente no descargar y dejar Chrome/Edge/Firefox pendientes (Claude hará QA en Chromium), autorizando terminar, commit y push a origin/main del repo verificado. Prueba física táctil pendiente; movimiento reducido e impresión configurados en CSS, sin comprobación física nueva. Ensayo solo en base de pruebas y revertido. Pendiente de revisión del resultado por Andy.


- Paso 13E Fase A implementado y comprobado el 13 nov 2026: visita como lista de puestos activos, bloqueo de inicio sin puestos, contexto guiado con consentimiento físico, modo Oficina/Planta, ocho posturas, tiempos y motivo automáticos, seis condiciones y fotos Para medir/De apoyo. 745 pruebas aprobadas, Safari y 28 medidas finales sin desbordamiento; `docs/informe_paso13e.md` y `docs/capturas_13e/fase_a/`. Andy indicó mantener el cálculo actual como puente después de las fotos y trasladar lado/Ambos a B; nota solo en observaciones, no en motivo. A aprobada explícitamente por Andy; B aprobada explícitamente y C autorizada en el chat. Las imágenes de Claude se incorporaron al comenzar B. Sin descargas de navegadores, sin cambios de esquema ni motor. Ensayos solo en base de pruebas, revertidos.

- Paso 13E Fase B implementado y comprobado el 13 nov 2026: lado Derecho/Izquierdo/Ambos, siete segmentos, 18 rangos representativos, hoja inferior accesible y puntos del segmento confirmado calculados por el servidor. Resultado final Pendiente hasta completar segmentos, actividad y carga. Avisos solo tras intentar continuar; fotos de postura de 180 px. 783 pruebas aprobadas; recorrido Ambos guardado (dos análisis de una foto), Safari instalado y 27 medidas sin desbordamiento. Informe `docs/informe_paso13e.md`, evidencia `docs/capturas_13e/fase_b/`. Pull incorporó `f8b45c6` y `3fdc88a`; sin descargas, cambios de esquema ni paquete RULA. QA solo en base de pruebas y revertido. Esfuerzo/resultado existentes como puente y Añadir análisis anterior conservados hasta C. Commit y push a origin/main autorizados por Andy; B aprobada explícitamente por Andy y C autorizada en el chat.

- Paso 13E Fase C implementado y comprobado el 13 nov 2026: esfuerzo en dos pantallas de mosaicos por foto/lado, resultado con desglose cerrado y sugerencias aparte, guardar/siguiente pendiente real o volver a la visita, contexto y esfuerzo recordados para confirmar (sin ángulos ni ajustes), y Añadir análisis con el mismo recorrido. Ayuda de lado exacta sin cambiar la pregunta. 799 pruebas aprobadas, 23 medidas a anchos exactos sin desbordamiento, mosaicos ≥160 px y guardado en Safari instalado. Informe `docs/informe_paso13e.md`, capturas `docs/capturas_13e/fase_c/`. Sin cambios de esquema ni paquete RULA, sin nuevas rutas/dependencias ni descargas de navegadores. QA solo en base de pruebas y revertido; tacto físico y compatibilidad completa siguen pendientes. Commit/push de C autorizados por Andy a origin/main del repo verificado; C pendiente de su revisión.

- Paso 13F implementado y comprobado el 13 nov 2026: pistas accesibles en mosaicos, consentimiento y permiso de fotos diferenciados, selección marfil con verificación, cinco propuestas del servidor tras detectar puntos, resumen actualizable y pastillas de foto/puesto anterior. Se conserva OPCIÓN 2 del encargo final (preselección con aviso y confirmación), que sustituye la respuesta anterior de no marcar recuerdos. 801 pruebas aprobadas y 76 medidas a 1366×950, 1024×1290, 1180×740 y 820×1100, todas sin desplazamiento vertical ni lateral; clic/arrastre en Chromium integrado, sin descargas. Informe `docs/informe_paso13f.md`, evidencia `docs/evidencia_paso13f/`. Sin cambios de esquema, motor, rutas ni validaciones (solo texto de consentimiento); QA en base de pruebas y revertido. Tacto físico y otros navegadores pendientes. Commit/push a origin/main del repo verificado autorizados por Andy para este paso; pendiente de su revisión.

- Paso 13F-3 implementado y comprobado el 14 nov 2026: listas Oficina/Planta y Otra postura; momento con textos adaptados; tomas de Perfil/Frente/Detalle una por una con metadatos automáticos; otro lado reutiliza el tour; zoom 1×–3× y fotos sin barras a 1×; imágenes que llenan sus fichas. 811 pruebas aprobadas y 96 medidas finales, todas sin desplazamiento en las cuatro ventanas del encargo. Marcado real a 1×/2×: mismo ángulo 47,5°. Ambos modos guardados con las tres fotos S6. Informe `docs/informe_paso13f3.md`, evidencia `docs/evidencia_paso13f3/`. Se conservan recuerdos con aviso/confirmación por aclaración explícita de Andy. Sin cambios de motor, endpoint de cálculo, esquema, valores del criterio, dependencias ni colores de botones. QA solo en base de pruebas y revertido; sin descargas de navegadores. Prueba física/otros navegadores pendientes. Commit/push a origin/main autorizados; resultado pendiente de revisión por Andy. No se hizo 13F-2.

- Paso 13G-A: nueve fases estables, barra monotónica y 241 medidas finales sin desplazamiento en Oficina/Planta a las cuatro ventanas del encargo; informe `docs/informe_paso13g.md`. 824 pruebas aprobadas. Bloque B implementado; un solo push al terminar ambos. Sin nuevas descargas ni cambios de motor/esquema.

- Paso 13G-B implementado y comprobado: tres empresas demo, siete sedes con Oficina/Planta y tres visitas En curso, carga idempotente y scripts Mac/Windows de reinicio acotado con frase de confirmación y administrador de MySQL. Aclaración expresa de Andy: usar base actual, solo las tres DEMO-APLOMO; nunca cuentas ni otras empresas, sin nueva base/configuración; cuenta vinculada cancela. Inicio administrativo Evaluar ahora con puestos activos pendientes, vacío y permisos del servidor. 833 pruebas aprobadas; ensayo root del reinicio con ROLLBACK y dos recorridos completos Oficina/Planta guardados/revertidos en rula_ergonomia_pruebas, 0 errores de consola. Informe docs/informe_paso13g.md; evidencia docs/evidencia_paso13g/. Sin cargar/resetear base real, descargas, cambios de esquema/motor/endpoint/colores. QA físico/otros navegadores y Windows pendientes. Commit B y un push final de A+B a origin/main del repo verificado autorizados; esperar revisión de Andy al terminar.

- Paso 14 (versión final de revisión, Andy 14 nov 2026): reemplaza el encargo anterior de rediseño. A implementado (31ad27e), B implementado y comprobado con 842 pruebas Maven y 10 de interacción JS, 0 fallos. Siete fases, contexto compacto, revisión por excepción, ajustes en línea, fotos de apoyo y esfuerzo por lado; Añadir análisis conserva contexto y guarda con fotos existentes. 80 medidas (10 estados × 2 modos × 4 ventanas) sin desplazamiento exterior/lateral; lista interna permitida y documentada. Recorridos comparables Oficina/Planta: 30 pantallas + 10 ventanas / 56 acciones antes, 7 pantallas / 29 acciones después, sin ventanas ni errores de consola. Segundo lado, respaldo manual y guardado ensayados en rula_ergonomia_pruebas y revertidos. Informe docs/informe_paso14_revision.md; evidencia docs/evidencia_paso14_revision/. Sin cambios de esquema, paquete rula, endpoint de cálculo, valores guardados ni colores. No se descargaron navegadores. Pendientes: reproducción del bloqueo físico con hasTouch/tap y reduced-motion, otros navegadores y estudio de diez minutos con evaluadores nuevos; no afirmar causa confirmada del iPad. Dos commits y push final a origin/main del repo verificado autorizados por Andy; esperar su revisión al terminar. No confundir con el Paso 14 histórico de MediaPipe, conservado como antecedente.

- Paso 15 (encargo final de conversación, Andy 14 nov 2026): se descartaron los dos archivos sin commit del intento interrumpido y se partió de main limpio. Implementado: nueve pantallas, componente propio de respuesta en línea (una abierta, anteriores visibles), voz exacta de campo, perfil principal, muñeca por opciones, frente opcional y detalle solo evidencia. Mapeos en MapeosCampo con 30 pruebas; P1=60/180/300/420/540, solo No sabe -> MAYOR_EXPOSICION, muñeca 5/8/25, carga según docs/03. Sí en cabeza/espalda abre aclaración girada/inclinada/ambas para no sumar dos ajustes por uno; es elección de implementación, no decisión atribuida a Andy. Detección: modelo ligero, entrada limitada a 1280 px, preparación anticipada, límite 8 s/salida manual y cierre al salir. Safari Mac 26.6.2 detectó tanto en diagnóstico (2,73 s, sin errores capturados) como dentro de la app. No se reprodujo el fallo en un iPad físico ni se midió su RAM WASM; no afirmar su causa confirmada. 878 pruebas Maven + 15 JS aprobadas, 54 medidas en 834×1194/1366×768/390×844 sin desbordamiento lateral, campos >=52 px, máximo una lista abierta. Tres capturas adicionales con tamaño de ventana exacto; resto de capturas de página completa. Ambos lados, Oficina, fotos opcionales, recuerdos, teclado Enter, sin fotos y Añadir análisis guardados en rula_ergonomia_pruebas y revertidos. No cambios de esquema/motor/POST de cálculo, dependencias, imágenes de producción ni descargas de navegadores. Informe docs/informe_paso15.md, evidencia docs/evidencia_paso15/. Primer commit f2f320d; commit/push final a origin/main autorizados en el encargo. Esperar el OK de Andy tras la entrega.

- Paso 15-B (Andy, 14 nov 2026): script 20 s, modelo 60 s, inferencia 20 s y total 60 s; preparación anticipada no bloquea reintentos, sin apagado permanente. Detectar puntos permanece visible, muestra el aviso de primera carga y, al fallar, diagnóstico temporal de etapa en gris. Se mantienen 1280 px, complejidad 0 y cierre al salir. Pantallas 1–4 sin fotos ni siluetas; condiciones con texto y ejemplo. Galería local con cinco posturas y tres vistas, miniaturas en línea; usa el mismo File/validación/detección/guardado que la subida. Única bandera: -Daplomo.modoDemo=false (activa por defecto). 888 pruebas Maven y 28 JS aprobadas, incluidos fallo y reintento, límites, compatibilidad de archivos y selector de demo. No se tomaron capturas ni se generaron carpetas/artefactos de evidencia, por instrucción expresa; no se hizo QA visual ni prueba nueva en iPad físico. No cambios de esquema, paquete RULA, POST /evaluaciones/calcular ni dependencias. Commit pequeño y push a main autorizados; esperar OK al entregar.

- Paso 15-C (encargo de Andy, 14 nov 2026): siete pantallas y una/dos posturas según P3; la segunda comparte contexto y lado, con foto/ajustes/carga propios y progreso de tres etapas. Consentimiento escrito y bitácora existente con quién/cuándo; motivo exacto para «Es la misma». Panel de cuatro ángulos con siluetas y chips junto a la foto; puntos pequeños numerados; sin subtextos ni siluetas en títulos. Resumen con máxima resaltada, Guardar y terminar y acceso al Añadir análisis existente. Para conservar criterios separados sin esquema nuevo, se crean dos evaluaciones y se guarda la crítica al final; envíos separados con acuses conservados, no transacción conjunta. 892 Maven + 41 JS aprobadas; dos recorridos de dos posturas, Añadir análisis y Oficina/Es la misma/sin fotos en navegador integrado, 36 medidas a 1366/834/390 sin desbordamiento lateral y cero errores de consola. QA en base de pruebas y ROLLBACK confirmado. Por encargo, sin capturas ni evidencia nueva; iPad físico/tacto y otros navegadores pendientes. Sin cambios de esquema, co.aplomo.rula ni POST de cálculo, sin descargas. Informe actualizado en docs/informe_paso15.md; commit/push a main autorizados en el encargo; esperar revisión de Andy al entregar.

- Práctica permanente (solicitada por Andy, 14 nov 2026): Inicio del Administrador ofrece Probar evaluación mientras aplomo.modoDemo esté activo. GET /demo/evaluacion no escribe; POST con CSRF crea/reutiliza la empresa DEMO-APLOMO-PRACTICA, sede, salón, Oficina/Planta y visita En curso. Permite repetir aun con puestos evaluados; si finalizan la visita, prepara otra sin borrar intentos. No reactiva entidades desactivadas. Guarda resultados en la base actual bajo empresa ficticia y lo avisa antes de entrar. Roles y permisos comprobados en HTTP y servicio; comparte transacciones/reloj con Visitas. Sin nuevo esquema, cambios de motor ni endpoint de cálculo. 900 Maven + 41 JS aprobadas (ocho casos nuevos, incluida auditoría). Por pedido de Andy se preparó explícitamente en la base local de la app la visita 61 En curso, puestos 89 Oficina y 90 Planta; los ensayos automatizados se hicieron aparte en la base de pruebas. Informe: docs/practica_evaluacion.md.

- Paso 15-D (encargo de Andy, 14 nov 2026): cinco etapas fijas, Puesto une horas/condiciones, dos posturas obligatorias sin preguntas de momento y sin resultado intermedio. Foto/ángulos/ajustes/muñeca/carga juntos; tres listas con No aplica por defecto y datos independientes. Lado automático y chips Derecho/Izquierdo/Ambos; Ambos pide otro perfil por postura. Ajustes de cuello/tronco directos, sin preguntas de seguimiento. Revisión local de cuerpo completo/perfil con recuperación manual y aceptación de dudas; tamaño mínimo cliente 240 px como elección de implementación, sin cambiar el servidor. Login con marca en formulario y hero sin texto. 902 Maven + 56 JS aprobadas; Planta, Ambos de Oficina y Añadir análisis manual guardados en QA revertida; 21 medidas a 1366/834/390 sin desborde lateral, cero errores de consola. Sin capturas/evidencia por encargo; iPad físico y otros navegadores pendientes. Sin cambios de esquema, paquete RULA ni POST de cálculo. Informe y lista exacta de preguntas retiradas/restantes en docs/informe_paso15d.md. Mantiene práctica permanente y guardado separado de posturas de 15-C. Commit pequeño y push a main autorizados; esperar revisión de Andy.


- Pasos 15-E y 16 A–D (encargo final de Andy, 14 nov 2026): chips exactos del brazo que hace el esfuerzo, lado con referencia tenue del otro brazo, cambiar/quitar foto sin borrar historial, Seguir visible/desactivado con primera respuesta faltante y Agregar otra foto como botón. Foto persistida se marca con prefijo Reemplazada en descripción y bitácora (sin esquema nuevo), conserva archivo/análisis y rechaza nuevos análisis sobre esa foto. Configuración por entorno con respaldo local; Docker multietapa Java 17 no root y MySQL 8 con 21 tablas, volúmenes y app_rula de red limitado a SELECT/INSERT/UPDATE. QA Docker real en proyecto aislado: login GET 200, cuenta semilla 303 a cambio obligatorio, UID 10001, persistencia de 3 empresas/4 evaluaciones/4 fotos y sus cuatro huellas tras reiniciar; apagado sin borrar volúmenes. La instalación nativa volvió a quedar disponible en 8080. ENDPOINTS.md leído de App/Router/manejadores, con 3 pruebas de inventario; Equipo con los tres nombres/crédito exactos. 923 Maven + 60 JS aprobadas, cero fallos/errores/omitidas. README solo Docker/Equipo por instrucción expresa (contador previo sin actualizar). Sin capturas/evidencia gráfica ni nueva QA visual/táctil por este encargo; sin cambios de co.aplomo.rula, POST /evaluaciones/calcular, SQL original o cargar_demo*. .env local ignorado, sin secretos al repositorio. Informe docs/informe_paso15e16.md; commits separados A/B/C y cierre D. Resultado pendiente de revisión de Andy; detenerse al entregar.


- QA correctiva posterior a 15-E/16 (Andy, 14 nov 2026): reproducidos y corregidos los botones Probar Planta/Oficina que perdían tipo al desactivar el submitter, falsos recortes por exigir visibilidad de ambos lados y seguimiento de MediaPipe heredado entre fotos (staticImageMode no existe en esta API JS; reset antes de send). Ángulos propuestos visibles con advertencias leves, recortes/frentes conservan revisión. 923 Maven + 69 JS aprobadas; las pruebas nuevas fallan con el código anterior (4 formularios, 7 detección). Modelo real con 5 perfiles sin bloqueo y 5 frentes (4 advertidos, 1 dudoso), S6→S2, cambiar/quitar/reintentar, recorrido de dos posturas Oficina guardado y salir; cero errores de consola. QA solo en rula_ergonomia_pruebas con ROLLBACK confirmado, procesos temporales cerrados. App nativa 8080 con JS actualizado. Sin capturas/descargas, Java/rutas/SQL/motor/POST calcular intactos. Ancho real del integrado 1280 sin desbordamiento; override de tamaños no se aplicó, no certificar matriz ni iPad físico/Safari. Informe docs/diagnostico_qa_evaluacion.md. Resultado pendiente de revisión de Andy.

- Paso 17 (Andy, 14 nov 2026): práctica DEMO-APLOMO-PRACTICA excluida de once listas/catálogos, KPI y calificación; un bloque Visitas en curso y tarjeta discreta con Continuar práctica. Perfil: frente por coordenadas antes del cuerpo completo; nariz y lado de mayor visibilidad. Guía manual hombro/codo/muñeca/coronilla/cadera, cinco marcas y cálculo existente; muñeca por opciones. Filtros, pestañas, reserva, consentimiento, favicon, errores y empate pulidos. Demo opcional mediante servicios reales: 24 evaluaciones/fotos, 12 puestos con dos posturas y cuatro visitas Finalizadas calificadas; idempotencia comprobada en Docker. Reinicio conserva únicamente alcance exacto E1/E2/E3, confirmación escrita y administrador MySQL; probado aislado con ROLLBACK sin tocar práctica, empresa ajena ni cuentas. Andy confirmó que IA cuello −6° propone rango 0–10 y Seguir confirma representante 5°, conservando ángulo original y quitando Revisar; cambiar rango también lo quita. Manual −6° sigue dando 4 puntos. Sin tolerancia nueva de tronco. 930 Maven + 72 JS aprobadas; modelo real con 12 imágenes: perfiles aceptados, 06 dudosa sin bloqueo, 05/10 frente y 11 mano rechazadas. Dos posturas de práctica guardadas en QA revertida, KPI 3/5/24/4 antes/después, cero errores capturados. Navegador integrado 1280×720, sin capturas ni descargas por encargo; matriz nueva y iPad físico pendientes. Motor, esquema original y POST calcular intactos. Informe docs/informe_paso17.md. Commit/push a origin main al entregar; esperar OK de Andy.

- Paso 18 (14 nov 2026): 22 fotos aportadas por Andy localizadas en Descargas/aplomo_fotos_demo y su subcarpeta de variantes; once variantes revisadas visualmente y coincidentes. Copiadas con nombres exactos y cinco espejos S2–S6: 42 archivos, 20,79 MiB, originales intactos. GaleriaDemo contiene metadatos por ranura, contexto, dirección y buena/error; selector cliente muestra hasta seis buenas y un error rotativo solo en Perfil. Oficina: 4 perfiles derechos/3 izquierdos; Planta: 8/9. Nueva frase frente o espaldas. IA usa mira de cada foto; manual infiere orientación con cabeza/muñeca respecto a cadera y usa elegido si es ambiguo. Ambas orientaciones se envían al servidor existente. Mismo lado en Ambos avisa y ofrece seguir solo con ese brazo, conservando los archivos adjuntos. Postura 2 inicia Automático; aviso otro brazo solo al esperarlo en la misma postura. Subida alineada al pie de la muestra. 942 Maven + 86 JS aprobadas, cero fallos/errores/omitidas. QA integrado 1280×720: filtros Oficina/Planta, seis buenas/un error, rotación, Frente/Detalle, aviso frontal y ambos signos; dos posturas Oficina guardadas 2/2 y manual con geometría simulada infiere derecha pese a Izquierdo. Cero errores de consola capturados; alineación medida 0 px de diferencia y sin desborde horizontal. Ensayo solo en rula_ergonomia_pruebas, ROLLBACK confirmado. Sin capturas, descargas, motor, POST calcular ni esquema. Matriz nueva, iPad físico y otros navegadores pendientes. Informe docs/informe_paso18.md; commit y push a main al entregar. Esperar OK de Andy.

- Paso 18B (14 nov 2026): S5_inclinada_hacia_el_carro_perfil_izq.jpg reclasificada ERROR con etiqueta de salida manual y aviso de frente/espaldas, añadida a rotación de Planta. Archivo intacto; 42 archivos/46 entradas, 37 buenas/9 errores; Planta queda con 8 perfiles izquierdos buenos y 4 errores rotativos, siempre uno visible. 943 Maven + 87 JS aprobadas; nuevas pruebas detectaron la clasificación anterior y cubren exclusión de buenas/rotación con los cuatro modos de lado. Sin cambios de motor, endpoint, esquema ni selector de producción; sin capturas ni nueva QA visual/MediaPipe, fallo informado por Andy. Informe actualizado docs/informe_paso18.md. Esperar OK de Andy.

- Paso 19 (14 nov 2026): Docker Desktop activo y proyecto aislado aplomo_qa_p19 construido/levantado tras detener la app local. 21 tablas; valores A=144/B=72/C=56; 4 niveles/3 colores y Administrador inicial. Login 200; cuenta semilla 303 a cambio obligatorio; clave ficticia de QA cambiada solo en Docker; Empresas/Reservas/Visitas/Probar evaluación 200. Foto subida 201 y conservada tras down/up: 60.476 bytes y mismo SHA-256. Volúmenes para MySQL y fotos, sin -v. Arranque inicial 11,94 s, posterior 6,59 s; build inicial 395,93 s. Único fallo funcional: PORT ignorado; Config.leer ahora PORT > APLOMO_PUERTO > 8080. Imagen corregida probada en 18765 y 18766. UID 10001; auditoría sin archivos/valores privados de claves incorporados a imagen/Git. 948 Maven + 87 JS aprobadas; suite completa con rula_ergonomia_pruebas en MySQL Docker y copia limpia sin credenciales; no se usó MySQL local. Cinco casos nuevos ConfigTest detectaban el fallo anterior. Docker apagado conservando volúmenes; app nativa restaurada en 8080. Sin capturas, cambios de motor, POST calcular ni esquema original. Guía docs/DOCKER.md e informe docs/informe_paso19.md. Esperar OK de Andy.

- Paso 20 (15 nov 2026): sugerencia visual Pies sin buen apoyo solo tras IA de perfil; caderas 23/24 y tobillos 27/28 con visibilidad ≥0,5, desnivel >15 % de altura cadera–tobillos, exclusión de Oficina y altura <22 % de la imagen. El 22 % es una elección de implementación ajustada con S3, no una decisión de Andy ni un umbral RULA. Pastilla Según la foto y ayuda exacta; toque humano conserva selección al redetectar/cambiar foto, sin nuevas sugerencias manuales ni desmarcado automático. Añadir análisis conserva tipo de puesto mediante lectura del campo existente. 949 Maven + 103 JS aprobadas, cero fallos/errores/omitidas; 16 casos JS y un HTTP nuevos. MediaPipe real con S3: desnivel relativo 64,63 %, visibilidad mínima 0,86 y sugerencia true; formulario comprobado con selección, toque, redetección, reemplazo y manual, cero errores de consola capturados. QA solo en rula_ergonomia_pruebas con ROLLBACK; sin capturas, borrados, dependencias, motor, POST calcular ni esquema. iPad físico y matriz de tamaños no se repitieron. Informe docs/informe_paso20.md. Commit/push a main del repo verificado al entregar; esperar OK de Andy.

- Paso 20B (15 nov 2026): por pedido explícito de Andy, DIFERENCIA_RELATIVA_MINIMA pasa de 0,15 a 0,40. Visibilidad, altura mínima 0,22, Oficina excluida, Perfil y estado humano intactos. 33 % no sugiere, 45 % sí, 40 % exacto no; tres comprobaciones fallaban con la versión anterior. 949 Maven + 104 JS aprobadas. MediaPipe real nuevo: S3 64,63 % sí, espejo 54,94 % sí, planta_inclinado_perfil_izquierda 38,81 % no; cifras comunicadas por Andy 63/69/33 %, documentadas por separado. Tres perfiles sin advertencia, cero errores de consola en prueba estática, sin capturas ni uso de base para el modelo. Suite Java en base de pruebas; sin borrados ni cambios de motor/POST calcular/esquema. Solo una constante de producción; informe Paso 20 actualizado. Commit/push a main verificado al entregar; esperar OK de Andy.

- Paso 22 (15 nov 2026): Paso 21 interrumpido en lectura, sin implementación; Railway/umbral 0,45 siguen pendientes. Portada hasta 700 px con franja 46dvh y respaldo vh, encuadre compartido foto/SVG y A alineada con plomada; Entrar visible a 360×740, 390×844 y 430×932, sin desborde; iPad/computador/login horizontal conservados. Acciones de tabla visibles con margen ≥15 px; Rol en una línea; 24 combinaciones a 768/820/1024/1180 y 14 rótulos a 360/390, todos sin desborde de página. Utilidad CSV privada por Usuarios.crear, autenticación de Administrador en consola, teléfono/cargo pedidos sin inventar, claves temporales aleatorias de 16 caracteres impresas una vez, bcrypt y cambio obligatorio; repetición conserva cuentas, incluidas inactivas. 965 Maven + 110 JS aprobadas (16 cuentas y 6 encuadre nuevas). QA solo en base de pruebas, ROLLBACK confirmado, cero errores de consola capturados; sin capturas/borrados ni cambios de motor/POST calcular/esquema, sin cuentas nuevas en base real. Windows/tacto físico pendientes de comprobación; docs/CUENTAS.md e informe_paso22.md. Commit/push a main verificado al entregar; esperar OK de Andy.

- Paso 23 (20 nov 2026): historial administrativo GET /puestos/{id}, jerarquía/estados, área/cargo, todas las evaluaciones por fecha/ID descendentes y semáforo; enlaces desde salón y avisos de inactivos. Cinco listas/catálogos señalan inactivos y ofrecen Registros Todos/Activos/Inactivos solo para Administrador, validado en servidor; Usuario conserva alcance, Finalizadas y redirección propia de puesto, ajeno 403. Calificaciones/informe de empresa inactiva comprobados; consultas no reactivan. Atrás retirado de pantallas principales y cambio obligatorio; detalles, formularios e interno de evaluación conservados. Guía manual alineada con foto en ancho, a 7 px debajo en celular, primer paso claro, pulso único y foco condicional; foto sin cambio de posición/altura al empezar. 984 Maven + 114 JS aprobadas, 19 HTTP y 4 JS nuevas; suite completa una vez al final. 40 medidas a 360/390/820/1366, todas 0 px de desborde; cinco marcas completadas sin guardar y cero errores de consola capturados. QA solo en base de pruebas, ROLLBACK confirmado; sin capturas/evidencia, borrados, motor, POST calcular, IA, galería ni esquema. iPad físico, Windows, impresión PDF real y preferencia reducida física no ensayados. docs/ENDPOINTS.md e informe_paso23.md actualizados; commit/push a main verificado al entregar; esperar OK de Andy.

## Reglas que no se negocian

1. **Un paso de `docs/06` a la vez.** Nunca empieces el siguiente sin el "OK" de Andy.
2. **Se ve y se comporta IGUAL al mock:** colores, letras, barra superior, botones, tarjetas, etiquetas de estado con color, fechas "20 nov 2026", animaciones y textos con tildes. Si dudas, copia el HTML/CSS/JS del mock y adáptalo. No inventes diseños.
3. **Funciona sin deslizar de lado** en 390 px (celular), 810 px (iPad vertical), 1080 px (iPad horizontal), 1366 px (laptop) y 1920 px (escritorio), con mouse y con el dedo. Botones de al menos 44 px en celular.
4. **RULA:** tolerancia NEUTRO = 5° del mock (muñeca ≤5° = 1, tronco ≤5° = 1, cuello y tronco con ≤5° hacia atrás = flexión). El cálculo vive solo en `MotorRula` / `PuntuadorSegmentos` / `MedidorAngulos` / `TablasRula`; las tablas se leen de MySQL. Lo que se guarda lo calcula el servidor.
5. **Roles (Paso 24):** Administrador maestro; Evaluador trabaja en empresas asignadas sin crear empresas ni activar/desactivar; Usuario consulta sus empresas, resultados Finalizados y sin fotos. Alcance en cuenta_empresa; permisos en rutas y servicios.
6. **Seguridad:** `PreparedStatement` siempre, HTML escapado, CSRF en cada POST, bcrypt, fotos con nombre aleatorio en `fotos/` (en `.gitignore`), nunca subir `config/db.properties`.
7. **Tecnologías:** Java 17+, MySQL, JDBC con `PreparedStatement`, jBCrypt, JUnit 5, HTML/CSS/JS puro. **Migración aprobada a Spring Boot 3** (Spring Web + Spring JDBC), paso a paso según `docs/05_arquitectura.md` ("Migración a Spring Boot"). Sin JPA/Hibernate, sin Spring Security por ahora, sin Thymeleaf, sin React ni Bootstrap. Ninguna otra librería nueva sin preguntar.
8. **Pruebas** en la base `rula_ergonomia_pruebas`, nunca en la real. Todo en `America/Bogota`.
9. **NUNCA escribas que "Andy decidió/confirmó/aprobó"** algo que no dijo en el chat. Si algo no está en los docs o hay contradicción, PREGUNTA antes de hacerlo.
10. **Nunca digas que algo "funciona" o "se ve igual al mock" sin haberlo comprobado.** Si no pudiste verlo, dilo.
11. **Nada se borra** de la base: se desactiva o se cancela.

## Decisiones de Andy ya tomadas

- **Condiciones del puesto (RF-015):** las 6 de la tabla `condiciones_puesto` (escritorio muy alto, pantalla muy alta, pies colgando, apoyapiés, silla con apoyabrazos, silla regulable) + "Otras observaciones" (máx. 255), con el diseño del mock (casillas `.opt` y cuadro de observaciones) y las definiciones de RF-015 como ayuda. NO las 8 casillas del mock ni el campo de altura. NO cambiar la base.
- **Consentimiento y contexto (Paso 13E-A, Andy, 13 nov 2026):** se sustituye la regla anterior para nuevas evaluaciones: casilla física obligatoria «La persona firmó el consentimiento físico y queda archivado», guardada como `persona_acepto=true`, incluso sin fotos. Con fotos / Sin fotos es una elección aparte; SIN_REGISTRO_FOTOGRAFICO rechaza cualquier foto y no genera puntaje. No se alteran registros históricos ni esquema. Motivo generado solo «Momento: … Postura: …»; la nota íntegra de hasta 255 caracteres queda exclusivamente en Otras observaciones. Tiempos del nuevo recorrido: 30/90/180/300 minutos.
- **Entrega por fases del Paso 13E (Andy, 13 nov 2026):** A conserva ángulos, ajustes, carga y resultado actuales después de fotos como puente; lado Derecho/Izquierdo/Ambos y recorrido corporal pasan a B. Sin respuestas RULA preseleccionadas; ajustes requiere una elección o Ninguno. Andy aprobó A y B y autorizó C en el chat el 13 nov 2026. C implementada para su revisión; no adelantar trabajo posterior sin su OK.
- **Cierre de 13E (Andy, 13 nov 2026):** esfuerzo estático/repetitivo/Ninguna y las seis cargas en mosaicos con imágenes esfuerzo_* y carga_*; resultado primero, desglose plegado y sugerencias aparte; Guardar y evaluar siguiente puesto / Guardar y volver a la visita. Se recuerda únicamente postura, momento, tiempo y esfuerzo de la misma visita para confirmar; nunca ángulos ni ajustes. Añadir análisis comparte el recorrido. La pregunta de lado no cambia y lleva debajo las cuatro preguntas de referencia y Si no está claro, elige «Ambos», en texto pequeño atenuado.
- **Puntaje parcial (Andy, 13 nov 2026):** mostrar solo puntos del segmento confirmado, calculados por el servidor con el motor actual e incluyendo los ajustes confirmados en la hoja inferior. Mientras falten segmentos, actividad o carga, el puntaje final dice Pendiente: no se calcula con respuestas supuestas. Se agregó prueba de rechazo del final incompleto y se verificó en Ambos sin mostrar el final de un lado mientras el otro tiene esfuerzo pendiente.
- **QA de A incorporado a B (Andy, 13 nov 2026):** borde amarillo y Responde para continuar solo después del intento sin respuesta; en la llegada, borde normal. Fotos de postura a todo el ancho del mosaico, 180 px de alto y cover; pictogramas contain. Se usaron los nombres exactos de las imágenes de Claude.
- **Tarjetas de Inicio** (a partir del Paso 8): Visitas en curso, Reservas en cola, Evaluaciones y Puestos en rojo (número en rojo).
- **Tolerancia de 5°** del mock (ver regla 4). Andy NO aprobó quitarla.
- **Pendientes (Paso 9):** un pendiente por evaluación. Andy eligió conservar el máximo de los análisis rojos de esa evaluación y mantener descripción, prioridad, fecha límite, fecha de registro y estado, incluso Arreglado. Otra evaluación roja genera otro pendiente sin borrar el anterior.
- **Sugerencias (respuesta de Andy, 11 nov 2026):** automáticas con estado PENDIENTE, fecha límite vacía y origen SISTEMA. Prioridad inicial (propuesta): ALTA para Rojo y MEDIA para Amarillo o Verde. Tipo fijo por condición en `Sugerencias.TIPOS_POR_CONDICION`: mobiliario para las seis condiciones RF-015; POSTURA para reglas que solo dependen del segmento (`SIEMPRE`). Título del inicio de `texto_sugerido`, máximo 120 caracteres y sin cortar palabras. Sin cambiar el esquema.
- **Sugerencias e historial (Andy, 11 nov 2026):** si no hay reglas para un Amarillo/Rojo, guardar el análisis y pedir que el Administrador agregue una; no permitir quitar la última activa. Al reanalizar una evaluación, añadir solo reglas nuevas, manteniendo las editadas, Hechas o quitadas. Cuando todas las activas del puesto estén Hechas, el Administrador registra una reserva de Reevaluación mediante el formulario de RF-011 (CU5-26).
- **Correcciones visuales (Andy, 11 nov 2026):** riesgo siempre «puntaje · color · Nivel»; `.nav{flex-wrap:wrap;overflow-x:visible}` solo hasta 720 px. A 810, 1080, 1366 y 1920 px, una sola fila. Pendientes usa la etiqueta contextual Seguimiento.
- **Consultas (respuesta de Andy, 11 nov 2026):** el Usuario consulta todas las reservas de su empresa (Esperando, En cola, Finalizadas y Canceladas con su motivo), sin controles de escritura. «Solo Finalizadas» aplica a resultados: visitas, evaluaciones, puntajes, pendientes y sugerencias En curso permanecen ocultos, también por dirección directa, incluso con análisis Rojo guardado. Las fotos siguen reservadas al Administrador.
- **Calificación general (Andy, 11 nov 2026; propuesta):** promediar solo sedes con calificación y únicamente con al menos dos calificadas (`Calificaciones.MINIMO_SEDES_GENERAL`). Con cero o una, «Sin calificación general»; con una sola sede registrada, indicar que no hay general. Siempre mostrar cobertura y nombres de sedes faltantes, también en el informe.
- **Estadísticas del informe (Andy, 11 nov 2026):** visitas y fotos analizadas de todas las visitas Finalizadas; cada puesto una sola vez, máximo de los análisis de su última evaluación Finalizada, nunca máximo histórico. Una Reevaluación Verde cuenta como Verde. Mantener los promedios históricos de visita. Pendientes por su propio estado, abiertos/arreglados separados; sugerencias activas por tipo y estado.
- **Informe (Andy, 11 nov 2026):** primera página con resumen de EMPRESA y totales globales; después detalle por sede. Rótulo de sede «Promedio histórico de sus visitas Finalizadas», sin cambiar la regla. «Generado el» usa hora real de Bogotá; singular/plural correcto y nota para desmarcar Encabezados y pies de página.
- **Detección automática con IA** (MediaPipe) = Paso 14, solo si Andy lo pide.

- **Paso 13F (encargo final de Andy, 13 nov 2026):** OPCIÓN 2: conservar los recuerdos elegidos de 13E, su aviso y Continuar explícito, con pastilla «Del puesto anterior» que queda en la recordada al elegir otra. La foto propone los cinco rangos calculados por el servidor y no confirma ninguno; resumen revisable con «Tu elección». Consentimiento: «La persona firmó en papel el consentimiento para ser evaluada y quedó archivado.»; fotos se eligen aparte. Solo en tabletas, los mosaicos pueden compactarse según altura para cumplir cero desplazamiento en las cuatro ventanas pedidas; celular conserva su distribución y el pie es sticky.

- **Paso 13F-3 (aclaraciones expresas de Andy):** el modo depende del tipo de puesto y Editar descripción solo edita la postura; Otra postura cubre tareas fuera de la lista. Se conserva la preselección de recuerdos de 13F y las propuestas después de Detectar puntos, siempre para confirmar. La regla de ninguna selección inicial aplica a las opciones nuevas. Perfil y Frente del otro lado son MEDIR, con descripciones «Perfil · otro lado» / «Frente · otro lado»; Detalle y extras son APOYO. Las nuevas tomas asignan metadatos sin cambiarlos después en el servidor ni alterar su formato. Imágenes a todo el ancho de su marco; el zoom solo cambia la visualización, no las coordenadas ni el cálculo.

## README e instalación (11 nov 2026)

- `README.md` es la portada del producto para el equipo y el docente. Al terminar un paso, actualiza **solo** la fila de ese paso en la tabla "Avance (hoja de ruta)" y el número de pruebas. No agregues párrafos por paso: el detalle va en `docs/informe_pasoN.md`.
- `INSTALAR.md` y `scripts/` (instalar_mac.sh, instalar_windows.bat, iniciar.sh, iniciar.bat, crear_base_pruebas.sh) son la instalación del equipo. Si cambias algo que afecte la instalación (nueva tabla de datos, puerto, cuenta inicial), actualízalos en el mismo paso.
- El proyecto trae Maven Wrapper (`./mvnw`, `mvnw.cmd`): úsalo en las instrucciones en lugar de `mvn`.

## Al terminar CADA paso entrega este informe (obligatorio)

1. Qué hiciste, en español sencillo.
2. Tabla: cada RF/RNF del paso → archivo y método donde se cumple → prueba que lo comprueba.
3. Lo que NO hiciste o quedó a medias (si no hay, escribe "nada").
4. Checklist con ✅ o ❌:
   - `mvn test` en verde (número de pruebas)
   - se ve como el mock (qué pantallas comparaste, con capturas en `docs/evidencia_*`)
   - 390 / 810 / 1080 / 1366 px sin deslizar de lado
   - funciona con el dedo
   - el Usuario no puede hacerlo (probado escribiendo la dirección a mano)
   - textos con tildes y sin errores de ortografía
   - sin errores en la consola del navegador
   - nada sensible subido (`config/db.properties`, `fotos/`)
5. Cómo lo pruebo yo, paso a paso.
6. `git log --oneline` de los commits nuevos y confirmación del push.
7. Actualiza la sección "Estado" de este archivo.

Luego ESPERA el OK de Andy.

- Paso 24 (21 nov 2026): tres roles, asignaciones múltiples, historial propio, agenda semanal/mensual y notas privadas implementados. Migración aditiva probada dos veces con conteos sin cambios y relación anterior conservada. Pruebas dirigidas y mediciones DOM sin capturas; suite completa reservada para el cierre de los Pasos 23–25. No cambiar motor, POST calcular, IA ni galería. Informe docs/informe_paso24.md.

- Paso 25 (21 nov 2026): marca visible ALINEO. con identificadores internos conservados, Quiénes somos debajo de la portada y /nosotros sin sesión; /ayuda pública y por rol, búsqueda sin tildes y contacto local opcional. Datos de riesgo de MySQL. Cierre: 1022 casos Maven verificados y 119 JS aprobadas; la suite completa corrió una vez, un fallo de calificaciones corregido/reintentado y 53 casos dirigidos de cierre aprobados. 75 medidas finales a 360/390/820/1024/1366 sin desborde, Entrar visible en tres celulares; QA revertida y app normal en 8080. La QA final corrige empates de fecha del historial (ID descendente), autor de la primera bitácora y preferencia del Evaluador activo en agenda cuando hay uno inactivo anterior. No cambia motor, cálculo, IA, galería ni esquema en este paso.

- Cierre de Pasos 23–25: Paso 23 bb5f6eb y Paso 24 37cb05e subidos a origin/main. Paso 25 incluye cierre de filtros históricos propios, catálogos con alcance SQL, preservación de calificaciones automáticas para Usuario de una empresa y Atrás explícito por tipo de página. Contacto real opcional pendiente de archivo local; Windows/iPad físico/otros navegadores no comprobados. Sin capturas, descargas ni cambios de motor/cálculo/IA/galería; esquema solo migrado en Paso 24 con respaldo.


- Paso 26 en cierre: títulos champán, login compacto, Mi cuenta, Archivo por rol, calendario mensual/semanal,
  color_agenda, rechazo de citas cruzadas, avisos privados y demo de presentación. Pruebas y métricas en
  docs/informe_paso26.md; no capturas ni descargas. Mantener el contacto real en archivo privado.
- Paso 26B, decisión explícita de Andy (21 nov 2026): la prueba de longitud excluye co.aplomo.rula y
  el bloque protegido de POST /evaluaciones/calcular. Comentario obligatorio: código protegido, RNF-010.
  Todo el resto de src/main Java debe cumplir 120 columnas. No modificar esos bloques protegidos.

- Cierre funcional Paso 26: 1035 casos Maven verificados (7 fallos corregidos por ejecución dirigida) y 122 JS. Migración real 449→449 filas, 22 tablas, repetida dos veces con respaldo privado. 30 medidas de pantallas internas sin desborde y login sin desborde; sin capturas. Paso 26B completado: 1036 Maven y 122 JS, todos aprobados; 0 líneas largas fuera del código protegido.

- Cierre Paso 26B (21 nov 2026): imports explícitos y nombres internos aclarados, una instrucción por línea,
  fragmentos de Inicio/Ayuda/Consultas/cabecera separados; nuevos AccesoWeb, InicioWeb, AgendaWeb, DemoWeb y AgendaDao.
  Prueba LongitudFuentesTest: excluye solo co.aplomo.rula y el bloque delimitado de POST calcular, según Andy.
  1342→16 líneas >120; las 16 protegidas son idénticas a antes. Suite completa una vez: 1036/1036 Maven,
  122/122 JS, 0 fallos/errores/omitidas. Sin cambios de SQL, esquema, motor, IA, galería o rutas en este segundo commit.
  Informe docs/informe_paso26b.md. No hay capturas, descargas ni evidencia nueva.

### Paso 27 en curso (21 nov 2026)

- Encargo activo: tres commits A/B/C con push tras cada uno; sin capturas, descargas de navegadores ni cambios
  en motor RULA, bloque protegido de cálculo, IA o imágenes. Aún no marcarlo terminado sin suite y QA final.
- Decisión de Andy: empresa creada por E tiene dueño en `empresa.id_creador`; solo él modifica datos y estructura
  y desactiva. Otros E asignados consultan/reservan/evalúan; A consulta. Solo A transfiere de dueño Inactivo a E
  Activo, con bitácora y validación de servidor.
- Decisión de Andy: `empresa.sector VARCHAR(60) NULL` opcional, migración repetible, Script y Diccionario;
  formulario de empresa y Solicitar acceso. Ciudad registrada y sector; sin sector, solo ciudad.
- Trabajo del 27A se prepara en la copia de trabajo; no confundir los cambios pendientes con lo que ya corre en 8080.
- Andy resolvió: desactivar admin@rula.local después de verificar los tres Administradores del equipo Activos.
  No borrar ni cambiar su contraseña; la demo no la reactiva. En una base nueva se crea como respaldo y
  cargar_demo la deja Inactiva cuando las tres cuentas del equipo están Activas.


- Cierre de 27A: sistema visual compartido, tres inicios, listas completas/chips/búsqueda y filtros avanzados sin
  Aplicar; calendario de seis semanas, cuenta por campo, ayuda por rol y resultado compacto con barra fija.
  Propiedad/sector según respuestas expresas de Andy: solo dueño E; transferencia de dueño Inactivo por A a E Activo.
  Verificados 1057 casos Maven (suite completa una vez + reintentos de fallos) y 134 JS (128 iniciales + seis nuevos
  de filtros); cierre dirigido de áreas modificadas y regla de 120 columnas. Rendimiento P95 de lista/guardar/informe
  con 1000 registros: 561,32 / 16,42 / 194,54 ms. 205 medidas iniciales + 52 de cierre, sin desborde final; Resultado
  sin desplazamiento vertical en cuatro ventanas pedidas, calendario mensual también cabe. Ensayos solo en pruebas
  y ROLLBACK confirmado; sin capturas, descargas ni cambios del motor, cálculo, IA o imágenes. Commit/push A al repo
  verificado; B y C siguen autorizados y pendientes. No pedir un nuevo OK entre A/B/C: el encargo los autoriza juntos.
  La cuenta inicial se conserva hasta que Andy resuelva la pregunta pendiente. Informe `docs/informe_paso27.md`.


- Cierre de 27B: reserva.id_evaluador, mensaje y asignaciones múltiples; bandeja privada A/E/U,
  solicitud de visita con alternativas, aceptación/asignación y respuesta única, sin borrar.
  1072 casos Maven distintos verificados (suite 1068 una vez, 13 fallos resueltos por reintento dirigido,
  cuatro casos nuevos de cierre); 136 JS. Migración real con respaldo dos veces: 22→23 tablas, conteos
  anteriores iguales; 69/74 reservas con ingeniero, cinco sin asignación activa. Dos notas importadas y
  seis avisos demo idempotentes; contraseñas conservadas. Diez medidas de bandeja/formulario sin desborde,
  solicitud y aceptación reales en QA revertida, sin errores de consola, capturas ni descargas.
  Primer lanzador visual sin URL de pruebas salió sin confirmar; se verificaron cero datos de prueba reales
  y se añadió URL explícita y guardia de catálogo. No tocar motor/cálculo/IA/imágenes. C sigue autorizado.
  Informe docs/informe_paso27.md. Sigue pendiente la decisión sobre la cuenta inicial; se conserva.


- Cierre de 27C: solicitud pública con CSRF/validación/límite, avisos de Administradores, aprobación atómica
  con Usuario temporal y cambio obligatorio, rechazo con motivo, contacto de empresa creada por dueño E
  Pendiente sin ingreso. Ciudad declarada conservada, sector opcional, sin sedes inventadas. Documentación
  actualizada e informe completo en docs/informe_paso27.md. Suite completa una vez 1088/1088, más dos casos
  nuevos posteriores: 1090 distintos verificados; 136/136 JS. Cierre dirigido 12/12 demo y 22/22 acceso.
  Se corrigió duplicación de avisos al cambiar la cuenta que carga la demo; no cambian motor/cálculo/IA/imágenes.
  Migración real con respaldo, dos pasadas 23→24 tablas, conteos anteriores conservados; cero solicitudes reales
  de ensayo. Decisión posterior de Andy: tres Administradores del equipo verificados Activos y cuenta inicial
  admin@rula.local Inactiva, sin cambiar su contraseña ni borrarla. Exactamente nueve cuentas Activas; demo no
  la reactiva y segunda carga idéntica. Instalación nueva conserva creación de respaldo y demo lo desactiva.
  QA pública/aprobación y veinte medidas DOM sin desborde, Entrar visible en los cinco tamaños; ROLLBACK y
  cero errores de consola. Sin capturas ni descargas. iPad físico/Windows/tres equipos no comprobados.
  A y B ya subidos; C se entrega con commit/push autorizado al mismo origin/main verificado. Esperar OK de Andy.


### Paso 28 · cierre
- Encargo A/B/C autorizado junto, con commit y push tras cada bloque; sin capturas ni carpetas de evidencia,
  sin migración ni cambios del motor, cálculo protegido, IA o imágenes de evaluación.
- Respuesta expresa de Andy: Pendientes solo Abiertos / Arreglados / Todos con contador. Quitar En proceso;
  no cambiar el esquema. Prioridad escrita y riesgo suave con número y palabra sustituyen el Paso 27.
- Trabajo en copia local trabajo_p24; no confundir con la app normal 8080 hasta sincronizar cada bloque.

- 28A cerrado: 1096 Maven distintos verificados (suite completa una vez y repetición de clases fallidas),
  138 JS aprobados. Tablas comunes, historial e inactivos conservados; menú una fila >=1180 px, tablas con scroll
  interno; 0 px de desborde exterior tras corrección. Datos QA revertidos. 28B/C continúan autorizados.

- 28B: RF-022 agrupa por puesto/visita sin borrar historia; detalle reúne posturas. Demo planeada: 7 empresas,
  10 sedes/salones, 40 puestos (16 Verde/14 Amarillo/10 Rojo, 2 con 7), 5 pendientes abiertos y 24 citas del mes.
  Reinicio explícito de las siete identidades marcadas; no ejecutado en real. Suite 1098 casos distintos verificados
  (una ejecución completa y corrección dirigida del informe de demo), 138 JS. 28C sigue autorizado.

- 28C cerrado: logo IV en Marca.logo(), monograma compartido, 92/21 marcas, champán; login con columna
  completa de 500 px y 0 px de desplazamiento a 1366×768/1440×900/1920×1080. Inicio, login y /nosotros
  animados; este último responde 200 público sin crear sesión. Avisos: burbuja junto al saludo, modal y acuse
  JSON con CSRF y contador inmediato. 1101 Maven distintos y 139 JS aprobados; cierre dirigido 120/120.
  QA temporal revertida; sin capturas/descargas ni cambios de motor, cálculo protegido, IA, fotos o esquema.
  El reinicio de la demo real queda para Andy con scripts/reiniciar_demo.sh y confirmación escrita.
  Ver docs/informe_paso28.md para medidas, límites y puntos completos. Tres commits/push autorizados;
  al entregar, detenerse y esperar revisión de Andy.

- App normal recompilada/reiniciada en 8080: login y /nosotros 200 directos. Observación para despliegue:
  /salud redirige 303 al login en esta rama; no se modificó fuera del alcance del 28. Demo real no reiniciada.


### Paso 29 · cierre de código; reinicio real pendiente
- Encargo completo en Paso_29_Codex.txt, base main ce274cb; un solo commit «Paso 29» y push autorizados.
  No capturas, descargas, migraciones ni cambios de motor, cálculo protegido, IA o imágenes. Main sigue 1180 px.
- Escala compartida: filas 18/15, encabezados 13, menú 15, hora/puntaje 26, botones 44/36 y chips 32.
  Tablas fijas; filtros compactos y selector Estado; diez filas iniciales, más de diez bajo petición y reinicio
  al filtrar. Visitas por mes; Reservas próximas 14 días; pendientes por vencimiento. Historial inactivo conservado.
- Rieles grandes desde 1440; sin logo extra junto al saludo/pie ni bloque nombre/rol en cabecera. Avatar con
  title/aria, saludo primer nombre y AB sin prefijos. Inicio U reúne posturas por puesto con peor resultado.
- Demo de pruebas: 23 visitas Finalizadas, máximos 9 Verde / 7 Amarillo / 7 Rojo, puntajes 2–7; 24 citas de
  noviembre, ocho por Evaluador; cinco pendientes con fechas hoy−2/+3/+8/+15/+25. Cálculo por servicios existentes.
- Demo.reiniciar/VinculosDemo conserva cuentas, claves y vínculos por NIT en la misma transacción, con savepoint.
  Probado con root SOLO en rula_ergonomia_pruebas, Usuario vinculado y asignación externa; ROLLBACK final.
- Suite completa única: 1105 Maven, un fallo por selector de registros de Pendientes; repuesto y comprobado con
  22/22 dirigidas. Total 1105 casos distintos verificados. JS completo único 142/142. Rendimiento P95 listas
  886,39 ms, guardar 12,62 ms, informe 237,31 ms; no repetir suites completas. Ver docs/informe_paso29.md.
- Navegador integrado: 76 combinaciones iniciales A/E/U, 1920/1180/1024/390×1080, 0 px de desborde exterior
  y de tablas; correcciones de celdas verificadas. Visitas 10→13 y mes anterior vuelve a diez fechas de octubre.
  QA temporal revertida. No QA física nueva de iPad, Safari, Windows ni navegadores externos.
- OBLIGATORIO después del commit: preguntar exactamente «¿Reinicio ahora la demo en tu base rula_ergonomia?
  Escribe REINICIAR DEMO para confirmar». Solo la respuesta exacta REINICIAR DEMO autoriza ejecutar
  bash scripts/reiniciar_demo.sh, root sin contraseña, manteniendo la confirmación del script. Hasta entonces,
  no reiniciar demo real ni dar los conteos de pruebas como reales. Tras confirmar: recuentos SQL solicitados,
  reiniciar app normal y entregar cifras en el chat. No hace falta otro commit para datos de la base real.


### Paso 29 · reinicio real confirmado y terminado (actualiza la nota pendiente anterior)
- Andy escribió exactamente REINICIAR DEMO. Se ejecutó el script en rula_ergonomia, root sin contraseña,
  conservando su confirmación interactiva; app reiniciada y login 200. Mismas 13 cuentas y vínculos activos
  por NIT (9 cuentas activas). No se extrajeron contraseñas ni hashes: revisión automática rechazó guardar
  derivados y se compararon solo cuentas/vínculos. No hace falta repetir esa comprobación ni el reinicio.
- Datos reales después: 25 visitas totales, 23 Finalizadas, 13 en noviembre; 8 reservas de noviembre por cada E;
  máximos 9 Verde/7 Amarillo/7 Rojo. Cinco pendientes demo con plazos variados y uno de práctica conservado.
  Compañeros inactivos y sus vínculos se conservan. No reiniciar demo en el Paso 30.

### Paso 30A · cierre; 30B autorizado después del push de A
- Encargo de Andy en adjunto 70ad85c6-66a1-4119-b32f-eae8c972e766/Pasted text.txt: dos commits/push,
  «Paso 30A» partes 1–4 y «Paso 30B» partes 5–6. No pedir otro OK entre A/B: ambos están autorizados.
- Header único con título, etiqueta y menú; Atrás encima, herramientas a la derecha y marca de franja <1440.
  Enfoque intacto. Aviso en línea de 40 px. Empresa única U se obtiene de Empresas.listar autorizado por
  petición y viaja como campo opcional de presentación en Sesion; tokens y caducidad originales conservados.
- Rieles 520/520 px a 1920×1080, 0 % de diferencia. Archivo sin overlay en tablas: clic real abre su id,
  filtro de una fila conserva la lista. Cuenta usa dos iniciales; nombres cortos con completo en title.
- Visita finalizada: una fila por puesto con peor resultado, número y posturas; enlace a lista de posturas
  del puesto/visita para A/E; U sin botón/fotos. Promedio real del servicio sigue intacto aunque ya no se muestre.
- Mis reservas: una cabecera por sección; próxima cita contada pero no repetida. Inicio E vacío compacto;
  Inicio U sin tarjeta redundante ni sede repetida. Escala del 29 y permisos existentes conservados.
- 90 combinaciones DOM iniciales de A/E/U a 1920/1180/1024/820/390×1080; cortes corregidos con medidas
  posteriores, 0 px de desbordamiento exterior/tablas, un header y menú de una fila. Cero errores de consola.
  QA en pruebas revertida; no capturas/descargas. Hardware físico y navegadores externos no comprobados.
- 1109/1109 Maven en suite única; 144 JS distintos verificados (143 completos + caso de búsqueda, 12/12 dirigidos). Ver docs/informe_paso30.md. Motor/cálculo/IA/imágenes/demo/esquema sin cambios.
  Después de subir A, continuar B; al finalizar B, reiniciar app normal sin reiniciar demo.


### Paso 30B · cierre de las partes 5–6
- 30A se subió como 008cf17 antes de empezar B. No pedir otro OK; ambos bloques estaban autorizados.
- Contacto predeterminado exacto de Andy si no existe config/contacto.properties; si existe, prevalece.
  WhatsApp y correo con mensaje/asunto codificados, ficha completa en ayuda y botones también en login.
  Contacto ficticio corresponde a Laura; el mensaje interno busca su cuenta Administrador activa existente,
  con equivalencia de nombre Gabriella/Gabriela solo para la ficha ficticia. No crea cuentas ni cambia la demo.
- Ayuda pública: marca 36 px, volver a login, cuatro preguntas 56 px, contacto y Quiénes somos. Con sesión:
  seis tareas y cuatro temas populares por rol, buscador 52/18, todos los temas en cuatro grupos. Artículo por
  /ayuda?tema= validado en servidor; navegación, tres Verás, un consejo específico y tres relacionados.
  Entrar y contraseña retirado de ayuda autenticada; contenido de acceso sigue en ayuda pública/Mi cuenta.
  Semáforo desde MySQL sin nombre de color repetido. Enlaces anteriores por ancla conservados.
- Panel de nuevo mensaje añade Cerrar, usable en iPad; abrir/cerrar comprobado sin enviar mensajes.
- Suites completas una vez en B: 1114/1114 Maven y 147/147 JS, cero fallos/errores/omitidas. A tuvo
  1109/1109 Maven y 144 casos JS distintos verificados. Ver docs/informe_paso30.md para trazabilidad y límites.
- Medidas B: cinco ventanas de ayuda pública; 45 combinaciones de centro/artículos A/E/U y tres de login,
  todas sin desbordamiento; seis tarjetas, buscador 52 px, logo público 36 y summaries 56. Búsqueda real,
  semáforo y cierre de contacto comprobados; cero errores de consola. Marcas comunes con centro Y=540.
  QA reversible en rula_ergonomia_pruebas; no capturas ni descargas. Hardware físico y navegadores externos
  no comprobados. No hay pruebas nuevas con dedo ni Windows.
- Base real solo leída para verificar conteos: 13 cuentas, 25 visitas, 23 Finalizadas, 13 de noviembre,
  6 pendientes abiertos; sin reiniciar demo ni cambiar datos. Motor, cálculo protegido, IA, imágenes y esquema
  idénticos. Al entregar: segundo commit «Paso 30B», push a origin/main verificado y app recompilada/reiniciada
  en 8080. Detenerse y esperar revisión de Andy; no empezar un Paso 31.


### Paso 31 · contacto y detalles
- Encargo de Andy en adjunto 89c29d38-1689-489c-922c-2e4a1d8e0c29: un commit «Paso 31» y push a main.
- Contacto local reescrito con los cinco datos ficticios autorizados; dos líneas contacto.empresa.* conservadas.
  Sigue ignorado. Contacto.leer respalda por campo vacío/ejemplo y usa datos del contacto, no los de empresa.
  Avisos: correo → nombre Gabriela/Gabriella → primer Administrador activo, siempre en servidor.
- Html.detalle compartido por Archivo empresa/puesto, Visita, Reserva, Empresa y Mi cuenta: franja solo sección,
  título/estado/meta/acciones en main, un regreso; Mi cuenta vuelve a Inicio. Rol solo Inicio; enfoque intacto.
  Visita añade nombre/color del evaluador a SELECT autorizado; permisos y datos originales conservados.
- Archivo con cuatro métricas, cifras 32/etiquetas 13, periodo único, leyenda en una línea y filtros 44.
  Usuarios primera empresa +N, ayuda logo 56/margen 16, pista de puesto debajo, un punto administrativo <1180.
  Historial de puesto marca Archivo como pestaña activa, conservando Empresas para su gestión.
- 48 combinaciones DOM a 1920/1366/1180/1024/820/390 sin desborde. Riel visible 470,65/474,45 px (0,81 %),
  centros Y 540,00/540,01; no se confundieron los contenedores 520 con los dibujos. Cero errores de consola.
- 1121 casos Maven verificados: suite única con 1119 aprobados y dos de historial corregidos/aprobados
  en cierre dirigido 27/27; 150/150 JS en suite única. Siete casos Maven y tres JS nuevos.
  QA en pruebas con ROLLBACK; sin reiniciar demo real, capturas, descargas, motor/cálculo/IA/imágenes/esquema.
  Hardware físico, navegadores externos y 810/1080 exactos no repetidos. Informe docs/informe_paso31.md.
- Al entregar: app normal reiniciada en 8080, /ayuda comprobada con curl; commit/push a origin/main verificado.
  Detenerse y esperar revisión de Andy.


### Paso 30C · mensajes de Agenda (después del Paso 31)
- Andy autorizó un commit «Paso 30C» y push a main sobre b344140. Sin capturas, migraciones ni demo real.
- Agenda mes/semana abre cita en diálogo lateral 420 px, ancho útil completo <900; enlace reserva conservado.
  Contexto/áreas autorizadas, conversación cronológica, burbujas, 500 caracteres y chips editables de A.
- Guardar nota sigue Agenda.guardarNota/NOTA_ADMIN y nota_vista. E responde al último A de la cita o principal.
  El Administrador ve su hilo; E ve los mensajes que le corresponden. GET no acusa; POST/CSRF marca solo
  lo dirigido al actor. Otros E, incluso de la misma empresa, y U reciben 403 en rutas nuevas.
- Leyenda A: Escribir a E activo, AVISO sin reserva. Bandeja permite ida/vuelta E RESPUESTA → A AVISO;
  con cita vuelve por los métodos autorizados de Agenda. Destinatario de cita siempre resuelto en servidor.
  Cada envío nuevo tiene bitácora; sin destinatarios arbitrarios ni borrados.
- JS conserva borrador ante fallo y entre sondeos, previene dobles envíos y respuestas tardías. Lectura fallida
  no se confunde con envío fallido. Eventos en captura evitan que progreso.js bloquee los enlaces/formularios.
  notas.js no intercepta summary Responder. Lista del día muestra hora/empresa también en celular.
- Sondeo GET/acuse con X-Alineo-Sondeo usa sesiones.consultar: no alarga los 30 minutos. Envíos normales sí
  cuentan como interacción. Prueba con reloj a 20+11 minutos confirma caducidad.
- 1129 casos Maven verificados (suite única 1128 aprobados y un fixture antiguo corregido; cierre dirigido
  22/22), 161/161 JS. Suites completas una sola vez al cierre. Ocho casos HTTP y once JS nuevos.
  14 medidas de paneles a 1920/1366/1080/900/899/810/390 con 0 px de desborde. Botones 44/Escribir 36.
  Ida/vuelta de cita y general comprobadas en navegador integrado; cero errores de consola capturados.
- QA temporal solo en rula_ergonomia_pruebas y ROLLBACK; sin cargar demo. Motor/cálculo/IA/imágenes/esquema
  intactos. Tacto y Safari/iPad/iPhone físicos, Windows y otros navegadores no certificados.
  Informe docs/informe_paso30c.md; ENDPOINTS y solo fila 30/número de pruebas de README actualizados.
- Al entregar: commit/push verificado, app normal reiniciada en 8080 sin tocar la demo; esperar revisión de Andy.


### Paso 31B · filtros compactos de Agenda
- Encargo de Andy en Downloads/Paso_31B_Codex.txt; un commit «Paso 31B» y push a main sobre 6c939fc.
- Calendario: chip 32 px, punto 8 px, nombre corto sin prefijo, title completo; input visualmente oculto,
  conservado para teclado/foco. Sobre 24 px en área 32, fuera del label y dentro del chip; abre el mismo
  panel general sin cambiar el filtro. La fila desplaza internamente, sin barra ni salto de línea.
- 1920×1080: offsetTop 174/174/174; 1180×820: 180/180/180; chips 32/32/32. A 390, fila 343/contenido621,
  sin desborde exterior. Sobre de Laura abrió el panel y mantuvo la selección; Space/Todos comprobados.
- Inicio no usa este componente y ya conserva nombres cortos/puntos; sin cambios allí ni en JavaScript.
  Dos casos Maven nuevos; 1131 Maven y 161 JS aprobados, suites completas una sola vez al cierre.
- QA en base de pruebas, ROLLBACK; sin capturas ni carga/reinicio de demo. Cero errores de consola capturados.
  Hardware físico/tacto y otros navegadores no comprobados. Motor/cálculo/IA/esquema/credenciales intactos.
  Informe docs/informe_paso31b.md; solo fila 31 y número de pruebas del README actualizados.
- Al entregar: commit/push verificados y app normal reiniciada en 8080; esperar revisión de Andy.


### Paso 31C · nuevo mensaje desde bandeja
- Andy autorizó un commit «Paso 31C» y push a main sobre 0ade6bf; sin capturas, migración ni demo.
- Nuevo mensaje en bandeja y panel. E elige A activo, principal primero y por defecto; A elige E activo;
  U ve contacto configurado sin selector e ignora cualquier para enviado. Validación de rol/estado en servidor.
- Enviar crea AVISO sin reserva, remitente de sesión y bitácora; confirma a quién se envió. Panel usa fetch/CSRF
  y vuelve a la bandeja; conserva texto/selector al fallar. Contador dinámico, doble clic bloqueado y eventos
  en captura para no activar navegación global. Identificadores de contador distintos en página/panel.
- A puede responder AVISO general iniciado por E; historial general lo incluye. Citas y PEDIR_INFORMACION
  conservados. Dos pruebas previas adaptadas al nuevo formulario A y a principal desde U.
- 1137 Maven / 166 JS aprobados; suites completas una vez. Seis casos HTTP y cinco JS nuevos. Ida/vuelta
  con A no principal comprobada en navegador integrado; ocho medidas a 1366/1080/810/390, 0 px de desborde,
  select 44/16 y Enviar 44. Cero errores de consola capturados; QA en pruebas y ROLLBACK, sin cargar demo.
- Hardware/tacto, Safari/iPad/iPhone y otros navegadores no certificados. Motor/cálculo/IA/esquema/demo intactos.
  Informe docs/informe_paso31c.md; ENDPOINTS y solo fila 31/número de pruebas del README actualizados.
- Al entregar: commit/push verificados, app normal reiniciada en 8080; esperar revisión de Andy.

### Paso 32A · herramientas, mensajes e Inicio del Usuario
- Encargo de Andy: dos commits/push; A contiene puntos 1/2/4/5, B sigue autorizado para 3/6 sin otro OK.
- SVG exacto de herramientas, sin riel derecho A; monograma en cabecera >=1440; riel izquierdo conservado.
- U elige Evaluadores activos asignados a sus empresas o principal; para ajeno 403, ida/vuelta con autorización
  actualizada y escape/CSRF/bitácora. Esto sustituye ignorar para y destino fijo del Paso 31C.
- Inicio U con reloj de Colombia, próxima visita, semáforo de MySQL, últimos cuatro máximos de visitas
  Finalizadas y ayuda con destinos válidos/ocultamiento por sesión. Sin fotos ni resultados En curso.
- Cinco medidas DOM 2240/1920/1180/820/390 sin desborde positivo, herramientas solo escritorio, cero deco-der.
  Ayuda cerrada conserva estado al recargar. Sin capturas ni descargas; tacto/otros navegadores pendientes.
- 1141 casos Maven distintos verificados y 168 JS; suite A una vez, fallos corregidos con cierre dirigido.
  Informe docs/informe_paso32.md. QA visual en pruebas revertida; demo real reservada para B.

### Paso 32B · solicitud guiada y demo variada
- Después de subir 32A bf2553a: puntos 3/6 implementados, sin nuevo OK intermedio por autorización del encargo.
- Solicitud en tres etapas; Evaluadores con color, calendario propio L–D, duración 2 h inicial, horas de media
  hora entre 08–18 según duración y libre; POST y validación solicitar originales. Cruce abre etapa 2, conserva
  datos y recarga horas; respaldo noscript. Endpoint nuevo horas solo U con lugares propios, rol/salón/fecha validados.
- Demo por fecha/índice de puesto/postura, ocho títulos sin repetición en mismo puesto; puntajes siempre del motor.
  Subtítulos de Archivo e Inicio U: Puesto N · descripción. Marca DEMO-32-PLAN; reinicio existente conserva por NIT.
- Andy pidió ejecutar la recarga en el encargo: hecha en rula_ergonomia con transacción/administrador MySQL.
  13 cuentas y 13 vínculos iguales; una empresa ajena intacta; 0 filas duplicadas; 8 posturas; 6 empresas mejoran.
  Sin extraer hashes/claves; 184 archivos viejos conservados. No se cambió la configuración ni se borraron cuentas.
- Solicitud completa en navegador QA y confirmación; cuatro ventanas 1366/1180/820/390 sin desborde; cero errores
  de consola; días de 48 px, 2 h iniciales. QA en pruebas revertida antes de suite; sin capturas ni descargas.
- 1144 Maven / 171 JS verificados; una suite completa por commit y cierres dirigidos para fallos de expectativas.
  Informe docs/informe_paso32.md. Motor/cálculo/IA/tablas RULA/esquema intactos. Hardware/tacto/Windows/otros
  navegadores y recorrido con JS apagado en navegador no certificados. App normal en 8080 al entregar.
- Commit/push único 32B al repo verificado, esperar revisión de Andy; no iniciar otro paso.

### Paso 33 · retoques de Andy
- Un commit/push autorizado sobre 9336e84; sin capturas, descargas ni migración. Motor/cálculo/IA/RULA intactos.
- Saludo A/E con rol simple debajo; U sin rol. Botón principal 700, secundarios 600 con las mismas medidas.
- Tendencia enlaza evaluación Finalizada autorizada (peor de su visita), fecha dd/MM/yyyy y 403 ajeno.
- Ayuda de Inicio arriba en columnas 1–3/4, apilada <1024; fichas de contactos de sus Evaluadores activos y principal.
  Género por cargo; una abierta, teclado/aria; sin teléfono falso ni X/ocultamiento por sesión. DTO sin contraseñas.
- Centro con contacto arriba y botones en fila, temas iguales y Sobre ALINEO; público con volver, ayuda 16 px
  y CSS dorado exacto de una ejecución con reduced-motion/print. Copyright ™; créditos reales conservados.
- Gabby: Laura Romero / Ing. Gabriela Romero / Rep. Laura Gabriela Romero, cargos por correo, alias viejos admitidos.
  Contacto privado actualizado sin subirlo. Principal conserva prioridad del correo configurado y resuelve cuenta gabby.
- Recarga compatible 32→33 sin borrar historia ni fotos; agrega marca nueva conservando auditoría anterior.
- Suite completa una vez: 1149/1149 Maven, 171/171 JS; cierre dirigido adicional de compatibilidad sin borrados.
  Se sustituyó prueba de hashes rechazada por revisión automática por ingreso con cuentas ficticias, sin leer hashes.
- QA Inicio en ocho ventanas 1920/1366/1180/1080/1024/1023/810/390: 0 px de desborde; desde 1024, igual alto
  y X con Rojo; debajo se apila. Ayuda/público sin desborde, contactos con teclado y cero errores de consola capturados.
  QA en pruebas revertida; hardware, tacto, Windows y navegadores externos pendientes. Informe docs/informe_paso33.md.
- Al entregar: recarga real comprobada, app normal reiniciada en 8080, commit/push verificados y esperar revisión de Andy.

- Recarga real Paso 33 confirmada: 13 cuentas, 13 vínculos y 397 registros históricos conservados por ID;
  0 duplicados demo y tres nombres verificados. Ningún hash/contraseña real extraído. Cierre dirigido 6/6.

### Paso 34 · login y botones de contacto
- Encargo sobre 9d291ce; un commit/push Paso 34. Sin capturas, migración ni recarga de demo.
- SVG literal de Andy en pzOverlay: 5 lb/ld/ldp, 8 jt; 21/22/65/19/4 grados, sin 108/162. Solo ese bloque
  cambia en login.html; fit() y resto de plantilla idénticos. CSS ld/ldp exacto, gd conservado.
- Fichas U reutilizan ContactoAyuda.botones, asunto Ayuda con ALINEO y para=id autorizado; email/teléfono
  como texto, sin Escribir. Sin número válido no hay WhatsApp. Avisos.contactos/permisos intactos.
- Vista con DTO ficticios sin base: 1920/1366/1180/1080/1024/810/390, botones de 44 px, misma fila y 0 px
  de corte/desborde. Cero errores de consola capturados, sin envíos ni apertura de servicios externos.
- Base 1149/171; cuatro casos Maven nuevos; dirigidas 9/9; suites completas una sola vez al cierre.
  Informe docs/informe_paso34.md. Motor/cálculo/IA/RULA/esquema intactos; hardware/tacto/otros navegadores pendientes.
- Al entregar: commit/push verificado, app normal en 8080 y esperar revisión de Andy.

- Cierre Paso 34: 1153 casos Maven distintos verificados; suite única con dos expectativas antiguas de x=1020
  corregidas a 988 y cierre dirigido 17/17. JS 171/171 en suite única. Sin recarga ni cambios de datos reales.


## Paso 39 · 24 nov 2026

- PR #7/#8/#9 fusionadas; conflicto de Router resuelto conservando modelo local, caché y woff2.
- Permiso en tarjetas independientes; revisión por partes con medida redondeada solo en pantalla,
  fichas completas y controles de foto reorganizados. Manual y cálculo del servidor conservados.
- Reservas por día, Visitas por mes con cinco filas y expansión, indicadores filtrados y Ver por
  persistente en Empresas/Usuarios. Próxima visita mediante SELECT limitado al alcance autorizado.
- Suite completa única: 1182 Maven, 1181 aprobadas, 1 fallo, 0 errores/omitidas. Único fallo:
  DemoPlan28Test:55, expected 23 but was 24; Andy autorizó continuar con esa excepción de fecha.
  JavaScript: 178/178. Pruebas previas obligatorias: 17/17; dirigidas finales: 6/6 Maven.
- Navegador integrado: 20 medidas de listas a 390/810/1080/1366/1920 sin desborde; permiso y ángulos
  a 390/1366, detección real con muestra y salida manual, sin errores de consola capturados.
  Sin capturas por instrucción de Andy; tacto/iPad físico y navegadores externos no comprobados.
- QA solo en rula_ergonomia_pruebas, ROLLBACK confirmado. Base real, permisos, motor RULA y POST
  calcular intactos. Informe docs/informe_paso39.md; commit/push a main autorizados para la entrega.


## Paso 40 · 24 nov 2026

- Resultado ancho en asistente y ficha guardada: anillo principal, posturas de 46 px, desgloses cerrados,
  mapa corporal curvo, partes ponderadas, efectos, plan con estados reales y proyección calculada en servidor.
- Metas en PlanAtencion40.METAS: Andy confirmó muñeca hasta 5°, tronco hasta 5° o sentado bien apoyado,
  cuello 0–10°, antebrazo 60–100° y brazo −20–20°, sin ajustes. Proyección conserva actividad/carga y giro.
- JSON complementario /evaluaciones/explicacion; bloque protegido POST calcular y co.aplomo.rula idénticos.
  Estados de sugerencias se conservan tras editar/reanalizar mediante su marca de bitácora; no se duplican.
- Trabajador opcional, validado y guardado con PreparedStatement; política de privacidad única en Trabajador.
  Usuario solo ve sus Finalizadas, sin datos del trabajador ni fotos. Historial propio de Evaluador ya no
  asignado permanece de solo consulta, sin seguimiento ni reserva. PDF y nivel_riesgo sin cambios.
- Migración aditiva/idempotente ejecutada en rula_ergonomia y rula_ergonomia_pruebas, con respaldo privado
  previo; tres columnas comprobadas en ambas. Texto viejo de muñeca reemplazado solo por coincidencia exacta.
- Suite final: 1194 Maven, 1193 aprobadas, 1 fallo conocido de fecha DemoPlan28Test:55 (23 frente a 24),
  0 errores/omitidas; excepción autorizada por Andy. JavaScript 185/185. Regresiones dirigidas 39/39.
  Hubo correcciones tras la primera suite; el resultado anterior es el cierre completo posterior.
- Navegador integrado sin capturas: asistente completo con dos posturas, detección real y guardado;
  cambiar una sugerencia a Hecha y reabrir. En 1440×900, 1280×800 y 390×844: 0 px de desborde exterior,
  0 textos recortados medidos, botones del pie de 44 px y 0 errores de consola. QA en pruebas revertida.
- No se certificó tacto/iPad físico, Windows ni navegadores externos; no se generaron imágenes/evidencias.
  Informe docs/informe_paso40.md. Commit/push y reinicio autorizados al entregar; esperar revisión de Andy.


## Paso 41 · 24 nov 2026

- Densidad en hoja separada static/css/densidad.css, enlazada después del estilo base en Html y login.
  Desde 900 px: base 15 px, auxiliares mínimo 13 px (pie 12 px pedido), cabecera medida 128,30 px,
  acciones 42 px desde 1280 / 44 px en tableta; pie sticky de 34 px. Sin zoom ni cambio de coordenadas.
- Resultado con tablist, tres tab/tabpanel, flechas y foco, sesión con try/catch, parámetro pestana=plan,
  todos los paneles visibles al imprimir. Guardar un estado vuelve al mismo Resultado, con Plan abierto.
  El render base conserva las tres secciones; generar el resultado del asistente sigue requiriendo JS.
- Trabajador con texto multilínea y altura automática: 0 botones/etiquetas recortados en Puesto a
  1440×900 y 1180×820. Inicio móvil 390×844 conserva 2108 px antes/después; sin nueva densidad móvil.
- QA integrada sin capturas: 1440×900, alturas antes→después Inicio 1209→944, Empresas 975→900,
  Visitas 1116→900, Reservas 1110→900, Usuarios 1192→942, Archivo 900→900. Datos ficticios iguales.
  El pie está visible en las seis páginas a 1440×900 / 1180×820 / 2240×1260; login también en las tres.
- Resultado real de dos posturas con MediaPipe y cuatro filas: pestañas 1 y 3 miden 900 px en portátil;
  en 1180×820 aún miden 886 / 967 px (66 / 147 px de desplazamiento). Inicio y Usuarios conservan
  44 / 42 px de desplazamiento en portátil. No ocultar contenido para certificar que todo cabe.
- Suite completa final: 1195 Maven, 1194 aprobadas, 1 fallo conocido DemoPlan28Test:55 de fecha,
  0 errores/omitidas; 190/190 JS. Dirigidas finales 7/7. Excepción de fecha autorizada en el encargo.
  La primera dirigida tuvo bloqueo MySQL por la QA concurrente: cerrar/revertir QA antes de probar.
- Motor, servicios/reglas Java, POST calcular, esquema, datos reales y PDF sin cambios. QA de pruebas
  revertida; no se descargaron navegadores. Playwright/Chromium independiente no disponible: mediciones
  con navegador integrado y sus controles Playwright. Sin certificar tacto, otros navegadores o impresión física.
- Informe docs/informe_paso41.md; commit main con el nombre pedido y app reiniciada al entregar.
  Esperar revisión de Andy; no comenzar otro paso.

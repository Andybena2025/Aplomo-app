# Arquitectura (Java; migrando a Spring Boot desde el 30 nov 2026)

## Tecnología

- **Java 17+**, proyecto **Maven** abierto en IntelliJ IDEA.
- **Servidor web:** `com.sun.net.httpserver.HttpServer` (viene con el JDK). Puerto 8080. Se reemplaza por Spring Boot paso a paso (ver "Migración a Spring Boot" al final).
- **Base de datos:** MySQL 8 con el script `docs/base_de_datos/Script_MySQL_RULA.sql`. Acceso con **JDBC** y `PreparedStatement`.
- **Dependencias** (hasta el paso 2 de la migración): `com.mysql:mysql-connector-j`, `org.mindrot:jbcrypt` y `org.junit.jupiter:junit-jupiter` (solo pruebas).
- **Interfaz:** páginas HTML generadas por el servidor + un CSS propio (copiado del mock) + JavaScript puro para el canvas de puntos, los filtros de tablas y los mensajes.

## Capas (RNF-011: datos, cálculo RULA e interfaz separados)

```
src/main/java/co/aplomo/
  App.java                  arranque: lee config, crea el servidor y registra las rutas
  config/Config.java        lee config/db.properties
  db/Conexion.java          entrega conexiones JDBC (una por petición)
  modelo/                   clases simples (Cuenta, Empresa, Sede, Salon, Area, Cargo, Puesto, Reserva,
                            Visita, Evaluacion, CondicionesPuesto, Fotografia, AnalisisRula,
                            MedicionAngulo, Sugerencia, PendienteArreglo, NivelRiesgo...) = diagrama de clases
  dao/                      un DAO por tabla, solo SQL con PreparedStatement (sin DELETE)
  rula/                     EL ÚNICO lugar del cálculo (RF-018 a RF-021, RF-027, RNF-010)
    MedidorAngulos.java     3 puntos → grados y sentido
    PuntuadorSegmentos.java grados + ajustes → puntos por segmento
    TablasRula.java         carga valor_tabla_rula y nivel_riesgo una vez
    MotorRula.java          segmentos + actividad + carga → A, B, C, final, nivel
  servicio/                 reglas de negocio (duplicados RF-010, estados RF-012, finalizar visita,
                            pendientes, sugerencias, calificaciones, bitácora RNF-005)
  seguridad/                Contrasenas (bcrypt), Sesiones (cookie + 30 min), Permisos (RF-002), intentos
  web/                      Router, manejadores por sección, Html (plantillas y escape), Multipart (fotos)
src/main/resources/
  static/css/aplomo.css     tokens y componentes del mock (docs/07_estilo_visual.md)
  static/js/                lienzo.js (puntos), tablas.js (ordenar y filtrar), avisos.js
  plantillas/               HTML base con huecos {{titulo}}, {{contenido}}...
src/test/java/co/aplomo/rula/   pruebas de tablas y de los 10 casos a mano (RNF-010)
config/db.properties.ejemplo    url, usuario y clave de MySQL (la real va en db.properties, ignorada por git)
fotos/                          carpeta de fotos subidas (ignorada por git)
```

## Seguridad (RF-001a a RF-003, RNF-004, RNF-006)

- **Sesión:** id aleatorio (`SecureRandom`, 32 bytes) en una cookie `HttpOnly`, `SameSite=Strict`. En memoria: id → cuenta, rol, empresa y último acceso. Expira a los **30 minutos** sin actividad (RF-001b).
- **Ingreso:** mensaje genérico si falla. Después de **5 intentos** seguidos se bloquea **15 minutos** (`intentos_fallidos`, `bloqueado_hasta`). Si la contraseña es temporal, se obliga a cambiarla antes de entrar a cualquier otra página.
- **Permisos:** cada ruta declara qué rol puede usarla. El Usuario solo ve los registros cuyo `id_empresa` es el de su cuenta (se filtra en el SQL, no en la pantalla).
- **Fotos:** se sirven desde una ruta que revisa la sesión y el rol; un Usuario o alguien sin sesión ve "Acceso denegado". Validar tipo (JPG/PNG por sus primeros bytes), tamaño (5 MB) y cantidad (10).
- **Entradas:** validar todo en el servidor; escapar el HTML al mostrar texto; formularios POST con un token anti-CSRF guardado en la sesión.
- **bcrypt y el admin inicial:** el script crea `admin@rula.local` con la contraseña temporal `Cambiar2026` (hash `$2b$10$...`, ya verificado). Ojo: **jBCrypt 0.4 solo acepta el prefijo `$2a$`** y lanza "Invalid salt revision" con `$2b$`. Son equivalentes: antes de `BCrypt.checkpw`, cambia `$2b$` por `$2a$` en el hash leído (y genera los nuevos con `BCrypt.gensalt(10)`).
- **MySQL:** la app usa el usuario `app_rula` (solo SELECT, INSERT y UPDATE), creado por el script. La clave se cambia y va en `config/db.properties`.

## Rutas sugeridas

```
GET  /login                 POST /login              POST /logout
GET  /cuenta/contrasena     POST /cuenta/contrasena
GET  /                      inicio por rol
GET  /usuarios              POST /usuarios ...       (Administrador)
GET  /empresas              GET /empresas/{id}       POST /empresas ... (sedes, salones, áreas, cargos, puestos)
GET  /reservas              POST /reservas           POST /reservas/{id}/aceptar | /cancelar
GET  /visitas/{id}          POST /visitas/{id}/iniciar | /finalizar
GET  /evaluaciones/nueva?visita={id}   pasos 1-6     POST /evaluaciones/...
GET  /fotos/{id}            (con permiso)
GET  /pendientes            POST /pendientes/{id}/arreglado
GET  /sugerencias           POST /sugerencias/...
GET  /calificaciones?empresa={id}
GET  /informes/empresa/{id} (vista para imprimir)
GET  /static/...            CSS, JS e imágenes
```

## Bitácora (RNF-005)

Cada creación y cada cambio de estado de reserva, visita, evaluación y análisis escribe en `bitacora` quién, cuándo y qué cambió.

## Tres roles · cambio Paso 24 (propuesta, Andy, 20 nov 2026)

- Administrador maestro: todas las empresas; único que crea empresas, administra cuentas, asigna empresas y activa/desactiva catálogos.
- Evaluador: trabajo completo en sus empresas asignadas (también historial inactivo), sin crear empresas ni activar/desactivar registros. Mi agenda y Mis evaluaciones; práctica privada.
- Usuario: consulta una o varias empresas asignadas; resultados solo de visitas Finalizadas y nunca fotos. Reservas en todos sus estados, sin editar.
- `cuenta_empresa` es la fuente de acceso. Quitar una asignación revoca el acceso en la siguiente petición. Una empresa admite un solo Evaluador activo. El historial de evaluaciones creadas por el Evaluador sigue disponible en solo lectura.
- RF-029 sigue fuera de alcance: no hay registro libre.

Mi agenda: GET /agenda (A/E), semana de Bogotá o mes, lunes primero, canceladas opcionales, cruce solo informativo. Administrador en solo lectura con filtro de Evaluador, Evaluador con Nueva reserva. Notas de hasta 500 caracteres solo A/E y acuse Entendido con CSRF. Mis evaluaciones: GET /mis-evaluaciones solo E; autor tomado de la primera bitácora CREAR de evaluacion.

## Migración a Spring Boot (aprobada por Andy, 30 nov 2026)

**Idea:** no se reescribe la app. Spring Boot la envuelve y cada sección pasa a Spring una por una. La app funciona igual después de cada paso.

**Tecnología elegida:** Spring Boot 3 con Spring Web + Spring JDBC. Sin JPA/Hibernate, sin Spring Security por ahora, sin Thymeleaf, sin React ni Bootstrap.

**Se mantiene igual**

- HTML, CSS y JS (estética Obsidian & Ivory, tipografías y componentes).
- El esquema MySQL (`Script_MySQL_RULA.sql`) y los DAOs con `PreparedStatement`.
- El motor RULA (`MotorRula`, `PuntuadorSegmentos`, `MedidorAngulos`, `TablasRula`), NEUTRO = 5° y las tablas leídas de MySQL.
- Zona horaria `America/Bogota`.
- jBCrypt, sesión de 30 min, bloqueo tras 5 intentos por 15 min, contraseña temporal y CSRF en cada POST.
- La carpeta de fotos (nombre aleatorio; la base guarda solo la ruta) y los permisos por rol revisados en el servidor.

**Pasos (uno a la vez, con el OK de Andy)**

| Paso | Qué se hace | Cómo se comprueba |
|---|---|---|
| 1 | Línea base: contar pruebas y actualizar esta regla en CLAUDE.md, AGENTS.md y aquí | Mismas pruebas que antes |
| 2 | Envoltura Spring: Spring Boot arranca y entrega cada petición al `Router` actual | La app se ve igual en localhost:8080; los lanzadores y Docker siguen funcionando |
| 3 | Pool de conexiones: `Conexion` pide las conexiones a un `DataSource` de Spring | Todas las pruebas en verde |
| 4 | Ingreso y Mi cuenta pasan a `@Controller` | Pruebas HTTP de ingreso y cuenta en verde |
| 5 | Empresas y Usuarios | Pruebas de esas secciones en verde |
| 6 | Reservas, Agenda y Visitas | Pruebas de esas secciones en verde |
| 7 | Evaluación y fotos (las más delicadas, van al final) | Pruebas de evaluación y fotos en verde |
| 8 | Quitar el `Router` y la envoltura; `HttpPrueba` arranca Spring | Toda la suite en verde |

**Riesgos que hay que cubrir**

- Spring limita las subidas a 1 MB por defecto: hay que permitir 10 fotos de 5 MB.
- Las pruebas deshacen los cambios de la base al terminar cada una: debe seguir así con Spring.
- Los lanzadores del iMac y del MacBook Air, y Docker, deben arrancar el nuevo jar.
- La sesión, los permisos y el CSRF pasan a un `HandlerInterceptor` y se siguen revisando en cada petición.

**Estado (11 dic 2026):** pasos 1 a 8 hechos y unidos a main (PR #14 a #21). Todas las pruebas HTTP pasan por Spring (`soporte/ServidorPrueba`). Mejora opcional futura: que los manejadores `*Web` reciban `HttpServletRequest` en lugar del adaptador `IntercambioServlet`, y pasar la sesión a un `HandlerInterceptor`.

**Línea base (paso 1, 11 dic 2026, main `16db245`)**

- Maven: 1196 pruebas, 1193 aprobadas. Las 3 que fallan dependen del entorno, no del código: `DemoTest` (depende de la fecha: la demo se armó para el 27 nov), `DemoReinicio29Test` (usa la cuenta root de MySQL) y `ConexionTest` (abre un segundo proceso con otra configuración).
- JS (`node --test scripts/qa_*.cjs`): 198 de 198.

# Revistas UTEQ · Práctica API REST en Kotlin

App Android que muestra las revistas científicas de la Universidad Técnica Estatal de Quevedo, sus ediciones y sus artículos, consumiendo los servicios web de `revistas.uteq.edu.ec`.

## Pantallas

| Pantalla | Servicio | Pasa a la siguiente |
|---|---|---|
| `RevistasActivity` | `GET ws/journals.php` | `journal_id` |
| `IssuesActivity` | `GET ws/issues.php?j_id={journal_id}` | `issue_id` |
| `PubsActivity` | `GET ws/pubs.php?i_id={issue_id}` | PDF / HTML |

En cada artículo:
- **PDF**: se descarga con `DownloadManager` (la ruta `/article/view/` se cambia por `/article/download/`).
- **HTML**: se abre en `HtmlActivity` (WebView sin JavaScript ni acceso a archivos).
- **Tocar la tarjeta**: muestra el resumen.

Solo se aceptan enlaces HTTPS del dominio `revistas.uteq.edu.ec`.

## Archivos

| Modelo | Plantilla | Adaptador | Activity |
|---|---|---|---|
| `Revista.kt` | `item_revista.xml` | `RevistaAdapter.kt` | `RevistasActivity.kt` |
| `Issue.kt` | `item_issue.xml` | `IssueAdapter.kt` | `IssuesActivity.kt` |
| `Publicacion.kt` | `item_pub.xml` | `PublicacionAdapter.kt` | `PubsActivity.kt` |

Compartidos: `Api.kt` (Volley y errores), `Pantalla.kt` (prepara la lista), `activity_lista.xml`, `Enlaces.kt` (validación y descarga).

## Bibliotecas

Volley, Glide, RecyclerView y Material 3 (`MaterialCardView`, `MaterialButton`).

## Ejecutar

Abrir la carpeta en Android Studio, sincronizar Gradle y ejecutar en un emulador o teléfono con Android 6.0 (API 23) o superior.

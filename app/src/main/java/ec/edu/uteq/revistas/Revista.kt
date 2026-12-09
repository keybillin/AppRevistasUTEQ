package ec.edu.uteq.revistas

import org.json.JSONObject

// Paso 8: una revista de journals.php. journal_id es el identificador que viaja a IssuesActivity.
data class Revista(
    val id: String, val nombre: String, val sigla: String,
    val portada: String, val descripcion: String
) {
    companion object {
        fun desde(j: JSONObject) = Revista(
            j.optString("journal_id"), j.optString("name"),
            j.optString("abbreviation").trim(), j.optString("portada"),
            j.optString("description")
        )
    }
}

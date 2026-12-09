package ec.edu.uteq.revistas

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Paso 16: recibe journal_id por Intent y consulta issues.php?j_id=...
class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        val sigla = intent.getStringExtra("sigla").orEmpty().uppercase()
        configurarLista(
            titulo = intent.getStringExtra("titulo").orEmpty().ifBlank { "Ediciones de la revista" },
            adaptador = adaptador,
            subtitulo = if (sigla.isBlank()) "EDICIONES PUBLICADAS" else "$sigla · EDICIONES PUBLICADAS",
            portada = intent.getStringExtra("portada").orEmpty(),
            volver = "Regresar a Revistas"
        ) { cargar() }
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando ediciones…"
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) "Sin ediciones · Tocar para reintentar"
            else "${datos.size} ediciones encontradas · Tocar para actualizar"
        }, { estado.text = "$it · Tocar para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}

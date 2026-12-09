package ec.edu.uteq.revistas

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// Paso 12: las tres pantallas usan activity_lista.xml. Esta función pone el
// encabezado, conecta "Tocar para actualizar", prepara el RecyclerView y los insets.
// volver = null en la pantalla de inicio (no muestra la flecha de regreso).
fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    subtitulo: String = "",
    portada: String = "",
    volver: String? = null,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo

    findViewById<TextView>(R.id.subtitulo).apply {
        text = subtitulo
        visibility = if (subtitulo.isBlank()) View.GONE else View.VISIBLE
    }
    findViewById<ImageView>(R.id.portada_encabezado).apply {
        if (portada.isBlank()) visibility = View.GONE
        else Glide.with(this).load(portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery).into(this)
    }
    findViewById<TextView>(R.id.volver).apply {
        if (volver == null) visibility = View.GONE
        else { text = "←  $volver"; setOnClickListener { finish() } }
    }

    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
}

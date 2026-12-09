package ec.edu.uteq.revistas

import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Paso 20: visor de la galerada HTML. Sin JavaScript ni acceso a archivos,
// y no navega fuera de revistas.uteq.edu.ec.
class HtmlActivity : AppCompatActivity() {
    private lateinit var web: WebView

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val url = intent.getStringExtra("url").orEmpty()
        if (!Enlaces.seguro(url)) { finish(); return }
        web = WebView(this)
        // El WebView va dentro de un contenedor para que la página no quede bajo la barra de estado.
        val contenedor = FrameLayout(this).apply { addView(web) }
        setContentView(contenedor)
        ViewCompat.setOnApplyWindowInsetsListener(contenedor) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }
        web.settings.javaScriptEnabled = false
        web.settings.allowFileAccess = false
        web.settings.allowContentAccess = false
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView, request: WebResourceRequest
            ) = !Enlaces.seguro(request.url.toString())
        }
        web.loadUrl(url)
    }

    override fun onDestroy() {
        if (::web.isInitialized) { web.stopLoading(); web.destroy() }
        super.onDestroy()
    }
}

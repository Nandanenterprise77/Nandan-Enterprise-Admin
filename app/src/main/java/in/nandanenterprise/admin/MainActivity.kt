package in.nandanenterprise.admin

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val header = TextView(this)
        header.text = "NANDAN ENTERPRISE ADMIN"
        header.textSize = 18f
        header.setTextColor(Color.WHITE)
        header.setBackgroundColor(Color.rgb(178, 34, 34))
        header.gravity = Gravity.CENTER
        header.setPadding(15, 20, 15, 20)

        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()

        web.loadUrl(
            "https://nandan-enterprise-complete-crm-5afa.pabbly.app/admin"
        )

        layout.addView(header)
        layout.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))

        setContentView(layout)
    }
}

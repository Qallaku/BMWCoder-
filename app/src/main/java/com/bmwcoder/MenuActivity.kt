
package com.bmwcoder

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MenuActivity : Activity() {
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(LocaleHelper.wrap(base))
    }

    private fun t(sq: String, en: String) = if (LocaleHelper.get(this) == "en") en else sq

    private lateinit var status: TextView

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun shape(fill: Int, radiusDp: Int, strokeDp: Int, strokeColor: Int): GradientDrawable {
        val g = GradientDrawable()
        g.setColor(fill)
        g.cornerRadius = dp(radiusDp).toFloat()
        if (strokeDp > 0) g.setStroke(dp(strokeDp), strokeColor)
        return g
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.parseColor("#F0F3F6"))

        // ===== KOKA (mos e hiq) =====
        val header = LinearLayout(this)
        header.orientation = LinearLayout.HORIZONTAL
        header.gravity = Gravity.CENTER_VERTICAL
        header.setBackgroundColor(Color.parseColor("#2F9BE0"))
        header.setPadding(dp(20), dp(48), dp(20), dp(24))

        val badge = TextView(this)
        badge.text = "Semi"
        badge.textSize = 26f
        badge.setTypeface(null, Typeface.BOLD)
        badge.setTextColor(Color.parseColor("#2F9BE0"))
        badge.gravity = Gravity.CENTER
        val oval = GradientDrawable()
        oval.shape = GradientDrawable.OVAL
        oval.setColor(Color.WHITE)
        oval.setStroke(dp(4), Color.parseColor("#0D4F8B"))
        badge.background = oval
        header.addView(badge, LinearLayout.LayoutParams(dp(84), dp(84)))

        val col = LinearLayout(this)
        col.orientation = LinearLayout.VERTICAL
        col.setPadding(dp(16), 0, 0, 0)

        val title = TextView(this)
        title.text = "BmwCoder"
        title.textSize = 32f
        title.setTypeface(null, Typeface.BOLD)
        title.setTextColor(Color.WHITE)
        col.addView(title)

        status = TextView(this)
        status.textSize = 18f
        status.setTextColor(Color.WHITE)
        col.addView(status)

        val credit = TextView(this)
        credit.text = "Ndërtuar me ndihmën e Claude"
        credit.textSize = 15f
        credit.setTextColor(Color.parseColor("#E3F2FD"))
        col.addView(credit)

        header.addView(col, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        root.addView(header, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        // ===== FUND KOKA =====

        val list = LinearLayout(this)
        list.orientation = LinearLayout.VERTICAL
        list.setPadding(dp(16), dp(16), dp(16), dp(24))

        fun card(icon: String, name: String, sub: String, target: Class<*>) {
            val c = LinearLayout(this)
            c.orientation = LinearLayout.HORIZONTAL
            c.gravity = Gravity.CENTER_VERTICAL
            c.setPadding(dp(16), dp(14), dp(16), dp(14))
            c.background = shape(Color.WHITE, 18, 1, Color.parseColor("#D0D7DE"))

            val ic = TextView(this)
            ic.text = icon
            ic.textSize = 28f
            ic.gravity = Gravity.CENTER
            c.addView(ic, LinearLayout.LayoutParams(dp(52), LinearLayout.LayoutParams.WRAP_CONTENT))

            val tx = LinearLayout(this)
            tx.orientation = LinearLayout.VERTICAL
            tx.setPadding(dp(8), 0, 0, 0)
            val n = TextView(this)
            n.text = name
            n.textSize = 19f
            n.setTypeface(null, Typeface.BOLD)
            n.setTextColor(Color.parseColor("#1F2937"))
            tx.addView(n)
            val s = TextView(this)
            s.text = sub
            s.textSize = 14f
            s.setTextColor(Color.parseColor("#57606A"))
            tx.addView(s)
            c.addView(tx, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))

            c.setOnClickListener { startActivity(Intent(this, target)) }
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            lp.bottomMargin = dp(10)
            list.addView(c, lp)
        }

        card("🔌", t("Lidhja me makinën", "Connect to car"),
            t("Lidhu me adapterin Bluetooth", "Connect to the Bluetooth adapter"), MainActivity::class.java)
        card("📡", t("Skano makinën", "Scan car"),
            t("Gjej modulet në makinë", "Find the modules in the car"), ScanActivity::class.java)
        card("⚠️", t("Gabimet (DTC)", "Faults (DTC)"),
            t("Lexo dhe pastro gabimet", "Read and clear faults"), DtcActivity::class.java)
        card("📈", t("Të dhëna live", "Live data"),
            t("Rrotullime, temperatura, tension", "RPM, temperature, voltage"), LiveActivity::class.java)
        card("🧩", t("Kodimi", "Coding"),
            t("Lexo të gjitha modulet, ruaj Origjinalin", "Read all modules, save the Original"), CodingActivity::class.java)
        card("🛠️", t("Funksionet", "Functions"),
            t("Blloqet e FEM dhe funksionet e mësuara", "FEM blocks and learned functions"), BlocksActivity::class.java)
        card("🗂️", t("Modulet (ECU)", "Modules (ECU)"),
            t("Lista e moduleve", "Module list"), ModulesActivity::class.java)
        card("💾", t("Backup-et", "Backups"),
            t("Kopjet e ruajtura, ★ Origjinali", "Saved copies, ★ Original"), BackupActivity::class.java)
        card("🔍", t("Lexim i modulit", "Read module"),
            t("Identifikimi dhe kodimi, vetëm lexim", "Identification and coding, read only"), ReadActivity::class.java)

        val langRow = LinearLayout(this)
        langRow.orientation = LinearLayout.HORIZONTAL
        val sq = Button(this)
        sq.text = "SHQIP"
        sq.setOnClickListener { setLang("sq") }
        val en = Button(this)
        en.text = "ENGLISH"
        en.setOnClickListener { setLang("en") }
        langRow.addView(sq, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        langRow.addView(en, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        list.addView(langRow)

        val sc = ScrollView(this)
        sc.addView(list)
        root.addView(sc, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))

        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        status.text = if (CarLink.isConnected)
            "● " + t("Lidhur me makinën", "Connected to the car")
        else
            "○ " + t("Pa lidhje me makinën", "Not connected")
    }

    // Ndërron gjuhën nëpërmjet LocaleHelper (kërkon metodën që merr Context dhe String).
    private fun setLang(code: String) {
        var done = false
        try {
            val inst = LocaleHelper::class.java.getField("INSTANCE").get(null)
            for (m in LocaleHelper::class.java.declaredMethods) {
                val p = m.parameterTypes
                if (m.name != "wrap" && m.name != "get" && p.size == 2 &&
                    p[0] == Context::class.java && p[1] == String::class.java &&
                    m.returnType == Void.TYPE
                ) {
                    m.invoke(inst, this, code)
                    done = true
                    break
                }
            }
        } catch (e: Exception) {
        }
        if (done) recreate()
        else Toast.makeText(this, "Gjuha nuk u ndërrua", Toast.LENGTH_SHORT).show()
    }
}

package com.exaudio.px1

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*

class MainActivity : Activity() {
    private val orange = Color.rgb(255, 121, 0)
    private val bands = listOf("25","40","63","100","160","250","400","630","1k","1.6k","2.5k","4k","6.3k","10k","16k")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 25, 22, 25)
            setBackgroundColor(Color.rgb(15,15,15))
        }
        val scroll = ScrollView(this); scroll.addView(page); setContentView(scroll)
        page.addView(label("EX  •  PX1 PRO LIMITED", 25, orange))
        page.addView(label("AUDIO CONTROL", 14, Color.WHITE))
        page.addView(Button(this).apply {
            text = "CONECTAR BLUETOOTH"
            setOnClickListener { Toast.makeText(this@MainActivity, "Estrutura Bluetooth inicial. Selecione/pareie o ESP32 e valide o protocolo antes de enviar comandos.", Toast.LENGTH_LONG).show() }
        })
        for (ch in 1..4) {
            page.addView(label("CANAL $ch", 20, orange))
            page.addView(Switch(this).apply { text = "Canal ligado"; setTextColor(Color.WHITE); isChecked = true })
            control(page, "Crossover (Hz)", 20, 20000, 200)
            control(page, "Frequência (Hz)", 20, 20000, 1000)
            control(page, "Ganho", 0, 120, 60)
            control(page, "Delay (ms)", 0, 200, 0)
            control(page, "Limitador", 0, 100, 80)
        }
        page.addView(label("EQUALIZADOR GLOBAL • 15 BANDAS", 20, orange))
        bands.forEach { control(page, "$it Hz", 0, 24, 12) }
        page.addView(label("Interface de desenvolvimento. Controle real do DSP depende de identificar o protocolo do PX1 Pro Limited.", 12, Color.LTGRAY))
    }
    private fun label(s:String, size:Int, color:Int) = TextView(this).apply {
        text=s; textSize=size.toFloat(); setTextColor(color); setPadding(0,10,0,6)
    }
    private fun control(parent:LinearLayout, name:String, min:Int, max:Int, initial:Int) {
        parent.addView(label("$name: $initial", 14, Color.WHITE))
        val bar=SeekBar(this).apply { this.max=max-min; progress=initial-min }
        parent.addView(bar)
    }
}

/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.alextrix.presentation


import android.app.Activity
import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.TextView
import kotlin.random.Random

class MainActivity : Activity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var textView: TextView

    // Simuladores de datos
    private var simulatedSteps = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔹 Crear el TextView estilizado
        textView = TextView(this).apply {
            text = "Iniciando simulación..."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val layout = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
            addView(
                textView,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    Gravity.CENTER
                )
            )
        }

        setContentView(layout)

        // 🔹 Configurar SensorManager (no usaremos sensores reales aquí)
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        startSimulatedData()
    }

    // 🔸 Simular datos del reloj cada 2 segundos
    private fun startSimulatedData() {
        Handler(Looper.getMainLooper()).postDelayed(object : Runnable {
            override fun run() {
                // Generar valores aleatorios realistas
                val heartRate = Random.nextInt(60, 110)
                val stepsIncrement = Random.nextInt(5, 20)
                simulatedSteps += stepsIncrement
                val temperature = Random.nextDouble(36.0, 37.5)
                val spo2 = Random.nextInt(95, 100)
                val stress = Random.nextInt(0, 100)

                val text = """
                    💓 Ritmo cardíaco: ${heartRate} bpm
                    👣 Pasos: ${simulatedSteps}
                    🌡️ Temperatura: ${"%.1f".format(temperature)} °C
                    🩸 SpO₂: ${spo2}%
                    😴 Estrés: ${stress}%
                """.trimIndent()

                textView.text = text

                // Repetir cada 2 segundos
                Handler(Looper.getMainLooper()).postDelayed(this, 2000)
            }
        }, 2000)
    }


    override fun onSensorChanged(event: SensorEvent?) {}
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
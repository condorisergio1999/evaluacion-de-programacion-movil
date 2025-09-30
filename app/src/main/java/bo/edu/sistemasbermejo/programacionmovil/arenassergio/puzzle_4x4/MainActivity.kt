package bo.edu.sistemasbermejo.programacionmovil.arenassergio.puzzle_4x4

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var BTNRestartGame: Button
    private lateinit var BTNShuffle: Button
    private lateinit var BTNboardButtons: Array<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botones de control
        BTNRestartGame = findViewById(R.id.BTNRestartGame)
        BTNShuffle = findViewById(R.id.BTNShuffle)

        // Tablero 4x4 (16 botones)
        BTNboardButtons = arrayOf(
            findViewById(R.id.BTN00),
            findViewById(R.id.BTN01),
            findViewById(R.id.BTN02),
            findViewById(R.id.BTN03),
            findViewById(R.id.BTN10),
            findViewById(R.id.BTN11),
            findViewById(R.id.BTN12),
            findViewById(R.id.BTN13),
            findViewById(R.id.BTN20),
            findViewById(R.id.BTN21),
            findViewById(R.id.BTN22),
            findViewById(R.id.BTN23),
            findViewById(R.id.BTN30),
            findViewById(R.id.BTN31),
            findViewById(R.id.BTN32),
            findViewById(R.id.BTN33)
        )

        // Reiniciar tablero
        BTNRestartGame.setOnClickListener {
            resetBoard()
        }

        // Desordenar tablero
        BTNShuffle.setOnClickListener {
            shuffleBoard()
        }

        // Inicia tablero en orden correcto
        resetBoard()
    }

    // Función reiniciar tablero (1–15 y el 0 al final)
    private fun resetBoard() {
        val values = (1..15).map { it.toString() } + "0"
        for ((index, btn) in BTNboardButtons.withIndex()) {
            btn.text = if (values[index] == "0") "" else values[index]
        }
    }

    // Función desordenar tablero
    private fun shuffleBoard() {
        val values = ((1..15).map { it.toString() } + "0").shuffled()
        for ((index, btn) in BTNboardButtons.withIndex()) {
            btn.text = if (values[index] == "0") "" else values[index]
        }
    }
}
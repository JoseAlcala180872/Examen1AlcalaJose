package alcala.jose.examen1_alcalajose

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnTraducir:Button=findViewById(R.id.btnTraducir)
        val btnConvertir:Button=findViewById(R.id.btnConvertir)
        val tvTraducirConvertir: TextView=findViewById(R.id.tvTraducirConvertir)
        val etPalabra:EditText=findViewById(R.id.etPalabra)
        val btnEjecutar:Button=findViewById(R.id.btnEjecutar)

        btnTraducir.setOnClickListener {
            tvTraducirConvertir.setText("Palabra a traducir")
            btnEjecutar.setText("Tradúceme!")
        }

        btnConvertir.setOnClickListener {
            tvTraducirConvertir.setText("Palabra a convertir")
            btnEjecutar.setText("Conviérteme!")
            val palabra=etPalabra.text.toString()
            val palabraReversa=palabra.reversed()



        }

    }
}
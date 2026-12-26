package com.example.restaurante_eva1

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import com.example.restaurante_eva1.modelo.CuentaMesa
import com.example.restaurante_eva1.modelo.ItemMenu
import com.example.restaurante_eva1.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {


    private val cuentaMesa = CuentaMesa(mesa = 1)
    private val pedidoPastel = ItemMesa(ItemMenu("Pastel de Choclo", 12000), 0)
    private val pedidoCazuela = ItemMesa(ItemMenu("Cazuela", 10000), 0)

    private val formatoPesos: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
            maximumFractionDigits = 0
        }
    private lateinit var txtSubtotalPastel: TextView
    private lateinit var txtSubtotalCazuela: TextView
    private lateinit var txtMontoComida: TextView
    private lateinit var txtMontoPropina: TextView
    private lateinit var txtMontoTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        cuentaMesa.agregarItem(pedidoPastel)
        cuentaMesa.agregarItem(pedidoCazuela)

        vincularVistas()
        configurarEventos()
        actualizarMontos()
    }
    private fun vincularVistas() {
        txtSubtotalPastel = findViewById(R.id.txtSubtotalPastel)
        txtSubtotalCazuela = findViewById(R.id.txtSubtotalCazuela)
        txtMontoComida = findViewById(R.id.txtMontoComida)
        txtMontoPropina = findViewById(R.id.txtMontoPropina)
        txtMontoTotal = findViewById(R.id.txtMontoTotal)
    }

    private fun configurarEventos() {
        escucharCantidad(findViewById(R.id.edtCantidadPastel), pedidoPastel)
        escucharCantidad(findViewById(R.id.edtCantidadCazuela), pedidoCazuela)

        val switchPropina = findViewById<Switch>(R.id.switchPropina)
        switchPropina.setOnCheckedChangeListener { _, estaActivado ->
            cuentaMesa.aceptaPropina = estaActivado
            actualizarMontos()
        }
    }

    private fun escucharCantidad(campoCantidad: EditText, pedido: ItemMesa) {
        campoCantidad.doOnTextChanged { texto, _, _, _ ->
            pedido.cantidad = texto.toString().toIntOrNull() ?: 0
            actualizarMontos()
        }
    }

    private fun actualizarMontos() {
        txtSubtotalPastel.text = formatoPesos.format(pedidoPastel.calcularSubtotal())
        txtSubtotalCazuela.text = formatoPesos.format(pedidoCazuela.calcularSubtotal())
        txtMontoComida.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())
        txtMontoPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())
        txtMontoTotal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
    }
}
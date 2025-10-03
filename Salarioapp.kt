import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtSalario = findViewById<EditText>(R.id.txtSalario)
        val lblInss = findViewById<TextView>(R.id.lblInss)
        val lblIr = findViewById<TextView>(R.id.lblIr)
        val lblDeducciones = findViewById<TextView>(R.id.lblDeducciones)
        val lblNeto = findViewById<TextView>(R.id.lblNeto)

        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val btnNuevo = findViewById<Button>(R.id.btnNuevo)
        val btnSalir = findViewById<Button>(R.id.btnSalir)

        btnCalcular.setOnClickListener {
            val nombre = txtNombre.text.toString().trim()
            val salarioStr = txtSalario.text.toString().trim()

            if (nombre.isEmpty()) {
                Toast.makeText(this, "Ingrese el nombre completo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val salario = salarioStr.toDoubleOrNull()
            if (salario == null || salario <= 0) {
                Toast.makeText(this, "Ingrese un salario válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val inss = salario * 0.07
            val baseIr = salario - inss
            val ir = baseIr * 0.15
            val totalDeducciones = inss + ir
            val neto = salario - totalDeducciones

            lblInss.text = "INSS: C$ %.2f".format(inss)
            lblIr.text = "IR: C$ %.2f".format(ir)
            lblDeducciones.text = "Total deducciones: C$ %.2f".format(totalDeducciones)
            lblNeto.text = "Salario neto: C$ %.2f".format(neto)
        }

        btnNuevo.setOnClickListener {
            txtNombre.text.clear()
            txtSalario.text.clear()
            lblInss.text = "INSS: "
            lblIr.text = "IR: "
            lblDeducciones.text = "Total deducciones: "
            lblNeto.text = "Salario neto: "
        }

        btnSalir.setOnClickListener {
            finish()
        }
    }
}
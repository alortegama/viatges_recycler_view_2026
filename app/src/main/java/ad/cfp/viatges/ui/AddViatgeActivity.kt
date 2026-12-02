package ad.cfp.viatges.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ad.cfp.viatges.R
import ad.cfp.viatges.Viatge
import ad.cfp.viatges.databinding.ActivityAddViatgeBinding
import android.content.Intent

class AddViatgeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddViatgeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddViatgeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val id = intent.getIntExtra("id", -1)
        if (id == -1) {
            finish()
            return
        }
        binding.guardar.setOnClickListener {
            val destinacio = binding.tilDestinacio.editText!!.text.toString()
            val dataSortida = binding.tilDataSortida.editText!!.text.toString()
            val dataTornada = binding.tilDataTornada.editText!!.text.toString()
            val preu = binding.tilPreu.editText!!.text.toString().toDouble()
            val imatge = binding.tilImatge.editText!!.text.toString()
            val preferit = binding.preferit.isChecked

            val viatge = Viatge(
                0,
                destinacio,
                dataSortida,
                dataTornada,
                preu,
                imatge,
                preferit
            )

            val resultat = Intent()
            resultat.putExtra("viatge", viatge)
            setResult(RESULT_OK, resultat)
            finish()

        }
    }
}
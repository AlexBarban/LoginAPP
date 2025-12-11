package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.View.INVISIBLE
import android.view.View.VISIBLE
import android.widget.AdapterView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        acciones();

    }
    //QUIERO ESCUCHAR UN CAMBIO DE SELECCIÓN

    private fun acciones() {
        binding.botonLogin.setOnClickListener {
            // analiza cada uno de los datos de la interfac
            // lo voy a ir guardando en variables
            val mail = binding.editMail.text.toString()
            val pass = binding.editPass.text.toString()
            val recordar = binding.checkRecordar.isChecked
            val plataforma = binding.spinnerPlataforma.selectedItem.toString()

            if (mail.isEmpty() || pass.isEmpty()) { //  ESTA VACIO? ME DAS EL AVISO
                Snackbar.make(
                    it, "Datos vacíos, por favor " +
                            "rellena los campos", Snackbar.LENGTH_SHORT
                )
                    .show()
            } else { // voy a sacar los datos de la plataforma y si esta seleccionado A POSTERIORI
                Log.v("test", "la plataforma es $plataforma")
                Log.v("test", "esta seleccionado  $recordar")
                Log.v("test", "Mail $mail")
                Log.v("test", "Pass $pass")
                if (pass.equals("asd", true)) {

                    //COMO IR DE UNA PANTALLA A OTRA, CREANDO EL INTENT PRIMERO
                    val intent = Intent(this, SecondActivity::class.java)
                    startActivity(intent)

                    // SI ESTAS DOS COSAS SE CUMPLEN VAMOS A PASASR DE PANTALLA
                    // VAMOS A SecondActivity

                    intent.putExtra("mail",binding.editMail.text.toString())
                    startActivity(intent)

                    // PODRÍA PASAR LOS PUTEXTRA QUE QUIERA (EL PERFIL SUELE SER, NOMBRE, ETC.)

                }
            }
            binding.spinnerPlataforma.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {

                    // CUANDO SE CAMBIA LA SELECCIÓN
                    override fun onItemSelected(
                        parent: AdapterView<*>?,  //SPINNER, LO QUE HA PROVOCADO MI EVENTO
                        view: View?,  // LA VISTA QUE HA PROVOCADO EL EVENTO
                        position: Int,  //POSICIÓN QUE HAS PULSADO
                        id: Long      //IDENTIFICADOR DE CADA POSICIÓN
                    ) {
                        //antes del when vente a los 3 botones y los desactivamos

                        binding.botonGit.visibility = INVISIBLE
                        binding.botonAdri.visibility = INVISIBLE
                        binding.botonfacebook.visibility = INVISIBLE

                        when (position) {
                            0 -> {
                                binding.botonfacebook.visibility = VISIBLE
                            }

                            1 -> {
                                binding.botonAdri.visibility = VISIBLE
                            }

                            2 -> {
                                binding.botonGit.visibility = VISIBLE
                            }

                        }
                    }

                    // CUANDO SE DESPLIEGA EL SPINNER PERO NO SE CAMBIA LA SELECCIÓN
                    override fun onNothingSelected(parent: AdapterView<*>?) {
                        TODO("Not yet implemented")
                    }

                }
        }
    }
}
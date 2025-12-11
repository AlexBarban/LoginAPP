package com.example.loginapp

import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loginapp.adapters.ProductoAdapters
import com.example.loginapp.databinding.ActivitySecondBinding
import com.example.loginapp.model.Producto
import com.example.loginapp.ui.dialog.DialogoAyuda

class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding
    lateinit var adapter: ProductoAdapters
    lateinit var lista: ArrayList<Producto>

    //Me creo una variable para cuando queira recuperar ese dato:
    var mail:String?=null   //En nuestra app no tiene mucho sentido ya que te tienes que logear

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        instancias()
        recuperarDatos()
        asociarDatos()
        }

    private fun instancias(){    // inicializo la lista
        lista = arrayListOf( Producto("Pizza","Italiana",R.drawable.pizza),
            Producto ("Hamburguesa","Americana",R.drawable.hamburguesa),
            Producto ("Nachos","Americana",R.drawable.hamburguesa),
            Producto ("Nachos","Americana",R.drawable.hamburguesa),
            Producto ("Sushi","Japonesa",R.drawable.pizza),
            Producto ("Sushi","Japonesa",R.drawable.pizza),
            Producto ("Ramen","Japonesa"),
            Producto ("Paella","Española"))
            Producto ("Tortilla de patatas","Española")
        adapter = ProductoAdapters(lista)  //Como asocio los datos? así
    }
    private fun asociarDatos(){
        binding.listaProductos.adapter = adapter

        if(resources.configuration.orientation ==1){
            binding.listaProductos.layoutManager = LinearLayoutManager (applicationContext,
                LinearLayoutManager.VERTICAL, false)
        }else{
            binding.listaProductos.layoutManager = GridLayoutManager (applicationContext,2)
        }

        /* Tengo que también decirle como se muestran los productos:
        -> Linear (Horizontal / vertical)
        -> Grid (Horizontal / Vertical)
        -> Staggered (Horizontal / Vertical)  */

        //LINEAR:
        /*binding.listaProductos.layoutManager = LinearLayoutManager (applicationContext,
            LinearLayoutManager.VERTICAL, false) */

        // GRID:


    }



    // ¿CÓMO RECUPERO LOS DATOS? PARA TENERLO ORGANIZADO ME CREO UN MÉTODO:
    private fun recuperarDatos(){
        //TODA PANTALLA TIENE UN ATRIBUTO DE FORMA OBLIGATORIA, TIENE QUE EXISTIR SI O SI
        mail=intent.getStringExtra("mail")!!
        /*lo cojo del MainActiviti: intent.putExtra ("mail",binding.editMail.text.toString()) startActivity(intent)*/
        binding.textoCorreo.text = mail

        //¿QUIÉN TIENE EL DATO? EL INTENT!!!

    }


    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.item_ayuda ->{
                val dialogo = DialogoAyuda()
                dialogo.show(supportFragmentManager,null) //Para sacar hacia arriba la que toque
            }
            R.id.item_cerrar ->{
                Log.v("menu","has pulsado salir")
                finish()
            }
        }
        return true
    }

    }

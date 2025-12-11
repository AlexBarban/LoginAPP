package com.example.loginapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.loginapp.databinding.ItemProductoBinding
import com.example.loginapp.model.Producto
import com.google.android.material.snackbar.Snackbar

// 1) Es una clase, por lo tanto extiendo de RecyclerView.Adapter
// 3) Pon el Holder (la clase anidada) dentro del tipado
// 4)Implementa todos los métodos no implementados (al ser una clase abstracta tiene métodos no implementados)


class ProductoAdapters (var listaDatos: ArrayList<Producto>): RecyclerView.Adapter <ProductoAdapters.MyHolder>() {

    // 2) Creo la clase anidada que extiende de ViewHolder

    inner class MyHolder (var binding: ItemProductoBinding): RecyclerView.ViewHolder(binding.root)

    // Se encarga de crear el Holder:

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHolder {
        return MyHolder(ItemProductoBinding.inflate
            (LayoutInflater.from(parent.context),parent,false))

    }

    // Se encarga de pintar cada fila:

    override fun onBindViewHolder(    //El solo va a llamar a este método tantas filas como este randerizando
        holder: MyHolder,
        position: Int
    ) {
        val producto = listaDatos [position]
        holder.binding.imagenFila.setImageResource(producto.icono)
        holder.binding.textoFila.setText(producto.nombre)
        holder.binding.imagenFila.setOnClickListener { Snackbar.make(
            holder.binding.root,   // Cuando pulse quiero que aparezca
            "El tipo de comida es ${producto.tipo}",    //este texto
            Snackbar.LENGTH_SHORT).show() }         // mostrado pequeño

    holder.binding.textoFila.setOnClickListener { Snackbar.make(
            holder.binding.root,
            "El nombre de la comida es ${producto.nombre}",
            Snackbar.LENGTH_SHORT).show() }

    }

    //Se encarga de indicar cual es el número de filas que tengo que pintar en total
    override fun getItemCount(): Int {
        return listaDatos.size
    }






}
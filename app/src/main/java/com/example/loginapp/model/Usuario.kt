package com.example.loginapp.model

import java.io.Serializable

class Usuario (var nombre:String, var apellido:String, var edad: Int,
               var correo:String, var localizacion: String): Serializable


// Sergializar: Pasar un dato complejo "troceado" para luego juntarlos
// Parcelable: si el objeto es muy muy complejo (Arraylist, etc)
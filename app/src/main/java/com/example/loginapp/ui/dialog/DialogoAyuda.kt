package com.example.loginapp.ui.dialog

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DialogoAyuda : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        // 1-> Crea un builder
        val builder: AlertDialog.Builder = AlertDialog.Builder (requireContext())

        // 3-> Configura como queres que se comporte el cuadro
        // Se puede poner un título:
        builder.setTitle ("Dialogo de ayuda")
        // Se puede poner un contenido o una lista:
        //builder.setMessage("Esta app ha sido realizada para la asignatura de PMDM")
        val opciones = arrayOf("Opción 1", "Opción 2", "Opción 3")
        /*builder.setItems (opciones, DialogInterface.OnClickListener{view,pos -> })

        builder.setSingleChoiceItems(opciones, -1,
            DialogInterface.OnClickListener {view, pos ->})

         */

        builder.setMultiChoiceItems(opciones,null,
            DialogInterface.OnMultiChoiceClickListener{view, pos, checked -> })

        // Poner los bonotes. Solo puede haber 3; botón neutral, botón negativo y botón positivo:
        builder.setPositiveButton("OK", DialogInterface.OnClickListener{view,pos -> })
        builder.setNegativeButton ("NO",DialogInterface.OnClickListener{view,pos -> })
        builder.setNeutralButton ("CANCELAR",DialogInterface.OnClickListener{view,pos -> })

        //PONER UNA VISTA
        // Si quiero poner un botón específico diferente al "por defecto" le pongo una vista.

        // 2-> Lo retornamos, crea el cuadro de diálogo, lo llamamos
        return builder.create()
    }


}
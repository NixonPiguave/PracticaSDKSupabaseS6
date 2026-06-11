package com.example.practicasdksupabase.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.practicasdksupabase.R
import com.example.practicasdksupabase.models.Alumno

class AlumnoAdapter(
    context: Context,
    alumnos: List<Alumno>
) : ArrayAdapter<Alumno>(context, 0, alumnos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_alumno, parent, false)

        val alumno = getItem(position)!!

        val imgFoto = view.findViewById<ImageView>(R.id.imgFotoAlumno)
        val txtNombres = view.findViewById<TextView>(R.id.txtNombresAlumno)
        val txtCorreo = view.findViewById<TextView>(R.id.txtCorreoAlumno)
        val txtTelefono = view.findViewById<TextView>(R.id.txtTelefonoAlumno)

        txtNombres.text = alumno.nombres.uppercase()
        txtCorreo.text = alumno.correo
        txtTelefono.text = alumno.telefono

        Glide.with(context)
            .load("https://sga.uteq.edu.ec${alumno.foto}")
            .circleCrop()
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(imgFoto)

        return view
    }
}

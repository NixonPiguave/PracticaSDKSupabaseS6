package com.example.practicasdksupabase

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practicasdksupabase.adapters.AlumnoAdapter
import com.example.practicasdksupabase.models.Alumno
import com.example.practicasdksupabase.models.Materia
import com.example.practicasdksupabase.services.SupabaseErrorHandler
import com.example.practicasdksupabase.services.SupabaseManager
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class maincontenedor : AppCompatActivity() {

    private lateinit var spinnerSemestre: Spinner
    private lateinit var spinnerMateria: Spinner
    private lateinit var listViewAlumnos: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_maincontenedor)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        spinnerSemestre = findViewById(R.id.spinnerSemestre)
        spinnerMateria = findViewById(R.id.spinnerMateria)
        listViewAlumnos = findViewById(R.id.listViewAlumnos)

        val semestreAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.niveles,
            android.R.layout.simple_spinner_item
        )
        semestreAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSemestre.adapter = semestreAdapter
        spinnerSemestre.setSelection(5)

        spinnerSemestre.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                cargarMaterias(position + 1)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        cargarMaterias(6)
        cargarAlumnos()
    }

    private fun cargarMaterias(nivel: Int) {
        lifecycleScope.launch {
            val lstMaterias = ArrayList<String>()
            try {
                val listaMaterias = SupabaseManager.client
                    .from("materias")
                    .select {
                        filter {
                            eq("nivel", nivel)
                        }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()

                for (materia in listaMaterias) {
                    lstMaterias.add(materia.nombre ?: "")
                }
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@maincontenedor, e)
                lstMaterias.clear()
            } finally {
                val adapter = ArrayAdapter(
                    this@maincontenedor,
                    android.R.layout.simple_spinner_item,
                    lstMaterias
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinnerMateria.adapter = adapter
            }
        }
    }

    private fun cargarAlumnos() {
        lifecycleScope.launch {
            val listaAlumnos = ArrayList<Alumno>()
            try {
                val alumnos = SupabaseManager.client
                    .from("alumnos")
                    .select {
                        order("nombres", Order.ASCENDING)
                    }
                    .decodeList<Alumno>()

                listaAlumnos.addAll(alumnos)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@maincontenedor, e)
                listaAlumnos.clear()
            } finally {
                listViewAlumnos.adapter = AlumnoAdapter(this@maincontenedor, listaAlumnos)
            }
        }
    }
}

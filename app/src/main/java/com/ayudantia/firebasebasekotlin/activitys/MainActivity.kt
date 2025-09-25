package com.ayudantia.firebasebasekotlin.activitys

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.ayudantia.firebasebasekotlin.R
import com.ayudantia.firebasebasekotlin.adapter.PersonaAdapter
import com.ayudantia.firebasebasekotlin.databinding.ActivityMainBinding
import com.ayudantia.firebasebasekotlin.model.Persona
import com.ayudantia.firebasebasekotlin.viewmodel.PersonaViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PersonaAdapter
    private lateinit var viewModel: PersonaViewModel

    var personaEdit= Persona()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel= ViewModelProvider(this)[PersonaViewModel::class.java]
        viewModel.listaPersonas.observe(this){ personas->
            setupRecyclerView(personas)
        }
        binding.btnCrear.setOnClickListener {
            val persona= Persona(
                nombre = binding.etNombre.text.toString(),
                apellido = binding.etApellido.text.toString()
            )
            viewModel.agregarPersonas(persona)
            binding.etNombre.setText("")
            binding.etApellido.setText("")
        }
        binding.btnActualizar.setOnClickListener {
            personaEdit.nombre=binding.etNombre.text.toString()
            personaEdit.apellido=binding.etApellido.text.toString()

            viewModel.actualizarPersona(personaEdit)

            adapter.notifyDataSetChanged()
            binding.etNombre.setText("")
            binding.etApellido.setText("")
        }
    }

    fun setupRecyclerView(listaPersonas: List<Persona>){
        adapter= PersonaAdapter(listaPersonas, ::borrarPersona, ::actulizarPersona)


    }
    fun borrarPersona(id:String){
        viewModel.borrarPersona(id)
    }
    fun actulizarPersona(persona: Persona){
        personaEdit=persona
        binding.etNombre.setText(personaEdit.nombre)
        binding.etApellido.setText(personaEdit.apellido)
    }
}
package br.unisanta.tp03

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.tp03.models.Filme
import br.unisanta.tp03.models.FilmeAdapter

class FilmeActivity : AppCompatActivity() {

    private lateinit var adapter: FilmeAdapter
    private lateinit var filmes: MutableList<Filme>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filme)

        filmes = mutableListOf()
        adapter = FilmeAdapter(filmes)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerFilmes)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val edtTitulo = findViewById<EditText>(R.id.edtTituloFilme)
        val edtDiretor = findViewById<EditText>(R.id.edtDiretorFilme)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionarFilme)

        btnAdicionar.setOnClickListener {
            val titulo = edtTitulo.text.toString()
            val diretor = edtDiretor.text.toString()
            if (titulo.isNotEmpty() && diretor.isNotEmpty()) {
                adapter.addFilme(Filme(titulo, diretor))
                edtTitulo.text.clear()
                edtDiretor.text.clear()
            }
        }
    }
}
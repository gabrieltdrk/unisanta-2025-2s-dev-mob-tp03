package br.unisanta.tp03

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.tp03.models.Tarefa
import br.unisanta.tp03.models.TarefaAdapter

class TarefaActivity : AppCompatActivity() {

    private lateinit var adapter: TarefaAdapter
    private lateinit var tarefas: MutableList<Tarefa>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tarefa)

        tarefas = mutableListOf()
        adapter = TarefaAdapter(tarefas)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerTarefas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val edtNome = findViewById<EditText>(R.id.edtNomeTarefa)
        val edtDescricao = findViewById<EditText>(R.id.edtDescricaoTarefa)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionarTarefa)

        btnAdicionar.setOnClickListener {
            val nome = edtNome.text.toString()
            val descricao = edtDescricao.text.toString()
            if (nome.isNotEmpty() && descricao.isNotEmpty()) {
                adapter.addTarefa(Tarefa(nome, descricao))
                edtNome.text.clear()
                edtDescricao.text.clear()
            }
        }
    }
}
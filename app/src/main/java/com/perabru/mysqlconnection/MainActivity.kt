package com.perabru.mysqlconnection

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var edtId: EditText
    private lateinit var edtNome: EditText
    private lateinit var edtCurso: EditText

    private lateinit var btnSalvar: Button
    private lateinit var btnBuscar: Button
    private lateinit var btnAtualizar: Button
    private lateinit var btnDeletar: Button

    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtId = findViewById(R.id.edtId)
        edtNome = findViewById(R.id.edtNome)
        edtCurso = findViewById(R.id.edtCurso)

        btnSalvar = findViewById(R.id.btnSalvar)
        btnBuscar = findViewById(R.id.btnBuscar)
        btnAtualizar = findViewById(R.id.btnAtualizar)
        btnDeletar = findViewById(R.id.btnDeletar)

        txtResultado = findViewById(R.id.txtResultado)

        btnSalvar.setOnClickListener {
            salvarAluno()
        }

        btnBuscar.setOnClickListener {
            listarAlunos()
        }

        btnAtualizar.setOnClickListener {
            atualizarAluno()
        }

        btnDeletar.setOnClickListener {
            deletarAluno()
        }
    }

    private fun salvarAluno() {
        val nome = edtNome.text.toString().trim()
        val curso = edtCurso.text.toString().trim()

        if (nome.isEmpty() || curso.isEmpty()) {
            Toast.makeText(this, "Preencha nome e curso", Toast.LENGTH_SHORT).show()
            return
        }

        val call = RetrofitClient.api.inserir(nome, curso)

        call.enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Aluno salvo com sucesso", Toast.LENGTH_SHORT).show()
                    limparCampos()
                    listarAlunos()
                } else {
                    Toast.makeText(this@MainActivity, "Erro ao salvar", Toast.LENGTH_SHORT).show()
                    Log.e("API", "Erro ao salvar: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Falha: ${t.message}", Toast.LENGTH_SHORT).show()
                Log.e("API", "Falha no salvar: ${t.message}")
            }
        })
    }

    private fun listarAlunos() {
        val call = RetrofitClient.api.listar()

        call.enqueue(object : Callback<List<Aluno>> {
            override fun onResponse(call: Call<List<Aluno>>, response: Response<List<Aluno>>) {
                if (response.isSuccessful) {
                    val lista = response.body()

                    if (lista != null && lista.isNotEmpty()) {
                        var texto = ""

                        for (aluno in lista) {
                            texto += "ID: ${aluno.id}\n"
                            texto += "Nome: ${aluno.nome}\n"
                            texto += "Curso: ${aluno.curso}\n"
                            texto += "--------------------------\n"
                        }

                        txtResultado.text = texto
                    } else {
                        txtResultado.text = "Nenhum aluno encontrado"
                    }
                } else {
                    txtResultado.text = "Erro ao buscar dados"
                    Log.e("API", "Erro ao listar: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Aluno>>, t: Throwable) {
                txtResultado.text = "Falha: ${t.message}"
                Log.e("API", "Falha no listar: ${t.message}")
            }
        })
    }

    private fun atualizarAluno() {
        val idTexto = edtId.text.toString().trim()
        val nome = edtNome.text.toString().trim()
        val curso = edtCurso.text.toString().trim()

        if (idTexto.isEmpty() || nome.isEmpty() || curso.isEmpty()) {
            Toast.makeText(this, "Preencha ID, nome e curso", Toast.LENGTH_SHORT).show()
            return
        }

        val id = idTexto.toInt()

        val call = RetrofitClient.api.atualizar(id, nome, curso)

        call.enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Aluno atualizado com sucesso", Toast.LENGTH_SHORT).show()
                    limparCampos()
                    listarAlunos()
                } else {
                    Toast.makeText(this@MainActivity, "Erro ao atualizar", Toast.LENGTH_SHORT).show()
                    Log.e("API", "Erro ao atualizar: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Falha: ${t.message}", Toast.LENGTH_SHORT).show()
                Log.e("API", "Falha no atualizar: ${t.message}")
            }
        })
    }

    private fun deletarAluno() {
        val idTexto = edtId.text.toString().trim()

        if (idTexto.isEmpty()) {
            Toast.makeText(this, "Informe o ID para deletar", Toast.LENGTH_SHORT).show()
            return
        }

        val id = idTexto.toInt()

        val call = RetrofitClient.api.deletar(id)

        call.enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Aluno deletado com sucesso", Toast.LENGTH_SHORT).show()
                    limparCampos()
                    listarAlunos()
                } else {
                    Toast.makeText(this@MainActivity, "Erro ao deletar", Toast.LENGTH_SHORT).show()
                    Log.e("API", "Erro ao deletar: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Falha: ${t.message}", Toast.LENGTH_SHORT).show()
                Log.e("API", "Falha no deletar: ${t.message}")
            }
        })
    }

    private fun limparCampos() {
        edtId.text.clear()
        edtNome.text.clear()
        edtCurso.text.clear()
    }
}
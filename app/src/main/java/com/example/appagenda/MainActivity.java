package com.example.appagenda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edNome;
    private EditText edCpf;
    private EditText edTelefone;
    private PessoaDAO dao;
    private Pessoa pessoa = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edNome = findViewById(R.id.edNome);
        edCpf = findViewById(R.id.edCpf);
        edTelefone = findViewById(R.id.edTelefone);
        dao = new PessoaDAO(this);

        Intent intent = getIntent();

        if (intent.hasExtra("pessoa")) {
            pessoa = (Pessoa) intent.getSerializableExtra("pessoa");
            edNome.setText(pessoa.getNome());
            edCpf.setText(pessoa.getCpf());
            edTelefone.setText(pessoa.getTelefone());
        }
    }

    public void salvar(View view) {
        String nome = edNome.getText().toString().trim();
        String cpf = edCpf.getText().toString().trim();
        String telefone = edTelefone.getText().toString().trim();

        if (nome.isEmpty() || cpf.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_LONG).show();
            return;
        }

        if (pessoa == null) {
            Pessoa novaPessoa = new Pessoa();
            novaPessoa.setNome(nome);
            novaPessoa.setCpf(cpf);
            novaPessoa.setTelefone(telefone);

            long id = dao.inserir(novaPessoa);

            Toast.makeText(this, "Pessoa salva no ID: " + id, Toast.LENGTH_LONG).show();
        } else {
            pessoa.setNome(nome);
            pessoa.setCpf(cpf);
            pessoa.setTelefone(telefone);

            dao.atualizar(pessoa);

            Toast.makeText(this, "Cadastro atualizado", Toast.LENGTH_LONG).show();
        }

        finish();
    }
}

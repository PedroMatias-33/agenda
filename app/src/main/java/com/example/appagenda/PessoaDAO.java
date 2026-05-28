package com.example.appagenda;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {

    private Conexao conexao;
    private SQLiteDatabase banco;

    public PessoaDAO(Context context) {
        conexao = new Conexao(context);
        banco = conexao.getWritableDatabase();
    }

    public long inserir(Pessoa pessoa) {
        ContentValues values = new ContentValues();
        values.put("nome", pessoa.getNome());
        values.put("cpf", pessoa.getCpf());
        values.put("telefone", pessoa.getTelefone());

        return banco.insert("pessoa", null, values);
    }

    public List<Pessoa> obterTodos() {
        List<Pessoa> pessoas = new ArrayList<>();

        Cursor cursor = banco.query("pessoa",
                new String[]{"id", "nome", "cpf", "telefone"},
                null, null, null, null, "nome ASC");

        while (cursor.moveToNext()) {
            Pessoa pessoa = new Pessoa();
            pessoa.setId(cursor.getInt(0));
            pessoa.setNome(cursor.getString(1));
            pessoa.setCpf(cursor.getString(2));
            pessoa.setTelefone(cursor.getString(3));
            pessoas.add(pessoa);
        }

        cursor.close();
        return pessoas;
    }

    public void atualizar(Pessoa pessoa) {
        ContentValues values = new ContentValues();
        values.put("nome", pessoa.getNome());
        values.put("cpf", pessoa.getCpf());
        values.put("telefone", pessoa.getTelefone());

        banco.update("pessoa", values, "id = ?",
                new String[]{pessoa.getId().toString()});
    }

    public void excluir(Pessoa pessoa) {
        banco.delete("pessoa", "id = ?",
                new String[]{pessoa.getId().toString()});
    }
}

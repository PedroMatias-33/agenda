package com.example.appagenda;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import java.util.ArrayList;
import java.util.List;

public class ListarPessoasActivity extends AppCompatActivity {

    private ListView listView;
    private PessoaDAO dao;
    private List<Pessoa> pessoas;
    private List<Pessoa> pessoasFiltradas = new ArrayList<>();
    private ArrayAdapter<Pessoa> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar_pessoas);

        setTitle("App Agenda");

        listView = findViewById(R.id.lvPessoas);
        dao = new PessoaDAO(this);

        carregarLista();

        registerForContextMenu(listView);
    }

    private void carregarLista() {
        pessoas = dao.obterTodos();

        pessoasFiltradas.clear();
        pessoasFiltradas.addAll(pessoas);

        adaptador = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                pessoasFiltradas);

        listView.setAdapter(adaptador);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_principal, menu);

        MenuItem searchItem = menu.findItem(R.id.app_bar_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        searchView.setQueryHint("Pesquisar nome");

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                procuraPessoa(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String novoTexto) {
                procuraPessoa(novoTexto);
                return true;
            }
        });

        return true;
    }

    public void procuraPessoa(String nome) {
        pessoasFiltradas.clear();

        for (Pessoa p : pessoas) {
            if (p.getNome().toLowerCase().contains(nome.toLowerCase())) {
                pessoasFiltradas.add(p);
            }
        }

        adaptador.notifyDataSetChanged();
    }

    public void cadastrar(MenuItem item) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_contexto, menu);
    }

    public void excluir(MenuItem item) {
        AdapterView.AdapterContextMenuInfo menuInfo =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        final Pessoa pessoaExcluir = pessoasFiltradas.get(menuInfo.position);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Excluir cadastro")
                .setMessage("Deseja excluir " + pessoaExcluir.getNome() + "?")
                .setNegativeButton("Não", null)
                .setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int which) {
                        dao.excluir(pessoaExcluir);
                        carregarLista();
                    }
                }).create();

        dialog.show();
    }

    public void atualizar(MenuItem item) {
        AdapterView.AdapterContextMenuInfo menuInfo =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        Pessoa pessoaAtualizar = pessoasFiltradas.get(menuInfo.position);

        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("pessoa", pessoaAtualizar);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }
}

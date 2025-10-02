package com.example.teste.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.teste.R;
import com.example.teste.adapter.PedidoAdapter;
import com.example.teste.db.AppDatabase;
import com.example.teste.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int REQ_DETALHES = 1;
    private RecyclerView recyclerView;
    private PedidoAdapter adapter;
    private AppDatabase db;
    private List<Pedido> listaPedidos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "pedidos-db")
                .allowMainThreadQueries()
                .build();

        recyclerView = findViewById(R.id.recyclerPedidos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        carregarListaPedidos();

        EditText filtro = findViewById(R.id.etFiltro);
        filtro.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrar(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Botão novo pedido
        Button btnNovo = findViewById(R.id.btnNovoPedido);
        btnNovo.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, DetalhesActivity.class);
            startActivityForResult(i, REQ_DETALHES);
        });
    }

    private void carregarListaPedidos() {
        listaPedidos = db.pedidoDao().getAll();
        adapter = new PedidoAdapter(listaPedidos, this);
        recyclerView.setAdapter(adapter);
    }

    private void filtrar(String texto) {
        List<Pedido> filtrados = new ArrayList<>();
        for (Pedido p : listaPedidos) {
            if (p.nomeCliente.toLowerCase().contains(texto.toLowerCase())) {
                filtrados.add(p);
            }
        }
        adapter = new PedidoAdapter(filtrados, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_DETALHES && resultCode == RESULT_OK) {
            carregarListaPedidos();
        }
    }
}
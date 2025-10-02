package com.example.teste.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.teste.R;
import com.example.teste.db.AppDatabase;
import com.example.teste.model.Pedido;

import java.util.Arrays;

public class DetalhesActivity extends AppCompatActivity {
    private Pedido pedido;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "pedidos-db")
                .allowMainThreadQueries()
                .build();

        pedido = (Pedido) getIntent().getSerializableExtra("pedido");
        if (pedido == null) {
            pedido = new Pedido();
        }

        EditText campoNome = findViewById(R.id.etNomeCliente);
        EditText campoData = findViewById(R.id.etDataEntrega);
        Spinner campoStatus = findViewById(R.id.spStatus);
        Button botaoSalvar = findViewById(R.id.btnSalvar);

        // opções do spinner
        String[] opcoes = {"Pendente", "Entregue", "Cancelado"};
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, opcoes);
        campoStatus.setAdapter(adapterSpinner);

        // preencher campos se for edição
        if (pedido.id != 0) {
            campoNome.setText(pedido.nomeCliente);
            campoData.setText(pedido.dataEntrega);

            int pos = Arrays.asList(opcoes).indexOf(pedido.status);
            if (pos >= 0) campoStatus.setSelection(pos);
        }

        botaoSalvar.setOnClickListener(v -> {
            pedido.nomeCliente = campoNome.getText().toString();
            pedido.dataEntrega = campoData.getText().toString();
            pedido.status = campoStatus.getSelectedItem().toString();

            if (pedido.id == 0) {
                db.pedidoDao().insert(pedido);
            } else {
                db.pedidoDao().update(pedido);
            }

            setResult(RESULT_OK);
            finish();
        });
    }
}
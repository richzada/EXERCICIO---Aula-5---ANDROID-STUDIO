package com.example.exercicio_aula05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private ClienteDao dao;
    private ClienteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        dao = new ClienteDao(this);

        EditText etNome = findViewById(R.id.etNome);
        EditText etTelefone = findViewById(R.id.etTelefone);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        RecyclerView rvClientes = findViewById(R.id.rvClientes);

        rvClientes.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar());
        rvClientes.setAdapter(adapter);

        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText().toString();
            String tel = etTelefone.getText().toString();

            try{
                ClienteValidador.validar(nome,tel);
                dao.adicionar(nome, tel);
                adapter.atualizar(dao.listar());
                etNome.setText("");
                etTelefone.setText("");

                Toast.makeText(this, "Cliente salvo com sucesso!", Toast.LENGTH_SHORT).show();

            } catch (DadosInvalidosExcepetion e){
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });


    }
}
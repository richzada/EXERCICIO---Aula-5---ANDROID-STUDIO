package com.example.exercicio_aula05;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ClienteDao {

    private final DbHelper helper;

    public ClienteDao(Context context){
        helper = new DbHelper(context);
    }

    public void adicionar(String nome, String telefone){
        ContentValues valores = new ContentValues();
        valores.put("nome", nome);
        valores.put("telefone", telefone);

        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("cliente", null, valores);
        db.close();
    }

    public List<Cliente> listar(){
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT id, nome, telefone FROM cliente ORDER BY nome", null);

        while (c.moveToNext()) {
            int id = c.getInt(0);
            String nome = c.getString(1);
            String tel = c.getString(2);
            lista.add(new Cliente(id, nome, tel));
        }

        c.close();
        db.close();
        return lista;
    }
}

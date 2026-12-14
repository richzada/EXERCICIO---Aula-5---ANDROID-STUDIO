package com.example.exercicio_aula05;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteHolder> {

    private final List<Cliente> dados = new ArrayList<>();

    public ClienteAdapter(List<Cliente> iniciais){
        if(iniciais != null){
            dados.addAll(iniciais);
        }
    }

    @NonNull
    @Override
    public ClienteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ClienteHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteHolder holder, int position){
        Cliente cliente = dados.get(position);
        holder.tvNome.setText(cliente.getNome());
        holder.tvTelefone.setText(cliente.getTelefone());
    }

    @Override
    public int getItemCount(){
        return dados.size();
    }

    public void atualizar(List<Cliente> novos){
        dados.clear();
        if(novos != null){
            dados.addAll(novos);
        }

        notifyDataSetChanged();
    }

    static class ClienteHolder extends RecyclerView.ViewHolder{
        final TextView tvNome;
        final TextView tvTelefone;

        public ClienteHolder(@NonNull View itemView){
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
        }
    }

}

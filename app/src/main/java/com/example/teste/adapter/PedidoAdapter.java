package com.example.teste.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.teste.R;
import com.example.teste.model.Pedido;
import com.example.teste.ui.DetalhesActivity;
import com.example.teste.ui.MainActivity;

import java.util.List;

public class PedidoAdapter extends RecyclerView.Adapter<PedidoAdapter.ViewHolder> {
    private List<Pedido> pedidos;
    private Context context;

    public PedidoAdapter(List<Pedido> pedidos, Context context) {
        this.pedidos = pedidos;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_pedido, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pedido p = pedidos.get(position);
        holder.tvId.setText("ID: " + p.id);
        holder.tvNome.setText("Cliente: " + p.nomeCliente);
        holder.tvData.setText("Entrega: " + p.dataEntrega);
        holder.tvStatus.setText("Status: " + p.status);


        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, DetalhesActivity.class);
            i.putExtra("pedido", p);

            if (context instanceof MainActivity) {
                ((MainActivity) context).startActivityForResult(i, 1);
            } else {
                context.startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return pedidos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvNome, tvData, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvId);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvData = itemView.findViewById(R.id.tvData);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
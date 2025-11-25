package com.example.examenapi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;



public class EmpresaAdapter extends RecyclerView.Adapter<EmpresaAdapter.EmpresaViewHolder> {
    private List<Empresa> listaEmpresas;
    private OnItemActionListener listener;
    private Context context;
    public interface OnItemActionListener {
        void onItemClick(Empresa item, int position);
    }

    public EmpresaAdapter(Context context, List<Empresa> listaEmpresas) {
        this.context = context;
        this.listaEmpresas = listaEmpresas;
    }

    public void setOnItemActionListener(OnItemActionListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public EmpresaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.empresa_item, parent, false);
        return new EmpresaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmpresaViewHolder holder, int position) {
        Empresa empresa = listaEmpresas.get(position);
        holder.txtEmpresa.setText(empresa.getNombre());
        holder.txtTelefono.setText("Tel: " + empresa.getTelefono());
        holder.txtAbreviatura.setText(empresa.getAbreviatura());
        holder.txtDomicilio.setText(empresa.getDomicilio());
        holder.txtId.setText("ID: " + empresa.getId());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(empresa, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return listaEmpresas.size();
    }

    public static class EmpresaViewHolder extends RecyclerView.ViewHolder {

        TextView txtEmpresa, txtTelefono, txtAbreviatura, txtDomicilio, txtId;
        public EmpresaViewHolder(@NonNull View itemView) {
            super(itemView);
            txtEmpresa = itemView.findViewById(R.id.txtEmpresa);
            txtTelefono = itemView.findViewById(R.id.txtTelefono);
            txtAbreviatura = itemView.findViewById(R.id.txtAbreviatura);
            txtDomicilio = itemView.findViewById(R.id.txtDomicilio);
            txtId = itemView.findViewById(R.id.txtId);
        }
    }
}

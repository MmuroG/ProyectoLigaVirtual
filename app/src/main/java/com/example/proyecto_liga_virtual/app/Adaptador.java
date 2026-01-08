package com.example.proyecto_liga_virtual.app;

import android.content.Context;
import android.util.Log;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosUsuarios;

import java.util.ArrayList;

public class Adaptador extends RecyclerView.Adapter<Adaptador.MiContenedor> implements View.OnClickListener{

    Context contexto;
    ArrayList<DatosUsuarios> lista;
    View.OnClickListener escuchador;

    public Adaptador(Context contexto, ArrayList<DatosUsuarios> lista, View.OnClickListener escuchador) {
        this.contexto = contexto;
        this.lista = lista;
        this.escuchador=escuchador;
    }

    @NonNull
    @Override
    public MiContenedor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflador= (LayoutInflater) contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View vItem=inflador.inflate(R.layout.item_layout_usuarios, parent, false);
        vItem.setOnClickListener(this);
        return new Adaptador.MiContenedor(vItem);
    }

    @Override
    public void onClick(View view) {
        if(escuchador!=null){
            escuchador.onClick(view);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull MiContenedor holder, int position) {
        holder.tvNombre.setText(lista.get(position).getNombre());
        holder.tvApellido1.setText(lista.get(position).getApellido1());
        holder.tvEmail.setText(lista.get(position).getEmail());


    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class MiContenedor extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvNombre, tvApellido1, tvEmail ;
        ImageView imagen;

        public MiContenedor(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreUsuario);
            tvApellido1 = itemView.findViewById(R.id.tvApellido1);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            //contextMenu.add(getAdapterPosition(), 121, 0, "EDITAR");
            contextMenu.add(getAdapterPosition(), 122, 1, "BORRAR");
        }
    }
}

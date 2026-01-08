package com.example.proyecto_liga_virtual.app;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.DatosUsuarios;

import java.util.ArrayList;

public class AdaptadorEquipos extends RecyclerView.Adapter<AdaptadorEquipos.MiContenedor> implements View.OnClickListener{

    Context contexto;
    ArrayList<DatosEquipos> lista;
    View.OnClickListener escuchador;

    public AdaptadorEquipos(Context contexto, ArrayList<DatosEquipos> lista, View.OnClickListener escuchador) {
        this.contexto = contexto;
        this.lista = lista;
        this.escuchador=escuchador;
    }

    @NonNull
    @Override
    public AdaptadorEquipos.MiContenedor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflador= (LayoutInflater) contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View vItem=inflador.inflate(R.layout.item_layout_equipos, parent, false);
        vItem.setOnClickListener(this);
        return new AdaptadorEquipos.MiContenedor(vItem);
    }

    @Override
    public void onBindViewHolder(@NonNull MiContenedor holder, int position) {
        holder.tvNombreEquipo.setText(lista.get(position).getNombre_equip());
        holder.tvUserId.setText(lista.get(position).getId_user()+"");
        holder.tvFechaCreacion.setText(lista.get(position).getFecha_creacion());
    }

    @Override
    public void onClick(View view) {
        if(escuchador!=null){
            escuchador.onClick(view);
        }

    }


    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class MiContenedor extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvNombreEquipo, tvUserId, tvFechaCreacion ;
        ImageView imagen;

        public MiContenedor(View itemView) {
            super(itemView);
            tvNombreEquipo = itemView.findViewById(R.id.tvNombreEquipo);
            tvUserId = itemView.findViewById(R.id.tvUserId);
            tvFechaCreacion = itemView.findViewById(R.id.tvFechaCreacion);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            //contextMenu.add(getAdapterPosition(), 121, 0, "EDITAR");
            contextMenu.add(getAdapterPosition(), 122, 1, "BORRAR");
        }
    }
}

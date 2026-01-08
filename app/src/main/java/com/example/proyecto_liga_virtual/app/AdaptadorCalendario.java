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
import com.example.proyecto_liga_virtual.modelo.DatosCalendario;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.Partido;

import java.util.ArrayList;

public class AdaptadorCalendario extends RecyclerView.Adapter<AdaptadorCalendario.MiContenedor> implements View.OnClickListener{

    Context contexto;
    ArrayList<Partido> lista;
    View.OnClickListener escuchador;

    public AdaptadorCalendario(Context contexto, ArrayList<Partido> lista, View.OnClickListener escuchador) {
        this.contexto = contexto;
        this.lista = lista;
        this.escuchador=escuchador;
    }

    @NonNull
    @Override
    public AdaptadorCalendario.MiContenedor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflador= (LayoutInflater) contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View vItem=inflador.inflate(R.layout.item_layout_jornada, parent, false);
        vItem.setOnClickListener(this);
        return new AdaptadorCalendario.MiContenedor(vItem);
    }

    @Override
    public void onBindViewHolder(@NonNull MiContenedor holder, int position) {
        holder.tvLocal.setText(lista.get(position).getLocal());
        holder.tvVisitante.setText(lista.get(position).getVisitante());
        holder.tvGolesLocal.setText(lista.get(position).getGoles_local()+"");
        holder.tvGolesVisitante.setText(lista.get(position).getGoles_visitante()+"");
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
        TextView tvLocal, tvVisitante, tvGolesLocal , tvGolesVisitante;
        ImageView imagen;

        public MiContenedor(View itemView) {
            super(itemView);
            tvLocal = itemView.findViewById(R.id.tv_local);
            tvVisitante = itemView.findViewById(R.id.tv_visitante);
            tvGolesLocal = itemView.findViewById(R.id.tv_goles_local);
            tvGolesVisitante = itemView.findViewById(R.id.tv_goles_visitante);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            //contextMenu.add(getAdapterPosition(), 121, 0, "EDITAR");
            //contextMenu.add(getAdapterPosition(), 122, 1, "BORRAR");
        }
    }
}

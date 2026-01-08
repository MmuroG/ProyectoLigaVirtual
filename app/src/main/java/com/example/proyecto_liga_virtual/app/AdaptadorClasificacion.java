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
import com.example.proyecto_liga_virtual.modelo.DatosClasificacion;
import com.example.proyecto_liga_virtual.modelo.Partido;

import java.util.ArrayList;

public class AdaptadorClasificacion extends RecyclerView.Adapter<AdaptadorClasificacion.MiContenedor> implements View.OnClickListener{


    Context contexto;
    ArrayList<DatosClasificacion> lista;
    View.OnClickListener escuchador;

    public AdaptadorClasificacion(Context contexto, ArrayList<DatosClasificacion> lista, View.OnClickListener escuchador) {
        this.contexto = contexto;
        this.lista = lista;
        this.escuchador=escuchador;
    }

    @NonNull
    @Override
    public AdaptadorClasificacion.MiContenedor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflador= (LayoutInflater) contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View vItem=inflador.inflate(R.layout.item_layout_clasificacion, parent, false);
        vItem.setOnClickListener(this);
        return new AdaptadorClasificacion.MiContenedor(vItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdaptadorClasificacion.MiContenedor holder, int position) {

        DatosClasificacion c = lista.get(position);

        holder.tvPosicion.setText(String.valueOf(position + 1));
        holder.tvEquipo.setText(lista.get(position).getEquipo());
        holder.tvGolesFavor.setText(lista.get(position).getGoles_favor()+"");
        holder.tvGolesContra.setText(lista.get(position).getGoles_contra()+"");
        holder.tvDiferenciaGoles.setText(lista.get(position).getDiferencia_goles()+"");
        holder.tvPuntos.setText(lista.get(position).getPuntos()+"");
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
        TextView tvPosicion, tvEquipo, tvGolesFavor, tvGolesContra , tvDiferenciaGoles, tvPuntos;
        ImageView imagen;

        public MiContenedor(View itemView) {
            super(itemView);
            tvPosicion = itemView.findViewById(R.id.tvPosicion);
            tvEquipo = itemView.findViewById(R.id.tvEquipo);
            tvGolesFavor = itemView.findViewById(R.id.tvGolesFavor);
            tvGolesContra = itemView.findViewById(R.id.tvGolesContra);
            tvDiferenciaGoles = itemView.findViewById(R.id.tvDiferencia);
            tvPuntos = itemView.findViewById(R.id.tvPuntos);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            //contextMenu.add(getAdapterPosition(), 121, 0, "EDITAR");
            //contextMenu.add(getAdapterPosition(), 122, 1, "BORRAR");
        }
    }
}

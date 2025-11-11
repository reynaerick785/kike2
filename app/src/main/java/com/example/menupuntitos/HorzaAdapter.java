package com.example.menupuntitos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class HorzaAdapter extends BaseAdapter {

    private final Context context;
    private final String[] nombres;
    private final int[] imagenes;

    public HorzaAdapter(Context context, String[] nombres, int[] imagenes) {
        this.context = context;
        this.nombres = nombres;
        this.imagenes = imagenes;
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public Object getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_horza, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.itemImage);
        TextView txt = convertView.findViewById(R.id.itemText);

        img.setImageResource(imagenes[position]);
        txt.setText(nombres[position]);

        return convertView;
    }
}

package com.example.menupuntitos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HorzaFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_horza, container, false);

        ListView listView = view.findViewById(R.id.listViewHorza);


        String[] nombres = {"Elemento 1", "Elemento 2", "Elemento 3"};
        int[] imagenes = {R.drawable.img, R.drawable.img_1, R.drawable.img_2};


        HorzaAdapter adapter = new HorzaAdapter(requireContext(), nombres, imagenes);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 0:
                        Toast.makeText(requireContext(), "uno", Toast.LENGTH_SHORT).show();
                        break;
                    case 1:
                        Toast.makeText(requireContext(), "dos", Toast.LENGTH_SHORT).show();
                        break;
                    case 2:
                        Toast.makeText(requireContext(), "tres", Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        });

        return view;
    }
}

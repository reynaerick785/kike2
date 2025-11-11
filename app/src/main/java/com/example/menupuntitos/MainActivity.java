package com.example.menupuntitos;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Ya no cargamos ningún fragmento aquí
        // Se mostrará vacío al inicio hasta que el usuario seleccione algo del menú
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mainmenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        Fragment fragment = null;

        if (id == R.id.palomita) {
            Toast.makeText(this, "Fue Palomita", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.suma) {
            fragment = new SaluditoFragment();
        } else if (id == R.id.horza) {
            fragment = new HorzaFragment();
        } else if (id == R.id.multiplicacion) {
            Toast.makeText(this, "Pasaste", Toast.LENGTH_SHORT).show();
        }

        if (fragment != null) {
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, fragment);
            transaction.addToBackStack(null);
            transaction.commit();
        }

        return super.onOptionsItemSelected(item);
    }
}

package com.example.pruebasdatabase;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pruebasdatabase.Models.Producto;
import com.example.pruebasdatabase.databinding.ActivityMainBinding;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    //ViewBinding
    private ActivityMainBinding binding;
    //FireBase DataBase
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        //Inicio y Ruta
        mDatabase = FirebaseDatabase.getInstance().getReference("Productos");

        //Leer y Escribir
        binding.btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = binding.etNombre.getText().toString();
                String precio = binding.etPrecio.getText().toString();
                String descripcion = binding.etDescripcion.getText().toString();

                //generar id automatico
                String id = mDatabase.child("Productos").push().getKey();

                if (nombre.isEmpty()) {
                    binding.etNombre.setError("Ingrese Nombre");
                    return;
                }

                if (precio.isEmpty()) {
                    binding.etPrecio.setError("Ingrese Precio");
                    return;
                }

                if (descripcion.isEmpty()) {
                    binding.etDescripcion.setError("Ingrese Descripción");
                    return;
                }

                Producto producto = new Producto(id, nombre, precio, descripcion);

                mDatabase.child(id).setValue(producto);

            }
        });
    }
}
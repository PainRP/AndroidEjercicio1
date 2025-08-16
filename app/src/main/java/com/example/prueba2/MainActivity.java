package com.example.prueba2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText; // Asegúrate de importar EditText
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnSaludo;
    TextView tvSaludo;
    EditText editTextSaludo; // Declara la variable para el EditText

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializa tus vistas
        btnSaludo = findViewById(R.id.btnSaludo);
        tvSaludo = findViewById(R.id.tvSaludo);
        editTextSaludo = findViewById(R.id.editTextSaludo); // Inicializa el EditText

        // Modifica el OnClickListener existente de btnSaludo
        btnSaludo.setOnClickListener(v -> { // Puedes seguir usando la expresión lambda
            // Obtener el texto del EditText
            String textoIngresado = editTextSaludo.getText().toString();

            // Verificar si el texto no está vacío antes de actualizar el TextView
            if (textoIngresado != null && !textoIngresado.trim().isEmpty()) {
                tvSaludo.setText(textoIngresado);
                Toast.makeText(this, "Texto actualizado:  " + textoIngresado, Toast.LENGTH_SHORT).show();
            } else {
                // Si está vacío, puedes poner un mensaje por defecto en el TextView o mostrar un Toast diferente
                tvSaludo.setText(R.string.tv_saludo); // Asumiendo que tienes un string tv_saludo en strings.xml
                Toast.makeText(this, "Por favor, ingresa un texto", Toast.LENGTH_SHORT).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}

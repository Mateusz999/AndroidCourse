package com.example.lista_1_1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.lista_1_1.model.BussinesCard;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



    }

    public void fullCardViewOpen(View view) {
        EditText firstNameInput = findViewById(R.id.firstNameInput);
        EditText lastNameInput = findViewById(R.id.lastNameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        EditText phoneInput = findViewById(R.id.phoneInput);

        String firstName = firstNameInput.getText().toString();
        String lastName = lastNameInput.getText().toString();
        String email = emailInput.getText().toString();
        String phone = phoneInput.getText().toString();
        Intent intent = new Intent(this, FullCardActivity.class);

        BussinesCard card = new BussinesCard(firstName,lastName,phone,email);

        intent.putExtra("card",card);
        startActivity(intent);
    }

    public void generatorMenuOpen(View view) {

        Intent intent = new Intent(this,GeneratorMenu.class);

        startActivity(intent);
    }

    public void quickCardViewOpen(View view){
        EditText firstNameInput = findViewById(R.id.firstNameInput);
        EditText lastNameInput = findViewById(R.id.lastNameInput);
        String firstName = firstNameInput.getText().toString();
        String lastName = lastNameInput.getText().toString();
        Intent intent = new Intent(this,QuickCardActivity.class);
        BussinesCard card = new BussinesCard(firstName,lastName);

        intent.putExtra("card",card);
        startActivity(intent);
    }
}
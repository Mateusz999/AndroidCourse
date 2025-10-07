package com.example.lista_1_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.util.HashMap;
import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.example.lista_1_1.model.BussinesCard;
import com.example.lista_1_1.utils.CardGenerator;

public class GeneratorMenu extends   AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

    super.onCreate(savedInstanceState);
    setContentView(R.layout.generator_menu);

    }

    public void SwapCardsGenerator(View view){

        EditText amountOfCardsToGenerateInput = findViewById(R.id.amountOfCard);
        String amountOfCardsToGenerateText = amountOfCardsToGenerateInput.getText().toString();

        int amountOfCardsToGenerate = Integer.parseInt(amountOfCardsToGenerateText);


        if (amountOfCardsToGenerateText.isEmpty()) {
            Toast.makeText(this, "Type number", Toast.LENGTH_SHORT).show();
            return;
        }


// finish
        if (amountOfCardsToGenerate <= 0) {
            Toast.makeText(this, "Number must be greater than 0.", Toast.LENGTH_SHORT).show();
            return;
        }
        LinkedHashSet<BussinesCard> cardSet = new LinkedHashSet<>();


        for( int i = 0;i<amountOfCardsToGenerate;i++){
            cardSet.add(CardGenerator.generateRandomCard());
        };

        ArrayList<BussinesCard> cardList = new ArrayList<>(cardSet);


        Intent intent = new Intent(this, CardSwapper.class);
        intent.putExtra("cardList",cardList);
        startActivity(intent);
    }


    public void backToGeneratorMenu(View view){
         Navigator.backToGeneratorMenu(this);
    }
    public void backToMain(View view){
        Navigator.backToMain(this);
    }
}



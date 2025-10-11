package com.example.lista_1_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lista_1_1.model.BussinesCard;

import java.util.ArrayList;

public class CardSwapper extends AppCompatActivity {

    private int counter = 0;
    private ArrayList<BussinesCard> receivedList;

    private TextView firstName, lastName, phone, email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.swap_cards);

        // Pobierz listę z Intentu
        receivedList = (ArrayList<BussinesCard>) getIntent().getSerializableExtra("cardList");

        // Połącz z widokiem
        firstName = findViewById(R.id.swaperCardfirstNameLabel);
        lastName = findViewById(R.id.swaperCardlastNameLabel);
        phone = findViewById(R.id.swaperCardphoneNumberLabel);
        email = findViewById(R.id.swaperCardEmailLabel);

        // Wyświetl pierwszą kartę
        showCard(counter);
    }

    private void showCard(int index) {
        if (receivedList == null || receivedList.isEmpty()) return;

        BussinesCard card = receivedList.get(index % receivedList.size());

        firstName.setText(card.getFirstName());
        lastName.setText(card.getLastName());
        phone.setText(card.getPhoneNumber());
        email.setText(card.getEmail());
    }

    public void nextCard(View view) {
        Button nextButton = findViewById(R.id.backToMain3);
        counter = (counter + 1);

        if(counter > receivedList.size()-1){

            nextButton.setEnabled(false);
        }
        else{
            nextButton.setEnabled(true);
            showCard(counter);
        }
    }

    public void prevCard(View view) {
        counter = counter-1;
        showCard(counter);
        Button nextButton = findViewById(R.id.backToMain3);

        if(counter > receivedList.size()-1){

            nextButton.setEnabled(false);
        }
        else{
            nextButton.setEnabled(true);
        }
    }

    public void backToGeneratorMenu(View view) {
        Navigator.backToGeneratorMenu(this);
    }
}

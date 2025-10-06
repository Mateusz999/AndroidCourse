package com.example.lista_1_1;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

import com.example.lista_1_1.model.BussinesCard;

public class FullCardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.full_card_view);

        Intent intent = getIntent();
        BussinesCard card = (BussinesCard) getIntent().getSerializableExtra("card");


        TextView firstNameLabel = findViewById(R.id.fullcardfirstNameLabel);
        TextView lastNameLabel = findViewById(R.id.fullcardlastNameLabel);
        TextView emailLabel = findViewById(R.id.fullcardEmailLabel);
        TextView phoneLabel = findViewById(R.id.fullphoneNumberLabel);

        if (card.getFirstName() != null) firstNameLabel.setText(card.getFirstName());
        if (card.getLastName() != null) lastNameLabel.setText(card.getLastName());
        if (card.getEmail() != null) emailLabel.setText(card.getEmail());
        if (card.getPhoneNumber() != null) phoneLabel.setText(card.getPhoneNumber());
    }


    public void backToMain(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}

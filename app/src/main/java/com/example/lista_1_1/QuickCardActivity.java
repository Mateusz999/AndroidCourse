package com.example.lista_1_1;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

import com.example.lista_1_1.model.BussinesCard;

public class QuickCardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.quick_card_view);
        // najpierw dane z intentu

        Intent intent = getIntent();
// changes
        BussinesCard card = (BussinesCard) getIntent().getSerializableExtra("card");


        TextView firstNameLabel = findViewById(R.id.quickcardfirstNameLabel);
        TextView lastNameLabel = findViewById(R.id.quickcardlastNameLabel);

        if (card.getFirstName() != null) firstNameLabel.setText(card.getFirstName());
        if (card.getLastName() != null) lastNameLabel.setText(card.getLastName());

    }


    public void backToMain(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}

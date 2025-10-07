package com.example.lista_1_1;

import android.content.Intent;
import android.view.View;
import android.content.Context;
public class Navigator {

    public static void backToGeneratorMenu(Context context){
        Intent intent = new Intent(context, GeneratorMenu.class);
        context.startActivity(intent);
    }
    public static void backToMain(Context context){
        Intent intent = new Intent(context, MainActivity.class);
        context.startActivity(intent);
    }
}

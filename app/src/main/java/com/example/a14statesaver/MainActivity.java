package com.example.a14statesaver;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    static final String KEY_COUNTER= "COUNTER";
    private int miContador=0;
    Button button;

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
        //SI SALVASTE ALGO, RECUPERALO

        if (savedInstanceState != null) {
            miContador = savedInstanceState.getInt(KEY_COUNTER, 0);
            ((TextView)findViewById(R.id.textViewCounter))
                    .setText("Contador: "+Integer.toString(miContador));


        }

        button = findViewById(R.id.button);

        button.setOnClickListener(view ->{ onClickCounter(view);});

    }
    public void onClickCounter(View view){
        miContador++;
        ((TextView)findViewById(R.id.textViewCounter))
                .setText("Contador: "+Integer.toString(miContador));
    }
//    @Override
//    protected void onSaveInstanceState(Bundle outState) {
//        super.onSaveInstanceState(outState);
//        outState.putInt(KEY_COUNTER, miContador);
//    }
//    @Override
//    protected void onRestoreInstanceState(Bundle savedInstanceState) {
//        super.onRestoreInstanceState(savedInstanceState);
//        miContador = savedInstanceState.getInt(KEY_COUNTER);
//        ((TextView)findViewById(R.id.textViewCounter))
//                .setText("Contador: "+Integer.toString(miContador));
//
//    }

}
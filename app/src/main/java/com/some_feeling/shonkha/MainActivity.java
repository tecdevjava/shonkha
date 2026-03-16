package com.some_feeling.shonkha;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText ednumber;
    TextView tvdisplay;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ednumber = findViewById(R.id.ednumber);
        tvdisplay = findViewById(R.id.tvdisplay);
        button = findViewById(R.id.button);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mystring = ednumber.getText().toString();
                Integer number = Integer.parseInt(mystring);

                if ( ednumber.length() >0){

                    if (number % 5 ==0 && number % 11 == 0){

                        tvdisplay.setText("Number is divisible by 5 and 11");
                    }else {
                        tvdisplay.setText("Number is not divisible by 5 and 11");
                    }

                } else {
                    tvdisplay.setError("Plasce Fillup");
                }
            }
        });


    }
}
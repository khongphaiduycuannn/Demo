package com.duycuannn.demo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView textView1;

    EditText editText;

    Button button;

    ImageView imageView;

    CheckBox checkBox1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        editText.setText("Hehehehhe");

        textView1 = findViewById(R.id.textView1);
        textView1.setText(editText.getText());
        textView1.setOnClickListener(view -> {
            startActivity(
                    new Intent(this, SecondActivity.class)
            );
        });

        imageView = findViewById(R.id.imageView);

        button = findViewById(R.id.button);
        button.setOnClickListener(view -> {
            imageView.setImageResource(R.drawable.image1);
        });

        checkBox1 = findViewById(R.id.checkBox1);
        checkBox1.isChecked();
    }
}
package com.example.test4;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_picker).setOnClickListener(v ->
                startActivity(new Intent(this, PhotoPickerActivity.class)));

        findViewById(R.id.btn_toolbox).setOnClickListener(v ->
                startActivity(new Intent(this, ToolboxActivity.class)));
    }
}

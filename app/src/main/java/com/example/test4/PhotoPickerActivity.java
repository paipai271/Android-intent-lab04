package com.example.test4;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class PhotoPickerActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView imageHint;
    private MaterialButton pickButton;

    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    showImage(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_picker);

        imageView = findViewById(R.id.image_view);
        imageHint = findViewById(R.id.image_hint);
        pickButton = findViewById(R.id.btn_pick);

        pickButton.setOnClickListener(v -> pickImageLauncher.launch("image/*"));
    }

    private void showImage(Uri uri) {
        imageView.setImageURI(uri);
        imageHint.setVisibility(TextView.GONE);
        pickButton.setText(R.string.picker_btn_again);
    }
}

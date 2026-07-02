package com.example.simpledictionary;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.simpledictionary.databinding.ActivityAddEditBinding;

public class AddEditActivity extends AppCompatActivity {
    private ActivityAddEditBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();

        String word = intent.getStringExtra(MainActivity.WORD_KEY);
        String meaning = intent.getStringExtra(MainActivity.MEANING_KEY);
        int position = intent.getIntExtra(MainActivity.POSITION_KEY, -1);

        if (word != null) {
            binding.editTextWord.setText(word);
            binding.editTextMeaning.setText(meaning);
        }
        binding.buttonSave.setOnClickListener(v -> {
            if (!TextUtils.isEmpty(binding.editTextWord.getText().toString())
                    && !TextUtils.isEmpty(binding.editTextMeaning.getText().toString())) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra(MainActivity.WORD_KEY,
                        binding.editTextWord.getText().toString());
                resultIntent.putExtra(MainActivity.MEANING_KEY,
                        binding.editTextMeaning.getText().toString());
                resultIntent.putExtra(MainActivity.POSITION_KEY,
                        position);
                setResult(RESULT_OK, resultIntent);
                finish();
            } else {
            Toast.makeText(this, "Please enter word and meaning", Toast.LENGTH_SHORT).show();
        }
        });

    }
}


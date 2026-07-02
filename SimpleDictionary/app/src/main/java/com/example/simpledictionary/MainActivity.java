package com.example.simpledictionary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.simpledictionary.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;
    private ArrayList<Word> wordList = new ArrayList<>();
    private WordAdapter adapter;
    public static final int REQUEST_CODE = 1;
    public static final String WORD_KEY = "word";
    public static final String MEANING_KEY = "meaning";
    public static final String POSITION_KEY = "position";
    private static final String LIST_KEY = "list";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (savedInstanceState != null) {
            wordList = (ArrayList<Word>) savedInstanceState.getSerializable(LIST_KEY);
        }
        else {
            wordList.add(new Word("food","something that people and animals eat to keep them alive"));
            wordList.add(new Word("Book","Something you read"));
            wordList.add(new Word("Computer","Electronic device"));
        }
        adapter = new WordAdapter(this, wordList, new WordAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Intent intent = new Intent(MainActivity.this,
                        AddEditActivity.class);

                intent.putExtra(WORD_KEY,
                        wordList.get(position).getWord());

                intent.putExtra(MEANING_KEY,
                        wordList.get(position).getMeaning());

                intent.putExtra(POSITION_KEY,
                        position);

                startActivityForResult(intent, REQUEST_CODE);
            }
            @Override
            public void onItemLongClick(int position) {
                wordList.remove(position);

                adapter.notifyItemRemoved(position);

                Toast.makeText(MainActivity.this, "Word Deleted", Toast.LENGTH_SHORT).show();
            }
        });
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mainBinding.fabAdd.setOnClickListener(view -> {
            Intent intent = new Intent(this, AddEditActivity.class);
            startActivityForResult(intent, REQUEST_CODE);
        });
    }
    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {

            String word =
                    data.getStringExtra(WORD_KEY);

            String meaning =
                    data.getStringExtra(MEANING_KEY);

            int position =
                    data.getIntExtra(POSITION_KEY, -1);

            if (position == -1) {

                wordList.add(new Word(word, meaning));

                adapter.notifyItemInserted(wordList.size() - 1);

                Toast.makeText(this,"Word Added", Toast.LENGTH_SHORT).show();
            } else {
                wordList.set(position, new Word(word, meaning));
                adapter.notifyItemChanged(position);
                Toast.makeText(this, "Word Updated", Toast.LENGTH_SHORT).show();
            }
        }
    }
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(LIST_KEY, wordList);
    }
}

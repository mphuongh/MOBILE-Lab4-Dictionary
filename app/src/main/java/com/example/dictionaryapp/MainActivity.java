package com.example.dictionaryapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText edtWord;
    private Button btnLookup;
    private TextView tvResultTitle;
    private TextView tvResultDefinition;
    private ListView listViewSuggestions;

    private DatabaseHelper databaseHelper;
    private ArrayList<Word> suggestionList;
    private DictionaryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtWord = findViewById(R.id.edtWord);
        btnLookup = findViewById(R.id.btnLookup);
        tvResultTitle = findViewById(R.id.tvResultTitle);
        tvResultDefinition = findViewById(R.id.tvResultDefinition);
        listViewSuggestions = findViewById(R.id.listViewSuggestions);

        databaseHelper = new DatabaseHelper(this);
        suggestionList = new ArrayList<>();
        adapter = new DictionaryAdapter(this, suggestionList);
        listViewSuggestions.setAdapter(adapter);

        btnLookup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchWord();
            }
        });

        listViewSuggestions.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Word selectedWord = suggestionList.get(position);
                showDefinition(selectedWord);
            }
        });
    }

    private void searchWord() {
        String input = edtWord.getText().toString().trim();

        if (TextUtils.isEmpty(input)) {
            Toast.makeText(this, "Please enter a word", Toast.LENGTH_SHORT).show();
            return;
        }

        Word exactWord = databaseHelper.getExactWord(input);

        if (exactWord != null) {
            showDefinition(exactWord);
            suggestionList.clear();
            adapter.notifyDataSetChanged();
        } else {
            ArrayList<Word> results = databaseHelper.getSuggestedWords(input);

            tvResultTitle.setText("No exact match");
            tvResultDefinition.setText("Suggestions:");

            suggestionList.clear();
            suggestionList.addAll(results);
            adapter.notifyDataSetChanged();

            if (results.isEmpty()) {
                tvResultDefinition.setText("No words found.");
            }
        }
    }

    private void showDefinition(Word word) {
        tvResultTitle.setText(word.getWord());
        tvResultDefinition.setText(word.getDefinition());
    }
}
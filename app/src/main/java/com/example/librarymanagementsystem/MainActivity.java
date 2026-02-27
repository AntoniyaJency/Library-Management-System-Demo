package com.example.librarymanagementsystem;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etBook, etAuthor, etLocation, etSearch;
    TextView tvResult;
    DB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBook = findViewById(R.id.etBook);
        etAuthor = findViewById(R.id.etAuthor);
        etLocation = findViewById(R.id.etLocation);
        etSearch = findViewById(R.id.etSearch);
        tvResult = findViewById(R.id.tvResult);

        db = new DB(this);
    }

    public void saveBook(View view) {
        db.saveBook(
                etBook.getText().toString(),
                etAuthor.getText().toString(),
                etLocation.getText().toString()
        );
        Toast.makeText(this, "Book Saved", Toast.LENGTH_SHORT).show();
    }

    public void findBook(View view) {
        String result = db.findBook(etSearch.getText().toString());
        tvResult.setText(result);
    }
}
package com.codsoft.quoteapp;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity implements QuoteAdapter.OnQuoteDeleteListener {

    private RecyclerView recyclerView;
    private QuoteAdapter quoteAdapter;
    private DatabaseHelper databaseHelper;
    private TextView emptyTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Favorite Quotes");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        recyclerView = findViewById(R.id.recyclerViewFavorites);
        emptyTextView = findViewById(R.id.emptyTextView);
        databaseHelper = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadFavorites();
    }

    private void loadFavorites() {
        List<Quote> favoriteQuotes = databaseHelper.getFavoriteQuotes();
        if (favoriteQuotes.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            quoteAdapter = new QuoteAdapter(favoriteQuotes, this);
            recyclerView.setAdapter(quoteAdapter);
        }
    }

    @Override
    public void onDeleteClick(Quote quote, int position) {
        databaseHelper.updateFavoriteStatus(quote.getId(), false);
        loadFavorites();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

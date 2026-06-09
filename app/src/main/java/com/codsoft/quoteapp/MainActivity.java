package com.codsoft.quoteapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView quoteTextView;
    private TextView authorTextView;
    private ImageButton favoriteButton;
    private ImageButton shareButton;
    private MaterialButton viewFavoritesButton;
    private MaterialButton nextQuoteButton;

    private DatabaseHelper databaseHelper;
    private QuoteManager quoteManager;
    private Quote currentDailyQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteTextView = findViewById(R.id.quoteTextView);
        authorTextView = findViewById(R.id.authorTextView);
        favoriteButton = findViewById(R.id.favoriteButton);
        shareButton = findViewById(R.id.shareButton);
        viewFavoritesButton = findViewById(R.id.viewFavoritesButton);
        nextQuoteButton = findViewById(R.id.nextQuoteButton);

        databaseHelper = new DatabaseHelper(this);
        quoteManager = new QuoteManager();

        loadNewQuote();

        favoriteButton.setOnClickListener(v -> {
            if (currentDailyQuote != null) {
                boolean isFav = !currentDailyQuote.isFavorite();
                currentDailyQuote.setFavorite(isFav);
                databaseHelper.updateFavoriteStatus(currentDailyQuote.getId(), isFav);
                updateFavoriteIcon();
                Toast.makeText(MainActivity.this, isFav ? "Added to favorites" : "Removed from favorites", Toast.LENGTH_SHORT).show();
            }
        });

        shareButton.setOnClickListener(v -> {
            if (currentDailyQuote != null) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                String shareBody = "\"" + currentDailyQuote.getText() + "\" - " + currentDailyQuote.getAuthor();
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(shareIntent, "Share Quote via"));
            }
        });

        viewFavoritesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });

        nextQuoteButton.setOnClickListener(v -> {
            loadNewQuote();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Just refresh the favorite icon state if the current quote is in DB
        if (currentDailyQuote != null) {
            // Re-load from DB to check favorite status which might have changed in FavoritesActivity
            updateFavoriteIcon(); 
        }
    }

    private void loadNewQuote() {
        Quote generatedQuote = quoteManager.getRandomQuote();
        databaseHelper.insertOrUpdateQuote(generatedQuote);
        currentDailyQuote = generatedQuote;

        quoteTextView.setText(currentDailyQuote.getText());
        authorTextView.setText(currentDailyQuote.getAuthor() != null && !currentDailyQuote.getAuthor().isEmpty() ? "- " + currentDailyQuote.getAuthor() : "- Unknown");
        updateFavoriteIcon();
    }

    private void updateFavoriteIcon() {
        if (currentDailyQuote.isFavorite()) {
            favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            favoriteButton.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }
}

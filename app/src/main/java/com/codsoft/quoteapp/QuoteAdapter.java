package com.codsoft.quoteapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuoteAdapter extends RecyclerView.Adapter<QuoteAdapter.QuoteViewHolder> {

    private final List<Quote> quoteList;
    private final OnQuoteDeleteListener deleteListener;

    public interface OnQuoteDeleteListener {
        void onDeleteClick(Quote quote, int position);
    }

    public QuoteAdapter(List<Quote> quoteList, OnQuoteDeleteListener deleteListener) {
        this.quoteList = quoteList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public QuoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quote, parent, false);
        return new QuoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuoteViewHolder holder, int position) {
        Quote quote = quoteList.get(position);
        holder.quoteTextView.setText(quote.getText());
        holder.authorTextView.setText(quote.getAuthor() != null && !quote.getAuthor().isEmpty() ? "- " + quote.getAuthor() : "- Unknown");

        holder.deleteButton.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDeleteClick(quote, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return quoteList.size();
    }

    public static class QuoteViewHolder extends RecyclerView.ViewHolder {
        TextView quoteTextView;
        TextView authorTextView;
        ImageButton deleteButton;

        public QuoteViewHolder(@NonNull View itemView) {
            super(itemView);
            quoteTextView = itemView.findViewById(R.id.itemQuoteTextView);
            authorTextView = itemView.findViewById(R.id.itemAuthorTextView);
            deleteButton = itemView.findViewById(R.id.itemDeleteButton);
        }
    }
}

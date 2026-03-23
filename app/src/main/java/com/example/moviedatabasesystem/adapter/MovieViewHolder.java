package com.example.moviedatabasesystem.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.moviedatabasesystem.R;
import com.example.moviedatabasesystem.model.Movie;

/**
 * represents one single card on screen
 * holds references to the Views inside card
 * fills cards with data
 */
public class MovieViewHolder extends RecyclerView.ViewHolder {
    //references to the views in movie_item.xml
    private TextView titleTextView;
    private TextView yearTextView;
    private TextView genreTextView;

    public MovieViewHolder(View view){
        super(view);
        titleTextView = view.findViewById(R.id.titleTextView);
        yearTextView = view.findViewById(R.id.yearTextView);
        genreTextView = view.findViewById(R.id.genreTextView);
    }

    //called every time a card is in view
    //fills card with data
    public void bind(Movie movie) {
        titleTextView.setText(movie.getTitle());
        genreTextView.setText(movie.getGenre());
        //handeling year if its -1
        if (movie.getYear() == -1) {
            yearTextView.setText("Unknown year");
        } else {
            yearTextView.setText(String.valueOf(movie.getYear()));
        }
    }

}

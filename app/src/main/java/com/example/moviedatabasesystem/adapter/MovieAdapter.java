package com.example.moviedatabasesystem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviedatabasesystem.R;
import com.example.moviedatabasesystem.model.Movie;

import java.util.ArrayList;
import java.util.List;

/**
 *Working between movie objects and recyclerView
 * creates cards and fills them with data
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieViewHolder>{
    private List<Movie> movies = new ArrayList<>();

    public MovieAdapter(List<Movie> movies){
        this.movies = movies;
    }

    @NonNull
    @Override
    //gives blank card to fill with data
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.movie_item, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    //puts certain movies data to certain blank card
    public void onBindViewHolder(MovieViewHolder holder, int position) {
        holder.bind(movies.get(position));
    }

    @Override
    //tells recycler viewer how many items are there
    public int getItemCount() {
        return movies.size();
    }

    public void updateMovies(List<Movie> newMovies){
        this.movies = newMovies;
        notifyDataSetChanged(); //note to myself: tells RecyclerView to refresh(redraw)
    }
}

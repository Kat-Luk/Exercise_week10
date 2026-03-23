package com.example.moviedatabasesystem;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviedatabasesystem.adapter.MovieAdapter;
import com.example.moviedatabasesystem.model.Movie;
import com.example.moviedatabasesystem.util.JsonUtils;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView movieRecyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this); //makes app full screen
        setContentView(R.layout.activity_main);
        //handles padding so content doesnt go behind system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setupRecyclerView();
        loadMovieData();
    }

    public void setupRecyclerView(){
        movieRecyclerView = findViewById(R.id.movieRecyclerView);
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MovieAdapter(new ArrayList<>());
        movieRecyclerView.setAdapter(adapter);
    }

    //loads movies from JSON and gives them to adapter
    public void loadMovieData(){
        try {
            movies = JsonUtils.loadMoviesFromJson(this);
            adapter.updateMovies(movies);
        } catch (IOException e) {
            showError("Could not read movie file");
        } catch (JSONException e) {
            showError("Movie data is corrupted");
        }
    }
    public void showError(String message){
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
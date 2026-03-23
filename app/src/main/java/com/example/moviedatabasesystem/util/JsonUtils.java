package com.example.moviedatabasesystem.util;

import android.content.Context;
import android.util.Log;

import com.example.moviedatabasesystem.R;
import com.example.moviedatabasesystem.model.Movie;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {
    private static final String TAG = "JsonUtil";
    public static List<Movie> loadMoviesFromJson(Context context) throws IOException, JSONException {
        //read JSON raw file
        String jsonContent = readJsonFile(context);

        List<Movie> movies = new ArrayList<>();
        JSONArray moviesArray = new JSONArray((jsonContent));

        //Parse movies info
        for (int i = 0; i < moviesArray.length(); i++){
            try {
                JSONObject movieJson = moviesArray.getJSONObject(i);
                Movie movie = new Movie();

                if (movieJson.has("title") && !movieJson.isNull("title")) {
                    movie.setTitle(movieJson.getString("title"));
                } else{
                    Log.w(TAG, "Movie title is missing");
                    movie.setTitle("Movie");
                }

                if(movieJson.has("year")) {
                    try {
                        //getDouble() can handle int and string numbers also "2024"
                        double rawYear = movieJson.getDouble("year");
                        int year = (int) rawYear;
                        if (year <= 0) {
                            Log.w(TAG, "Invalid year at index " + i + ": "+ movieJson.get("year"));
                            movie.setYear(-1);
                        } else {
                            movie.setYear(year);
                        }
                    } catch (JSONException e) {
                        Log.w(TAG, "Invalid year at index " + i + ": " + movieJson.get("year"));
                        movie.setYear(-1);
                    }
                } else {
                    Log.w(TAG, "Year missing at index " + i);
                    movie.setYear(-1);
                }

                if (movieJson.has("genre")) {
                    movie.setGenre(movieJson.getString("genre"));
                } else {
                    Log.w(TAG, "Genre is missing");
                    movie.setGenre("Unknown genre");
                }

                if (movieJson.has("poster") && !movieJson.isNull("poster")) {
                    movie.setPosterResource(movieJson.getString("poster"));
                } else {
                    Log.w(TAG,"Movie poster is missing");
                    movie.setPosterResource("Unknown");
                }

                movies.add(movie);
            } catch (JSONException e) {
                handleJsonException(e);
            }
        }
        return movies;
    }
    private  static void handleJsonException(Exception e){
        Log.e(TAG, "Error processing JSON file: " + e.getMessage(), e);
    }

    private static  String readJsonFile(Context context) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        try (InputStream inputStream = context.getResources().openRawResource(R.raw.movies);
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            handleJsonException(e);
            throw e;
        }
        return stringBuilder.toString();
    }
}

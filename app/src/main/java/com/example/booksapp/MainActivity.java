package com.example.booksapp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private EditText editSearch;
    private Button buttonSearch;
    private RecyclerView recyclerView;
    private ArrayList<ItemData> values;
    private ItemAdapter itemAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editSearch = findViewById(R.id.edit_query);
        buttonSearch = findViewById(R.id.button_search);
        recyclerView = findViewById(R.id.recycler_view);

        values = new ArrayList<>();
        itemAdapter = new ItemAdapter(this, values);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(
                new androidx.recyclerview.widget.DividerItemDecoration(
                        this,
                        LinearLayoutManager.VERTICAL
                )
        );
        recyclerView.setAdapter(itemAdapter);

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchBooks();
            }
        });
    }

    private void searchBooks() {

        String query = editSearch.getText().toString().trim();

        if (query.isEmpty()) {
            editSearch.setError("Masukkan nama buku");
            return;
        }

        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo info = cm.getActiveNetworkInfo();

        if (info != null && info.isConnected()) {

            new BookLoader(result -> {

                if (result == null) {
                    Toast.makeText(MainActivity.this,
                            "Gagal mengambil data",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                try {

                    values.clear();

                    JSONObject json = new JSONObject(result);

                    // Format Open Library
                    JSONArray docs = json.getJSONArray("docs");

                    if (docs.length() == 0) {
                        Toast.makeText(MainActivity.this,
                                "Buku tidak ditemukan",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    for (int i = 0; i < docs.length(); i++) {

                        JSONObject book = docs.getJSONObject(i);

                        ItemData data = new ItemData();

                        // Judul
                        data.itemTitle = book.optString("title", "Tanpa Judul");

                        // Penulis
                        JSONArray authors = book.optJSONArray("author_name");
                        if (authors != null && authors.length() > 0) {
                            data.itemAuthor = authors.getString(0);
                        } else {
                            data.itemAuthor = "Unknown Author";
                        }

                        // Tahun Terbit
                        data.itemYear = book.optString("first_publish_year", "-");

                        // Jumlah Edisi
                        data.itemEdition = book.optString("edition_count", "-");

                        // Bahasa
                        JSONArray language = book.optJSONArray("language");
                        if (language != null && language.length() > 0) {
                            data.itemLanguage = language.getString(0);
                        } else {
                            data.itemLanguage = "-";
                        }

                        // Publisher
                        JSONArray publisher = book.optJSONArray("publisher");
                        if (publisher != null && publisher.length() > 0) {
                            data.itemPublisher = publisher.getString(0);
                        } else {
                            data.itemPublisher = "-";
                        }

                        // Cover
                        if (book.has("cover_i")) {
                            int coverId = book.getInt("cover_i");
                            data.itemImage = "https://covers.openlibrary.org/b/id/"
                                    + coverId + "-M.jpg";
                        }

                        values.add(data);
                    }

                    itemAdapter.notifyDataSetChanged();

                } catch (Exception e) {
                    e.printStackTrace();

                    Toast.makeText(MainActivity.this,
                            "Error : " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }

            }).execute(query);

        } else {

            Toast.makeText(this,
                    "Tidak ada koneksi internet",
                    Toast.LENGTH_SHORT).show();

        }
    }
}
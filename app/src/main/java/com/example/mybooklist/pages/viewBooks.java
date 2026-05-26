package com.example.mybooklist.pages;

import static com.example.mybooklist.MainActivity.userIdg;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mybooklist.MainActivity;
import com.example.mybooklist.R;
import com.example.mybooklist.utils.DatabaseHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.time.Instant;
import java.util.ArrayList;

public class viewBooks extends AppCompatActivity {
    private ArrayList<Integer> bookIds = new ArrayList<>();
    ArrayList<String> authorName = new ArrayList<>();
    ArrayList<String> bookName = new ArrayList<>();
    ArrayList<String> bookDescription = new ArrayList<>();
    ArrayList<String> bookStatus = new ArrayList<>();
    ArrayList<Integer> currentPage = new ArrayList<>();
    ArrayList<Integer> numberOfPages = new ArrayList<>();
    ArrayList<String> createdAt = new ArrayList<>();

    CustomAdapter customAdapter;
    FloatingActionButton add_button;
    RecyclerView recyclerView;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_books);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        add_button = findViewById(R.id.floatingActionButton);
        recyclerView = findViewById(R.id.RecyclerView1);
        databaseHelper = new DatabaseHelper(viewBooks.this);


        Cursor cursor = databaseHelper.fetchAllData(userIdg);

        if (cursor.getCount() == 0){
            Toast.makeText(viewBooks.this, "No data", Toast.LENGTH_SHORT).show();
        }else{
            while (cursor.moveToNext()){
                bookIds.add(Integer.parseInt(cursor.getString(0)));
                authorName.add(cursor.getString(1));
                bookName.add(cursor.getString(2));
                bookDescription.add(cursor.getString(3));
                bookStatus.add(cursor.getString(4));
                numberOfPages.add(Integer.parseInt(cursor.getString(5)));
                currentPage.add(Integer.parseInt(cursor.getString(6)));
                createdAt.add(cursor.getString(8));
            }
        }

        customAdapter = new CustomAdapter(viewBooks.this, bookIds, authorName, bookName);
        recyclerView.setAdapter(customAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewBooks.this));

        add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(viewBooks.this, CreateBook.class);
                startActivity(intent);
            }
        });

    }

//    void addData(){
//        Cursor cursor = databaseHelper.fetchAllData(userIdg);
//        if (cursor.getCount() == 0){
//            Toast.makeText(viewBooks.this, "No data", Toast.LENGTH_SHORT).show();
//        }else{
//            while (cursor.moveToNext()){
//                bookIds.add(Integer.parseInt(cursor.getString(0)));
//                authorName.add(cursor.getString(1));
//                bookName.add(cursor.getString(2));
//                bookDescription.add(cursor.getString(3));
//                bookStatus.add(cursor.getString(4));
//                numberOfPages.add(Integer.parseInt(cursor.getString(5)));
//                currentPage.add(Integer.parseInt(cursor.getString(6)));
//                createdAt.add(cursor.getString(8));
//            }
//        }
//
//
//    }

}

package com.example.mybooklist.pages;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mybooklist.MainActivity;
import com.example.mybooklist.R;
import com.example.mybooklist.utils.BookValidation;
import com.example.mybooklist.utils.DatabaseHelper;

import java.util.ArrayList;

public class CreateBook extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    EditText authorName, bookName, bookDescription,  numberOfPages, currentPage;
    Button addBook;
    Spinner bookStatus;
    String bookStatus_str;

    Integer UserId;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        databaseHelper = new DatabaseHelper(CreateBook.this);
        authorName = findViewById(R.id.editTextText_AuthorName);
        bookName = findViewById(R.id.editTextText2_bookName);
        bookDescription = findViewById(R.id.editTextText3_bookDescription);
        UserId = MainActivity.userIdg;
        numberOfPages = findViewById(R.id.editTextNumberSigned_NumberOfPages);
        currentPage = findViewById(R.id.editTextNumberSigned2_CurrentPage);
        addBook = findViewById(R.id.addBook);
        ArrayList<String> bookNames = databaseHelper.getBooks(UserId);

        bookStatus = findViewById(R.id.bookStatus);
        bookStatus.setOnItemSelectedListener(this);


        addBook.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
               String authorName_str = authorName.getText().toString();
               String bookName_str = bookName.getText().toString();
               String bookDescription_str = bookDescription.getText().toString();
               String bookStatus_str = bookStatus.getSelectedItem().toString();
               Integer numberOfPagers_in = Integer.parseInt((numberOfPages.getText().toString()));
               Integer currentPage_in = Integer.parseInt(currentPage.getText().toString());


               boolean isValid = true;

                if (BookValidation.validateString(authorName_str) || BookValidation.containsNumbers(authorName_str))
                {
                    authorName.setError("Kindly write a proper author name");
                    isValid = false;

                }if (BookValidation.validateString(bookName_str)){

                    bookName.setError("Kindly write a proper book name");
                    isValid = false;
                }if (bookNames.contains(bookName_str)){

                    bookName.setError("book name " + bookName_str +  "is already exists");
                    isValid = false;
                }if (BookValidation.validateString(bookDescription_str)){

                    bookDescription.setError("Kindly write a proper book description");
                    isValid = false;
                }if (currentPage_in > numberOfPagers_in){
                    currentPage.setError("Number of current page should be equal or less than number of pages");
                    isValid = false;

                }

                if(isValid){
                    databaseHelper.createBook(authorName_str,bookName_str,bookDescription_str, bookStatus_str, numberOfPagers_in, currentPage_in, UserId);
                    Toast.makeText(CreateBook.this, "Book Added", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(CreateBook.this, viewBooks.class);
                    startActivity(intent);
                }

            }
        });

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        bookStatus_str = bookStatus.getSelectedItem().toString();

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}
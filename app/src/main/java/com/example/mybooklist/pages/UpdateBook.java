package com.example.mybooklist.pages;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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

public class UpdateBook extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText authorName, bookName, bookDescription,  numberOfPages, currentPage;
    Button uppdatebtn;
    Spinner bookStatus;
    DatabaseHelper databaseHelper;
    Integer UserId ;

    String authorName_str ,bookName_str ,  bookDescription_str, bookStatus_str ;
    Integer numberOfPagers_in , currentPage_in, bookId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(UpdateBook.this);
        authorName = findViewById(R.id.update_AuthorName);
        bookName = findViewById(R.id.update_bookName);
        bookDescription = findViewById(R.id.update_bookDescription);
        UserId = MainActivity.userIdg;
        numberOfPages = findViewById(R.id.update_NumberOfPages);
        currentPage = findViewById(R.id.update_CurrentPage);
        uppdatebtn = findViewById(R.id.update_Book);
        ArrayList<String> bookNames = databaseHelper.getBooks(UserId);

        bookStatus = findViewById(R.id.update_bookStatus);
        bookStatus.setOnItemSelectedListener(this);

        uppdatebtn.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
                 authorName_str = authorName.getText().toString();
                 bookName_str = bookName.getText().toString();
                 bookDescription_str = bookDescription.getText().toString();
                 bookStatus_str = bookStatus.getSelectedItem().toString();
                 numberOfPagers_in = Integer.parseInt((numberOfPages.getText().toString()));
                 currentPage_in = Integer.parseInt(currentPage.getText().toString());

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
                    databaseHelper.updateBook(bookId,authorName_str,bookName_str,bookDescription_str, bookStatus_str, numberOfPagers_in, currentPage_in, UserId);
                    Toast.makeText(UpdateBook.this, "Book Added", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(UpdateBook.this, viewBooks.class);
                    startActivity(intent);
                }
            }
        });


        getAndSetIntentData();
    }

    void getAndSetIntentData(){
        if (getIntent().hasExtra("id") && getIntent().hasExtra("name") && getIntent().hasExtra("author") && getIntent().hasExtra("bookDescription") &&
                getIntent().hasExtra("bookStatus") && getIntent().hasExtra("numberOfPages") && getIntent().hasExtra("currentPage") ){

            bookId = Integer.parseInt((getIntent().getStringExtra("id")));
            bookName_str = getIntent().getStringExtra("name");
            authorName_str = getIntent().getStringExtra("author");
            bookDescription_str = getIntent().getStringExtra("bookDescription");
            bookStatus_str = getIntent().getStringExtra("bookStatus");
            numberOfPagers_in = Integer.parseInt((getIntent().getStringExtra("numberOfPages")));
            currentPage_in = Integer.parseInt((getIntent().getStringExtra("currentPage")));
        }
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        bookStatus_str = bookStatus.getSelectedItem().toString();

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

}
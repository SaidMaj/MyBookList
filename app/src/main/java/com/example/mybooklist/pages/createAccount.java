package com.example.mybooklist.pages;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mybooklist.MainActivity;
import com.example.mybooklist.R;
import com.example.mybooklist.utils.DatabaseHelper;
import com.example.mybooklist.utils.ValidationHelper;

import java.util.ArrayList;

public class createAccount extends AppCompatActivity {

    Button createAccount_btn;
    EditText email, password, phoneNumber, userName;
    TextView login_textview;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        createAccount_btn = findViewById(R.id.create_account_ca_btn);
        email =  findViewById(R.id.editTextTextEmailAddress_ca);
        password = findViewById(R.id.editTextTextPassword_ca);
        phoneNumber = findViewById(R.id.editTextTextPhoneNumber_ca);
        userName = findViewById(R.id.editTextTextUserName_ca);
        login_textview = findViewById(R.id.link_to_log_in_ca);
        databaseHelper = new DatabaseHelper(createAccount.this);

        createAccount_btn.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {

                boolean userInputIsValid = true;
                String email_str = email.getText().toString();
                String password_str = password.getText().toString();
                String phoneNumber_str = phoneNumber.getText().toString();
                String userName_str = userName.getText().toString();
                ArrayList<String> emails = databaseHelper.getEmails();
                ArrayList<String> phones = databaseHelper.getPhoneNumbers();

                System.out.println(email_str);
                System.out.println(ValidationHelper.isValidEmail(email_str));

                if (!ValidationHelper.isValidEmail(email_str)){
                    userInputIsValid = false;
                    email.setError("Kindly make sure that email is written in this format name@domain.extension");
                }
                if (emails.contains(email_str)){
                    userInputIsValid = false;
                    email.setError("The email already exists");

                }
                if (!ValidationHelper.isValidPassword(password_str)){
                    userInputIsValid = false;
                    password.setError("Kindly make sure that password is vaild ");
                }
                if (!ValidationHelper.isValidUserName(userName_str)){
                    userInputIsValid = false;
                    userName.setError("Kindly make sure that user name is valid ");
                }if (! ValidationHelper.isValidPhoneNumber(phoneNumber_str)){
                    userInputIsValid = false;
                    phoneNumber.setError("Kindly make sure that phone number is valid, remove any spacces ");
                }
                if (phones.contains(phoneNumber_str)){
                    userInputIsValid = false;
                    phoneNumber.setError("phone number already exists");
                }

                if(userInputIsValid){
                    databaseHelper.createAccount(userName_str,email_str ,phoneNumber_str, password_str);
                    MainActivity.userIdg = databaseHelper.getUserId(email_str);
                    Intent intent = new Intent(createAccount.this, viewBooks.class);
                    startActivity(intent);
                }

            }
        });

        login_textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(createAccount.this, Login.class);
                startActivity(intent);
            }
        });
    }
}
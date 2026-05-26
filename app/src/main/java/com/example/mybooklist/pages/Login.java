package com.example.mybooklist.pages;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mybooklist.MainActivity;
import com.example.mybooklist.R;
import com.example.mybooklist.utils.DatabaseHelper;

import java.util.ArrayList;

public class Login extends AppCompatActivity {
    EditText email, password;
    Button login_btn;
    TextView createAccount_textview;
    DatabaseHelper databaseHelper = new DatabaseHelper(Login.this);


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        login_btn = findViewById(R.id.Login_btn_ln);
        email = findViewById(R.id.editTextEmailAddress_ln);
        password = findViewById(R.id.editTextPassword_ln);
        createAccount_textview = findViewById(R.id.link_to_create_account);
        ArrayList<String> emails = databaseHelper.getEmails();


        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isValid = true;
                String email_str = email.getText().toString();
                String password_str = password.getText().toString();
                String ActualPassword = databaseHelper.getEmailPassword(email_str);

                if(!emails.contains(email_str)){
                    email.setError("Kindly Create An Account This email " + email_str + "is not exists");
                    isValid = false;
                }
                if (!password_str.equals(ActualPassword)){
                    password.setError("Kindly enter the right password, password is wrong");
                    isValid = false;

                }

                if(isValid){
                    Toast.makeText(Login.this, "Login successfully", Toast.LENGTH_SHORT).show();
                    MainActivity.userIdg = databaseHelper.getUserId(email_str);
                    Intent intent = new Intent(Login.this, viewBooks.class);
                    startActivity(intent);

                }else{
                    Toast.makeText(Login.this, "Login failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        createAccount_textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, createAccount.class);
                startActivity(intent);
            }
        });
    }

}


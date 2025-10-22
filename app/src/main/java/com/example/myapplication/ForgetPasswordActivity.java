package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgetPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        EditText etUsername = findViewById(R.id.etUsername);
        Button btnRetrieve = findViewById(R.id.btnRetrieve);
        TextView tvPasswordResult = findViewById(R.id.tvPasswordResult);

        btnRetrieve.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();

            if (username.isEmpty()) {
                Toast.makeText(this, "Please enter your username", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences sharedPref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
            String savedUsername = sharedPref.getString("username", "admin"); // default admin
            String savedPassword = sharedPref.getString("password", "1234");   // default password

            if (username.equals(savedUsername)) {
                tvPasswordResult.setText("Your password is: " + savedPassword);
            } else {
                tvPasswordResult.setText("Username not found!");
            }
        });
    }
}

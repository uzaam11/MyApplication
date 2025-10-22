package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etName = findViewById(R.id.etName);
        EditText etPassword = findViewById(R.id.etPassword);
        TextView tvMessage = findViewById(R.id.tvMessage);

        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnRegisterPage = findViewById(R.id.btnRegisterPage);
        Button btnForgotPassword = findViewById(R.id.btnForgotPassword);

        // Reset fields
        btnReset.setOnClickListener(v -> {
            etName.setText("");
            etPassword.setText("");
            tvMessage.setText("");
            Toast.makeText(MainActivity.this, "Fields are cleared!", Toast.LENGTH_SHORT).show();
        });

        // Navigate to Register screen
        btnRegisterPage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Navigate to Forgot Password screen
        btnForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ForgetPasswordActivity.class);
            startActivity(intent);
        });

        // Login
        btnLogin.setOnClickListener(v -> {
            String strName = etName.getText().toString().trim();
            String strPassword = etPassword.getText().toString().trim();

            if(strName.isEmpty()) {
                Toast.makeText(this, "Enter username", Toast.LENGTH_SHORT).show();
                return;
            }
            if(strPassword.isEmpty()) {
                Toast.makeText(this, "Enter password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Load saved credentials
            SharedPreferences sharedPref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
            String savedUsername = sharedPref.getString("username", "admin");
            String savedPassword = sharedPref.getString("password", "1234");

            if(strName.equals(savedUsername) && strPassword.equals(savedPassword)) {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("username", strName);
                startActivity(intent);
                finish();
            } else {
                tvMessage.setText("Invalid username or password!");
                Toast.makeText(this, "Login Failed!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

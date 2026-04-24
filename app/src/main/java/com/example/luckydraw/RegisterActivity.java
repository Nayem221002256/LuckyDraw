package com.example.luckydraw;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        View registerRoot = findViewById(R.id.registerRoot);
        TextView backBtn = findViewById(R.id.registerBackBtn);
        EditText nameInput = findViewById(R.id.registerNameInput);
        EditText identifierInput = findViewById(R.id.registerIdentifierInput);
        EditText passwordInput = findViewById(R.id.registerPasswordInput);
        EditText confirmPasswordInput = findViewById(R.id.registerConfirmPasswordInput);
        Button createAccountBtn = findViewById(R.id.createAccountBtn);

        final int baseLeft = registerRoot.getPaddingLeft();
        final int baseTop = registerRoot.getPaddingTop();
        final int baseRight = registerRoot.getPaddingRight();
        final int baseBottom = registerRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(registerRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            registerRoot.setPadding(
                    baseLeft,
                    baseTop + systemBars.top,
                    baseRight,
                    baseBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(registerRoot);

        backBtn.setOnClickListener(v -> finish());

        createAccountBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String identifier = identifierInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            String confirmPassword = confirmPasswordInput.getText().toString().trim();

            if (name.isEmpty() || identifier.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 4) {
                Toast.makeText(this, "Password must be at least 4 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Password and confirm password do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            AuthManager.register(this, name, identifier, password);
            Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}

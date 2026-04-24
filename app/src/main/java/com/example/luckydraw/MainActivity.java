package com.example.luckydraw;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button loginBtn;
    Button registerBtn;
    Button guestBtn;
    TextView titleText;
    TextView forgotText;
    EditText emailInput;
    EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View mainRoot = findViewById(R.id.mainRoot);
        loginBtn = findViewById(R.id.loginBtn);
        registerBtn = findViewById(R.id.registerBtn);
        guestBtn = findViewById(R.id.guestBtn);
        titleText = findViewById(R.id.titleText);
        forgotText = findViewById(R.id.forgotText);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);

        final int baseLeft = mainRoot.getPaddingLeft();
        final int baseTop = mainRoot.getPaddingTop();
        final int baseRight = mainRoot.getPaddingRight();
        final int baseBottom = mainRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(mainRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            mainRoot.setPadding(
                    baseLeft,
                    baseTop + systemBars.top,
                    baseRight,
                    baseBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(mainRoot);

        // 🔥 Title color split
        String text = "Welcome to LuckyDraw";
        SpannableString spannable = new SpannableString(text);

        spannable.setSpan(
                new ForegroundColorSpan(Color.BLACK),
                0, 11,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        spannable.setSpan(
                new ForegroundColorSpan(Color.parseColor("#2E7DFF")),
                11, text.length(),
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        titleText.setText(spannable);

        // Button click
        loginBtn.setOnClickListener(v -> {
            String identifier = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (identifier.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter phone/email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!AuthManager.hasRegisteredUser(this)) {
                Toast.makeText(this, "No account found. Please register first.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!AuthManager.isIdentifierRegistered(this, identifier)) {
                Toast.makeText(this, "No account found with this phone/email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!AuthManager.isCorrectPassword(this, password)) {
                Toast.makeText(this, "Wrong password", Toast.LENGTH_SHORT).show();
                return;
            }

            startActivity(new Intent(MainActivity.this, HomeActivity.class));
        });

        registerBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegisterActivity.class))
        );

        guestBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HomeActivity.class));
        });

        forgotText.setOnClickListener(v ->
            startActivity(new Intent(MainActivity.this, ForgotPasswordActivity.class))
        );
    }
}
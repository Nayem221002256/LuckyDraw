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

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        View forgotRoot = findViewById(R.id.forgotRoot);
        TextView backBtn = findViewById(R.id.forgotBackBtn);
        EditText identifierInput = findViewById(R.id.forgotIdentifierInput);
        EditText newPasswordInput = findViewById(R.id.forgotNewPasswordInput);
        EditText confirmPasswordInput = findViewById(R.id.forgotConfirmPasswordInput);
        Button resetBtn = findViewById(R.id.resetPasswordBtn);

        final int baseLeft = forgotRoot.getPaddingLeft();
        final int baseTop = forgotRoot.getPaddingTop();
        final int baseRight = forgotRoot.getPaddingRight();
        final int baseBottom = forgotRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(forgotRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            forgotRoot.setPadding(
                    baseLeft,
                    baseTop + systemBars.top,
                    baseRight,
                    baseBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(forgotRoot);

        backBtn.setOnClickListener(v -> finish());

        resetBtn.setOnClickListener(v -> {
            String identifier = identifierInput.getText().toString().trim();
            String newPassword = newPasswordInput.getText().toString().trim();
            String confirmPassword = confirmPasswordInput.getText().toString().trim();

            if (identifier.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPassword.length() < 4) {
                Toast.makeText(this, "Password must be at least 4 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                Toast.makeText(this, "Password and confirm password do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean resetDone = AuthManager.resetPassword(this, identifier, newPassword);
            if (!resetDone) {
                Toast.makeText(this, "No account found with this phone/email", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Password reset successful", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}

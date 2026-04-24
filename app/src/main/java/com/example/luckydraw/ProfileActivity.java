package com.example.luckydraw;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        View profileRoot = findViewById(R.id.profileRoot);
        final int basePaddingLeft = profileRoot.getPaddingLeft();
        final int basePaddingTop = profileRoot.getPaddingTop();
        final int basePaddingRight = profileRoot.getPaddingRight();
        final int basePaddingBottom = profileRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(profileRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            profileRoot.setPadding(
                    basePaddingLeft,
                    basePaddingTop + systemBars.top,
                    basePaddingRight,
                    basePaddingBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(profileRoot);

        TextView backText = findViewById(R.id.profileBackText);
        backText.setOnClickListener(v -> finish());
    }
}

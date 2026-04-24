package com.example.luckydraw;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class HomeActivity extends AppCompatActivity {

    GridLayout grid;
    LinearLayout topHeader;
    LinearLayout bottomNavBar;
    LinearLayout selectedContainer;
    Button buyBtn;
    Button resultBtn;
    View notificationBar;
    LinearLayout navHome;
    LinearLayout navResults;
    LinearLayout navProfile;

    final ArrayList<Integer> selected = new ArrayList<>();
    final Set<Integer> selectedSet = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        View homeRoot = findViewById(R.id.homeRoot);
        topHeader = findViewById(R.id.topHeader);
        bottomNavBar = findViewById(R.id.bottomNavBar);
        grid = findViewById(R.id.gridNumbers);
        selectedContainer = findViewById(R.id.selectedContainer);
        buyBtn = findViewById(R.id.buyBtn);
        resultBtn = findViewById(R.id.resultBtn);
        notificationBar = findViewById(R.id.notificationBar);
        navHome = findViewById(R.id.navHome);
        navResults = findViewById(R.id.navResults);
        navProfile = findViewById(R.id.navProfile);

        final int topHeaderPaddingLeft = topHeader.getPaddingLeft();
        final int topHeaderPaddingTop = topHeader.getPaddingTop();
        final int topHeaderPaddingRight = topHeader.getPaddingRight();
        final int topHeaderPaddingBottom = topHeader.getPaddingBottom();

        final int bottomNavPaddingLeft = bottomNavBar.getPaddingLeft();
        final int bottomNavPaddingTop = bottomNavBar.getPaddingTop();
        final int bottomNavPaddingRight = bottomNavBar.getPaddingRight();
        final int bottomNavPaddingBottom = bottomNavBar.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(homeRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            topHeader.setPadding(
                topHeaderPaddingLeft,
                topHeaderPaddingTop + systemBars.top,
                topHeaderPaddingRight,
                topHeaderPaddingBottom
            );

            bottomNavBar.setPadding(
                bottomNavPaddingLeft,
                bottomNavPaddingTop,
                bottomNavPaddingRight,
                bottomNavPaddingBottom + systemBars.bottom
            );

            return insets;
        });
        ViewCompat.requestApplyInsets(homeRoot);

        for (int number = 1; number <= 50; number++) {
            Button btn = new Button(this);
            btn.setText(String.valueOf(number));
            btn.setAllCaps(false);
            btn.setTextColor(Color.parseColor("#374B67"));
            btn.setTextSize(14);

            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Color.parseColor("#E9EDF5"));
            bg.setCornerRadius(dpToPx(6));
            btn.setBackground(bg);

            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
            layoutParams.width = 0;
            layoutParams.height = dpToPx(40);
            layoutParams.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            layoutParams.setMargins(dpToPx(3), dpToPx(3), dpToPx(3), dpToPx(3));
            btn.setLayoutParams(layoutParams);

            btn.setOnClickListener(v -> {
                int num = Integer.parseInt(btn.getText().toString());
                if (selectedSet.contains(num)) {
                    selectedSet.remove(num);
                    selected.remove(Integer.valueOf(num));
                    btn.setTextColor(Color.parseColor("#374B67"));
                    GradientDrawable normalBg = new GradientDrawable();
                    normalBg.setColor(Color.parseColor("#E9EDF5"));
                    normalBg.setCornerRadius(dpToPx(6));
                    btn.setBackground(normalBg);
                } else {
                    if (selected.size() >= 5) {
                        Toast.makeText(this, "You can select up to 5 numbers", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    selectedSet.add(num);
                    selected.add(num);
                    btn.setTextColor(Color.WHITE);
                    GradientDrawable activeBg = new GradientDrawable();
                    activeBg.setColor(Color.parseColor("#1E66D0"));
                    activeBg.setCornerRadius(dpToPx(6));
                    btn.setBackground(activeBg);
                }
                renderSelectedNumbers();
            });

            grid.addView(btn);
        }

        buyBtn.setOnClickListener(v -> {
            if (selected.size() != 5) {
                Toast.makeText(this, "Please pick exactly 5 numbers", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Ticket purchase successful", Toast.LENGTH_SHORT).show();
            openResultScreen();
        });

        resultBtn.setOnClickListener(v -> {
            if (selected.size() != 5) {
                Toast.makeText(this, "Please pick exactly 5 numbers", Toast.LENGTH_SHORT).show();
                return;
            }
            openResultScreen();
        });

        notificationBar.setOnClickListener(v ->
            Toast.makeText(this, "No new notifications", Toast.LENGTH_SHORT).show()
        );

        navHome.setOnClickListener(v ->
            Toast.makeText(this, "You are already on Home", Toast.LENGTH_SHORT).show()
        );

        navResults.setOnClickListener(v -> openResultScreen());

        navProfile.setOnClickListener(v ->
            startActivity(new Intent(HomeActivity.this, ProfileActivity.class))
        );

        renderSelectedNumbers();
    }

    private void renderSelectedNumbers() {
        selectedContainer.removeAllViews();

        if (selected.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("No number selected");
            emptyText.setTextColor(Color.parseColor("#8A97AE"));
            selectedContainer.addView(emptyText);
            return;
        }

        for (int number : selected) {
            TextView chip = new TextView(this);
            chip.setText(String.valueOf(number));
            chip.setTextColor(Color.WHITE);
            chip.setTextSize(16);
            chip.setPadding(dpToPx(14), dpToPx(8), dpToPx(14), dpToPx(8));

            GradientDrawable chipBg = new GradientDrawable();
            chipBg.setShape(GradientDrawable.OVAL);
            chipBg.setColor(Color.parseColor("#F5A623"));
            chip.setBackground(chipBg);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(dpToPx(6), 0, dpToPx(6), 0);
            chip.setLayoutParams(params);
            selectedContainer.addView(chip);
        }
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    private void openResultScreen() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putIntegerArrayListExtra("selected_numbers", selected);
        startActivity(intent);
    }
}
package com.example.luckydraw;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        View resultRoot = findViewById(R.id.resultRoot);
        TextView backBtn = findViewById(R.id.backBtn);
        TextView dateText = findViewById(R.id.dateText);
        TextView resultIcon = findViewById(R.id.resultIcon);
        TextView resultMessage = findViewById(R.id.resultMessage);
        TextView winningLabel = findViewById(R.id.winningLabel);
        TextView yourNumbersLabel = findViewById(R.id.yourNumbersLabel);
        View dividerBeforeYourNumbers = findViewById(R.id.dividerBeforeYourNumbers);
        LinearLayout winningContainer = findViewById(R.id.winningContainer);
        LinearLayout yourNumbersContainer = findViewById(R.id.yourNumbersContainer);
        Button playAgainBtn = findViewById(R.id.playAgainBtn);

        final int rootPaddingLeft = resultRoot.getPaddingLeft();
        final int rootPaddingTop = resultRoot.getPaddingTop();
        final int rootPaddingRight = resultRoot.getPaddingRight();
        final int rootPaddingBottom = resultRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(resultRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            resultRoot.setPadding(
                rootPaddingLeft,
                rootPaddingTop + systemBars.top,
                rootPaddingRight,
                rootPaddingBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(resultRoot);

        ArrayList<Integer> selectedNumbers = getIntent().getIntegerArrayListExtra("selected_numbers");
        ArrayList<Integer> winningNumbers = new ArrayList<>(Arrays.asList(1, 2, 5, 6, 7, 8, 9, 10, 12, 14, 16, 20, 22, 23, 29, 30, 40, 45, 55));

        Collections.sort(winningNumbers);
        dateText.setText("30 April, 2026");

        Set<Integer> winSet = new HashSet<>(winningNumbers);

        if (selectedNumbers == null) {
            selectedNumbers = new ArrayList<>();
        }

        Collections.sort(selectedNumbers);
        boolean isExactWin = !selectedNumbers.isEmpty() && winSet.containsAll(selectedNumbers);

        if (isExactWin) {
            // Show only the winning numbers they picked
            winningLabel.setText("♔ Your Winning Numbers");
            winningLabel.setTextColor(Color.parseColor("#E4A91C"));
            renderWinningBalls(winningContainer, selectedNumbers);
            // Hide your numbers section when you win
            dividerBeforeYourNumbers.setVisibility(View.GONE);
            yourNumbersLabel.setVisibility(View.GONE);
            yourNumbersContainer.setVisibility(View.GONE);
            
            resultIcon.setText("♔");
            resultIcon.setBackgroundResource(R.drawable.bg_success_circle);
            resultIcon.setTextColor(Color.parseColor("#E4A91C"));
            resultIcon.setTextSize(48);
            resultMessage.setTextColor(Color.parseColor("#2FA34A"));
            resultMessage.setText("Congratulations! You Win!");
        } else {
            // When you lose, show winning numbers you got vs missed
            ArrayList<Integer> gotWinningNumbers = new ArrayList<>();
            ArrayList<Integer> missedWinningNumbers = new ArrayList<>(winningNumbers);
            
            // Find winning numbers you picked
            for (int num : selectedNumbers) {
                if (winSet.contains(num)) {
                    gotWinningNumbers.add(num);
                    missedWinningNumbers.remove(Integer.valueOf(num));
                }
            }
            
            // Show winning numbers you got
            if (!gotWinningNumbers.isEmpty()) {
                winningLabel.setText("✓ You Got These Winning Numbers");
                winningLabel.setTextColor(Color.parseColor("#E4A91C"));
                renderWinningBalls(winningContainer, gotWinningNumbers);
            } else {
                winningLabel.setText("✓ Winning Numbers (You Got None)");
                winningLabel.setTextColor(Color.parseColor("#E4A91C"));
                renderWinningBalls(winningContainer, new ArrayList<>());
            }
            
            // Show winning numbers you missed
            dividerBeforeYourNumbers.setVisibility(View.VISIBLE);
            yourNumbersLabel.setVisibility(View.VISIBLE);
            yourNumbersContainer.setVisibility(View.VISIBLE);
            yourNumbersLabel.setText("You Missed These Winning Numbers");
            yourNumbersLabel.setTextColor(Color.parseColor("#E53935"));
            renderWinningBalls(yourNumbersContainer, missedWinningNumbers);
            
            resultIcon.setText("✕");
            resultIcon.setBackgroundResource(R.drawable.bg_error_circle);
            resultIcon.setTextColor(Color.WHITE);
            resultMessage.setTextColor(Color.parseColor("#E53935"));
            resultMessage.setText("Better Luck Next Time");
        }

        backBtn.setOnClickListener(v -> finish());

        playAgainBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void renderBalls(LinearLayout parent, ArrayList<Integer> numbers, Set<Integer> winningSet, boolean winningRow) {
        parent.removeAllViews();

        if (numbers.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("No numbers selected");
            emptyText.setTextColor(Color.parseColor("#8A97AE"));
            parent.addView(emptyText);
            return;
        }

        for (int number : numbers) {
            TextView ball = new TextView(this);
            ball.setText(String.format(Locale.US, "%02d", number));
            ball.setTextSize(13);
            ball.setTextColor(Color.WHITE);
            ball.setPadding(dp(10), dp(10), dp(10), dp(10));

            GradientDrawable shape = new GradientDrawable();
            shape.setShape(GradientDrawable.OVAL);

            boolean matched = winningSet.contains(number);
            if (winningRow) {
                shape.setColor(matched ? Color.parseColor("#E4A91C") : Color.parseColor("#0F58C9"));
            } else {
                if (matched) {
                    shape.setColor(Color.parseColor("#E4A91C"));
                    ball.setTextColor(Color.WHITE);
                } else {
                    shape.setColor(Color.parseColor("#F3F6FB"));
                    shape.setStroke(dp(1), Color.parseColor("#D7DFEC"));
                    ball.setTextColor(Color.parseColor("#34445F"));
                }
            }

            ball.setBackground(shape);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(44), dp(44));
            params.setMargins(dp(4), 0, dp(4), 0);
            ball.setLayoutParams(params);
            ball.setGravity(android.view.Gravity.CENTER);

            parent.addView(ball);
        }
    }

    private void renderWinningBalls(LinearLayout parent, ArrayList<Integer> numbers) {
        parent.removeAllViews();

        if (numbers.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("No winning numbers");
            emptyText.setTextColor(Color.parseColor("#8A97AE"));
            parent.addView(emptyText);
            return;
        }

        for (int number : numbers) {
            TextView ball = new TextView(this);
            ball.setText(String.format(Locale.US, "%02d", number));
            ball.setTextSize(13);
            ball.setTextColor(Color.WHITE);
            ball.setPadding(dp(10), dp(10), dp(10), dp(10));

            GradientDrawable shape = new GradientDrawable();
            shape.setShape(GradientDrawable.OVAL);
            // All winning numbers shown in gold to distinguish them
            shape.setColor(Color.parseColor("#E4A91C"));

            ball.setBackground(shape);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(44), dp(44));
            params.setMargins(dp(4), 0, dp(4), 0);
            ball.setLayoutParams(params);
            ball.setGravity(android.view.Gravity.CENTER);

            parent.addView(ball);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
package com.example.luckydraw;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class BuyTicketsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buy_tickets);

        View buyTicketsRoot = findViewById(R.id.buyTicketsRoot);
        TextView backBtn = findViewById(R.id.backBtn);
        TextView titleText = findViewById(R.id.titleText);
        LinearLayout ticketsContainer = findViewById(R.id.ticketsContainer);
        Button confirmBtn = findViewById(R.id.confirmBtn);
        Button cancelBtn = findViewById(R.id.cancelBtn);

        final int rootPaddingLeft = buyTicketsRoot.getPaddingLeft();
        final int rootPaddingTop = buyTicketsRoot.getPaddingTop();
        final int rootPaddingRight = buyTicketsRoot.getPaddingRight();
        final int rootPaddingBottom = buyTicketsRoot.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(buyTicketsRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            buyTicketsRoot.setPadding(
                rootPaddingLeft,
                rootPaddingTop + systemBars.top,
                rootPaddingRight,
                rootPaddingBottom + systemBars.bottom
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(buyTicketsRoot);

        ArrayList<Integer> selectedNumbers = getIntent().getIntegerArrayListExtra("selected_numbers");

        if (selectedNumbers == null) {
            selectedNumbers = new ArrayList<>();
        }

        final ArrayList<Integer> finalSelectedNumbers = selectedNumbers;
        if (selectedNumbers.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("No tickets selected");
            emptyText.setTextColor(Color.parseColor("#8A97AE"));
            ticketsContainer.addView(emptyText);
        } else {
            titleText.setText("Your Tickets (" + selectedNumbers.size() + ")");

            for (int number : selectedNumbers) {
                TextView ticket = new TextView(this);
                ticket.setText(String.format("%02d", number));
                ticket.setTextSize(18);
                ticket.setTextColor(Color.WHITE);
                ticket.setPadding(dp(20), dp(20), dp(20), dp(20));

                GradientDrawable ticketBg = new GradientDrawable();
                ticketBg.setShape(GradientDrawable.OVAL);
                ticketBg.setColor(Color.parseColor("#1E66D0"));
                ticket.setBackground(ticketBg);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(80), dp(80));
                params.setMargins(dp(10), dp(10), dp(10), dp(10));
                ticket.setLayoutParams(params);
                ticket.setGravity(android.view.Gravity.CENTER);

                ticketsContainer.addView(ticket);
            }
        }

        backBtn.setOnClickListener(v -> finish());

        confirmBtn.setOnClickListener(v -> {
            if (finalSelectedNumbers.isEmpty()) {
                Toast.makeText(this, "Please select at least 1 ticket", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Ticket purchase successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(BuyTicketsActivity.this, ResultActivity.class);
            intent.putIntegerArrayListExtra("selected_numbers", finalSelectedNumbers);
            startActivity(intent);
            finish();
        });

        cancelBtn.setOnClickListener(v -> finish());
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}

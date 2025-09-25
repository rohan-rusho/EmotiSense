package com.oyetolablessingoyewale.imagepuzzle;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputMood;
    private TextView textResult;
    private AppCompatButton btnSuggest, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputMood = findViewById(R.id.inputMood);
        textResult = findViewById(R.id.textResult);
        btnSuggest = findViewById(R.id.btnSuggest);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnSuggest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String moodText = inputMood.getText().toString().trim();
                if (TextUtils.isEmpty(moodText)) {
                    Toast.makeText(MainActivity.this, "Please describe your mood", Toast.LENGTH_SHORT).show();
                    return;
                }
                String emojis = suggestEmojis(moodText);
                textResult.setText(emojis);
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        // You can add share/copy implementation here if needed
    }

    // Simple mood/sentence to emoji mapping (expand as needed)
    private String suggestEmojis(String mood) {
        String lc = mood.toLowerCase();
        if (lc.contains("happy") || lc.contains("excited") || lc.contains("great")) {
            return "😊😁🎉";
        } else if (lc.contains("sad") || lc.contains("down")) {
            return "😢😔";
        } else if (lc.contains("angry") || lc.contains("mad")) {
            return "😡😠";
        } else if (lc.contains("love") || lc.contains("romantic")) {
            return "😍❤️🥰";
        } else if (lc.contains("tired") || lc.contains("sleepy")) {
            return "😴🥱";
        } else if (lc.contains("sick") || lc.contains("unwell")) {
            return "🤒🤕";
        } else if (lc.contains("bored")) {
            return "😐😑";
        } else if (lc.contains("hungry")) {
            return "🍔🍕😋";
        } else if (lc.contains("party")) {
            return "🎉🥳";
        } else if (lc.contains("scared") || lc.contains("afraid")) {
            return "😱😨";
        } else if (lc.contains("confused")) {
            return "😕🤔";
        } else if (lc.contains("thank")) {
            return "🙏😊";
        } else {
            return "🙂"; // default neutral
        }
    }
}
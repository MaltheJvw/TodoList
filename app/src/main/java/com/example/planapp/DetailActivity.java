package com.example.planapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planapp.databinding.ActivityDetailBinding;

// DetailActivity viser den fulde beskrivelse af én begivenhed
public class DetailActivity extends AppCompatActivity {

    // Binding giver direkte adgang til alle views i activity_detail.xml
    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inflate layoutet via binding og sæt det som indholdsskærm
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Hent Event-objektet der blev sendt fra EventAdapter via Intent.putExtra()
        Event event = (Event) getIntent().getSerializableExtra("Event");

        if (event != null) {
            binding.tvDetailName.setText(event.getName());
            binding.tvDetailDate.setText(event.getDate());
            binding.tvDetailDescription.setText(event.getFullDescription());

            // Åbner begivenhedens URL i enhedens standardbrowser via en implicit Intent
            binding.btnOpenBrowser.setOnClickListener(v -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(event.getUrl()));
                startActivity(browserIntent);
            });
        }

        // "Tilbage"-knap: lukker DetailActivity og vender tilbage til MainActivity
        binding.btnBack.setOnClickListener(v -> finish());
    }
}

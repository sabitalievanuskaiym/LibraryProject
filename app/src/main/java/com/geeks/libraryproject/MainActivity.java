package com.geeks.libraryproject;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.geeks.libraryproject.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(this.getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Glide.with(MainActivity.this)
                .load("https://media3.giphy.com/media/v1.Y2lkPTZjMDliOTUyMGlrZXB4emM0bWFibXQ1azdtcXNpaGJwZ2JwaGhhN3Jwa3gzanozZCZlcD12MV9naWZzX3NlYXJjaCZjdD1n/sMrvMJz8g94aeRtSFQ/200w.gif")
                .centerCrop()
                .error(R.drawable.ic_error)
                .placeholder(R.color.gray)
                .into(binding.imageView);

    }
}
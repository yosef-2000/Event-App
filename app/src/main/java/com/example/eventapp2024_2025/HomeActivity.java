package com.example.eventapp2024_2025;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.eventapp2024_2025.databinding.ActivityHomeBinding;

public class HomeActivity extends AppCompatActivity {

    SharedPreferences preferences;
    ActivityHomeBinding binding;

    MyViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        preferences = getSharedPreferences("Events_Preferences", MODE_PRIVATE);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        int userId = preferences.getInt("userId", -1);

        viewModel.getUserByUserId(userId).observe(this, user -> {
            binding.fullNameTv.setText(user.getFulName());
        });

    }

}
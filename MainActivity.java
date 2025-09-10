package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        binding.imageView1.setOnClickListener(view1 -> choose(1));
        binding.imageView2.setOnClickListener(view1 -> choose(2));
        binding.imageView3.setOnClickListener(view1 -> choose(3));
        binding.imageView4.setOnClickListener(view1 -> choose(4));
        binding.imageView5.setOnClickListener(view1 -> choose(5));
        binding.imageView6.setOnClickListener(view1 -> choose(6));
        binding.imageView7.setOnClickListener(view1 -> choose(7));
        binding.imageView8.setOnClickListener(view1 -> choose(8));
    }

    private void choose(int i)
    {
        
    }
}
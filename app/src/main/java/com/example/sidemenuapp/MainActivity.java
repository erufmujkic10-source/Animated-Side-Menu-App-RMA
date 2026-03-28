package com.example.sidemenuapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.sidemenuapp.R;

public class MainActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private LinearLayout menuLayout;
    private FrameLayout contentFrame;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        drawerLayout = findViewById(R.id.drawer_layout);
        menuLayout = findViewById(R.id.left_drawer);
        contentFrame = findViewById(R.id.content_frame);
        setupMenu();
    }
    private void setupMenu() {
        String[] menuItems = {"Home", "Profile", "Settings"};
        int[] icons = {R.drawable.baseline_home_24, R.drawable.baseline_person_24, R.drawable.baseline_settings_24};
        int i = 0;
        for (String item : menuItems) {
            TextView textView = new TextView(this);
            textView.setText(item);
            textView.setTextSize(20);
            textView.setPadding(40, 40, 40, 40);
            textView.setCompoundDrawablesWithIntrinsicBounds(icons[i], 0, 0, 0);
            textView.setCompoundDrawablePadding(20);
            final String itemName = item;
            textView.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
                drawerLayout.closeDrawers();
            });

            menuLayout.addView(textView);
            i++;
        }
    }
}
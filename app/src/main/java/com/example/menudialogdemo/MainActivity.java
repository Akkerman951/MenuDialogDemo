package com.example.menudialogdemo;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.menudialogdemo.databinding.ActivityMainBinding;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import android.content.DialogInterface;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());   // 1
        setContentView(binding.getRoot());                            // 2
        setSupportActionBar(binding.toolbar);                         // 3

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
            );
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        binding.btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showClearDialog();
            }
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            binding.tvStatus.setText("בחרת: הגדרות");
            return true;
        } else if (id == R.id.action_about) {
            binding.tvStatus.setText("בחרת: אודות");
            return true;
        } else if (id == R.id.action_exit) {
            showExitDialog();
            binding.tvStatus.setText("בחרת: יציאה");
            return true;
        }  else if (id == R.id.action_change_theme) {
            int currentMode = AppCompatDelegate.getDefaultNightMode();

            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(
                            AppCompatDelegate.MODE_NIGHT_NO
                );
            } else {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );
            }
            binding.tvStatus.setText("הערכת העיצוב שונתה בהצלחה");
                return true;
            }
        return super.onOptionsItemSelected(item);
    }
    private void showClearDialog() {
        new AlertDialog.Builder(this)
                .setTitle("ניקוי הודעה")
                .setMessage("לנקות את ההודעה שעל המסך?")
                .setPositiveButton("כן", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        binding.tvStatus.setText("");
                    }
                })
                .setNegativeButton("לא", null)
                .show();
    }
    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("יציאה")
                .setMessage("לצאת מהאפליקציה?")
                .setPositiveButton("כן", (dialog, which) -> finish())
                .setNegativeButton("לא", null)
                .show();
    }
}
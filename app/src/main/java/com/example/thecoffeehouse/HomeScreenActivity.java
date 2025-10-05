// File: HomeScreenActivity.java

package com.example.thecoffeehouse;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeScreenActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private ConstraintLayout headerLayout; // Biến để tham chiếu đến Header

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home_screen_activity);

        // Lấy tham chiếu đến các View
        bottomNavigationView = findViewById(R.id.bottom_navigation_view);
        headerLayout = findViewById(R.id.header_layout);

        // Hiển thị Fragment mặc định khi app khởi động
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
            headerLayout.setVisibility(View.VISIBLE); // Hiển thị Header cho HomeFragment
        }

        // Lắng nghe sự kiện click
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                headerLayout.setVisibility(View.VISIBLE); // HIỂN THỊ Header
            } else if (itemId == R.id.nav_order) {
                selectedFragment = new Fragment(); // Sử dụng lớp Fragment thực tế
                headerLayout.setVisibility(View.GONE); // ẨN Header
            } else if (itemId == R.id.nav_store) {
                selectedFragment = new Fragment(); // Sử dụng lớp Fragment thực tế
                headerLayout.setVisibility(View.GONE); // ẨN Header
            } else if (itemId == R.id.nav_promo) {
                selectedFragment = new Fragment(); // Sử dụng lớp Fragment thực tế
                headerLayout.setVisibility(View.GONE); // ẨN Header
            } else if (itemId == R.id.nav_other) {
                selectedFragment = new Fragment(); // Sử dụng lớp Fragment thực tế
                headerLayout.setVisibility(View.GONE); // ẨN Header
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    // Hàm helper để thay thế Fragment
    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.commit();
    }
}
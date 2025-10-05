// File: SplashActivity.java

package com.example.thecoffeehouse;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.firebase.analytics.FirebaseAnalytics;

@SuppressWarnings("deprecation") // Đặt ở đây để áp dụng cho cả lớp, tắt cảnh báo cho hàm cũ
public class SplashActivity extends AppCompatActivity {

    // Thời gian hiển thị màn hình chờ (miliseconds)
    private static final int SPLASH_SCREEN_TIMEOUT = 2500; // 2.5 giây

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Gán layout XML cho Activity này
        setContentView(R.layout.activity_splash);

        // Ghi log sự kiện (tùy chọn, nếu bạn dùng Firebase Analytics)
        FirebaseAnalytics.getInstance(this).logEvent("splash_screen_viewed", null);

        // Gọi hàm để xử lý giao diện toàn màn hình
        hideSystemUI();

        // Sử dụng Handler để trì hoãn việc chuyển sang màn hình chính
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Tạo Intent để mở HomeScreenActivity
            Intent intent = new Intent(SplashActivity.this, HomeScreenActivity.class);
            startActivity(intent);

            // Đóng SplashActivity để người dùng không thể quay lại bằng nút Back
            finish();
        }, SPLASH_SCREEN_TIMEOUT);
    }

    /**
     * Hàm helper để ẩn thanh trạng thái và thanh điều hướng, giúp code trong onCreate gọn hơn.
     */
    private void hideSystemUI() {
        // Cho phép ứng dụng vẽ ra toàn bộ không gian màn hình, bao gồm cả khu vực của các thanh hệ thống
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        // Sử dụng API mới cho Android 11 (API 30) trở lên
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            final WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                // Ẩn cả thanh trạng thái (trên cùng) và thanh điều hướng (dưới cùng)
                controller.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                // Cho phép vuốt từ cạnh để hiện lại các thanh hệ thống một cách tạm thời
                controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            // Dành cho các phiên bản Android cũ hơn (API < 30)
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        }
    }
}
// File: StoreActivity.java

package com.example.thecoffeehouse;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

public class StoreFragment extends AppCompatActivity {

    // Khai báo các biến ở đầu lớp
    private TextView btnToggleView;
    private RecyclerView rvStores;
    private View mapContainer;
    private boolean isMapView = true; // Ban đầu hiển thị bản đồ

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Gán layout XML cho Activity này
        // Hãy chắc chắn rằng bạn đã đổi tên file layout thành "activity_store"
        setContentView(R.layout.activity_store);

        // Các lệnh thực thi phải nằm trong một phương thức như onCreate
        btnToggleView = findViewById(R.id.btn_toggle_view);
        rvStores = findViewById(R.id.rv_stores);
        mapContainer = findViewById(R.id.map_container);

        // Thiết lập trạng thái ban đầu
        updateToggleView();

        btnToggleView.setOnClickListener(v -> {
            isMapView = !isMapView; // Đảo trạng thái
            updateToggleView();
        });

        // ... (Code cài đặt RecyclerView và bản đồ của bạn sẽ được đặt ở đây)
    }

    // Hàm helper để cập nhật giao diện
    private void updateToggleView() {
        if (isMapView) {
            // Hiển thị Bản đồ, ẩn Danh sách
            mapContainer.setVisibility(View.VISIBLE);
            rvStores.setVisibility(View.GONE);
            btnToggleView.setText("Danh sách");
            // Đặt lại icon danh sách
            btnToggleView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_list, 0, 0, 0);
        } else {
            // Hiển thị Danh sách, ẩn Bản đồ
            mapContainer.setVisibility(View.GONE);
            rvStores.setVisibility(View.VISIBLE);
            btnToggleView.setText("Bản đồ");
            // Đặt lại icon bản đồ
            btnToggleView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_map, 0, 0, 0);
        }
    }
}
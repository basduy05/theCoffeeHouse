// File: HomeFragment.java

package com.example.thecoffeehouse;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class HomeFragment extends Fragment {

    // Khai báo tất cả các View và biến cần thiết
    private View rootView;

    // Các biến cho Slideshow
    private ViewPager2 viewPagerBanner;
    private BannerAdapter bannerAdapter;
    private Handler sliderHandler = new Handler(Looper.getMainLooper());
    private Runnable sliderRunnable;

    // Các biến cho Brand Selection
    private ImageView ivBrandTch, ivBrandUniversal, ivBrandFlychef;

    // Các biến cho Flash Sale
    private FlashSaleAdapter flashSaleAdapter;
    private CountDownTimer countDownTimer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_home, container, false);
        return rootView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Gọi các hàm cài đặt giao diện
        setupBannerSlideshow();
        setupBrandSelection();
        setupFlashSale();

        // Logic hiển thị Dialog
        SharedPreferences prefs = requireActivity().getSharedPreferences("AppPrefs", Context.MODE_PRIVATE);
        boolean isDialogShown = prefs.getBoolean("isPromoDialogShown", false);
        if (!isDialogShown) {
            new Handler(Looper.getMainLooper()).postDelayed(this::showPromotionDialog, 1500);
        }
    }

    private void setupBannerSlideshow() {
        viewPagerBanner = rootView.findViewById(R.id.view_pager_banner);

        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.banner_senrise);
        imageList.add(R.drawable.banner_2);
        imageList.add(R.drawable.banner_3);
        imageList.add(R.drawable.banner_4);
        imageList.add(R.drawable.banner_5);
        imageList.add(R.drawable.banner_6);

        bannerAdapter = new BannerAdapter(imageList);
        viewPagerBanner.setAdapter(bannerAdapter);

        sliderRunnable = () -> {
            if (bannerAdapter.getItemCount() > 0) {
                int currentItem = viewPagerBanner.getCurrentItem();
                viewPagerBanner.setCurrentItem((currentItem + 1) % bannerAdapter.getItemCount(), true);
            }
        };

        viewPagerBanner.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                sliderHandler.removeCallbacks(sliderRunnable);
                sliderHandler.postDelayed(sliderRunnable, 4000);
            }
        });
    }

    private void setupBrandSelection() {
        ivBrandTch = rootView.findViewById(R.id.iv_brand_tch);
        ivBrandUniversal = rootView.findViewById(R.id.iv_brand_universal);
        ivBrandFlychef = rootView.findViewById(R.id.iv_brand_flychef);

        if (ivBrandTch != null) {
            ivBrandTch.setSelected(true);
            View.OnClickListener brandClickListener = v -> {
                ivBrandTch.setSelected(false);
                ivBrandUniversal.setSelected(false);
                ivBrandFlychef.setSelected(false);
                v.setSelected(true);
            };
            ivBrandTch.setOnClickListener(brandClickListener);
            ivBrandUniversal.setOnClickListener(brandClickListener);
            ivBrandFlychef.setOnClickListener(brandClickListener);
        }
    }

    private void setupFlashSale() {
        RecyclerView rvFlashSale = rootView.findViewById(R.id.rv_flash_sale);
        TextView tvCountdown = rootView.findViewById(R.id.tv_countdown);

        if (rvFlashSale != null && tvCountdown != null) {
            List<FlashSaleItem> saleItems = new ArrayList<>();
            saleItems.add(new FlashSaleItem(R.drawable.matcha_cheesecake, "Matcha Burnt Cheesecake", "44,000đ", "55,000đ", "-20%"));
            saleItems.add(new FlashSaleItem(R.drawable.burnt_cheesecake, "Burnt Cheesecake", "44,000đ", "55,000đ", "-20%"));
            saleItems.add(new FlashSaleItem(R.drawable.mousse_cacao, "Mousse Cacao", "28,000đ", "35,000đ", "-20%"));

            flashSaleAdapter = new FlashSaleAdapter(requireContext(), saleItems);
            rvFlashSale.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            rvFlashSale.setAdapter(flashSaleAdapter);

            long durationInMillis = TimeUnit.MINUTES.toMillis(59) + TimeUnit.SECONDS.toMillis(59);
            countDownTimer = new CountDownTimer(durationInMillis, 1000) {
                public void onTick(long millisUntilFinished) {
                    long hours = TimeUnit.MILLISECONDS.toHours(millisUntilFinished);
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % 60;
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) % 60;
                    String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds);
                    tvCountdown.setText(timeFormatted);
                }
                public void onFinish() {
                    tvCountdown.setText("Hết hạn!");
                }
            }.start();
        }
    }

    /**
     * *** HÀM CÒN THIẾU: HIỂN THỊ DIALOG QUẢNG CÁO ***
     */
    private void showPromotionDialog() {
        if (getContext() == null || !isAdded()) return;

        final Dialog dialog = new Dialog(requireContext(), R.style.PromotionDialogTheme);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_promotion);

        Window window = dialog.getWindow();
        if (window == null) return;

        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        WindowManager.LayoutParams windowAttributes = window.getAttributes();
        windowAttributes.gravity = Gravity.CENTER;
        window.setAttributes(windowAttributes);

        dialog.setCancelable(true);

        ImageView btnClose = dialog.findViewById(R.id.btn_close_dialog);
        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.setOnDismissListener(dialogInterface -> {
            markDialogAsShown();
        });

        dialog.show();
    }

    /**
     * *** HÀM CÒN THIẾU: LƯU TRẠNG THÁI "ĐÃ HIỂN THỊ" ***
     */
    private void markDialogAsShown() {
        if (getActivity() != null) {
            SharedPreferences prefs = requireActivity().getSharedPreferences("AppPrefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("isPromoDialogShown", true);
            editor.apply();
        }
    }

    // --- Quản lý Vòng đời Fragment ---
    @Override
    public void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 4000);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        sliderHandler.removeCallbacksAndMessages(null);
        rootView = null;
    }
}
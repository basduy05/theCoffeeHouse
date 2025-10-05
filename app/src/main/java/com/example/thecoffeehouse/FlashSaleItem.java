package com.example.thecoffeehouse;


public class FlashSaleItem {
    private int imageResId;     // ID của ảnh trong drawable
    private String name;        // Tên sản phẩm
    private String newPrice;    // Giá mới
    private String oldPrice;    // Giá cũ
    private String discountTag; // Nhãn giảm giá

    public FlashSaleItem(int imageResId, String name, String newPrice, String oldPrice, String discountTag) {
        this.imageResId = imageResId;
        this.name = name;
        this.newPrice = newPrice;
        this.oldPrice = oldPrice;
        this.discountTag = discountTag;
    }

    // Các hàm Getter
    public int getImageResId() { return imageResId; }
    public String getName() { return name; }
    public String getNewPrice() { return newPrice; }
    public String getOldPrice() { return oldPrice; }
    public String getDiscountTag() { return discountTag; }
}
// File: FlashSaleAdapter.java
package com.example.thecoffeehouse;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// *** SỬA LỖI Ở DÒNG NÀY ***
public class FlashSaleAdapter extends RecyclerView.Adapter<FlashSaleAdapter.FlashSaleViewHolder> {

    private Context context;
    private List<FlashSaleItem> itemList;

    public FlashSaleAdapter(Context context, List<FlashSaleItem> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public FlashSaleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_flash_sale, parent, false);
        return new FlashSaleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FlashSaleViewHolder holder, int position) {
        FlashSaleItem currentItem = itemList.get(position);

        holder.productImage.setImageResource(currentItem.getImageResId());
        holder.productName.setText(currentItem.getName());
        holder.newPrice.setText(currentItem.getNewPrice());
        holder.oldPrice.setText(currentItem.getOldPrice());
        holder.discountTag.setText(currentItem.getDiscountTag());

        holder.oldPrice.setPaintFlags(holder.oldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class FlashSaleViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView discountTag, productName, newPrice, oldPrice;

        public FlashSaleViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.iv_product_image);
            discountTag = itemView.findViewById(R.id.tv_discount_tag);
            productName = itemView.findViewById(R.id.tv_product_name);
            newPrice = itemView.findViewById(R.id.tv_new_price);
            oldPrice = itemView.findViewById(R.id.tv_old_price);
        }
    }
}
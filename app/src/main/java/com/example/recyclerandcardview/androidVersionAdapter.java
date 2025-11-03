package com.example.recyclerandcardview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class androidVersionAdapter extends RecyclerView.Adapter<androidVersionAdapter.ViewHolder> {

    // Danh sách dữ liệu
    private final ArrayList<androidVersion> androidList;
    // Callback tới Activity
    private final ItemClicked activity;

    // Interface callback
    public interface ItemClicked {
        void onItemClicked(int index);
    }

    // Constructor
    public androidVersionAdapter(@NonNull Context context, @NonNull ArrayList<androidVersion> list) {
        this.androidList = list;
        this.activity = (ItemClicked) context; // Ép kiểu – đảm bảo Activity implements ItemClicked
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivIcon;
        final TextView tvName;
        final TextView tvVersion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvnam);
            tvVersion = itemView.findViewById(R.id.tvversion);
            ivIcon = itemView.findViewById(R.id.ivicon);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        androidVersion item = androidList.get(position);

        holder.tvName.setText(item.getName());
        holder.tvVersion.setText(item.getVersion());

        // Chuyển về chữ thường để so sánh an toàn
        String prefer = item.getPrefer() == null ? "" : item.getPrefer().trim().toLowerCase();

        int resId;
        switch (prefer) {
            case "phấn phủ zeesea":
                resId = R.drawable.phanphu;
                break;
            case "kem lót":
                resId = R.drawable.kemlot;
                break;
            case "son môi bánh kem":
                resId = R.drawable.android_cupcake;
                break;
            case "son môi":
                resId = R.drawable.son;
                break;
            case "khóa nền":
                resId = R.drawable.khoanen;
                break;
            case "son zeesea":
                resId = R.drawable.sonzeesea;
                break;
            case "kem má hồng":
                resId = R.drawable.son;
                break;
            case "kẻ mắt zeesea":
                resId = R.drawable.kemat;
                break;
            case "lollipop":
                resId = R.drawable.android_cupcake;
                break;
            case "marshmallow":
                resId = R.drawable.android_donut;
                break;
            case "q":
            case "android q":
                resId = R.drawable.phanphu;
                break;
            default:
                // Icon mặc định
                resId = R.drawable.kemat;
                break;
        }

        holder.ivIcon.setImageResource(resId);

        // Gắn sự kiện click cho mỗi item
        holder.itemView.setOnClickListener(v -> {
            if (activity != null) {
                activity.onItemClicked(holder.getBindingAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return androidList.size();
    }

    // Hàm cập nhật danh sách
    public void replaceAll(@NonNull ArrayList<androidVersion> newList) {
        androidList.clear();
        androidList.addAll(newList);
        notifyDataSetChanged();
    }
}

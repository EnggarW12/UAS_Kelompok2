package com.example.kopi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    Context context;
    List<CoffeeModel> list;

    public CartAdapter(Context context, List<CoffeeModel> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CoffeeModel coffee = list.get(position);

        holder.img.setImageResource(coffee.getImage());
        holder.name.setText(coffee.getName());
        holder.price.setText(coffee.getPrice());
        holder.tvQty.setText(String.valueOf(coffee.getQty()));
        try {
            int unitPrice = Integer.parseInt(
                    coffee.getPrice().replace("Rp", "").trim()
            );
            int totalPrice = unitPrice * coffee.getQty();
            holder.price.setText("Rp " + totalPrice);
        } catch (Exception e) {
        }
        holder.btnPlus.setOnClickListener(v -> {
            coffee.setQty(coffee.getQty() + 1);
            notifyItemChanged(position);
        });

        holder.btnMinus.setOnClickListener(v -> {
            if (coffee.getQty() > 1) {
                coffee.setQty(coffee.getQty() - 1);
                notifyItemChanged(position);
            } else {
                list.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, list.size());
                if (context instanceof Cart) {
                    ((Cart) context).recreate();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, price;
        ImageView btnPlus, btnMinus;
        TextView tvQty;

        ViewHolder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgCoffee);
            name = itemView.findViewById(R.id.tvName);
            price = itemView.findViewById(R.id.tvPrice);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            tvQty = itemView.findViewById(R.id.tvQty);
        }
    }
}

package com.example.codigoagente001;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.codigoagente001.db.ShoppingItem;
import com.google.android.material.chip.Chip;
import java.util.List;

public class ShoppingListAdapter extends RecyclerView.Adapter<ShoppingListAdapter.ViewHolder> {
    private List<ShoppingItem> items;
    private final Context context;

    public ShoppingListAdapter(Context context, List<ShoppingItem> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_shopping, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ShoppingItem item = items.get(position);
        holder.tvProductName.setText(item.getProductName());
        holder.tvDate.setText(item.getDate());
        holder.chipStatus.setText(item.getStatus());

        // Configurar color del chip según el estado
        int colorResId = item.getStatus().equals(ShoppingItem.STATUS_PENDING) ?
                        R.color.pending_status : R.color.bought_status;
        holder.chipStatus.setChipBackgroundColorResource(colorResId);

        holder.itemView.setOnClickListener(v -> {
            // Aquí se manejará la edición del item
            // TODO: Implementar la edición
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<ShoppingItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName;
        TextView tvDate;
        Chip chipStatus;

        ViewHolder(View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvDate = itemView.findViewById(R.id.tvDate);
            chipStatus = itemView.findViewById(R.id.chipStatus);
        }
    }
}

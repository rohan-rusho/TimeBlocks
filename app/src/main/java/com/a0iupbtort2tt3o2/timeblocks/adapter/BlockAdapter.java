package com.a0iupbtort2tt3o2.timeblocks.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.a0iupbtort2tt3o2.timeblocks.R;
import com.a0iupbtort2tt3o2.timeblocks.model.TimeBlock;
import java.util.List;

public class BlockAdapter extends RecyclerView.Adapter<BlockAdapter.BlockViewHolder> {
    private List<TimeBlock> blocks;

    public BlockAdapter(List<TimeBlock> blocks) {
        this.blocks = blocks;
    }

    @NonNull
    @Override
    public BlockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_time_block, parent, false);
        return new BlockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BlockViewHolder holder, int position) {
        TimeBlock block = blocks.get(position);
        holder.title.setText(block.getTitle());
        holder.time.setText(block.getStartTime() + " - " + block.getEndTime());
        holder.category.setText("Category: " + block.getCategory());
    }

    @Override
    public int getItemCount() {
        return blocks.size();
    }

    public static class BlockViewHolder extends RecyclerView.ViewHolder {
        TextView title, time, category;

        public BlockViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvBlockTitle);
            time = itemView.findViewById(R.id.tvBlockTime);
            category = itemView.findViewById(R.id.tvBlockCategory);
        }
    }
}

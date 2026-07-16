package com.touhou.gallery.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.touhou.gallery.R;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.util.MediaUrl;

import java.util.ArrayList;
import java.util.List;

public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.Holder> {
    public interface Listener {
        void onCharacterClick(CharacterItem item);
    }

    private final List<CharacterItem> items = new ArrayList<>();
    private final Listener listener;

    public CharacterAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<CharacterItem> newItems) {
        items.clear();
        if (newItems != null) items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_character, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        CharacterItem item = items.get(position);
        holder.name.setText(item.getName());
        holder.title.setText(item.getTitle());
        holder.favorite.setVisibility(item.isFavorite() ? View.VISIBLE : View.GONE);
        Glide.with(holder.image)
                .load(MediaUrl.resolve(item.getImageUrl()))
                .centerCrop()
                .placeholder(R.drawable.ic_app)
                .error(R.drawable.ic_app)
                .into(holder.image);
        holder.itemView.setOnClickListener(view -> listener.onCharacterClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView title;
        final TextView favorite;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ivCharacter);
            name = itemView.findViewById(R.id.tvCharacterName);
            title = itemView.findViewById(R.id.tvCharacterTitle);
            favorite = itemView.findViewById(R.id.tvFavoriteMark);
        }
    }
}


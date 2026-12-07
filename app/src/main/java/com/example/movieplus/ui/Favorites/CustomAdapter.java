package com.example.movieplus.ui.Favorites;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.movieplus.R;
import com.example.movieplus.databinding.FragmentFavoritesBinding;

import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.ViewHolder> {

    List<CustomData> mydata;
    Context context;
    SelectedItem selectedItem;



    public CustomAdapter(List<CustomData> mydata, SelectedItem selectedItem, Context context) {
        this.mydata = mydata;
        this.context = context;
        this.selectedItem = selectedItem;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_favorites_list, parent, false);

        return new ViewHolder(FragmentFavoritesBinding.bind(view));

    }


    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        CustomData customData = mydata.get(position);
        holder.imageView.setImageResource(Integer.parseInt(customData.getImage()));
        holder.textView.setText(customData.getName());
        holder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                selectedItem.onitemClick(customData);

            }
        });

    }



    @Override
    public int getItemCount() {
        return mydata.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public ViewHolder(FragmentFavoritesBinding binding) {
            super(binding.getRoot());
            imageView = binding.customImage;
            textView = binding.customName;
        }

//        @Override
//        public String toString() {
//            return super.toString() + " '" + mContentView.getText() + "'";
//        }
    }
}
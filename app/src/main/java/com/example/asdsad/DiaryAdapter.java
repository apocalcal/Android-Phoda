package com.example.asdsad;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DiaryAdapter extends RecyclerView.Adapter<DiaryAdapter.ViewHolder> implements OnDiaryItemClickListener{

    ArrayList<Diary> items = new ArrayList<Diary>();
    OnDiaryItemClickListener listener;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(viewGroup.getContext());
        View itemView = inflater.inflate(R.layout.diary_item, viewGroup, false);

        return new ViewHolder(itemView, this);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int position) {
        Diary item = items.get(position);
        viewHolder.setItem(item);
    }




    public int getItemCount() {
        return items.size();
    }

    public void addItem(Diary item){
        items.add(item);
    }


    public Diary getItem(int position){
        return items.get(position);
    }

    public void setItems(ArrayList<Diary> items) {
        this.items = items;
    }

    public void setOnItemClickListener(OnDiaryItemClickListener listener){
        this.listener = listener;
    }


    public void onItemClick(ViewHolder holder, View view, int position){
        if(listener != null){
            listener.onItemClick(holder, view, position);
        }
    }


    static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout layout1;
        ImageView picExists;
        TextView title1, location1, datestr1;

        public ViewHolder(View itemView, final OnDiaryItemClickListener listener){
            super(itemView);

            layout1 = itemView.findViewById(R.id.layout1);
            picExists = itemView.findViewById(R.id.picExists);
            title1 = itemView.findViewById(R.id.title1);
            location1 = itemView.findViewById(R.id.location);
            datestr1 = itemView.findViewById(R.id.datestr1);


            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();

                    if(listener != null){
                        listener.onItemClick(ViewHolder.this, view, position);
                    }
                }
            });
        }

        public void setItem(Diary item){
            String picPath = item.getPic();
            if (picPath != null) {
                picExists.setVisibility(View.VISIBLE);
                picExists.setImageURI(Uri.parse("file://"+picPath));
            }
            else{
                picExists.setVisibility(View.GONE);
                picExists.setImageResource(R.drawable.imgnofound);
            }

            title1.setText(item.getTitle());
            location1.setText(item.getlocation());

        }


    }
}














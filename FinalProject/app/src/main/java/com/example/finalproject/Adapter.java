package com.example.finalproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {

    ArrayList<Model> arrayList;
    Context context;

    public Adapter(ArrayList<Model> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_design,null, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter.ViewHolder holder, int position) {
        holder.ques.setText(arrayList.get(position).question);
        holder.ans.setText(arrayList.get(position).answer);

        holder.ques.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(arrayList.get(position).isVisible)
                {
                    holder.ans.setVisibility(View.GONE);
                    holder.answer_line.setVisibility(View.GONE);
                    holder.ques_line.setVisibility(View.VISIBLE);
                    arrayList.get(position).isVisible=false;
                    holder.arrow.setVisibility(View.VISIBLE);
                    holder.arrow.setImageResource(R.drawable.baseline_expand_more_24);

                }
                else
                {
                    holder.ans.setVisibility(View.VISIBLE);
                    holder.answer_line.setVisibility(View.VISIBLE);
                    holder.ques_line.setVisibility(View.GONE);
                    arrayList.get(position).isVisible=true;
                    holder.arrow.setVisibility(View.VISIBLE);
                    holder.arrow.setImageResource(R.drawable.baseline_expand_less_24);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView ques;
        TextView ans;
        RelativeLayout ques_line;
        RelativeLayout answer_line;

        ImageView arrow;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ques=itemView.findViewById(R.id.ques);
            ans=itemView.findViewById(R.id.ans);
            ques_line=itemView.findViewById(R.id.ques_line);
            answer_line=itemView.findViewById(R.id.answer_line);
            arrow=itemView.findViewById(R.id.arrow);
        }
    }
}

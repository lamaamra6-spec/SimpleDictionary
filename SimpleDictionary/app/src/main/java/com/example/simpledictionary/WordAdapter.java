package com.example.simpledictionary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {
    private Context context;
    private ArrayList<Word> wordList;
    public interface OnItemClickListener {
        void onItemClick(int position);
        void onItemLongClick(int position);
    }
    private OnItemClickListener listener;
    public WordAdapter(Context context, ArrayList<Word> wordList, OnItemClickListener listener) {
        this.context = context;
        this.wordList = wordList;
        this.listener = listener;
    }
    @NonNull
    @Override
    public WordAdapter.WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_word, parent, false);
        return new WordViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull WordAdapter.WordViewHolder holder, int position) {
        Word word = wordList.get(position);
        holder.textViewWord.setText(word.getWord());
        holder.textViewMeaning.setText(word.getMeaning());
    }
    @Override
    public int getItemCount() {
        return wordList.size();
    }
    class WordViewHolder extends RecyclerView.ViewHolder {
        TextView textViewWord;
        TextView textViewMeaning;
        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewWord = itemView.findViewById(R.id.textViewWord);
            textViewMeaning = itemView.findViewById(R.id.textViewMeaning);
            itemView.setOnClickListener(v -> {
                listener.onItemClick(getAdapterPosition());
            });
            itemView.setOnLongClickListener(v -> {
                listener.onItemLongClick(getAdapterPosition());
                return true;
            });
        }
    }
}

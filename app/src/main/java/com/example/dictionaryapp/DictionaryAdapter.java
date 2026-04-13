package com.example.dictionaryapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class DictionaryAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Word> wordList;

    public DictionaryAdapter(Context context, ArrayList<Word> wordList) {
        this.context = context;
        this.wordList = wordList;
    }

    @Override
    public int getCount() {
        return wordList.size();
    }

    @Override
    public Object getItem(int position) {
        return wordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        TextView tvWord;
        TextView tvDefinition;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_word, parent, false);
            holder = new ViewHolder();
            holder.tvWord = convertView.findViewById(R.id.tvWord);
            holder.tvDefinition = convertView.findViewById(R.id.tvDefinition);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Word currentWord = wordList.get(position);
        holder.tvWord.setText(currentWord.getWord());
        holder.tvDefinition.setText(currentWord.getDefinition());

        return convertView;
    }
}
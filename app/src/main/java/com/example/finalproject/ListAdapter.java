package com.example.finalproject;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ListAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] date;
    private final String [] title;

public ListAdapter(@NonNull Activity context, String[] title, String[] date){
    super(context, R.layout.list, date);
    this.context = context;
    this.date = date;
    this.title = title;
}

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.list, null, true);

        TextView entryTitle = rowView.findViewById(R.id.entryIndex);
        TextView entryDate = rowView.findViewById(R.id.date);

        entryTitle.setText(title[position]);
        entryDate.setText(date[position]);

        return rowView;
    }

}

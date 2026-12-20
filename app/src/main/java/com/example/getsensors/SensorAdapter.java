package com.example.getsensors;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class SensorAdapter extends BaseAdapter {
    private Context context;
    private List<SensorEntry> sensors;
    private LayoutInflater inflater;

    public SensorAdapter(Context context, List<SensorEntry> sensors) {
        this.context = context;
        this.sensors = sensors;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return sensors.size();
    }

    @Override
    public Object getItem(int position) {
        return sensors.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sensor_item, parent, false);
        }

        TextView nameTextView = convertView.findViewById(R.id.sensor_name_text_view);
        TextView valueTextView = convertView.findViewById(R.id.sensor_value_text_view);

        SensorEntry sensor = sensors.get(position);
        nameTextView.setText(sensor.getName());
        valueTextView.setText(sensor.getValue());

        return convertView;
    }
}

package com.kodetr.siagabencana;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.kodetr.siagabencana.utils.tindercard.Data;
import com.kodetr.siagabencana.utils.tindercard.FlingCardListener;
import com.kodetr.siagabencana.utils.tindercard.SwipeFlingAdapterView;

import java.util.ArrayList;
import java.util.List;

public class InformationActivity extends AppCompatActivity implements FlingCardListener.ActionDownInterface {

    @SuppressLint("StaticFieldLeak")
    public static MyAppAdapter myAppAdapter;
    @SuppressLint("StaticFieldLeak")
    public static ViewHolder viewHolder;
    private ArrayList<Data> al;
    private SwipeFlingAdapterView flingContainer;

    public static void removeBackground() {
        viewHolder.background.setVisibility(View.GONE);
        myAppAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_information);

        flingContainer = findViewById(R.id.frame);

        al = new ArrayList<>();
        if (getIntent().getIntExtra("id", 0) == 1) {
            getSupportActionBar().setSubtitle("Prabencana");
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_1A)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_2A)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_3A)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_4A)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_5A)));
        } else if (getIntent().getIntExtra("id", 0) == 2) {
            getSupportActionBar().setSubtitle("Saat Bencana");
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana.png?alt=media", getString(R.string.content_1B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana.png?alt=media", getString(R.string.content_2B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana.png?alt=media", getString(R.string.content_3B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana.png?alt=media", getString(R.string.content_4B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana2.png?alt=media", getString(R.string.content_5B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana2.png?alt=media", getString(R.string.content_6B)));

            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana_mobil.png?alt=media", getString(R.string.content_7B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana_mobil.png?alt=media", getString(R.string.content_8B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana_mobil2.png?alt=media", getString(R.string.content_8B)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/saatbencana_mobil2.png?alt=media", getString(R.string.content_9B)));
        } else {
            getSupportActionBar().setSubtitle("Pasca Bencanan");
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_1C)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_2C)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_3C)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_4C)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_5C)));
            al.add(new Data("https://firebasestorage.googleapis.com/v0/b/siaga-bencana-6232c.appspot.com/o/prabencana.png?alt=media", getString(R.string.content_6C)));
        }

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        myAppAdapter = new MyAppAdapter(al, InformationActivity.this);
        flingContainer.setAdapter(myAppAdapter);
        flingContainer.setFlingListener(new SwipeFlingAdapterView.onFlingListener() {
            @Override
            public void removeFirstObjectInAdapter() {
            }

            @Override
            public void onLeftCardExit(Object dataObject) {
                al.remove(0);
                myAppAdapter.notifyDataSetChanged();
                //Do something on the left!
                //You also have access to the original object.
                //If you want to use it just cast it (String) dataObject
            }

            @Override
            public void onRightCardExit(Object dataObject) {
                al.remove(0);
                myAppAdapter.notifyDataSetChanged();
            }

            @Override
            public void onAdapterAboutToEmpty(int itemsInAdapter) {

            }

            @Override
            public void onScroll(float scrollProgressPercent) {
                View view = flingContainer.getSelectedView();
                view.findViewById(R.id.background).setAlpha(0);
            }
        });


        // Optionally add an OnItemClickListener
        flingContainer.setOnItemClickListener((itemPosition, dataObject) -> {

            View view = flingContainer.getSelectedView();
            view.findViewById(R.id.background).setAlpha(0);

            myAppAdapter.notifyDataSetChanged();
        });

    }

    @Override
    public void onActionDownPerform() {
        Log.e("action", "bingo");
    }

    public static class ViewHolder {
        @SuppressLint("StaticFieldLeak")
        static FrameLayout background;
        TextView DataText;
        ImageView cardImage;
    }

    public class MyAppAdapter extends BaseAdapter {

        List<Data> parkingList;
        Context context;

        private MyAppAdapter(List<Data> apps, Context context) {
            this.parkingList = apps;
            this.context = context;
        }

        @Override
        public int getCount() {
            return parkingList.size();
        }

        @Override
        public Object getItem(int position) {
            return position;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @SuppressLint("SetTextI18n")
        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {
            View rowView = convertView;

            if (rowView == null) {
                LayoutInflater inflater = getLayoutInflater();
                rowView = inflater.inflate(R.layout.items_information, parent, false);
                // configure view holder
                viewHolder = new ViewHolder();
                viewHolder.DataText = rowView.findViewById(R.id.bookText);
                viewHolder.background = rowView.findViewById(R.id.background);
                viewHolder.cardImage = rowView.findViewById(R.id.cardImage);
                rowView.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) convertView.getTag();
            }

            viewHolder.DataText.setText(parkingList.get(position).getDescription() + "");
            Glide.with(InformationActivity.this).load(parkingList.get(position).getImagePath()).into(viewHolder.cardImage);

            return rowView;
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
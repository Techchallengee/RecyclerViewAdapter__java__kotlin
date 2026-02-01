package com.example.recyclerviewadapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivityJava extends AppCompatActivity {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /*id set karate hai */
        recyclerView = findViewById(R.id.recyclerview);

        /*
        *
        * layout , -> android , custom layout (android.R.layout.simple_list_item_1)
        * layoutManager ko set karana padata hai -> layout ko manage karata hai -> vertical , horizontal, grid
        * layout has fix
        * recyclerview -> adapter set karana padata hai
        *
        * */

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        /**/

        ArrayList<Models> arrayList = new ArrayList<Models>();
        arrayList.add(new Models("First", "second"));
        arrayList.add(new Models("First", "second"));
        arrayList.add(new Models("First", "second"));
        arrayList.add(new Models("First", "second"));
        arrayList.add(new Models("First", "second"));

        MeraAdapter adapter = new MeraAdapter(getApplicationContext(), arrayList);
        recyclerView.setAdapter(adapter);

    }
}
class MeraAdapter extends RecyclerView.Adapter</*ViewHolder*/ MeraAdapter.MeraViewHolder>{

    private Context context;
    private ArrayList<Models> arrayList;

    public MeraAdapter(Context applicationContext, ArrayList<Models> arrayList) {
        this.arrayList = arrayList;
        this.context = applicationContext;
    }

    @NonNull
    @Override
    public MeraAdapter.MeraViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.items, parent, false);
        return new MeraViewHolder(view);


    }

    @Override
    public void onBindViewHolder(@NonNull MeraAdapter.MeraViewHolder holder, int position) {

        Models items = arrayList.get(position);
        holder.textView1.setTextColor(Color.WHITE);
        holder.textView1.setText(items.text1);

        holder.textView2.setTextColor(Color.WHITE);
        holder.textView2.setText(items.text2);

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class MeraViewHolder extends RecyclerView.ViewHolder {
        private TextView textView1;
        private TextView textView2;
        public MeraViewHolder(@NonNull View itemView) {
            super(itemView);
            textView1 = itemView.findViewById(R.id.first);
            textView2 = itemView.findViewById(R.id.second);
        }
    }
}

class Models{
    String text1;
    String text2;

    public Models(String text1, String text2) {
        this.text1 = text1;
        this.text2 = text2;
    }

    public String getText1() {
        return text1;
    }

    public void setText1(String text1) {
        this.text1 = text1;
    }

    public String getText2() {
        return text2;
    }

    public void setText2(String text2) {
        this.text2 = text2;
    }
}
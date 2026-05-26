package com.example.mybooklist.pages;

import static android.os.Build.VERSION_CODES_FULL.R;
import android.content.Intent;
import android.view.View;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mybooklist.R;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.MyViewHolder> {
    private ArrayList<Integer> bookIds = new ArrayList<>();
    private ArrayList<String> authorName = new ArrayList<>();
    private ArrayList<String> bookName = new ArrayList<>();
    private ArrayList<String> bookDescription = new ArrayList<>();
    private ArrayList<String> bookStatus = new ArrayList<>();
    private ArrayList<Integer> currentPage = new ArrayList<>();
    private ArrayList<Integer> numberOfPages = new ArrayList<>();
    private ArrayList<String> createdAt = new ArrayList<>();

    private Context context;
    int position = 0;

    CustomAdapter(Context context, ArrayList<Integer> bookIds, ArrayList<String> authorName, ArrayList<String> bookName) {
        this.context = context;
        this.bookIds = bookIds;
        this.authorName = authorName;
        this.bookName = bookName;
    }


    @NonNull
    @Override
    public CustomAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.book_row, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomAdapter.MyViewHolder holder,final int position) {
        holder.book_ID_txt.setText(String.valueOf(bookIds.get(position)));
        holder.bookName_txt.setText(String.valueOf(bookName.get(position)));
        holder.bookAuthor_txt.setText(String.valueOf(authorName.get(position)));
        holder.mainLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, UpdateBook.class);

                intent.putExtra("id",String.valueOf(bookIds.get(position) ));
                intent.putExtra("name",String.valueOf(bookName.get(position) ));
                intent.putExtra("author",String.valueOf(authorName.get(position) ));
                intent.putExtra("bookDescription",String.valueOf(bookDescription.get(position) ));
                intent.putExtra("bookStatus",String.valueOf(bookStatus.get(position) ));
                intent.putExtra("numberOfPages",String.valueOf(numberOfPages.get(position) ));
                intent.putExtra("currentPage",String.valueOf(currentPage.get(position) ));

                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookIds.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView book_ID_txt, bookAuthor_txt, bookName_txt;
        LinearLayout mainLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            book_ID_txt = itemView.findViewById(R.id.bookID_txt);
            bookAuthor_txt = itemView.findViewById(R.id.book_author_txt);
            bookName_txt = itemView.findViewById(R.id.bookName_txt);
            mainLayout = itemView.findViewById(R.id.LinerLayout_book_row);

        }
    }
}

package com.example.asdsad;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Fragment1 extends Fragment {

    RecyclerView recyclerView;
    DiaryAdapter adapter;
    Context context;
    OnTabItemSelectedListener listener;

    public void onAttach(Context context) {
        super.onAttach(context);

        this.context = context;

        if(context instanceof OnTabItemSelectedListener){
            listener = (OnTabItemSelectedListener) context; // 객체 instanceof 클래스, 자식 instanceof 부모, 클래스 형변환
        }
    }

    @Override
    public void onDetach() {
        super.onDetach(); // 프래그먼트

    if(context != null){
        context = null;
        listener = null;
    }


    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ViewGroup rootView = (ViewGroup) inflater.inflate(R.layout.fragment1, container, false);

        initUI(rootView);

        loadDiary();

        return rootView;
    }

    private void initUI(ViewGroup rootView){

        Button todayWrite = rootView.findViewById(R.id.btnwrite1);
        todayWrite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    if (listener != null){
                        listener.onTabSelected(1);
                    }
            }
        });

        recyclerView = rootView.findViewById(R.id.recyclerView);
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(),3); // 아이템 뷰가 나열되는 형태를 관리
        recyclerView.setLayoutManager(layoutManager);

        adapter = new DiaryAdapter();

        adapter.addItem(new Diary("서울시 성동구", "행복했던 하루", "오랜만에 친구들이랑 함께 놀았다!", "R.drawable.book"));
        adapter.addItem(new Diary("서울시 은평구", "졸리다...", "너무 졸려", "R.drawable.book"));
        adapter.addItem(new Diary("서울시 강동구", "시험", "너무 졸려", "R.drawable.book"));


        recyclerView.setAdapter(adapter);


        adapter.setOnItemClickListener(new OnDiaryItemClickListener() {
            @Override
            public void onItemClick(DiaryAdapter.ViewHolder holder, View view, int position) {
                Diary item = adapter.getItem(position);
                Toast.makeText(getContext(), position + " 번 일기 내용: " + item.contents, Toast.LENGTH_LONG).show();

                /*if (listener != null){
                    listener.showFragment2(item);
                }*/
            }
        });

    }//onCreate

    public int loadDiary() {
        String sql = "select * from " + DiaryDB.TABLE_DIARY;
        DiaryDB database = DiaryDB.getInstance(context);
        int recordCount = 0;
        if (database != null) {
            Cursor outCursor = database.rawQuery(sql);
            recordCount = outCursor.getCount();
            ArrayList<Diary> items = new ArrayList<Diary>();

            for (int i = 0; i < recordCount; i++){
                outCursor.moveToNext();

                String location = outCursor.getString(0);
                String title = outCursor.getString(1);
                String contents = outCursor.getString(2);
                String pic = outCursor.getString(3);

                items.add(new Diary(location, title, contents, pic));
            }
            outCursor.close();

            adapter.setItems(items);
            adapter.notifyDataSetChanged();
        }
        return recordCount;
    }
}//Main



























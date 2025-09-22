package com.example.asdsad;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

public class Fragment3 extends Fragment {
    DatePicker dp;
    EditText edtDiary;
    Button btnWrite;
    String fileName;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ViewGroup rootView = (ViewGroup) inflater.inflate(R.layout.fragment3, container, false);


        initUI(rootView);
        return rootView;
    }

    private void initUI(ViewGroup rootView){
        dp=rootView.findViewById(R.id.datePicker1);
        edtDiary=rootView.findViewById(R.id.edtDiary);
        btnWrite=rootView.findViewById(R.id.btnWrite);
        //현재날짜 가져오기
        Calendar cal = Calendar.getInstance();//현재 날짜 시간정보 가져옴
        int cYear = cal.get(Calendar.YEAR);
        int cMonth = cal.get(Calendar.MONTH);
        int cDay = cal.get(Calendar.DAY_OF_MONTH);//년,월,일 가져와서 각각 임시변수에 저장
        dp.init(cYear, cMonth, cDay, new DatePicker.OnDateChangedListener() {
            @Override
            public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                fileName = Integer.toString(year) + "_" + Integer.toString(monthOfYear + 1)
                        + "_" + Integer.toString(dayOfMonth) + ".txt";
                String str = readDiary(fileName);//diaryStr이 str에 저장
                edtDiary.setText(str);//화면에다 저장된 일기 출력
                btnWrite.setEnabled(true);//버튼 활성화
            }
        });//init
        btnWrite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {//파일 쓰기전용으로 열기
                    FileOutputStream outFs = getContext().openFileOutput(fileName, Context.MODE_PRIVATE);
                    String str = edtDiary.getText().toString();
                    outFs.write(str.getBytes());//쓰기 위해 Byte타입으로 형변환
                    outFs.close();
                    //져장되었다는 안내멘트
                    Toast.makeText(getContext(), fileName+"이 저장됨",
                            Toast.LENGTH_LONG).show();
                }
                catch (IOException e) {
                }
            }
        });//btnWrite
    }
    String readDiary(String fName){
        String diaryStr = null;
        FileInputStream inFs;//read()메소드 사용하기 위함
        try{
            inFs=getContext().openFileInput(fName);//fname으로 파일을 염
            byte[] txt = new byte[500];
            inFs.read(txt);
            inFs.close();
            diaryStr=(new String(txt)).trim();//앞뒤 공백제거 trim
            btnWrite.setText("수정하기");
        }
        catch(IOException e){//파일이 없을 경우 예외처리동작
            edtDiary.setHint("    오늘의 할 일을 입력해 주세요.");
            edtDiary.setText("");
            btnWrite.setText("새로 저장");
        }
        return diaryStr;
    }//readDiary

}

package com.example.asdsad;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Join {

    EditText edtId, edtPw;
    Button btnlogin, btnjoin;
    int IdFlag=0;
    int PwFlag=0;
    OnTabItemSelectedListener listener;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtId=(EditText)findViewById(R.id.edtId);
        edtPw=(EditText)findViewById(R.id.edtPw);
        btnlogin=(Button) findViewById(R.id.btnlogin);
        btnjoin=(Button) findViewById(R.id.btnjoin);

        btnjoin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Join.class);
                startActivity(intent);
            }
        });

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor cursor;
                sqlDB=myHelper.getReadableDatabase();
                cursor=sqlDB.rawQuery("SELECT * FROM JoinTBL;",null);
                String edt1=null;
                String pass1=null;
                String edt2=null;
                String pass2=null;
                IdFlag=0;
                PwFlag=0;
                while (cursor.moveToNext()){
                    edt2=cursor.getString(0);
                    pass2=cursor.getString(1);
                    edt1=edtId.getText().toString();
                    pass1=edtPw.getText().toString();
                    if (edt2.equals(edt1)){
                        IdFlag=1;
                        if (pass2.equals(pass1)){
                            PwFlag=1;
                            Toast.makeText(getApplicationContext(),"로그인 되었습니다.",Toast.LENGTH_LONG).show();
                            Intent intent1 = new Intent(getApplicationContext(),Start.class);
                            startActivity(intent1);
                        }
                        else {
                            Toast.makeText(getApplicationContext(),"일치하지 않습니다.",Toast.LENGTH_LONG).show();
                        }
                    }
                    else {}
                }
                cursor.close();
                sqlDB.close();
                if(IdFlag==0&&PwFlag==0){
                    Toast.makeText(getApplicationContext(),"회원가입이 필요합니다.",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
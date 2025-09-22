package com.example.asdsad;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class Join extends Activity {

    EditText jId, jPw, jName;
    Button j_Registration;
    myDBHelper myHelper;
    SQLiteDatabase sqlDB;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.join);

        final EditText jId = (EditText) findViewById(R.id.jId);
        final EditText jPw = (EditText) findViewById(R.id.jPw);
        final EditText jName = (EditText) findViewById(R.id.jName);
        final Button j_Registration = (Button) findViewById(R.id.j_Registration);
        myHelper = new myDBHelper(this);

        j_Registration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sqlDB = myHelper.getWritableDatabase();
                sqlDB.execSQL("INSERT INTO JoinTBL VALUES ('"+jId.getText().toString()+"','"+jPw.getText().toString()+"','"+jName.getText().toString()+"');");
                sqlDB.close();
                final String nickname = jName.getText().toString();
                Toast.makeText(getApplicationContext(), nickname + "님, 환영합니다.", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                intent.putExtra("Nickname", nickname);
                startActivityForResult(intent,0);
            }
        });
    }

    public static class myDBHelper extends SQLiteOpenHelper {
        public myDBHelper(Context context) {
            super(context, "RegisterDB", null, 1);}

        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE JoinTBL(uId TEXT PRIMARY KEY, uPassword TEXT, uName TEXT);");
        }
        public void onUpgrade(SQLiteDatabase db, int i, int i1){
            db.execSQL("DROP TABLE IF EXISTS JoinTBL");
            onCreate(db);
        }
    }

}

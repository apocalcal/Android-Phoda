package com.example.asdsad;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class Fragment4 extends Fragment {

    ImageView iv;
    Button btnedit, btnlogout;
    String imgName;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ViewGroup rootView = (ViewGroup) inflater.inflate(R.layout.fragment4, container, false);

        initUI(rootView);
        return rootView;

    }

    private void initUI(ViewGroup rootView){

        iv = rootView.findViewById(R.id.iv);
        btnedit = rootView.findViewById(R.id.btnedit);
        btnlogout = rootView.findViewById(R.id.btnlogout);
        iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(intent, 101);
            }
        });

        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity().getApplicationContext(), "로그아웃 되었습니다.", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(getActivity().getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });
        btnedit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(intent, 101);
            }
        });
        try {
            String imgpath = getActivity().getCacheDir() + "/" + imgName;
            Bitmap bm = BitmapFactory.decodeFile(imgpath);
            iv.setImageBitmap(bm);
            Toast.makeText(getActivity().getApplicationContext(), "파일 로드 성공", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == 101) {
                Uri fileUri = intent.getData();
                ContentResolver resolver = getActivity().getContentResolver();
                try {
                    InputStream instream = resolver.openInputStream(fileUri);
                    Bitmap imgBitmap = BitmapFactory.decodeStream(instream);
                    iv.setImageBitmap(imgBitmap);
                    instream.close();
                    saveBitmapToJpeg(imgBitmap);
                } catch (Exception e) {

                }
            }
        }

    public void saveBitmapToJpeg(Bitmap bitmap) {
        File tempFile = new File(getActivity().getCacheDir(), imgName);
        try {
            tempFile.createNewFile();
            FileOutputStream out = new FileOutputStream(tempFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            out.close();

        } catch (Exception e) {

        }
    }

}
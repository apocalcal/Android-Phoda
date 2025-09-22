package com.example.asdsad;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;

public class Fragment2 extends Fragment {

    Context context;
    OnTabItemSelectedListener listener;
    private static final String TAG = "Fragment2";
    OnRequestListener onRequestListener;
    TextView datestr1;
    EditText titleInput, contentsInput, location;
    ImageView picExists;
    File file;
    Bitmap resultPhotoBitmap;
    boolean isPhotoCapture;
    boolean isPhotoFileSave;
    boolean isPhotoCancele;
    int selectPhoto;
    Diary item;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;

        if(context instanceof OnTabItemSelectedListener){
            listener = (OnTabItemSelectedListener) context;
        }

        if (context instanceof  OnRequestListener){
            onRequestListener = (OnRequestListener) context;
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();

        if(context != null) {
            context = null;
            listener = null;
            onRequestListener = null;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ViewGroup rootView = (ViewGroup) inflater.inflate(R.layout.fragment2, container, false);

        initUI(rootView);
        if (onRequestListener != null){
            onRequestListener.onRequest("getCurrentLocation");
        }
        return rootView;
    }

    private void initUI(ViewGroup rootView){

        location = rootView.findViewById(R.id.location);
        datestr1 = rootView.findViewById(R.id.datestr1);
        titleInput = rootView.findViewById(R.id.titleInput);
        contentsInput = rootView.findViewById(R.id.contentsInput);
        picExists = rootView.findViewById(R.id.picExists);

        picExists.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isPhotoCapture || isPhotoFileSave){
                    showDialog(AppConstants.CONTENT_PHOTO_EX);
                } else {
                    showDialog(AppConstants.CONTENT_PHOTO);
                }
            }
        });

        Button btnSave = rootView.findViewById(R.id.btnsave);
        Button btnDelete = rootView.findViewById(R.id.btndelete);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveDiary();
                if (listener != null){
                    listener.onTabSelected(0);
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteDiary();
                if(listener != null){
                    listener.onTabSelected(0);
                }
            }
        });
    }

    // 사진 관련 내부클래스
    public void showDialog (int id){
        AlertDialog.Builder builder = null;

        switch (id){
            case AppConstants.CONTENT_PHOTO:
                builder = new AlertDialog.Builder(context);
                builder.setTitle("사진 선택창");
                builder.setSingleChoiceItems(R.array.array_photo, 0, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        selectPhoto = which;
                    }
                });
                builder.setPositiveButton("선택", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (selectPhoto == 0) {
                            showPhotoCaptureActivity();
                        } else if (selectPhoto == 1){
                            showPhotoSelectionActivity();
                        }
                    }
                });
                builder.setNegativeButton("취소", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
                break;

            case AppConstants.CONTENT_PHOTO_EX:
                builder = new AlertDialog.Builder(context);
                builder.setTitle("사진 메뉴 선택");
                builder.setSingleChoiceItems(R.array.array_photo_ex, 0, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        selectPhoto = which;
                    }
                });
                builder.setPositiveButton("선택", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (selectPhoto == 0) {
                            showPhotoCaptureActivity();
                        } else if (selectPhoto == 1){
                            showPhotoSelectionActivity();
                        } else if (selectPhoto == 2){
                            isPhotoCancele = true;
                            isPhotoCapture = false;
                            picExists.setImageResource(R.drawable.imgnofound);
                        }

                    }
                });
                builder.setNegativeButton("취소", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });
                break;
            default: break;
        }
        assert builder != null;
        AlertDialog dlg = builder.create();
        dlg.show(); // 보여주려면 반드시 show 해 줘야 한다. 이것때문에 오류가 계속 났어...
    }

    @SuppressLint("QueryPermissionsNeeded")
    public void showPhotoCaptureActivity() {
        if (file == null){
            file = createFile();
        }

        Uri fileUri = FileProvider.getUriForFile(context, "com.example.phodaproject.fileprovider", file);
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE); // 카메라로 사진 찍기
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri);
        if (intent.resolveActivity(context.getPackageManager()) != null){
            startActivityForResult(intent, AppConstants.REQ_PHOTO_CAPTURE);
        }
    }

    private File createFile() {
        String filename = createFilename();
        File outFile = new File(context.getFilesDir(), filename);
        Log.d("Main", "File path : " + outFile.getAbsolutePath());

        return outFile;
    }

    public void showPhotoSelectionActivity() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, AppConstants.REQ_PHOTO_SELECTION);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);

        if (intent != null){
            switch (requestCode){
                case AppConstants.REQ_PHOTO_CAPTURE: // 사진 찍을 때
                    Log.d(TAG,"onActivityResult() for REQ_PHOTO_CAPTURE.");
                    Log.d(TAG, "resultCode: "+resultCode);
                    resultPhotoBitmap = decodeSampleBitmapFromResource(file, picExists.getWidth(), picExists.getHeight());
                    picExists.setImageBitmap(resultPhotoBitmap);

                    break;
                case AppConstants.REQ_PHOTO_SELECTION: // 사진 앨범에서 선택할 때
                    Log.d(TAG,"onActivityResult() for REQ_PHOTO_SELECTION.");
                    Uri selectImg = intent.getData();
                    String[] filepathcol = {MediaStore.Images.Media.DATA};

                    Cursor cursor = context.getContentResolver().query(selectImg, filepathcol, null, null, null);
                    cursor.moveToFirst();

                    int colindex = cursor.getColumnIndex(filepathcol[0]);
                    String filepath = cursor.getString(colindex);
                    cursor.close();

                    resultPhotoBitmap = decodeSampleBitmapFromResource(new File(filepath), picExists.getWidth(), picExists.getHeight());
                    picExists.setImageBitmap(resultPhotoBitmap);
                    isPhotoCapture = true;

                    break;
            }
        }
    }
    public static Bitmap decodeSampleBitmapFromResource(File res, int reqWidth, int reqHeight){
        final BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(res.getAbsolutePath(),options);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;

        return BitmapFactory.decodeFile(res.getAbsolutePath(),options);
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight){
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSample = 1;

        if(height>reqHeight || width>reqWidth){

            while ((height /inSample) >= reqHeight && (width /inSample) >= reqWidth){
                inSample *= 2;

            }
        }
        return inSample;
    }
    // 사진 관련 내부클래스 끝



    private String createFilename(){
        Date curdate = new Date();
        return String.valueOf(curdate.getTime());
    }


    public void setDateString(String dateString){

        datestr1.setText(dateString);
    }


    private String savePic() {
        File photoFolder = new File(AppConstants.FOLDER_PHOTO);

        if (!photoFolder.isDirectory()){
            photoFolder.mkdirs();
        }
        String photoFilename = createFilename();
        String picPath = photoFolder + File.separator + photoFilename;

        try {
            FileOutputStream outstream = new FileOutputStream(picPath);
            resultPhotoBitmap.compress(Bitmap.CompressFormat.PNG, 100, outstream);
            outstream.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return picPath;
    }

    private void saveDiary() {
        String location1 = location.getText().toString();
        String title = titleInput.getText().toString();
        String contents = contentsInput.getText().toString();
        String picPath = savePic();
        String sql = "INSERT INTO " + DiaryDB.TABLE_DIARY + " VALUES ('" +location1+ "','" +title + "','" +contents+ "','" +picPath+"');";
        DiaryDB database = DiaryDB.getInstance(context);
        database.execSQL(sql);
    }

    private void deleteDiary() {
        AppConstants.println("삭제합니다.");
        if (item != null){
            String sql =  "delete from " + DiaryDB.TABLE_DIARY ;
            DiaryDB database = DiaryDB.getInstance(context);
            database.execSQL(sql);
        }

    }
    public void setItem(Diary item) {

        this.item = item;
    }
    public class myDBHelper extends SQLiteOpenHelper {
        public myDBHelper(Context context) { super(context, "diaryDB", null, 1);}

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE diaryTBL (_id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, LOCATION TEXT, TITLE TEXT, CONTENTS TEXT, PIC TEXT, CREATE_DATE TIMESTAMP DEFAULT CURRENT_TIMESTAMP);");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS diaryTBL;");
            onCreate(db);
        }
    }

}
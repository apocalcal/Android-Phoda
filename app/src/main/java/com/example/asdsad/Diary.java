package com.example.asdsad;

public class Diary {
    String location;
    String title;
    String contents;
    String pic;

    public Diary(String location, String title, String contents, String pic){
        this.location = location;
        this.title = title;
        this.contents = contents;
        this.pic = pic; // 이미지 경로
    }

    public String getlocation() {
        return location;
    }

    public void setlocation(String address) {
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContents() {
        return contents;
    }

    public void setContents(String contents) {
        this.contents = contents;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

}

package com.media;

public class MediaItem {

    private String title;
    private String type;
    private int id;

    public MediaItem(int id, String title, String type){
        this.title = title;
        this.type = type;
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getType(){
        return type;
    }
}

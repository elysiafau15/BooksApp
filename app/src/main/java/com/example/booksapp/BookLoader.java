package com.example.booksapp;

import android.os.AsyncTask;

public class BookLoader extends AsyncTask<String,Void,String>{

    public interface BookListener{
        void onResult(String result);
    }

    private BookListener listener;

    public BookLoader(BookListener listener){
        this.listener=listener;
    }

    @Override
    protected String doInBackground(String... strings) {
        return NetworkUtils.getBookInfo(strings[0]);
    }

    @Override
    protected void onPostExecute(String s) {
        listener.onResult(s);
    }
}
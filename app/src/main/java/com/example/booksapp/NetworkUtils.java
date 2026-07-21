package com.example.booksapp;

import android.net.Uri;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NetworkUtils {

    private static final String BASE_URL =
            "https://openlibrary.org/search.json";

    public static String getBookInfo(String query){

        HttpURLConnection connection=null;
        BufferedReader reader=null;

        try{

            Uri builtURI = Uri.parse(BASE_URL)
                    .buildUpon()
                    .appendQueryParameter("q", query)
                    .build();

            URL requestURL=new URL(builtURI.toString());

            connection=(HttpURLConnection)requestURL.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            InputStream inputStream=connection.getInputStream();

            reader=new BufferedReader(new InputStreamReader(inputStream));

            StringBuilder builder=new StringBuilder();

            String line;

            while((line=reader.readLine())!=null){
                builder.append(line);
            }

            return builder.toString();

        }catch(Exception e){
            e.printStackTrace();
        }

        finally{

            if(connection!=null)
                connection.disconnect();

            try{
                if(reader!=null)
                    reader.close();
            }catch(Exception e){
                e.printStackTrace();
            }

        }

        return null;

    }

}
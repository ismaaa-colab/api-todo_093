package com.unimus.api_todo;

import java.util.List;

public class TodoResponse {
    boolean status;
    List<Todo> data;

    public  List<Todo> getData(){
        return data;
    }
}
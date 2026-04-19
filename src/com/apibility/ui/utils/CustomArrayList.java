package com.apibility.ui.utils;

import java.util.ArrayList;
import java.util.List;

public class CustomArrayList<T> extends ArrayList<T> {


    public boolean hasIndex(int index){
        return index < size();
    }


    //this method is used, cause initial sublist method returns
    //list, which is somehow linked with original list
    //and if we try to do some operations with original list
    //then we get concurrent modification exception ((
    public List<String> getDeAttachSubList(int startIndex, int endIndex){
        List<String> result = new ArrayList<>();
        for(int i=startIndex; i<=endIndex;i++){
            result.add((String) get(i));
        }
        return result;
    }
}

package com.automationExcercise.utils;

public class TimeManager {
    // screenshots - logs - reports
    public static String getTimestamp(){
        return new java.text.SimpleDateFormat("yyyy-mm-dd_hh-mm-ss").format(new java.util.Date());
    }
    //unique timestamp for each data
    public static String getSimpleTimestamp(){
        //return timestamp in numbers only
        return Long.toString(System.currentTimeMillis());
    }
}

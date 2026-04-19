package com.apibility.ui.utils;

import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;

public class TimeUtils {

    public static Calendar getCalendar(Date date){
        Calendar calendar = Calendar.getInstance();
        if(date == null)
            return calendar;
        calendar.setTime(date);
        return calendar;
    }

    public static String transformDateToSQLTimeFormat(LocalDateTime time){
        String sqlFormat = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat sdf = new SimpleDateFormat(sqlFormat);
        return sdf.format( java.sql.Timestamp.valueOf(time));
    }


    public static Date parseDateFromStr(String value){
        if(StringUtils.isEmpty(value))
            return null;
        String sqlFormat = "yyyy-MM-dd HH:mm:ss.SS";
        SimpleDateFormat sdf = new SimpleDateFormat(sqlFormat);
        try {
            return sdf.parse(value);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }
}

package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.ui.utils.StringContainer;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColumnTimeType implements IColumnMetaType{
   private final Pattern INITIAL_REG_EXP_PATTERN = Pattern.compile("[0-9\\-\\:.,\\s]*");


    private static final List<String> TIME_FORMATS = new ArrayList<>();

    static{
        TIME_FORMATS.add("HH-mm-ss");
        TIME_FORMATS.add("HH-mm-ss.SSS");
        TIME_FORMATS.add("HH-mm-ss,SSS");
        TIME_FORMATS.add("HH:mm:ss");
        TIME_FORMATS.add("HH:mm:ss.SSS");
        TIME_FORMATS.add("HH:mm:ss,SSS");
    }

    @Override
    public boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn) {
        Matcher matcher = INITIAL_REG_EXP_PATTERN.matcher(possibleValue);
        if(!matcher.matches()){
            return false;
        }

        String realTimeFormat = null;

        for (String timeFormat : TIME_FORMATS) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(timeFormat);

            try {
                simpleDateFormat.parse(possibleValue);
                realTimeFormat = timeFormat;
            } catch (ParseException e) {
                //it's normal if time may be not parseable, we just continue our analysis
            }
        }

        return realTimeFormat != null;
    }

    @Override
    public boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn) {
        for(String val : valuesForColumn){
            Matcher matcher = INITIAL_REG_EXP_PATTERN.matcher(val);
            if(!matcher.matches()){
                return false;
            }
        }

        String realTimeFormat = null;

        for(String timeFormat : TIME_FORMATS){
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(timeFormat);
            for(String val: valuesForColumn){
                try {
                    simpleDateFormat.parse(val);
                    realTimeFormat = timeFormat;
                } catch (ParseException e) {
                    //it's normal if time may be not parseable, we just continue our analysis
                    break;
                }
            }
        }

        if(realTimeFormat == null)
            return false;
        optionalValueToReturn.setVal(realTimeFormat);
        return true;
    }

    @Override
    public LogColumnsSQLTypeEnum getSQLType() {
        return LogColumnsSQLTypeEnum.TIME;
    }

    @Override
    public boolean isTime() {
        return true;
    }
}

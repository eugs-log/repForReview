package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.ui.utils.StringContainer;
import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class ColumnDateType implements IColumnMetaType{
    private final Pattern INITIAL_REG_EXP_PATTERN = Pattern.compile("[0-9\\-:.\s]*");

    public static final List<String> DATE_FORMATS = new ArrayList<>(
            Arrays.asList(new String[]{
                    "yyyy-MM-dd",
                    "yyyy-dd-MM",
                    "MM-dd-yyyy",
                    "dd-MM-yyyy",
                    "yyyy/MM/dd",
                    "yyyy/dd/MM",
                    "MM/dd/yyyy",
                    "dd/MM/yyyy",
                    "yyyy.MM.dd",
                    "yyyy.dd.MM",
                    "MM.dd.yyyy",
                    "dd.MM.yyyy"
            }));

    @Override
    public boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn) {

        for(String val : valuesForColumn){
            Matcher matcher = INITIAL_REG_EXP_PATTERN.matcher(val);
            if(!matcher.matches()){
                return false;
            }
        }

        String realDateFormat = null;

        for(String dateFormat : DATE_FORMATS){
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
            for(String val: valuesForColumn){
                try {
                    simpleDateFormat.parse(val);
                    realDateFormat = dateFormat;
                } catch (ParseException e) {
                    //it's normal if date may be not parseable, we just continue our analysis
                    break;
                }
            }
        }

        if(realDateFormat == null)
            return false;
        optionalValueToReturn.setVal(realDateFormat);
        return true;
    }

    @Override
    public boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn) {
        if(StringUtils.isEmpty(possibleValue)){
            return false;
        }
        LocalDate  parsedDate = null;

        try {
            parsedDate =  LocalDate.parse(possibleValue);
        } catch (DateTimeParseException e) {
//            e.printStackTrace();
        }
//        for(String dateFormat : DATE_FORMATS){
//            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
//            try {
//                simpleDateFormat.
//                simpleDateFormat.parse(possibleValue);
//                return true;
//            } catch (ParseException e) {
//                //it's normal if date may be not parseable, we just continue our analysis
//
//            }
//
//            LocalDate.parse(possibleValue)
//        }
        return parsedDate != null;
    }

    @Override
    public boolean isDate() {
        return true;
    }

    @Override
    public LogColumnsSQLTypeEnum getSQLType() {
        return LogColumnsSQLTypeEnum.DATE;
    }
}

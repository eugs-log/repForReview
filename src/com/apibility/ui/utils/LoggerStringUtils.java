package com.apibility.ui.utils;

import org.apache.commons.lang3.StringUtils;

public class LoggerStringUtils {

    public static boolean startEnds(String contentsToCheck, String startChar, String endsChar){
        if(org.apache.commons.lang3.StringUtils.isEmpty(contentsToCheck)){
            return false;
        }
        String trimmedValue = contentsToCheck.trim();
        return trimmedValue.startsWith(startChar) && trimmedValue.endsWith(endsChar);
    }


    public static boolean startEndsAndNotContainsBetween(String contentsToCheck, String startChar, String endsChar){
        if(org.apache.commons.lang3.StringUtils.isEmpty(contentsToCheck)){
            return false;
        }
        String trimmedValue = contentsToCheck.trim();
        if(trimmedValue.startsWith(startChar) && trimmedValue.endsWith(endsChar)){
            String valueWithoutFirst = contentsToCheck.substring(1);
            String valueWithoutLast = valueWithoutFirst.substring(0, valueWithoutFirst.length()-1);
            return !valueWithoutLast.contains(startChar) && !valueWithoutLast.contains(endsChar);
        }

        return false;

    }

}

package com.apibility.dao.builder;

import com.apibility.dto.filter.DBFilterConditionData;
import com.apibility.ui.utils.TimeUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

public class SQLLogSetFilterBuilder {

    public static String buildFilterSQL(DBFilterConditionData data){

//        String result = "SELECT "+ IDataBaseServiceColumns.DB_COLUMN_ID+","+IDataBaseServiceColumns.DB_COLUMN_IMPORT_DATE
//                +","+IDataBaseServiceColumns.DB_COLUMN_SOURCE_FILE+",";
        List<DBFilterConditionData.Condition> conditionList =  data.getConditionList();
//        for(DBFilterConditionData.Condition condition : conditionList){
//            result += condition.getColumnName() + ", ";
//        }
        //result = StringUtils.removeEnd(result, ", ");
        String result = "SELECT * FROM "+data.getLogSet().getDbTable() + " WHERE ";
        for(DBFilterConditionData.Condition condition : conditionList){
            if("ALL".equals(condition.getColumnData()) || condition.getColumnData() == null
                    || condition.getColumnData().isEmpty()) {
                continue;
            }
            if(condition.isMessageTypeCondition()){
                result += "UPPER("+ condition.getColumnName() + ") LIKE UPPER('%"+condition.getColumnData()+"%')" ;
            }
            else
                result += condition.getColumnName() + "='"+condition.getColumnData()+"' AND ";
        }
        result = StringUtils.removeEnd(result, " AND ");


        LocalDateTime fromTime = data.getDateFrom();
        if(fromTime != null && data.getTimeStampColumnName() != null){
            String andPrefix = !result.trim().endsWith("WHERE") ? " AND " : "";
            result += andPrefix+data.getTimeStampColumnName()+" >= '"+ TimeUtils.transformDateToSQLTimeFormat(fromTime)+"'";
        }

        LocalDateTime toTime = data.getDateTo();
        if(toTime != null && data.getTimeStampColumnName() != null){
            String andPrefix = !result.trim().endsWith("WHERE") ? " AND " : "";
            result += andPrefix+data.getTimeStampColumnName()+" <= '"+ TimeUtils.transformDateToSQLTimeFormat(toTime)+"'";
        }

        //select * from LOGTABLE3 where Timestamp >= '2025-03-18 10:04:56' and Timestamp <= '2025-03-18 10:05:05'


        if(result.endsWith("WHERE ")){
            result = StringUtils.removeEnd(result, "WHERE ");
        }

        return result;
    }
}

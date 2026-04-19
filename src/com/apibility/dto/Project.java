package com.apibility.dto;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private String projectPath;
    private List<LogSet> logSetsList;

    public Project() {
        logSetsList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public String getProjectPath() {
        return projectPath;
    }

    public void setProjectPath(String projectPath) {
        this.projectPath = projectPath;
    }

    public void addLogSet(LogSet logSet){
        logSetsList.add(logSet);
    }

    public void deleteLogSet(LogSet logSet){
        logSetsList.remove(logSet);
    }

    public List<LogSet> getLogSetsList(){
        return this.logSetsList;
    }

}

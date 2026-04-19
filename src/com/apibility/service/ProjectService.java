package com.apibility.service;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.dto.Project;
import com.apibility.ui.ApplicationContext;
import com.google.gson.Gson;

import java.io.FileWriter;

public class ProjectService {
    private static ProjectService service =  new ProjectService();

    public static ProjectService getInstance(){
        return service;
    }

    public void saveCurrentProject() throws Throwable {
        saveProject(Main.getProject());
    }

    public void saveProject(Project project) throws Throwable {
        Gson gson = new Gson();
        FileWriter writer = new FileWriter(project.getProjectPath()+"/"+project.getName()+".la");
        gson.toJson(project, writer);
        writer.flush();
        writer.close();
    }

    public void saveProject() throws Throwable{
        Project project = Main.getProject();
        Gson gson = new Gson();
        FileWriter writer = new FileWriter(project.getProjectPath()+"/"+project.getName()+".la");
        gson.toJson(project, writer);
        writer.flush();
        writer.close();
    }

    public void addLogSet(LogSet logSet) throws Throwable {
        Main.getProject().addLogSet(logSet);
        saveCurrentProject();
    }

    public void deleteLogSet(LogSet logSet) throws Throwable {
        LogSetService.getInstance().dropCurrentData(logSet);
        Main.getProject().deleteLogSet(logSet);
        saveCurrentProject();
    }
}

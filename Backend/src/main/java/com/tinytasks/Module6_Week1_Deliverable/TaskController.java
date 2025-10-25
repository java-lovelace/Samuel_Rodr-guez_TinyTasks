package com.tinytasks.Module6_Week1_Deliverable;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    // Database
    ArrayList<HashMap<String, String>> tasksList = new ArrayList<>();
    private int idTask = 1;



    // GET ALL
    @GetMapping
    public ArrayList<HashMap<String, String>> getAllTasks(){
        return tasksList;
    }



    // POST
    @PostMapping
    public HashMap<String, String> postTask(@RequestBody HashMap<String, String> inputTask){
        HashMap<String, String> newTask = new HashMap<>();

        newTask.put("id", String.valueOf(idTask++));
        newTask.put("name", inputTask.get("name"));
        newTask.put("done", "false");

        int beforeAddTask = tasksList.size();
        tasksList.add(newTask);

        // Status Code
        HashMap<String, String> responseStatusCreated = new HashMap<>();
        responseStatusCreated.put("Status Code", "201");
        responseStatusCreated.put("Name Code", "Created");
        responseStatusCreated.put("Message", "Task con ID #" + newTask.get("id") + " creada con éxito");

        HashMap<String, String> responseStatusInternalError = new HashMap<>();
        responseStatusInternalError.put("Status Code", "500");
        responseStatusInternalError.put("Name Code", "Internal Server Error");
        responseStatusInternalError.put("Message", "No se pudo crear la task");

        if (tasksList.size() > beforeAddTask) {
            return responseStatusCreated;
        } else {
            return responseStatusInternalError;
        }
    }



    // PUT
    @PutMapping("/{id}")
    public HashMap<String, String> putTask(@PathVariable String id) {
        // Status Code
        HashMap<String, String> responseStatusOK = new HashMap<>();
        responseStatusOK.put("Status Code", "200");
        responseStatusOK.put("Name Code", "OK");
        responseStatusOK.put("Message", "Estado de la task actualizado con éxito");

        HashMap<String, String> responseStatusNotFound = new HashMap<>();
        responseStatusNotFound.put("Status Code", "404");
        responseStatusNotFound.put("Name Code", "Not Found");
        responseStatusNotFound.put("Message", "No se encontró ninguna task con ese ID");

        for(HashMap<String, String> task : tasksList) {
            if (id.equals(task.get("id"))) {
                task.put("done", "true");
                return responseStatusOK;
            }
        }

        return responseStatusNotFound;
    }



    @DeleteMapping("/{id}")
    public HashMap<String, String> deleteTask(@PathVariable String id) {
        // Status Code
        HashMap<String, String> responseStatusDeleteTask = new HashMap<>();
        responseStatusDeleteTask.put("Status Code", "204");
        responseStatusDeleteTask.put("Name Code", "No Content");
        responseStatusDeleteTask.put("Message", "Task eliminada con éxito");

        HashMap<String, String> responseStatusNotFound = new HashMap<>();
        responseStatusNotFound.put("Status Code", "404");
        responseStatusNotFound.put("Name Code", "Not Found");
        responseStatusNotFound.put("Message", "No se encontró ninguna task con ese ID");

        for(HashMap<String, String> task : tasksList) {
            if (id.equals(task.get("id"))) {
                tasksList.remove(task);
                return responseStatusDeleteTask;
            }
        }

        return responseStatusNotFound;
    }
}

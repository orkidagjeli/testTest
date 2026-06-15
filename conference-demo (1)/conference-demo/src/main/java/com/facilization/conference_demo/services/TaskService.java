package com.facilization.conference_demo.services;


import com.facilization.conference_demo.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import com.facilization.conference_demo.enums.TaskStatus;
import com.facilization.conference_demo.model.Project;
import com.facilization.conference_demo.model.Task;
import com.facilization.conference_demo.model.Users;
import com.facilization.conference_demo.repositories.ProjectRepository;
import com.facilization.conference_demo.repositories.TaskRepository;
import com.facilization.conference_demo.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    // Here we create tasks inside a project and assign a user
    public Task createTask(Long projectId, Long userId, Task task) {

        Project project = projectRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));

        Users assignee = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found "));

        task.setProject(project);
        task.setAssignee(assignee);

        // if the status is not provided we enter s default one
        if(task.getStatus()==null){
            task.setStatus(TaskStatus.TODO);
        }
        return taskRepository.save(task);

    }

    //Get tas by ID
    public  Task getTaskById(Long id){
        return taskRepository.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }
    // update tasks
    public  Task updateTask(Long id, Task updatedTask){

        Task task = getTaskById(id);

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());
        task.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(task);

    }

    // DELETE task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    //Get task due date

    public List<Task> getTaskDueToday(){

        LocalDate today = LocalDate.now();

        return taskRepository.findAll().stream().filter(task -> today.equals(task.getDueDate())).toList();
    }

    //GET tasks assign to a user
    public  List<Task> getTaskByUser(Long userId){

        return  taskRepository.findAll().stream().filter(task -> task.getAssignee() != null && task.getAssignee().getId().equals(userId)).toList();
    }

    //Get tasks inside a project

    public List<Task> getTasksByProjrct(Long projectId){

        return  taskRepository.findAll().stream().filter(task -> task.getProject()!=null && task.getProject().getId().equals(projectId)).toList();
    }
}

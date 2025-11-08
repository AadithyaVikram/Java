package design.structural;

import java.util.ArrayList;
import java.util.List;

interface Task{
    void show();
}

class SimpleTask implements Task{
    String name;

    public SimpleTask(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SimpleTask{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void show() {
        System.out.println("simple task:"+name);
    }
}

class TaskList implements Task{
    List<Task> list=new ArrayList<>();

    void addTask(Task task){
        list.add(task);
    }

    @Override
    public String toString() {
        return "TaskList{" +
                "list=" + list +
                '}';
    }

    @Override
    public void show(){
        System.out.println(list);
    }
}
public class CompositeDemo {
    public static void main(String[] args) {
        Task task=new SimpleTask("hello");
        task.show();
        TaskList taskList=new TaskList();
        taskList.addTask(task);
        taskList.show();
        TaskList taskList1=new TaskList();
        taskList1.addTask(new SimpleTask("checking"));
        taskList.addTask(taskList1);
        taskList.addTask(new SimpleTask("working"));
        taskList.show();
    }

}

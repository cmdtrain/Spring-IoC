import java.util.ArrayList;
import java.util.List;

public class User {

    private int id;
    private String name;
    private List<ToDoList> toDoLists;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.toDoLists = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ToDoList> getToDoLists() {
        return toDoLists;
    }

    public void setToDoLists(List<ToDoList> toDoLists) {
        this.toDoLists = toDoLists;
    }
}
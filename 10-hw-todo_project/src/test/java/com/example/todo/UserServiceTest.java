import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    public void testAddUser() {
        UserService service = new UserService();
        User user = new User(1, "Nick");
        service.addUser(user);
        assertEquals(1, service.getAllUsers().size());
        assertEquals("Nick", service.getUserById(1).getName());
    }
    @Test
    public void testUpdateUser() {
        UserService service = new UserService();
        service.addUser(new User(1, "Nick"));
        service.updateUser(1, new User(1, "Mike"));
        assertEquals("Mike", service.getUserById(1).getName());
    }
    @Test
    public void testDeleteUser() {
        UserService service = new UserService();
        service.addUser(new User(1, "Nick"));
        service.deleteUser(1);
        assertNull(service.getUserById(1));
    }
    @Test
    public void testAddToDoListToUser() {
        UserService service = new UserService();
        service.addUser(new User(1, "Nick"));
        ToDoList list = new ToDoList(100, "My Tasks");
        service.addToDoListToUser(1, list);
        assertEquals(1, service.getUserById(1).getToDoLists().size());
    }
}
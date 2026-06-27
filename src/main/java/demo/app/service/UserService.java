package demo.app.service;

import demo.app.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final Map<Integer, User> userDB = new HashMap<>();

    public User createUser(User user) {
        userDB.putIfAbsent(user.getId(), user);
        return user;
    }

    public User updateUser(User user) {
        if (!userDB.containsKey(user.getId())) {
            throw new IllegalArgumentException("User With id "+user.getId()+" Does not exist!!");
        }
        userDB.put(user.getId(), user);
        return user;
    }

    public boolean deleteUser(int id) {
        if (!userDB.containsKey(id)) {
            return false;
        }
        userDB.remove(id);
        return true;
    }

    public List<User> getAllUsers() {
        if(userDB.isEmpty()){
            throw new NullPointerException("No Users Found in Database");
        }
        return new ArrayList<>(userDB.values());
    }

    public User getUserById(int id) {
        if (!userDB.containsKey(id)) {
            return null;
        }
        return userDB.get(id);
    }

    public List<User> searchUser(String name, String email) {
        System.out.println(name);
        System.out.println(email);
        List<User> searchesUser= userDB.values()
                .stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .toList();
        return searchesUser;
    }
}

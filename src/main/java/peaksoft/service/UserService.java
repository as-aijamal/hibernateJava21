package peaksoft.service;

import peaksoft.model.User;

import java.util.List;

public interface UserService {
    //crud

    //create
    void saveUser(User user);

    //read
    List<User> getAllUsers();

    User getUserById(Long id);

    //update
    void updateUser(Long id, User user);

    //delete
    void deleteUser(Long id);
}

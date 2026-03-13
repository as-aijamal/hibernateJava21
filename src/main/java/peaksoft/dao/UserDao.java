package peaksoft.dao;

import peaksoft.model.User;

import java.util.List;

public interface UserDao {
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

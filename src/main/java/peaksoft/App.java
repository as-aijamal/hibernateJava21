package peaksoft;

import peaksoft.service.UserService;
import peaksoft.service.serviceImpl.UserServiceImpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
//        userService.saveUser(new User("Timur","Kyrgyibekov","t@gmail.com",18));
//        System.out.println(userService.getAllUsers());
//        System.out.println(userService.getUserById(1L));
//        userService.updateUser(1L, new User("Munar","Toktobaev","m@gmail.com",19));
        userService.deleteUser(1L);
    }
}

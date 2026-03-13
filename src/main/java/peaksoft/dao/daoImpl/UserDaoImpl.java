package peaksoft.dao.daoImpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import peaksoft.config.HibernateConfig;
import peaksoft.dao.UserDao;
import peaksoft.model.User;

import java.util.List;

public class UserDaoImpl implements UserDao {
    private final SessionFactory sessionFactory = HibernateConfig.getSession();

    @Override
    public void saveUser(User user) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(user);
        session.getTransaction().commit();
        session.close();
    }

    @Override
    public List<User> getAllUsers() {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        List<User> users = session.createQuery("select u from User u", User.class).getResultList();
        session.getTransaction().commit();
        session.close();
        return users;

    }

    @Override
    public User getUserById(Long id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        User user = session.find(User.class, id);
        session.getTransaction().commit();
        session.close();
        return user;
    }

    @Override
    public void updateUser(Long id, User user) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        User oldUser = session.find(User.class, id);
        oldUser.setFirstName(user.getFirstName());
        oldUser.setLastName(user.getLastName());
        oldUser.setEmail(user.getEmail());
        oldUser.setAge(user.getAge());
        session.persist(oldUser);
        session.getTransaction().commit();
        session.close();
    }

    @Override
    public void deleteUser(Long id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        User user = session.find(User.class, id);
        session.remove(user);
        session.getTransaction().commit();
        session.close();

    }


}

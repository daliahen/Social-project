package Services;

import Entities.Note;
import jakarta.transaction.Transactional;
import org.apache.catalina.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Transactional
@Component
@SuppressWarnings("unchecked")
public class Persist {

    private static final Logger LOGGER = LoggerFactory.getLogger(Persist.class);

    private final SessionFactory sessionFactory;

    @Autowired
    public Persist(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public <T> void saveAll(List<T> objects){
        for(T object: objects){
            sessionFactory.getCurrentSession().saveOrUpdate(object);
        }
    }

    public <T> void remove(Object object){
        sessionFactory.getCurrentSession().remove(object);
    }

    public Session getQuerySession(){
        return sessionFactory.getCurrentSession();
    }

    public void save(Object object){
        sessionFactory.getCurrentSession().saveOrUpdate(object);
    }

    public <T> T loadObject(Class<T> clazz, long id){
        return (T) sessionFactory.getCurrentSession().get(clazz, id);
    }

    public <T> List<T> loadList(Class<T> clazz) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("FROM " + clazz.getSimpleName()).list();
    }

    public List<User> getUserByUsernameAndPassword(String username, String password) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("FROM User WHERE username = :username AND password = :password", User.class)
                .setParameter("username", username)
                .setParameter("password", password)
                .list();
    }

    public List<Note> getNotesByUsername(String username) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("FROM Note WHERE writer.username = :username", Note.class)
                .setParameter("username", username)
                .getResultList();
    }

}

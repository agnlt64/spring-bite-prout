package fr.cours.troc.user;

import java.util.List;

import org.springframework.stereotype.Service;

@Service 
public class UserService {
    // le service choisit ET fabrique sa dépendance
    private final UserRepository users;

    public UserService(UserRepository users) { // reçu, plus fabriqué
        this.users = users;
    }

    public List<User> findAll() {
        return users.findAll();
    }

    public User create(User user) {
        return users.save(user);
    }

    public User findById(Long id) {
        return users.findById(id);
    }

    public void delete(Long id) {
        users.deleteById(id);
    }
    
    public User modifyById(Long id, User user) {
        users.findById(id).setName(user.getName());
        return user;
    }
}

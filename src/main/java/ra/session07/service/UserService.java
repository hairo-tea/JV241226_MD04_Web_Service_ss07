package ra.session07.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.session07.model.constant.Role;
import ra.session07.model.dto.userDto.request.RegisterRequest;
import ra.session07.model.entity.User;
import ra.session07.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User login(String username, String password, HttpSession session) {
        try {
            User user = findUserByUsername(username);
            if (user != null && passwordEncoder.matches(password, user.getPassword())) {
                session.setAttribute("userLogin", user);
                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public User register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() == null ? Role.USER : request.getRole());
        try{
           User saved= userRepository.save(user);
           return userRepository.save(saved);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public void logout(HttpSession session) {
        session.removeAttribute("userLogin");
    }
}

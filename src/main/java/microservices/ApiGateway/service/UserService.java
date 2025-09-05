package microservices.ApiGateway.service;

import microservices.ApiGateway.models.User;

public interface UserService {

    public User saveUser(User user);
    public User getUserByEmail(String email);
    public User editRole(String email, User.Role role);
}

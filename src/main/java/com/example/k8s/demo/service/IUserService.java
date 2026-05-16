package com.example.k8s.demo.service;

import com.example.k8s.demo.models.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    public void saveUser(User user);
    public void deleteUser(int id);
    public Optional<User> getUserById(int id);
    public List<User> getAllUser();
}

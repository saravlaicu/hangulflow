package com.hangulflow.hangulflow.service;

import com.hangulflow.hangulflow.model.AvatarConfig;
import com.hangulflow.hangulflow.model.TutorMemory;
import com.hangulflow.hangulflow.model.User;
import com.hangulflow.hangulflow.repository.AvatarConfigRepository;
import com.hangulflow.hangulflow.repository.TutorMemoryRepository;
import com.hangulflow.hangulflow.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AvatarConfigRepository avatarConfigRepository;
    private final TutorMemoryRepository tutorMemoryRepository;

    @Autowired
    public UserService(UserRepository userRepository, AvatarConfigRepository avatarConfigRepository, TutorMemoryRepository tutorMemoryRepository) {
        this.userRepository = userRepository;
        this.avatarConfigRepository = avatarConfigRepository;
        this.tutorMemoryRepository = tutorMemoryRepository;
    }

    @Transactional
    public User registerUser(String username, String email, String rawPassword){
        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Account with this email already exists!");
        }
        if(userRepository.existsByUsername(username)){
            throw new IllegalArgumentException("Account with this username already exists!");
        }
        //good practice: daca vreau sa schimb cu alta baza de date sau am nevoie de obiectul pur java folosesc user
        User user= new User(username,email,rawPassword); //obiect java cu id null
        User savedUser= userRepository.save(user); // obiect sincronizat cu baza de date, are un id

        // Creăm automat configurația implicită de avatar (1:1) și memoria tutorului (1:1)
        avatarConfigRepository.save(new AvatarConfig(savedUser));
        tutorMemoryRepository.save(new TutorMemory(savedUser));

        return savedUser;
    }

    public User getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(()-> new IllegalArgumentException("User not found!"));
    //                   returneaza optional    metoda din clasa Optional + lambda
    }
}

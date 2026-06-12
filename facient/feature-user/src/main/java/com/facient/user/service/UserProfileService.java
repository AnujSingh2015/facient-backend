package com.facient.user.service;

import java.util.List;


import com.facient.auth.model.request.SignupRequest;
import com.facient.common.exception.customexception.UsernameAlreadyExistsException;
import com.facient.user.model.dto.*;
import com.facient.user.model.entity.mysql.UserDetails;
import com.facient.user.repository.mysql.UserProfileRepository;
import com.facient.user.utils.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;

import java.util.Optional;

@Service
@Transactional
public class UserProfileService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserProfileService.class);

    @Autowired
    private UserProfileRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void saveUserData(SignupRequest request) {

        // fast pre-check — reduces obvious duplicate attempts
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UsernameAlreadyExistsException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UsernameAlreadyExistsException("Email already exists");
        }
        UserDetails user = new UserDetails();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setSecurityQuestion(request.getSecurityQuestion());
        user.setSecurityAnswer(request.getSecurityAnswer());

        //userRepository.save(user);
        try {
            userRepository.save(user);
        } catch (DataIntegrityViolationException ex) {
            // Extract PostgreSQL root cause message
            String message = ex.getMostSpecificCause() != null
                    ? ex.getMostSpecificCause().getMessage()
                    : ex.getMessage();
            // Java 21 switch with pattern matching
            throw switch (message) {
                case String msg when msg.contains("uq_user_username") ->
                        new UsernameAlreadyExistsException("Username already exists");

                case String msg when msg.contains("uq_user_email") ->
                        new UsernameAlreadyExistsException("Email already exists");

                default ->
                        new UsernameAlreadyExistsException("User with given username or email already exists");
            };
        }
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Optional<UserDetails> findUserByUsername(String username) {

        return userRepository.findByUsername(username);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Optional<UserDetails> findUserByEmail(String email) {

        return userRepository.findByUsername(email);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public String findSecurityAnswerByUsername(String username) {
        if (userRepository.findByUsername(username).isPresent()) {
            return userRepository.findByUsername(username).get().getSecurityAnswer();
        }
        return null;
    }

    public UserProfileDTO getUserProfile(Authentication authentication) {

        String username = authentication.getName();
        UserDetails user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // USER DTO
        UserDTO userDTO = UserMapper.toDTO(user);

        // PERSONAL DETAILS DTO
        UserPersonalDetailsDTO personalDetailsDTO =
                UserMapper.toDTO(user.getPersonalDetails());

        // EDUCATION DTO
        List<UserEducationDTO> educationDTOs =
                UserMapper.toEduDTO(user.getEducations());

        // EXPERIENCE DTO
        List<UserExperienceDTO> experienceDTOs =
                UserMapper.toExpDTO(user.getExperiences());

        // ADDRESS DTO
        List<UserAddressDTO> addressDTOs =
                UserMapper.toAddressDTO(user.getAddresses());

        // SKILLS DTO
        List<UserSkillDTO> skillDTOs =
                UserMapper.toSkillDTO(user.getSkills());

        // MEDIA DTO
        List<UserMediaDTO> mediaDTOs =
                UserMapper.toMediaDTO(user.getMedia());

        return new UserProfileDTO(
                userDTO,
                personalDetailsDTO,
                educationDTOs,
                experienceDTOs,
                addressDTOs,
                skillDTOs,
                mediaDTOs
        );
    }

}

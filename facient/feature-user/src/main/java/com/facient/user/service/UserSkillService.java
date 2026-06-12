package com.facient.user.service;


import com.facient.auth.repository.UserRepository;
import com.facient.user.model.entity.mysql.UserDetails;
import com.facient.user.model.entity.mysql.UserSkill;

import com.facient.user.repository.mysql.UserProfileRepository;
import com.facient.user.repository.mysql.UserSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserSkillService {

    @Autowired
    private UserSkillRepository repository;

    @Autowired
    private UserProfileRepository userRepository;

    public List<UserSkill> getSkillsByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public UserSkill addSkill(UserSkill skill) {
        return repository.save(skill);
    }

    public UserSkill updateSkill(Long id, UserSkill updatedSkill) {
        UserSkill existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        UserDetails user = userRepository.findById(updatedSkill.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setSkillName(updatedSkill.getSkillName());
        existing.setProficiencyLevel(updatedSkill.getProficiencyLevel());
        existing.setYearsOfExperience(updatedSkill.getYearsOfExperience());
        existing.setLastUsedDate(updatedSkill.getLastUsedDate());
        existing.setUser(user);

        return repository.save(existing);
    }

    public void deleteSkill(Long id) {

        repository.deleteById(id);
    }
}

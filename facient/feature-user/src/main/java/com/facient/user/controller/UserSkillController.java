package com.facient.user.controller;

import com.facient.user.model.dto.UserSkillDTO;
import com.facient.user.model.entity.mysql.UserSkill;
import com.facient.user.service.UserSkillService;
import com.facient.user.utils.mapper.UserMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class UserSkillController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UserSkillController.class);

    private final UserSkillService service;

    public UserSkillController(UserSkillService service) {
        this.service = service;
    }

    // -------------------- GET SKILLS --------------------
    @GetMapping("/{userId}")
    public ResponseEntity<List<UserSkillDTO>> getSkills(@PathVariable Long userId) {

        LOGGER.info("Fetching skills for userId={}", userId);

        List<UserSkillDTO> skills =
                UserMapper.toSkillDTO(service.getSkillsByUserId(userId));

        return ResponseEntity.ok(skills);
    }

    // -------------------- ADD SKILL --------------------
    @PostMapping
    public ResponseEntity<UserSkillDTO> addSkill(@Valid @RequestBody UserSkill skill) {

        LOGGER.info("Adding new skill for userId={}", skill.getUser().getId());

        UserSkill savedSkill = service.addSkill(skill);

        return ResponseEntity.ok(UserMapper.toUserSkillDTO(savedSkill));
    }

    // -------------------- UPDATE SKILL --------------------
    @PutMapping("/{id}")
    public ResponseEntity<UserSkillDTO> updateSkill(
            @PathVariable Long id,
            @Valid @RequestBody UserSkill skill) {

        LOGGER.info("Updating skill id={}", id);

        UserSkill updated = service.updateSkill(id, skill);

        UserSkillDTO response = UserMapper.toUserSkillDTO(updated);

        LOGGER.info("Skill updated successfully id={}", id);

        return ResponseEntity.ok(response);
    }

    // -------------------- DELETE SKILL --------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {

        LOGGER.info("Deleting skill id={}", id);

        service.deleteSkill(id);

        LOGGER.info("Skill deleted successfully id={}", id);

        return ResponseEntity.noContent().build();
    }
}
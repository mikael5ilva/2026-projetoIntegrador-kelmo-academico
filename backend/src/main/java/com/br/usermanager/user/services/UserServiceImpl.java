package com.br.usermanager.user.services;

import com.br.usermanager.security.PasswordPolicy;
import com.br.usermanager.security.PasswordUtils;
import com.br.usermanager.user.interfaces.UserService;
import com.br.usermanager.user.model.User;
import com.br.usermanager.user.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public User registerUser(String name, String email, String password) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Nome é obrigatório");

        if (email == null || email.isBlank())
            throw new IllegalArgumentException("E-mail é obrigatório");

        if (password == null || password.isBlank())
            throw new IllegalArgumentException("Senha é obrigatória");

        // ✅ Política de senha (complexidade)
        PasswordPolicy.validate(password);

        String normalizedEmail = email.trim().toLowerCase();
        if (repo.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        User u = new User();
        u.setName(name.trim());
        u.setEmail(normalizedEmail);

        // ✅ BCrypt
        u.setPassword(PasswordUtils.hash(password));

        return repo.save(u);
    }

    @Override
    public User updateUser(UUID id, String name, String email, String password) {

        User u = repo.findById(Objects.requireNonNull(id, "id é obrigatório"))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado: " + id));

        if (email != null && !email.isBlank()) {
            String novoEmail = email.trim().toLowerCase();
            if (!novoEmail.equals(u.getEmail())
                    && repo.existsByEmail(novoEmail)) {
                throw new IllegalArgumentException("E-mail já cadastrado");
            }
            u.setEmail(novoEmail);
        }

        if (name != null && !name.isBlank()) {
            u.setName(name.trim());
        }

        // ✅ Alteração de senha com política
        if (password != null && !password.isBlank()) {
            PasswordPolicy.validate(password);
            u.setPassword(PasswordUtils.hash(password));
        }

        return repo.save(u);
    }

    @Override
    public void deleteUser(UUID id) {
        if (!repo.existsById(
                Objects.requireNonNull(id, "id é obrigatório"))) {
            throw new IllegalArgumentException("Usuário não encontrado: " + id);
        }
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserById(UUID id) {
        return repo.findById(
                Objects.requireNonNull(id, "id é obrigatório"))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}

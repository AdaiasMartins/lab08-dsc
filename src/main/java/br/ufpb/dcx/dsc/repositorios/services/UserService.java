package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.BusinessException;
import br.ufpb.dcx.dsc.repositorios.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }

    public List<User> listUsers(){
        return userRepository.findAll();
    }

    public User getUser(@Min(1) Long userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException("User " + userId + " não encontrado"));
    }

    @Transactional
    public User createUser(@Valid User u){
        if (u.getNome() == null || u.getNome().isBlank()) {
            throw new BusinessException("nome é obrigatório");
        }
        if (u.getEmail() == null || u.getEmail().isBlank()) {
            throw new BusinessException("email é obrigatório");
        }
        return userRepository.save(u);
    }

    @Transactional
    public User updateUser(@Min(1) Long userId, @Valid User u){
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException("User " + userId + " não encontrado"));
        if (u.getNome() == null || u.getNome().isBlank()) {
            throw new BusinessException("nome é obrigatório");
        }
        if (u.getEmail() == null || u.getEmail().isBlank()) {
            throw new BusinessException("email é obrigatório");
        }
        existing.setNome(u.getNome());
        existing.setEmail(u.getEmail());
        return userRepository.save(existing);
    }

    @Transactional
    public void deleteUser(@Min(1) Long userId){
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException("User " + userId + " não encontrado"));
        userRepository.delete(existing);
    }
}

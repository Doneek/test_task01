package uz.doniyor.test_task01.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.doniyor.test_task01.dto.req.ReqUserCreate;
import uz.doniyor.test_task01.dto.req.ReqUserUpdate;
import uz.doniyor.test_task01.dto.res.ResUserCreate;
import uz.doniyor.test_task01.dto.res.ResUserInfo;
import uz.doniyor.test_task01.dto.res.ResUserList;
import uz.doniyor.test_task01.dto.res.ResUserUpdate;
import uz.doniyor.test_task01.entity.UsersEntity;
import uz.doniyor.test_task01.repo.UserRepo;
import uz.doniyor.test_task01.service.UserService;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    @Override
    public Optional<UsersEntity> findByIdentifier(String identifier) {
        return userRepo.findById(identifier);
    }

    @Override
    public Optional<UsersEntity> findByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    @Override
    public void save(UsersEntity user) {
        userRepo.saveAndFlush(user);
    }

    @Override
    public ResUserCreate createUser(ReqUserCreate request) {
        var userOpt = userRepo.findByUsername(request.getUsername());

        if (userOpt.isPresent()) {
            log.error("error with creating user with username: {}", request.getUsername());
            return new ResUserCreate(false, "User with such username exists");
        }

        var entity = new UsersEntity();
        entity.setUsername(request.getUsername());
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setMiddleName(request.getMiddleName());
        entity.setPhone(request.getPhone());
        entity.setPinfl(request.getPinfl());
        entity.setBalance(request.getBalance());

        this.save(entity);

        return new ResUserCreate(true, "Success");
    }

    @Override
    public ResUserUpdate updateUser(String userId, ReqUserUpdate request) {

        var userOpt = userRepo.findById(userId);

        if (userOpt.isEmpty()) {
            log.error("user not found: {}", userId);
            return new ResUserUpdate(false, "User with such userId not exists");
        }

        var user = userOpt.get();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setMiddleName(request.getMiddleName());
        user.setPinfl(request.getPinfl());
        user.setPhone(request.getPhone());

        this.save(user);

        return new ResUserUpdate(true, "Success");
    }

    @Override
    public ResUserInfo getUserById(String userId) {
        var userOpt = userRepo.findById(userId);

        if (userOpt.isEmpty()) {
            log.error("user not found: {}", userId);
            throw new RuntimeException("User with such userId not exists");
        }

        var user = userOpt.get();

        return ResUserInfo.of(user);
    }

    @Override
    public ResUserList getUserList() {
        return ResUserList.of(userRepo.findAll());
    }
}

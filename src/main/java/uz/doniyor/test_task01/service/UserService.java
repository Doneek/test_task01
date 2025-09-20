package uz.doniyor.test_task01.service;

import uz.doniyor.test_task01.dto.req.ReqUserCreate;
import uz.doniyor.test_task01.dto.req.ReqUserUpdate;
import uz.doniyor.test_task01.dto.res.ResUserCreate;
import uz.doniyor.test_task01.dto.res.ResUserInfo;
import uz.doniyor.test_task01.dto.res.ResUserList;
import uz.doniyor.test_task01.dto.res.ResUserUpdate;
import uz.doniyor.test_task01.entity.UsersEntity;

import java.util.Optional;

public interface UserService {

    Optional<UsersEntity> findByIdentifier(String identifier);

    Optional<UsersEntity> findByUsername(String username);

    void save(UsersEntity user);

    ResUserCreate createUser(ReqUserCreate request);

    ResUserUpdate updateUser(String userId, ReqUserUpdate request);

    ResUserInfo getUserById(String userId);

    ResUserList getUserList();

}

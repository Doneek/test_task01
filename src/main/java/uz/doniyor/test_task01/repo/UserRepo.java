package uz.doniyor.test_task01.repo;

import org.springframework.stereotype.Repository;
import uz.doniyor.test_task01.base.BaseRepository;
import uz.doniyor.test_task01.entity.UsersEntity;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepo extends BaseRepository<UsersEntity> {
    Optional<UsersEntity> findByUsername(String username);

    List<UsersEntity> findAll();
}

package uz.doniyor.test_task01.repo;

import org.springframework.stereotype.Repository;
import uz.doniyor.test_task01.base.BaseRepository;
import uz.doniyor.test_task01.entity.TransactionEntity;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepo extends BaseRepository<TransactionEntity> {
    List<TransactionEntity> findByUser_Identifier(String userId);

    List<TransactionEntity> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
}

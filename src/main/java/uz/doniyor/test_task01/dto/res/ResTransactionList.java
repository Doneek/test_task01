package uz.doniyor.test_task01.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.doniyor.test_task01.entity.TransactionEntity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResTransactionList implements Serializable {

    @JsonProperty("transactions")
    private List<TransactionInfo> transactions;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TransactionInfo implements Serializable {
        private String id;
        private String userId;
        private String type;
        private Long amount;
        private String details;
        private LocalDateTime createdAt;

        public static TransactionInfo of(TransactionEntity entity) {
            return new TransactionInfo(
                    entity.getIdentifier(),
                    entity.getUser().getIdentifier(),
                    entity.getType(),
                    entity.getAmount(),
                    entity.getDetails(),
                    entity.getCreatedAt()
            );
        }
    }

    public static ResTransactionList of(List<TransactionEntity> transactions) {
        List<TransactionInfo> dtoList = transactions.stream()
                .map(TransactionInfo::of)
                .toList();
        return new ResTransactionList(dtoList);
    }
}


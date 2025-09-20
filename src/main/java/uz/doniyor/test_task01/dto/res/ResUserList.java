package uz.doniyor.test_task01.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.doniyor.test_task01.entity.UsersEntity;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResUserList implements Serializable {

    @JsonProperty("userInfoList")
    private List<UserInfo> userInfoList;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserInfo implements Serializable {
        private String id;
        private String username;
        private String firstName;
        private String lastName;
        private String middleName;
        private String phone;
        private String pinfl;
        private Long balance;

        public static UserInfo of(UsersEntity entity) {
            return new UserInfo(
                    entity.getIdentifier(),
                    entity.getUsername(),
                    entity.getFirstName(),
                    entity.getLastName(),
                    entity.getMiddleName(),
                    entity.getPhone(),
                    entity.getPinfl(),
                    entity.getBalance()
            );
        }
    }

    public static ResUserList of(List<UsersEntity> userEntities) {
        List<UserInfo> dtoList = userEntities.stream()
                .map(UserInfo::of)
                .toList();
        return new ResUserList(dtoList);
    }
}

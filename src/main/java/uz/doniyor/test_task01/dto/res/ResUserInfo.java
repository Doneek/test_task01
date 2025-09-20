package uz.doniyor.test_task01.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.doniyor.test_task01.entity.UsersEntity;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResUserInfo implements Serializable {

    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("middleName")
    private String middleName;

    @JsonProperty("pinfl")
    private String pinfl;

    @JsonProperty("phone")
    private String phone;

    @JsonProperty("username")
    private String username;

    @JsonProperty("balance")
    private Long balance;

    public static ResUserInfo of(UsersEntity user) {
        var result =new ResUserInfo();
        result.setFirstName(user.getFirstName());
        result.setLastName(user.getLastName());
        result.setMiddleName(user.getMiddleName());
        result.setUsername(user.getUsername());
        result.setPhone(user.getPhone());
        result.setPinfl(user.getPinfl());
        result.setBalance(user.getBalance());
        return result;
    }

}



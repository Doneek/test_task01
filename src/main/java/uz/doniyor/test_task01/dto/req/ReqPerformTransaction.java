package uz.doniyor.test_task01.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqPerformTransaction implements Serializable {

    @JsonProperty("type")
    private String type;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("username")
    private String username;

    @JsonProperty("details")
    private String details;

}

package Microservice.Kebele.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServiceResult<T> {

    private boolean success;
    private String message;
    private T data;

}

package Microservice.Kebele.DTO.Request;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KebeleIdRequestData {
    public String ownerFaydaId;
    public String requesterFaydaId;
    public Long houseId;
    public String status;
    public String type;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
}

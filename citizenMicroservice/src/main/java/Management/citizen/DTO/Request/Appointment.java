package Management.citizen.DTO.Request;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class Appointment {
    public LocalDate date;
    public LocalTime time;
}

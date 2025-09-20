package Management.citizen.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "request")
public class OwnerRequest {
    @Id
    @GeneratedValue
    private long id;
    private Long requestID;
    private String ownerFayda;
    private String requesterFayda;
    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;
    private RequestStatus status;
    private RequestType type;
}

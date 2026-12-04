package Modules.Objects;

import Modules.AbstactClasses.Person;
import Modules.Enums.Gender;
import Modules.Enums.OccupationType;

public class Employee extends Person {
    private Long id;
    private boolean isClockedIn;

    private OccupationType occupationType;

    public Employee(String firstName, String lastName, Long governmentId, Gender gender, String email, String phone,

                    Long id, boolean isClockedIn, OccupationType occupationType) {
        super(firstName, lastName, governmentId, gender, email, phone);
        this.id = id;
        this.isClockedIn = isClockedIn;
        this.occupationType = occupationType;
    }
}

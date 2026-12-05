package SykehusOversiktsSystem.Modules.AbstactClasses;

import SykehusOversiktsSystem.Modules.Enums.Gender;

public abstract class Person {
    private String firstName;
    private String lastName;
    private Long governmentId;
    private Gender gender;
    private String email;
    private String phone;

    public Person(String firstName, String lastName, Long governmentId, Gender gender, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.governmentId = governmentId;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
    }
}

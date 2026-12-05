package SykehusOversiktsSystem.Modules.Objects;

import SykehusOversiktsSystem.Modules.Enums.OccupationType;

public class Occupation {
    private Long id;
    private String title;

    private OccupationType occupationType;

    public Occupation(Long id, String title, OccupationType occupationType) {
        this.id = id;
        this.title = title;
        this.occupationType = occupationType;
    }
}

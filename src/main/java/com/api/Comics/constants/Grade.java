package com.api.Comics.constants;

public enum Grade {
    MT_10("MT 10.0"),
    MT_9_9("MT 9.9"),
    NM_M("NM/M 9.8"),
    NM_PLUS("NM+ 9.6"),
    NM("NM 9.4"),
    NM_MINUS("NM- 9.2"),
    VF_NM("VF/NM 9.0"),
    VF_PLUS("VF+ 8.5"),
    VF("VF 8.0"),
    VF_MINUS("VF- 7.5"),
    FN_VF("FN/VF 7.0"),
    FN_PLUS("FN+ 6.5"),
    FN("FN 6.0"),
    FN_MINUS("FN- 5.5"),
    VG_FN("VG/FN 5.0"),
    VG_PLUS("VG+ 4.5"),
    VG("VG 4.0"),
    VG_MINUS("VG- 3.5"),
    GD_VG("GD/VG 3.0"),
    GD_PLUS("GD+ 2.5"),
    GD("GD 2.0"),
    GD_MINUS("GD- 1.8"),
    F_GD("F/GD 1.5"),
    F("F 1.0"),
    PR("PR 0.5");

    private final String description;

    Grade(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return this.description;
    }

    public static Grade fromDescription(String text) {
        for (Grade grade : Grade.values()) {
            if (grade.description.equalsIgnoreCase(text)) {
                return grade;
            }
        }
        throw new IllegalArgumentException("No constant with text " + text + " found");
    }
}

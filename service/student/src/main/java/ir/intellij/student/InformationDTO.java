package ir.intellij.student;

public record InformationDTO(
        String name,
        int age,
        Long schoolId,
        String schoolName,
        String address
) {
}

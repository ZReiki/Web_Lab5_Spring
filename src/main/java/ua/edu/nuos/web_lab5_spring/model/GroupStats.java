package ua.edu.nuos.web_lab5_spring.model;

// інтерфейс-проєкція для результату запитів 3 і 6 (окремої таблиці в БД немає)
public interface GroupStats {
    String getGroupName();
    Integer getAdmissionYear();
    String getCurator();
    Long getStudentsCount();
    String getHeadman();
}

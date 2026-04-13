package model;

import java.time.LocalDateTime;

public class Reservation {
    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private ReservationStatus status;

    // 1. Пустой конструктор (обязательно)
    public Reservation() {
    }

    // 2. Конструктор со всеми параметрами (ИМЕННО ЕГО НЕ ХВАТАЕТ)
    public Reservation(Long id, LocalDateTime startTime, LocalDateTime endTime, ReservationStatus status) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    // 3. Геттеры и сеттеры (чтобы данные отображались в Postman)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
}
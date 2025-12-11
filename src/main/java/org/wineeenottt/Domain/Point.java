package org.wineeenottt.Domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Entity
@NamedQuery(
        name = "Point.findByUser",
        query = "SELECT p FROM Point p WHERE p.user.id = :userId"
)
@Table(name = "point_checks")
@NoArgsConstructor
@AllArgsConstructor
public class Point implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal x;

    @Column(nullable = false)
    private BigDecimal y;

    @Column(nullable = false)
    private BigDecimal r;

    @Column(nullable = false)
    private Boolean result;

    @Column(name = "exec_time", nullable = false)
    private Long execTime;

    @Column(name = "now_time", nullable = false)
    private LocalDateTime nowTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Point(BigDecimal x, BigDecimal y, BigDecimal r, Boolean result, Long execTime, User user) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.result = result;
        this.user = user;
        this.execTime = execTime;
        this.nowTime = LocalDateTime.now();
    }
}
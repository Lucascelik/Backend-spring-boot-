package com.celik.backend.Model;

@Entity
public class Member {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String firstName;

    @Column(length = 50, nullable = false)
    private String lastName;

    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @Column(length = 15) // nullable = true (phone är null-tillåten)
    private String phone;

    @Column(nullable = false, unique = true)
    private LocalDate dateOfBirth;

    @ManyToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
    // getters & setters
}
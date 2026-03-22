INSERT INTO address (street, postal_code, city) VALUES
                                                    ('Storgatan 1', '11122', 'Stockholm'),
                                                    ('Lillgatan 2', '22233', 'Göteborg');

INSERT INTO member (first_name, last_name, email, phone, date_of_birth, address_id) VALUES
                                                                                        ('Anna', 'Svensson', 'anna@mail.com', '0701234567', '1990-01-01', 1),
                                                                                        ('Erik', 'Johansson', 'erik@mail.com', NULL, '1985-05-15', 1),
                                                                                        ('Maria', 'Nilsson', 'maria@mail.com', '0739876543', '1992-07-20', 2),
                                                                                        ('Lars', 'Karlsson', 'lars@mail.com', '0701112233', '1988-03-10', 2),
                                                                                        ('Sofia', 'Lindqvist', 'sofia@mail.com', NULL, '1995-11-30', 1);
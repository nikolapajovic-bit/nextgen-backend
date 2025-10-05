package com.nextgen.model;

import com.nextgen.enumeration.PaymentMethod;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderModel {
    private Integer id;
    private LocalDateTime createdAt;
    private String shippingAddress;
    private PaymentMethod paymentMethod;
    private List<OrderItemModel> items;

    private Integer idKorisnik;
    private String korisnikIme;
    private String korisnikPrezime;
    private String korisnikUsername;
}

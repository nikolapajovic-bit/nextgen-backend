package com.nextgen.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartModel {
    private Integer id;
    private List<CartItemModel> items;
}

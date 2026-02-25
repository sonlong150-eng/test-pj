/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polycafe.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor // ham xay dung co tham so
@NoArgsConstructor // ham co tham so
@Data // getter and setter
public class Drink {
    private int id;
    private String name;
    private int unitPrice;
    private int discout;
    private String image;
    private boolean available;
    private Category category;

    
}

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
public class Category {
    private int id;
    private String name;
   
@Override
public String toString() {
    return this.name; // Chỉ trả về tên, ComboBox sẽ chỉ hiện tên
}

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package days;

/**
 *
 * @author sivagamasrinivasan
 * edit by Abdul Rahman Pennino 991694395
 */
public class Weekdays 
{
    // Replaced the old String-based method with enum-based method
    public void printAllDays() {
        for (Day d : Day.values()) {
            System.out.println(d);
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractinterfacedemo;

public class FlyingHorse extends LivingBeing implements CanFly, CanSwim {
    @Override
    public void move() {
        System.out.println("Flying horse moves by gliding.");
    }

    @Override
    public void fly() {
        System.out.println("Flying horse is flying.");
    }

    @Override
    public void swim() {
        System.out.println("Flying horse can also swim!");
    }

    public static void main(String[] args) {
        FlyingHorse fh = new FlyingHorse();
        fh.breathe();
        fh.move();
        fh.fly();
        fh.swim();
    }
}

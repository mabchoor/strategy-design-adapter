package org.Enset.Mabchour.devices.vga;

import org.Enset.Mabchour.interfaces.Vga;

public class Ecran implements Vga {
    
    @Override
    public void print(String data) {
        System.out.println("Ecran prints: " + data);
    }
}

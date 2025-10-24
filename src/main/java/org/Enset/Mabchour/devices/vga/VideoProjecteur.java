package org.Enset.Mabchour.devices.vga;

import org.Enset.Mabchour.interfaces.Vga;

public class VideoProjecteur implements Vga {

    public VideoProjecteur() {
    }

    @Override
    public void print(String data) {
        System.out.println("VideoProjecteur prints: " + data);
    }
}

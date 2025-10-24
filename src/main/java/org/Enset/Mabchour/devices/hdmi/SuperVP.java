package org.Enset.Mabchour.devices.hdmi;

import org.Enset.Mabchour.interfaces.Hdmi;
import org.Enset.Mabchour.interfaces.Vga;

public class SuperVP implements Hdmi, Vga {

    @Override
    public void view(byte[] data) {
        System.out.println("SuperVP viewing (as string): " + (data == null ? "<null>" : new String(data)));
    }

    @Override
    public void print(String data) {
        System.out.println("SuperVP prints: " + data);
    }
}


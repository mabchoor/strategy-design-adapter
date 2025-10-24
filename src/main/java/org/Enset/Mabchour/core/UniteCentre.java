package org.Enset.Mabchour.core;

import org.Enset.Mabchour.interfaces.Vga;

public class UniteCentre {
    private Vga vga;

    public void setVga(Vga vga) {
        this.vga = vga;
    }

    public void print(String data) {
        if (vga == null) throw new IllegalStateException("No VGA device set on UniteCentre");
        vga.print(data);
    }
}


package org.Enset.Mabchour.adapters;

import org.Enset.Mabchour.devices.hdmi.TV;
import org.Enset.Mabchour.interfaces.Vga;

public class HdmiVgaAdapterH extends TV implements Vga {

    public HdmiVgaAdapterH() {
        super();
    }

    @Override
    public void print(String data) {
        byte[] converted = (data == null) ? null : data.getBytes();
        this.view(converted);
    }
}


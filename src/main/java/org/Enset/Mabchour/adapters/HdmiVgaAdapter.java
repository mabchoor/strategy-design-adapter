package org.Enset.Mabchour.adapters;

import org.Enset.Mabchour.interfaces.Hdmi;
import org.Enset.Mabchour.interfaces.Vga;

public class HdmiVgaAdapter implements Vga {
    private final Hdmi hdmi;

    public HdmiVgaAdapter(Hdmi hdmi) {
        this.hdmi = hdmi;
    }

    @Override
    public void print(String data) {
        byte[] converted = (data == null) ? null : data.getBytes();
        hdmi.view(converted);
    }
}


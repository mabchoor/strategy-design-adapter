package org.Enset.Mabchour.devices.hdmi;

import org.Enset.Mabchour.interfaces.Hdmi;

public class TV implements Hdmi {

    public TV() {
    }

    @Override
    public void view(byte[] data) {
        // Stateless: do not keep internal lastViewed, simply display
        System.out.println("TV viewing (as string): " + (data == null ? "<null>" : new String(data)));
    }
}


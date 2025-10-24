package org.Enset.Mabchour;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdapterPatternTest {

    @Test
    void testVgaDevicesPrintDirectly() {
        UniteCentre unite = new UniteCentre();
        VideoProjecteur vp = new VideoProjecteur();
        Ecran e = new Ecran();

        unite.setVga(vp);
        unite.print("Hello VP");
        assertEquals("Hello VP", vp.getLastPrinted());

        unite.setVga(e);
        unite.print("Hello Ecran");
        assertEquals("Hello Ecran", e.getLastPrinted());
    }

    @Test
    void testHdmiDevicesViaAdapter() {
        UniteCentre unite = new UniteCentre();
        TV tv = new TV();
        SuperVP superVP = new SuperVP();

        // TV via adapter
        HdmiVgaAdapter adapterTv = new HdmiVgaAdapter(tv);
        unite.setVga(adapterTv);
        unite.print("Bonjour TV");
        assertNotNull(tv.getLastViewed());
        assertEquals("Bonjour TV", new String(tv.getLastViewed()));

        // SuperVP implements Hdmi and Vga; use adapter pointing to its Hdmi side
        HdmiVgaAdapter adapterSuper = new HdmiVgaAdapter((Hdmi) superVP);
        unite.setVga(adapterSuper);
        unite.print("Bonjour Super");
        assertNotNull(superVP.getLastViewed());
        assertEquals("Bonjour Super", new String(superVP.getLastViewed()));

        // Also check that SuperVP can be used directly as Vga
        unite.setVga(superVP);
        unite.print("Direct Super");
        assertEquals("Direct Super", superVP.getLastPrinted());
    }

    @Test
    void testHdmiVgaAdapterHAddsHeader() {
        UniteCentre unite = new UniteCentre();
        TV tv = new TV();
        HdmiVgaAdapterH adapter = new HdmiVgaAdapterH(tv);
        unite.setVga(adapter);
        unite.print("Payload");
        assertNotNull(tv.getLastViewed());
        assertEquals("[HDMI-H]Payload", new String(tv.getLastViewed()));
    }
}


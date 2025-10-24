package org.Enset.Mabchour;

import org.Enset.Mabchour.core.UniteCentre;
import org.Enset.Mabchour.devices.vga.VideoProjecteur;
import org.Enset.Mabchour.devices.vga.Ecran;
import org.Enset.Mabchour.devices.hdmi.TV;
import org.Enset.Mabchour.devices.hdmi.SuperVP;
import org.Enset.Mabchour.adapters.HdmiVgaAdapter;
import org.Enset.Mabchour.adapters.HdmiVgaAdapterH;

public class Main {
    public static void main(String[] args) {
        System.out.println("Adapter Pattern Demo (simple Java application)");

        UniteCentre unite = new UniteCentre();

        VideoProjecteur vp = new VideoProjecteur();
        Ecran ecran = new Ecran();

        // Direct VGA devices
        unite.setVga(vp);
        unite.print("Hello VP");

        unite.setVga(ecran);
        unite.print("Hello Ecran");

        // HDMI devices and adapters
        TV tv = new TV();
        SuperVP superVP = new SuperVP();

        System.out.println("\n-- Using HdmiVgaAdapter to connect TV (HDMI) to UniteCentre (VGA) --");
        HdmiVgaAdapter adapterTv = new HdmiVgaAdapter(tv);
        unite.setVga(adapterTv);
        unite.print("Bonjour TV");

        System.out.println("\n-- Using HdmiVgaAdapter to connect SuperVP (HDMI) to UniteCentre (VGA) --");
        HdmiVgaAdapter adapterSuper = new HdmiVgaAdapter(superVP);
        unite.setVga(adapterSuper);
        unite.print("Bonjour Super");

        System.out.println("\n-- Using SuperVP directly as VGA --");
        unite.setVga(superVP);
        unite.print("Direct Super");


        // Simple checks (print results)
        System.out.println("\n--- Simple checks (state after operations) ---");
        System.out.println("VideoProjecteur is stateless (no stored lastPrinted)");
        System.out.println("Ecran is stateless (no stored lastPrinted)");
        System.out.println("TV is stateless (no stored lastViewed)");
        System.out.println("SuperVP is stateless (no stored lastPrinted)");

        System.out.println("\nDemo terminé.");
    }
}

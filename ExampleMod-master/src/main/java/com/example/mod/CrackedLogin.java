package com.example.mod;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import java.lang.reflect.Field;
import java.util.UUID;

public class CrackedLogin {
    private static Session premiumSession = null;

    public static void setUsername(String newName) {
        Minecraft mc = Minecraft.getMinecraft();


        if (premiumSession == null) {
            premiumSession = mc.getSession();
            System.out.println("!!! XBS - Premium session saved: " + premiumSession.getUsername());
        }

        String uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + newName).getBytes()).toString();

        Session newSession = new Session(newName, uuid, "dummy_token", "mojang");

        updateSession(newSession);
    }

    public static void restorePremium() {
        if (premiumSession != null) {
            updateSession(premiumSession);
            System.out.println("!!! XBS - Premium session restored: " + premiumSession.getUsername());
        }
    }

    private static void updateSession(Session session) {
        try {
            Field sessionField = Minecraft.class.getDeclaredField("session");
            sessionField.setAccessible(true);
            sessionField.set(Minecraft.getMinecraft(), session);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

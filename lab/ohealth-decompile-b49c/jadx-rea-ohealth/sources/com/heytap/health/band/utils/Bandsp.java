package com.heytap.health.band.utils;

import com.oplus.aiunit.vision.hnh;

/* loaded from: classes8.dex */
public class Bandsp {
    public static String a = "comheytaphealthband";

    public enum SpName {
        RAISEMANAGER,
        MOREMANAGER,
        BAND_DIAL,
        WTACHFACE,
        OTA,
        BAND_FACEIMG
    }

    public static void a() {
        hnh.m(a + SpName.RAISEMANAGER).c();
        hnh.m(a + SpName.MOREMANAGER).c();
    }

    public static hnh b() {
        return hnh.m(a + SpName.BAND_FACEIMG);
    }

    public static hnh c(SpName spName) {
        return hnh.m(a + spName);
    }
}

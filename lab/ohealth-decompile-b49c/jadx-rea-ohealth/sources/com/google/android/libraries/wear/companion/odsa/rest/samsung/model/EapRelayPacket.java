package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class EapRelayPacket {

    @zzjbp(zza = "eap-relay-packet")
    private String eapRelayPacket;

    public EapRelayPacket(String str) {
        this.eapRelayPacket = str;
    }

    public String getEapRelayPacket() {
        return this.eapRelayPacket;
    }

    public String toString() {
        return "EapRelayPacket(eapRelayPacket=" + getEapRelayPacket() + ")";
    }
}

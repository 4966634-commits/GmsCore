package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;

/* loaded from: classes3.dex */
public abstract class zzbcs implements Runnable {
    private final zzbct zza;

    public zzbcs(String str) {
        jse.s(str);
        this.zza = new zzbct(str);
    }

    public final String toString() {
        String string = this.zza.toString();
        String hexString = Integer.toHexString(System.identityHashCode(this));
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 1 + String.valueOf(hexString).length());
        sb.append(string);
        sb.append("@");
        sb.append(hexString);
        return sb.toString();
    }
}

package com.google.android.gms.internal.wear_companion;

import java.util.HashSet;

/* loaded from: classes3.dex */
public enum zzfhw {
    VERIZON("20404", "2044", "311270", "310260", "312770", "310004", "310012", "311280", "311281", "311282", "311283", "311284", "311285", "311286", "311287", "311288", "311289", "311480", "311481", "311482", "311483", "311484", "311485", "311486", "311487", "311488", "311489"),
    MOCK("999999");

    private HashSet<String> zzc = new HashSet<>(10);

    zzfhw(String... strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                this.zzc.add(str);
            }
        }
    }

    public static zzfhw zzb(String str) {
        for (zzfhw zzfhwVar : values()) {
            if (zzfhwVar.zzc.contains(str)) {
                return zzfhwVar;
            }
        }
        return null;
    }
}

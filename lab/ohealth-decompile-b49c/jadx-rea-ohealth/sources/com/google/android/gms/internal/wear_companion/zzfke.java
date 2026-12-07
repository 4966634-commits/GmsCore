package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/* loaded from: classes3.dex */
final class zzfke implements zzfkc {
    private static final List zza;
    private static final Properties zzb;
    private static final String zzc;
    private final String zzd;

    static {
        List listAsList = Arrays.asList("alpha", "beta", "milestone", "rc", "snapshot", "", "sp");
        zza = listAsList;
        Properties properties = new Properties();
        zzb = properties;
        properties.put("ga", "");
        properties.put("final", "");
        properties.put("cr", "rc");
        zzc = String.valueOf(listAsList.indexOf(""));
    }

    public zzfke(String str, boolean z) {
        if (z && str.length() == 1) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'a') {
                str = "alpha";
            } else if (cCharAt == 'b') {
                str = "beta";
            } else if (cCharAt == 'm') {
                str = "milestone";
            }
        }
        this.zzd = zzb.getProperty(str, str);
    }

    public static String zzd(String str) {
        List list = zza;
        int iIndexOf = list.indexOf(str);
        if (iIndexOf != -1) {
            return String.valueOf(iIndexOf);
        }
        return list.size() + "-" + str;
    }

    public final String toString() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final boolean zzb() {
        return zzd(this.zzd).compareTo(zzc) == 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zzc(zzfkc zzfkcVar) {
        if (zzfkcVar == null) {
            return zzd(this.zzd).compareTo(zzc);
        }
        if (zzfkcVar.zza() != 1) {
            return -1;
        }
        return zzd(this.zzd).compareTo(zzd(((zzfke) zzfkcVar).zzd));
    }
}

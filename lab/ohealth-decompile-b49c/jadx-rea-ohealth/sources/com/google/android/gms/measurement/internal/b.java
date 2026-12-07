package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.measurement.internal.zzin;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.dqq;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class b {
    public static final b f = new b(null, 100);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap<zzin.zza, zziq> e;

    public b(Boolean bool, int i) {
        this(bool, i, (Boolean) null, (String) null);
    }

    public static b b(Bundle bundle, int i) {
        if (bundle == null) {
            return new b(null, i);
        }
        EnumMap enumMap = new EnumMap(zzin.zza.class);
        for (zzin.zza zzaVar : zzip.DMA.zza()) {
            enumMap.put((EnumMap) zzaVar, (zzin.zza) zzin.i(bundle.getString(zzaVar.zze)));
        }
        return new b((EnumMap<zzin.zza, zziq>) enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static b c(zziq zziqVar, int i) {
        EnumMap enumMap = new EnumMap(zzin.zza.class);
        enumMap.put((EnumMap) zzin.zza.AD_USER_DATA, (zzin.zza) zziqVar);
        return new b((EnumMap<zzin.zza, zziq>) enumMap, -10, (Boolean) null, (String) null);
    }

    public static b d(String str) throws NumberFormatException {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzin.zza.class);
        zzin.zza[] zzaVarArrZza = zzip.DMA.zza();
        int length = zzaVarArrZza.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put((EnumMap) zzaVarArrZza[i3], (zzin.zza) zzin.g(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new b((EnumMap<zzin.zza, zziq>) enumMap, i, (Boolean) null, (String) null);
    }

    public static Boolean e(Bundle bundle) {
        zziq zziqVarI;
        if (bundle == null || (zziqVarI = zzin.i(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i = dqq.a[zziqVarI.ordinal()];
        if (i == 3) {
            return Boolean.FALSE;
        }
        if (i != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.b.equalsIgnoreCase(bVar.b) && Objects.equals(this.c, bVar.c)) {
            return Objects.equals(this.d, bVar.d);
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        Iterator it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strR = zzin.r((zziq) entry.getValue());
            if (strR != null) {
                bundle.putString(((zzin.zza) entry.getKey()).zze, strR);
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final zziq g() {
        zziq zziqVar = this.e.get(zzin.zza.AD_USER_DATA);
        return zziqVar == null ? zziq.UNINITIALIZED : zziqVar;
    }

    public final Boolean h() {
        return this.c;
    }

    public final int hashCode() {
        Boolean bool = this.c;
        int i = bool == null ? 3 : bool == Boolean.TRUE ? 7 : 13;
        String str = this.d;
        return this.b.hashCode() + (i * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.b;
    }

    public final boolean k() {
        Iterator<zziq> it = this.e.values().iterator();
        while (it.hasNext()) {
            if (it.next() != zziq.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (zzin.zza zzaVar : zzip.DMA.zza()) {
            sb.append(":");
            sb.append(zzin.a(this.e.get(zzaVar)));
        }
        return sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zzin.j(this.a));
        for (zzin.zza zzaVar : zzip.DMA.zza()) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(zzaVar.zze);
            sb.append(zzfjs.zzaO);
            zziq zziqVar = this.e.get(zzaVar);
            if (zziqVar == null) {
                sb.append("uninitialized");
            } else {
                int i = dqq.a[zziqVar.ordinal()];
                if (i == 1) {
                    sb.append("uninitialized");
                } else if (i == 2) {
                    sb.append("default");
                } else if (i == 3) {
                    sb.append("denied");
                } else if (i == 4) {
                    sb.append("granted");
                }
            }
        }
        if (this.c != null) {
            sb.append(",isDmaRegion=");
            sb.append(this.c);
        }
        if (this.d != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(this.d);
        }
        return sb.toString();
    }

    public b(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap<zzin.zza, zziq> enumMap = new EnumMap<>(zzin.zza.class);
        this.e = enumMap;
        enumMap.put((EnumMap<zzin.zza, zziq>) zzin.zza.AD_USER_DATA, (zzin.zza) zzin.h(bool));
        this.a = i;
        this.b = l();
        this.c = bool2;
        this.d = str;
    }

    public b(EnumMap<zzin.zza, zziq> enumMap, int i, Boolean bool, String str) {
        EnumMap<zzin.zza, zziq> enumMap2 = new EnumMap<>(zzin.zza.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = l();
        this.c = bool;
        this.d = str;
    }
}

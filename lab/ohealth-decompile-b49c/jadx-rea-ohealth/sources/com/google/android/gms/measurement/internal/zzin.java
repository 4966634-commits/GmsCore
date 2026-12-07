package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes3.dex */
public final class zzin {
    public static final zzin c = new zzin(null, null, 100);
    public final EnumMap<zza, zziq> a;
    public final int b;

    public enum zza {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        zza(String str) {
            this.zze = str;
        }
    }

    public zzin(EnumMap<zza, zziq> enumMap, int i) {
        EnumMap<zza, zziq> enumMap2 = new EnumMap<>(zza.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }

    public static char a(zziq zziqVar) {
        if (zziqVar == null) {
            return Soundex.SILENT_MARKER;
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal == 2) {
            return '0';
        }
        if (iOrdinal != 3) {
            return Soundex.SILENT_MARKER;
        }
        return '1';
    }

    public static zzin c(Bundle bundle, int i) {
        if (bundle == null) {
            return new zzin(null, null, i);
        }
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            enumMap.put((EnumMap) zzaVar, (zza) i(bundle.getString(zzaVar.zze)));
        }
        return new zzin(enumMap, i);
    }

    public static zzin e(zziq zziqVar, zziq zziqVar2, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        enumMap.put((EnumMap) zza.AD_STORAGE, (zza) zziqVar);
        enumMap.put((EnumMap) zza.ANALYTICS_STORAGE, (zza) zziqVar2);
        return new zzin(enumMap, -10);
    }

    public static zzin f(String str, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        if (str == null) {
            str = "";
        }
        zza[] zzaVarArrZza = zzip.STORAGE.zza();
        for (int i2 = 0; i2 < zzaVarArrZza.length; i2++) {
            zza zzaVar = zzaVarArrZza[i2];
            int i3 = i2 + 2;
            if (i3 < str.length()) {
                enumMap.put((EnumMap) zzaVar, (zza) g(str.charAt(i3)));
            } else {
                enumMap.put((EnumMap) zzaVar, (zza) zziq.UNINITIALIZED);
            }
        }
        return new zzin(enumMap, i);
    }

    public static zziq g(char c2) {
        return c2 != '+' ? c2 != '0' ? c2 != '1' ? zziq.UNINITIALIZED : zziq.GRANTED : zziq.DENIED : zziq.DEFAULT;
    }

    public static zziq h(Boolean bool) {
        return bool == null ? zziq.UNINITIALIZED : bool.booleanValue() ? zziq.GRANTED : zziq.DENIED;
    }

    public static zziq i(String str) {
        return str == null ? zziq.UNINITIALIZED : str.equals("granted") ? zziq.GRANTED : str.equals("denied") ? zziq.DENIED : zziq.UNINITIALIZED;
    }

    public static String j(int i) {
        return i != -30 ? i != -20 ? i != -10 ? i != 0 ? i != 30 ? i != 90 ? i != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static String k(Bundle bundle) {
        String string;
        zza[] zzaVarArr = zzip.STORAGE.zzd;
        int length = zzaVarArr.length;
        int i = 0;
        while (true) {
            Boolean bool = null;
            if (i >= length) {
                return null;
            }
            zza zzaVar = zzaVarArr[i];
            if (bundle.containsKey(zzaVar.zze) && (string = bundle.getString(zzaVar.zze)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    bool = Boolean.FALSE;
                }
                if (bool == null) {
                    return string;
                }
            }
            i++;
        }
    }

    public static boolean l(int i, int i2) {
        if (i == -20 && i2 == -30) {
            return true;
        }
        return (i == -30 && i2 == -20) || i == i2 || i < i2;
    }

    public static zzin q(String str) {
        return f(str, 100);
    }

    public static String r(zziq zziqVar) {
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    public final boolean A() {
        return m(zza.AD_STORAGE);
    }

    public final boolean B() {
        return m(zza.ANALYTICS_STORAGE);
    }

    public final boolean C() {
        Iterator<zziq> it = this.a.values().iterator();
        while (it.hasNext()) {
            if (it.next() != zziq.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final int b() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzin d(zzin zzinVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            zziq zziqVar = this.a.get(zzaVar);
            zziq zziqVar2 = zzinVar.a.get(zzaVar);
            if (zziqVar != null) {
                if (zziqVar2 != null) {
                    zziq zziqVar3 = zziq.UNINITIALIZED;
                    if (zziqVar != zziqVar3) {
                        if (zziqVar2 != zziqVar3) {
                            zziq zziqVar4 = zziq.DEFAULT;
                            if (zziqVar == zziqVar4) {
                                zziqVar = zziqVar2;
                            } else if (zziqVar2 != zziqVar4) {
                                zziq zziqVar5 = zziq.DENIED;
                                zziqVar = (zziqVar == zziqVar5 || zziqVar2 == zziqVar5) ? zziqVar5 : zziq.GRANTED;
                            }
                        }
                    }
                }
            }
            if (zziqVar != null) {
                enumMap.put((EnumMap) zzaVar, (zza) zziqVar);
            }
        }
        return new zzin(enumMap, 100);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzin)) {
            return false;
        }
        zzin zzinVar = (zzin) obj;
        for (zza zzaVar : zzip.STORAGE.zzd) {
            if (this.a.get(zzaVar) != zzinVar.a.get(zzaVar)) {
                return false;
            }
        }
        return this.b == zzinVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.b * 17;
        Iterator<zziq> it = this.a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public final boolean m(zza zzaVar) {
        return this.a.get(zzaVar) != zziq.DENIED;
    }

    public final boolean n(zzin zzinVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            if (!zzinVar.m(zzaVar) && m(zzaVar)) {
                return true;
            }
        }
        return false;
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strR = r((zziq) entry.getValue());
            if (strR != null) {
                bundle.putString(((zza) entry.getKey()).zze, strR);
            }
        }
        return bundle;
    }

    public final zzin p(zzin zzinVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            zziq zziqVar = this.a.get(zzaVar);
            if (zziqVar == zziq.UNINITIALIZED) {
                zziqVar = zzinVar.a.get(zzaVar);
            }
            if (zziqVar != null) {
                enumMap.put((EnumMap) zzaVar, (zza) zziqVar);
            }
        }
        return new zzin(enumMap, this.b);
    }

    public final boolean s(zzin zzinVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            zziq zziqVar = this.a.get(zzaVar);
            zziq zziqVar2 = zzinVar.a.get(zzaVar);
            zziq zziqVar3 = zziq.DENIED;
            if (zziqVar == zziqVar3 && zziqVar2 != zziqVar3) {
                return true;
            }
        }
        return false;
    }

    public final zziq t() {
        zziq zziqVar = this.a.get(zza.AD_STORAGE);
        return zziqVar == null ? zziq.UNINITIALIZED : zziqVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(j(this.b));
        for (zza zzaVar : zzip.STORAGE.zzd) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(zzaVar.zze);
            sb.append(zzfjs.zzaO);
            zziq zziqVar = this.a.get(zzaVar);
            if (zziqVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = zziqVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("default");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        return sb.toString();
    }

    public final boolean u(zzin zzinVar) {
        return s(zzinVar, (zza[]) this.a.keySet().toArray(new zza[0]));
    }

    public final zziq v() {
        zziq zziqVar = this.a.get(zza.ANALYTICS_STORAGE);
        return zziqVar == null ? zziq.UNINITIALIZED : zziqVar;
    }

    public final Boolean w() {
        zziq zziqVar = this.a.get(zza.AD_STORAGE);
        if (zziqVar == null) {
            return null;
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    public final Boolean x() {
        zziq zziqVar = this.a.get(zza.ANALYTICS_STORAGE);
        if (zziqVar == null) {
            return null;
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String y() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzip.STORAGE.zza()) {
            zziq zziqVar = this.a.get(zzaVar);
            char c2 = Soundex.SILENT_MARKER;
            if (zziqVar != null && (iOrdinal = zziqVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal != 3) {
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String z() {
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzip.STORAGE.zza()) {
            sb.append(a(this.a.get(zzaVar)));
        }
        return sb.toString();
    }

    public zzin(Boolean bool, Boolean bool2, int i) {
        EnumMap<zza, zziq> enumMap = new EnumMap<>(zza.class);
        this.a = enumMap;
        enumMap.put((EnumMap<zza, zziq>) zza.AD_STORAGE, (zza) h(bool));
        enumMap.put((EnumMap<zza, zziq>) zza.ANALYTICS_STORAGE, (zza) h(bool2));
        this.b = i;
    }
}

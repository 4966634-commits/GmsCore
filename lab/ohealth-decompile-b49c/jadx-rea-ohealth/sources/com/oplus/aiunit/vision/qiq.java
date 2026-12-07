package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.zzff$zzd;
import com.google.android.gms.internal.measurement.zzff$zzf;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes3.dex */
public abstract class qiq {
    public String a;
    public int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;

    public qiq(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static Boolean b(double d, zzff$zzd zzff_zzd) {
        try {
            return h(new BigDecimal(d), zzff_zzd, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean c(long j, zzff$zzd zzff_zzd) {
        try {
            return h(new BigDecimal(j), zzff_zzd, AudioStats.AUDIO_AMPLITUDE_NONE);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @VisibleForTesting
    public static Boolean d(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    public static Boolean e(String str, zzff$zzd zzff_zzd) {
        if (!com.google.android.gms.measurement.internal.o.b0(str)) {
            return null;
        }
        try {
            return h(new BigDecimal(str), zzff_zzd, AudioStats.AUDIO_AMPLITUDE_NONE);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean f(String str, zzff$zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, nkr nkrVar) {
        if (str == null) {
            return null;
        }
        if (zzbVar == zzff$zzf.zzb.IN_LIST) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzbVar != zzff$zzf.zzb.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (a2t.a[zzbVar.ordinal()]) {
            case 1:
                if (str3 != null) {
                    try {
                        break;
                    } catch (PatternSyntaxException unused) {
                        if (nkrVar != null) {
                            nkrVar.G().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    @VisibleForTesting
    public static Boolean g(String str, zzff$zzf zzff_zzf, nkr nkrVar) {
        List<String> list;
        ise.l(zzff_zzf);
        if (str == null || !zzff_zzf.M() || zzff_zzf.E() == zzff$zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        zzff$zzf.zzb zzbVarE = zzff_zzf.E();
        zzff$zzf.zzb zzbVar = zzff$zzf.zzb.IN_LIST;
        if (zzbVarE == zzbVar) {
            if (zzff_zzf.l() == 0) {
                return null;
            }
        } else if (!zzff_zzf.L()) {
            return null;
        }
        zzff$zzf.zzb zzbVarE2 = zzff_zzf.E();
        boolean zJ = zzff_zzf.J();
        String strH = (zJ || zzbVarE2 == zzff$zzf.zzb.REGEXP || zzbVarE2 == zzbVar) ? zzff_zzf.H() : zzff_zzf.H().toUpperCase(Locale.ENGLISH);
        if (zzff_zzf.l() == 0) {
            list = null;
        } else {
            List<String> listI = zzff_zzf.I();
            if (!zJ) {
                ArrayList arrayList = new ArrayList(listI.size());
                Iterator<String> it = listI.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                listI = Collections.unmodifiableList(arrayList);
            }
            list = listI;
        }
        return f(str, zzbVarE2, zJ, strH, list, zzbVarE2 == zzff$zzf.zzb.REGEXP ? strH : null, nkrVar);
    }

    @VisibleForTesting
    public static Boolean h(BigDecimal bigDecimal, zzff$zzd zzff_zzd, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        ise.l(zzff_zzd);
        if (zzff_zzd.L() && zzff_zzd.E() != zzff$zzd.zzb.UNKNOWN_COMPARISON_TYPE) {
            zzff$zzd.zzb zzbVarE = zzff_zzd.E();
            zzff$zzd.zzb zzbVar = zzff$zzd.zzb.BETWEEN;
            if (zzbVarE == zzbVar) {
                if (!zzff_zzd.P() || !zzff_zzd.O()) {
                    return null;
                }
            } else if (!zzff_zzd.M()) {
                return null;
            }
            zzff$zzd.zzb zzbVarE2 = zzff_zzd.E();
            if (zzff_zzd.E() == zzbVar) {
                if (com.google.android.gms.measurement.internal.o.b0(zzff_zzd.J()) && com.google.android.gms.measurement.internal.o.b0(zzff_zzd.I())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzff_zzd.J());
                        bigDecimal4 = new BigDecimal(zzff_zzd.I());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!com.google.android.gms.measurement.internal.o.b0(zzff_zzd.H())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzff_zzd.H());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (zzbVarE2 == zzbVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 != null) {
            }
            int i = a2t.b[zzbVarE2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 || bigDecimal3 == null) {
                            return null;
                        }
                        if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    if (bigDecimal2 != null) {
                        if (d == AudioStats.AUDIO_AMPLITUDE_NONE) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                        }
                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                } else if (bigDecimal2 != null) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
            } else if (bigDecimal2 != null) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean i();

    public abstract boolean j();
}

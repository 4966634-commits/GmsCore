package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class zzisq extends zzisd {
    public static final /* synthetic */ int zza = 0;
    private static final Set zzb;
    private static final zzirm zzc;
    private static final zziso zzd;
    private final String zze;
    private final zziqz zzf;
    private final Level zzg;
    private final Set zzh;
    private final zzirm zzi;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzipl.zza, zziqp.zza, zziqq.zza)));
        zzb = setUnmodifiableSet;
        zzc = zzirp.zza(setUnmodifiableSet).zzc();
        zzd = new zziso(null);
    }

    public /* synthetic */ zzisq(String str, String str2, boolean z, zziqz zziqzVar, Level level, Set set, zzirm zzirmVar, byte[] bArr) {
        super(str2);
        this.zze = zzisj.zza("", str2, true);
        this.zzf = zziqzVar;
        this.zzg = level;
        this.zzh = set;
        this.zzi = zzirmVar;
    }

    public static zziso zze() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zzi(zziqx zziqxVar, String str, zziqz zziqzVar, Level level, Set set, zzirm zzirmVar) {
        String string;
        Boolean bool = (Boolean) zziqxVar.zzl().zzd(zziqq.zza);
        if (bool == null || !bool.booleanValue()) {
            zzirw zzirwVarZzh = zzirw.zzh(zzirz.zzj(), zziqxVar.zzl());
            boolean z = zziqxVar.zze().intValue() < level.intValue();
            if (!zziqzVar.equals(zzira.NO_OP) || z) {
                StringBuilder sb = new StringBuilder();
                if (zziqzVar.zza(zziqxVar.zzg(), sb)) {
                    sb.append(" ");
                }
                if (!z || zziqxVar.zzh() == null) {
                    zziqs.zza(zziqxVar, sb);
                    int i = zzisb.zza;
                    zziqw zziqwVar = new zziqw("[CONTEXT ", " ]", sb);
                    zzirwVarZzh.zza(zzirmVar, zziqwVar);
                    zziqwVar.zzb();
                } else {
                    sb.append("(REDACTED) ");
                    sb.append(zziqxVar.zzh().zzb());
                }
                string = sb.toString();
            } else {
                int i2 = zzisb.zza;
                if (zziqxVar.zzh() == null && zzirwVarZzh.zzb() <= set.size() && set.containsAll(zzirwVarZzh.zzc())) {
                    string = zzird.zza(zziqxVar.zzj());
                }
            }
            Throwable th = (Throwable) zziqxVar.zzl().zzd(zzipl.zza);
            Level levelZze = zziqxVar.zze();
            int iZza = zzisi.zza(zzisj.zzb(levelZze));
            if (iZza == 2) {
                Log.v(str, string, th);
                return;
            }
            if (iZza == 3) {
                Log.d(str, string, th);
                return;
            }
            if (iZza == 4) {
                Log.i(str, string, th);
                return;
            }
            if (iZza == 5) {
                Log.w(str, string, th);
            } else if (iZza != 6) {
                Log.wtf(str, String.format(Locale.ROOT, "Level \"%d\" is not a valid level", Integer.valueOf(levelZze.intValue())));
            } else {
                Log.e(str, string, th);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public final boolean zzb(Level level) {
        int iZza = zzisi.zza(zzisj.zzb(level));
        return Log.isLoggable(this.zze, iZza) || Log.isLoggable(TtmlNode.COMBINE_ALL, iZza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public final void zzc(zziqx zziqxVar) {
        zzi(zziqxVar, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }
}

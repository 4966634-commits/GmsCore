package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzipw;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public abstract class zzipb<API extends zzipw<API>> {
    private final zzirb zza;

    public zzipb(zzirb zzirbVar) {
        this.zza = zzirbVar;
    }

    private static void zze(String str, zziqx zziqxVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(zziqxVar.zzf()))));
        sb.append(": logging error [");
        zzira.DEFAULT.zza(zziqxVar.zzg(), sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    public abstract zzipw zza(Level level);

    public final String zzb() {
        return this.zza.zza();
    }

    public final boolean zzc(Level level) {
        return this.zza.zzb(level);
    }

    public final void zzd(zziqx zziqxVar) {
        try {
            zzits zzitsVarZzc = zzits.zzc();
            try {
                if (zzitsVarZzc.zzb() <= 100) {
                    this.zza.zzc(zziqxVar);
                } else {
                    zze("unbounded recursion in log statement", zziqxVar);
                }
                zzitsVarZzc.close();
            } finally {
            }
        } catch (RuntimeException e) {
            try {
                this.zza.zzd(e, zziqxVar);
            } catch (zzirc e2) {
                throw e2;
            } catch (RuntimeException e3) {
                String name = e3.getClass().getName();
                String message = e3.getMessage();
                StringBuilder sb = new StringBuilder(name.length() + 2 + String.valueOf(message).length());
                sb.append(name);
                sb.append(": ");
                sb.append(message);
                zze(sb.toString(), zziqxVar);
            }
        }
    }
}

package com.google.android.gms.internal.wear_companion;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeke {
    private final int zza;
    private final SimpleDateFormat zzb;
    private final ArrayDeque zzc;
    private int zzd;
    private final zzbhg zze;

    public zzeke(int i, zzbhg clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = i;
        this.zze = clock;
        this.zzb = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        this.zzc = new ArrayDeque();
    }

    public final void zza(String logStatement) {
        Intrinsics.checkNotNullParameter(logStatement, "logStatement");
        ArrayDeque arrayDeque = this.zzc;
        if (arrayDeque.size() >= this.zza) {
            this.zzd++;
            arrayDeque.removeFirst();
        }
        arrayDeque.add(new zzekd(logStatement, Instant.now().toEpochMilli()));
    }

    public final void zzb(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        ArrayDeque arrayDeque = this.zzc;
        if (arrayDeque.isEmpty()) {
            writer.println("No logs");
            return;
        }
        int i = this.zzd;
        if (i > 0) {
            int i2 = this.zza;
            int i3 = i + i2;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21 + String.valueOf(i3).length() + 6);
            sb.append("Showing most recent ");
            sb.append(i2);
            sb.append("/");
            sb.append(i3);
            sb.append(" items");
            writer.println(sb.toString());
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            zzekd zzekdVar = (zzekd) it.next();
            String str = this.zzb.format(new Date(zzekdVar.zzb()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            writer.println(String.valueOf(str).concat(":"));
            writer.zzb(writer.zza() + 1);
            try {
                writer.println(zzekdVar.zza());
            } finally {
                writer.zzb(writer.zza() - 1);
            }
        }
    }
}

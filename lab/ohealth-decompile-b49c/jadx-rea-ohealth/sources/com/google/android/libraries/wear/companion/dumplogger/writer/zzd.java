package com.google.android.libraries.wear.companion.dumplogger.writer;

import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzdbl;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzd implements zzdbl {
    private final ArrayDeque zza = new ArrayDeque();

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("Log dump");
        writer.zzb(writer.zza() + 1);
        try {
            Iterator<E> it = this.zza.iterator();
            while (it.hasNext()) {
                writer.println((String) it.next());
            }
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    public final void zzb(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ArrayDeque arrayDeque = this.zza;
        if (arrayDeque.size() == 200) {
            arrayDeque.removeFirst();
        }
        arrayDeque.addLast(msg);
    }
}

package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbmy {
    private final String zza;
    private final int zzb;
    private final boolean zzc;
    private final Function1 zzd;
    private final Object zze;
    private final ArrayDeque zzf;

    public zzbmy(String name, int i, boolean z, Function1 onEventRecorded) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onEventRecorded, "onEventRecorded");
        this.zza = name;
        this.zzb = i;
        this.zzc = z;
        this.zzd = onEventRecorded;
        this.zze = new Object();
        this.zzf = new ArrayDeque();
    }

    public final boolean zza(zzbmw event) {
        zzbmw zzbmwVar;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this.zze) {
            if (this.zzc && (zzbmwVar = (zzbmw) this.zzf.firstOrNull()) != null && zzbmwVar.zzc(event)) {
                return false;
            }
            ArrayDeque arrayDeque = this.zzf;
            arrayDeque.addFirst(event);
            while (arrayDeque.size() > this.zzb) {
                arrayDeque.removeLast();
            }
            Unit unit = Unit.INSTANCE;
            this.zzd.invoke(event);
            return true;
        }
    }

    public final void zzb(zzbnc writer) throws IOException {
        List<zzbmw> list;
        Intrinsics.checkNotNullParameter(writer, "writer");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.US);
        synchronized (this.zze) {
            list = CollectionsKt.toList(this.zzf);
        }
        writer.print(this.zza);
        if (this.zzc) {
            writer.println(" (duplicate events filtered)");
        } else {
            writer.write(10);
        }
        writer.zzb(writer.zza() + 1);
        try {
            for (zzbmw zzbmwVar : list) {
                writer.print(simpleDateFormat.format(new Date(zzbmwVar.zza())));
                writer.print(" - ");
                writer.println(zzbmwVar.zzb());
            }
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzbmy(String str, int i, boolean z, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        function1 = (i2 & 8) != 0 ? zzbmx.zza : function1;
        int i3 = i2 & 4;
        int i4 = i2 & 2;
        this(str, i4 != 0 ? 32 : i, z & (i3 == 0), function1);
    }
}

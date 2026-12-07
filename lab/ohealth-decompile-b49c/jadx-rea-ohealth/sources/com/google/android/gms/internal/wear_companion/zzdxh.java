package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaSession;
import android.util.Log;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdxh {
    public static final zzdxg zza = new zzdxg(null);
    private static final String zzc;
    private final List zzb;

    static {
        String strZzb = zzbne.zzb("MediaQueue");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzdxh() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdxh) && Intrinsics.areEqual(this.zzb, ((zzdxh) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        int size = this.zzb.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 17);
        sb.append("MediaQueue[size=");
        sb.append(size);
        sb.append("]");
        return sb.toString();
    }

    public final List zza(long j, int i, int i2) {
        List list = this.zzb;
        if (list.size() <= 100) {
            return list;
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (((MediaSession.QueueItem) it.next()).getQueueId() == j) {
                break;
            }
            i3++;
        }
        int iCoerceIn = RangesKt.coerceIn(i3 - 10, 0, list.size() - 100);
        int iCoerceIn2 = RangesKt.coerceIn(iCoerceIn + 100, 100, list.size());
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iCoerceIn).length() + 52 + String.valueOf(iCoerceIn2).length() + 1);
            sb.append("Extracting 100/{items.size} item window in range [");
            sb.append(iCoerceIn);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(iCoerceIn2);
            sb.append(")");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        return list.subList(iCoerceIn, iCoerceIn2);
    }

    public zzdxh(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.zzb = items;
    }

    public /* synthetic */ zzdxh(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(CollectionsKt.emptyList());
    }
}

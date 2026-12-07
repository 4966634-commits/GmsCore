package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class zzeof {
    public static final /* synthetic */ int zza = 0;
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("NetworkStatusMonitor");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzc(List list) {
        return CollectionsKt.joinToString$default(list, null, "[", "]", 0, null, zzeoe.zza, 25, null);
    }
}

package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzciw {
    public static final zzciw zza = new zzciw();

    private zzciw() {
    }

    public static /* synthetic */ void zzb(zzciw zzciwVar, zzbgf zzbgfVar, zzezs zzezsVar, StatusBarNotification statusBarNotification, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        zzciwVar.zza(zzbgfVar, zzezsVar, statusBarNotification, str, str2);
    }

    public final void zza(zzbgf zzbgfVar, zzezs type, StatusBarNotification sbn, String str, String str2) {
        Intrinsics.checkNotNullParameter(zzbgfVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        zzc(zzbgfVar, type, sbn.getKey(), str, str2);
    }

    public final void zzc(zzbgf zzbgfVar, zzezs type, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(zzbgfVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        if (str2 == null) {
            str2 = "-1";
        }
        zzbgh zzbghVar = new zzbgh(str, str2);
        if (str3 == null) {
            str3 = "";
        }
        zzbgfVar.zzc(type, zzbghVar, str3);
    }
}

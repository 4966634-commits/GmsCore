package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.core.content.PermissionChecker;

/* loaded from: classes3.dex */
final class zzbhp extends zzbhv {
    @Override // com.google.android.gms.internal.wear_companion.zzbhv
    public final int zza(Context context, zzbht zzbhtVar, boolean z) {
        return (zzbhtVar.zza.getAuthority().lastIndexOf(64) < 0 || PermissionChecker.checkSelfPermission(context, "android.permission.INTERACT_ACROSS_USERS") != 0) ? zzbhu.zzc : zzbhu.zzb;
    }
}

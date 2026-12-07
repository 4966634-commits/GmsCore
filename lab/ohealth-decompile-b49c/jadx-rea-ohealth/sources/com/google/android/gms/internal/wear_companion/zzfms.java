package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class zzfms {
    private static final String zza;
    private static final Uri zzb;

    static {
        String strZzb = zzbne.zzb("NotifAccessModelLegacy");
        zzbni.zzb(strZzb);
        zza = strZzb;
        zzb = Settings.Secure.getUriFor("enabled_notification_listeners");
    }
}

package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzgad {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("AppTypes");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    public static final com.google.android.clockwork.api.common.settings.zzao zza(AppType appType) {
        Intrinsics.checkNotNullParameter(appType, "<this>");
        int i = zzgac.zza[appType.ordinal()];
        if (i == 1) {
            return com.google.android.clockwork.api.common.settings.zzao.TYPE_PHONE_PERSONAL;
        }
        if (i == 2) {
            return com.google.android.clockwork.api.common.settings.zzao.TYPE_PHONE_WORK_PROFILE;
        }
        if (i == 3) {
            return com.google.android.clockwork.api.common.settings.zzao.TYPE_WATCH;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final AppType zzb(com.google.android.clockwork.api.common.settings.zzao zzaoVar) {
        Intrinsics.checkNotNullParameter(zzaoVar, "<this>");
        int i = zzgac.zzb[zzaoVar.ordinal()];
        if (i == 1) {
            String str = zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Received unknown type, assuming TYPE_PHONE_PERSONAL", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return AppType.PHONE_PERSONAL;
        }
        if (i == 2) {
            return AppType.PHONE_PERSONAL;
        }
        if (i == 3) {
            return AppType.PHONE_WORK_PROFILE;
        }
        if (i == 4) {
            return AppType.WATCH;
        }
        throw new NoWhenBranchMatchedException();
    }
}

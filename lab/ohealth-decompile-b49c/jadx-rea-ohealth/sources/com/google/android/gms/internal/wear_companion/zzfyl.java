package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfyl implements zzfyj {
    private static final zzfyk zza = new zzfyk(null);
    private static final String zzc;
    private final Context zzb;

    static {
        String strZzb = zzbne.zzb("RowLe");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzfyl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfyj
    public final boolean zza() {
        a aVarM = a.m();
        Context context = this.zzb;
        int iG = aVarM.g(context);
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iG).length() + 31);
            sb.append("isGooglePlayServicesAvailable: ");
            sb.append(iG);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return context.getPackageManager().hasSystemFeature("com.google.android.feature.services_updater") || iG == 9 || iG == 1;
    }
}

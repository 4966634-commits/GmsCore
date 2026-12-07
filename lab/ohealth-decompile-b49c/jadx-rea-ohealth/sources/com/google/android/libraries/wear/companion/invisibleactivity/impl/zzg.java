package com.google.android.libraries.wear.companion.invisibleactivity.impl;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.activity.ComponentActivity;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdsv;
import com.google.android.gms.internal.wear_companion.zzdsw;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzg implements zzdsw {
    public static final zzd zza = new zzd(null);
    private static final String zze;
    private final Context zzb;
    private zzdsv zzc;
    private boolean zzd;

    static {
        String strZzb = zzbne.zzb("InvActivityProvider");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzg(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.zzb = appContext;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsw
    public final void zza(zzdsv onActivityCreate) {
        Intrinsics.checkNotNullParameter(onActivityCreate, "onActivityCreate");
        Context context = this.zzb;
        Intent intentAddFlags = new Intent(context, (Class<?>) InvisibleActivity.class).addFlags(335544320);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        this.zzc = onActivityCreate;
        this.zzd = false;
        context.startActivity(intentAddFlags);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsw
    public final void zzb(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = zze;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Activity created", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzdsv zzdsvVar = this.zzc;
        if (zzdsvVar != null) {
            zzdsvVar.zza(activity, new zze(this, activity.getActivityResultRegistry()));
        }
    }
}

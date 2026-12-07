package com.google.android.libraries.wear.companion.init.internal;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzcje;
import com.google.android.gms.internal.wear_companion.zzdsk;
import com.google.android.gms.internal.wear_companion.zzdsl;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public interface zzji {
    SdkProcess zza();

    boolean zzb();

    default void zzc(zzdsk configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        zzcje.zzb(configuration.getApplication());
        zzdtv zzdtvVar = zzdtv.zza;
        zzdtvVar.zzb(zza(), zzcje.zza());
        if (zzcje.zza()) {
            String strZza = zzdsl.zza();
            if (Log.isLoggable(strZza, 5)) {
                String strZza2 = zzdtvVar.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza2).length() + 47);
                sb.append("[UserProfile]:");
                sb.append(strZza2);
                sb.append(" process running in work profile!");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZza.length()).iterator();
                while (it.hasNext()) {
                    Log.w(strZza, it.next());
                }
            }
        }
    }

    CompanionApiProvider zzd();
}

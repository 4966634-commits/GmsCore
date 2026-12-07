package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfrg implements zzdsr {
    public static final zzfrf zza = new zzfrf(null);
    private static final String zze;
    private final Context zzb;
    private final PhoneSwitchingConfiguration zzc;
    private final zzfro zzd;

    static {
        String strZzb = zzbne.zzb("PhoneSwitchingListener");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzfrg(Context context, PhoneSwitchingConfiguration phoneSwitchingConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneSwitchingConfiguration, "phoneSwitchingConfiguration");
        this.zzb = context;
        this.zzc = phoneSwitchingConfiguration;
        this.zzd = new zzfro();
    }

    @SuppressLint({"UnprotectedReceiver"})
    private final void zzb() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Listening to D2D transfer broadcasts during phone restore flow.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.gms.SOURCE_D2D_TRANSFER_FINISHED");
        ContextCompat.registerReceiver(this.zzb, this.zzd, intentFilter, 2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            boolean autoTriggerOnPhoneRestore = this.zzc.getAutoTriggerOnPhoneRestore();
            StringBuilder sb = new StringBuilder(String.valueOf(autoTriggerOnPhoneRestore).length() + 54);
            sb.append("phoneSwitchingConfiguration.autoTriggerOnPhoneRestore=");
            sb.append(autoTriggerOnPhoneRestore);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (this.zzc.getAutoTriggerOnPhoneRestore()) {
            zzb();
        }
    }
}

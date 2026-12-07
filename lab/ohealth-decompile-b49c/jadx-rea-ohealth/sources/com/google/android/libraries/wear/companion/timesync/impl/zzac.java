package com.google.android.libraries.wear.companion.timesync.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.internal.wear_companion.zzgzz;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.gms.internal.wear_companion.zzhxk;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzac implements zzdsr {
    private final zzhwh zza;
    private final zzgzz zzb;
    private final zzi zzc;

    public zzac(zzhwh timeSyncManager, zzgzz setupStateInternal, zzi timeSyncConnectionListener) {
        Intrinsics.checkNotNullParameter(timeSyncManager, "timeSyncManager");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(timeSyncConnectionListener, "timeSyncConnectionListener");
        this.zza = timeSyncManager;
        this.zzb = setupStateInternal;
        this.zzc = timeSyncConnectionListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        ValueStream<WatchSetupStatus> setupStatus;
        zzhxk zzhxkVarZzd = this.zzb.zzd();
        WatchSetupStatus currentValue = null;
        if (zzhxkVarZzd != null && (setupStatus = zzhxkVarZzd.getSetupStatus()) != null) {
            currentValue = setupStatus.getCurrentValue();
        }
        String str = zzad.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(currentValue).length() + 28);
            Objects.toString(currentValue);
            Iterator<String> it = StringsKt.chunked("Current watch setup status: ".concat(String.valueOf(currentValue)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzhwh zzhwhVar = this.zza;
        if (currentValue == null) {
            currentValue = WatchSetupStatus.FINISHED;
        }
        zzhwhVar.zza(currentValue);
    }
}

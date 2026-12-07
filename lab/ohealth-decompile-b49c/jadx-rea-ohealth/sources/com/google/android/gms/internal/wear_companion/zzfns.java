package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfns implements zzgnw {
    public static final zzfno zza = new zzfno(null);
    private static final long zzh;
    private static final String zzi;
    private final zzbkz zzb;
    private final zzgzz zzc;
    private SetupStep zzd;
    private SetupStep zze;
    private final CoroutineScope zzf;
    private final zzfnr zzg;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzh = DurationKt.toDuration(1, DurationUnit.MINUTES);
        String strZzb = zzbne.zzb("OOBDayZeroOta");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzfns(CoroutineDispatcher dispatcher, zzbkz messageClientReceiver, zzgzz setupState) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        this.zzb = messageClientReceiver;
        this.zzc = setupState;
        this.zzf = CoroutineScopeKt.CoroutineScope(dispatcher);
        this.zzg = new zzfnr(dispatcher);
    }

    private final void zzg() {
        SetupStep setupStep = this.zze;
        if (!(setupStep instanceof WatchConnectionSetupStep)) {
            if (setupStep instanceof ExitSetupStep) {
                BuildersKt__Builders_commonKt.launch$default(this.zzf, null, null, new zzfnp(this, null), 3, null);
                return;
            }
            return;
        }
        String str = zzi;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering out of band OTA status service", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzalt.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzc(strZza, this.zzg, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        this.zze = this.zzd;
        this.zzd = change.getCurrentStep();
        if (this.zzc.zzX().contains(zzakr.DAY0_OTA)) {
            return;
        }
        zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        return true;
    }
}

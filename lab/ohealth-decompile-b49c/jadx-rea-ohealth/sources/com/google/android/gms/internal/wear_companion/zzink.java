package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzink implements zzgnw {
    private final zzgzz zza;
    private final zzimx zzb;
    private final zzbmi zzc;
    private final zzbpj zzd;
    private final zzdbp zze;
    private Job zzf;

    public zzink(zzgzz setupStateInternal, zzimx wifiSyncGMSController, zzbmi mainCoroutineDispatcher, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(wifiSyncGMSController, "wifiSyncGMSController");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zza = setupStateInternal;
        this.zzb = wifiSyncGMSController;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = eventLogger;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 23);
        sb.append("[WifiSyncStepChanged](");
        sb.append(iHashCode);
        sb.append(")");
        this.zze = zzdbpVarZza.zzb(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(final SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        zzgzz zzgzzVar = this.zza;
        final ConnectedWifiSyncingState connectedWifiSyncingState = (ConnectedWifiSyncingState) zzgzzVar.zzC().getValue();
        if (change.getCurrentStep() == null) {
            this.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzinf
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    SetupEngine.SetupStepChange setupStepChange = change;
                    int length = String.valueOf(setupStepChange).length();
                    ConnectedWifiSyncingState connectedWifiSyncingState2 = connectedWifiSyncingState;
                    StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(connectedWifiSyncingState2).length() + 31);
                    sb.append("OnStepChanged: ");
                    sb.append(setupStepChange);
                    sb.append(", currentState: ");
                    sb.append(connectedWifiSyncingState2);
                    sb.append(", reset because setup completed");
                    return sb.toString();
                }
            });
            Job job = this.zzf;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        if (connectedWifiSyncingState == ConnectedWifiSyncingState.NOT_STARTED) {
            this.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzind
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    SetupEngine.SetupStepChange setupStepChange = change;
                    new StringBuilder(String.valueOf(setupStepChange).length() + 15);
                    Objects.toString(setupStepChange);
                    return "OnStepChanged: ".concat(String.valueOf(setupStepChange));
                }
            });
            zzhxk zzhxkVarZzd = zzgzzVar.zzd();
            if (zzhxkVarZzd != null) {
                this.zzf = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzinj(this, zzhxkVarZzd.getPeerId(), null), 3, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator it = setupSteps.iterator();
        while (it.hasNext()) {
            StepType stepType = (StepType) it.next();
            if (stepType == StepType.WIFI_CONNECTION || stepType == StepType.RESTORE || stepType == StepType.DAY_ZERO_OTA_UPDATE) {
                booleanRef.element = true;
            }
        }
        this.zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzine
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z = booleanRef.element;
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 22);
                sb.append("applies to this flow: ");
                sb.append(z);
                return sb.toString();
            }
        });
        return booleanRef.element;
    }
}

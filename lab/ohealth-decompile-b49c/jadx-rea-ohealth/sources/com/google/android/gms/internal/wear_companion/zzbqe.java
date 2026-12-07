package com.google.android.gms.internal.wear_companion;

import android.view.accessibility.AccessibilityManager;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbqe implements zzgnw {
    private final zzgzz zza;
    private final AccessibilityManager zzb;
    private final zzbmi zzc;
    private final zzdbp zzd;
    private AccessibilityManager.TouchExplorationStateChangeListener zze;

    public zzbqe(zzgzz setupStateInternal, AccessibilityManager accessibilityManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = setupStateInternal;
        this.zzb = accessibilityManager;
        this.zzc = mainCoroutineDispatcher;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 36);
        sb.append("[AccessibilityStepChangedListener](");
        sb.append(iHashCode);
        sb.append(")");
        this.zzd = zzdbpVarZza.zzb(sb.toString());
    }

    public static /* synthetic */ String zzd(zzbqe zzbqeVar) {
        boolean zZzy = zzbqeVar.zza.zzy();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = zzbqeVar.zze;
        Integer numValueOf = touchExplorationStateChangeListener != null ? Integer.valueOf(touchExplorationStateChangeListener.hashCode()) : null;
        StringBuilder sb = new StringBuilder(String.valueOf(zZzy).length() + 30 + String.valueOf(numValueOf).length() + 31);
        sb.append("TB has turned on: ");
        sb.append(zZzy);
        sb.append(", callback: ");
        sb.append(numValueOf);
        sb.append(", reset because setup completed");
        return sb.toString();
    }

    public static /* synthetic */ void zze(zzbqe zzbqeVar, final boolean z) {
        zzbqeVar.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbqb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 29);
                sb.append("Talkback settings updated to ");
                sb.append(z2);
                return sb.toString();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbqeVar.zzc.zza()), null, null, new zzbqd(z, zzbqeVar, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        if (change.getCurrentStep() == null) {
            this.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbqc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzbqe.zzd(this.zza);
                }
            });
            AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.zze;
            if (touchExplorationStateChangeListener != null) {
                this.zzb.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
            }
            this.zze = null;
            return;
        }
        zzgzz zzgzzVar = this.zza;
        if (!zzgzzVar.zzX().contains(zzakr.TALKBACK_MISTRIGGER)) {
            this.zzd.zzg(zzbpx.zza);
            return;
        }
        if (!zzgzzVar.zzy() && this.zze == null) {
            AccessibilityManager accessibilityManager = this.zzb;
            final boolean z = false;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                z = true;
            }
            this.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbpy
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 27);
                    sb.append("isTalkBackSettingsEnabled: ");
                    sb.append(z2);
                    return sb.toString();
                }
            });
            if (z) {
                zzgzzVar.zzz(true);
                return;
            }
            AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener2 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.gms.internal.wear_companion.zzbpz
                @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                public final /* synthetic */ void onTouchExplorationStateChanged(boolean z2) {
                    zzbqe.zze(this.zza, z2);
                }
            };
            accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener2);
            this.zze = touchExplorationStateChangeListener2;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        this.zzd.zzg(zzbqa.zza);
        return true;
    }
}

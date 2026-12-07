package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.google.android.gms.activeunlock.SettingsClient;
import com.google.android.gms.activeunlock.SettingsTileState;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.tfd;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfyw extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    final /* synthetic */ zzfyx zza;
    final /* synthetic */ DeviceIdentifier zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfyw(zzfyx zzfyxVar, DeviceIdentifier deviceIdentifier, Continuation continuation) {
        super(2, continuation);
        this.zza = zzfyxVar;
        this.zzb = deviceIdentifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzb(zzfyx zzfyxVar, Exception exc) {
        String str = zzfyy.zza;
        Intrinsics.checkNotNull(exc);
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("Unable to access the SettingsClient", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), exc);
            }
        }
        zzfyxVar.zzf.zzb(Boolean.FALSE);
        zzfyxVar.zzg.zzb("");
        zzfyxVar.zze = false;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfyw(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfyw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final zzfyx zzfyxVar = this.zza;
        SettingsClient settingsClient = zzfyxVar.zzc;
        if (settingsClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsClient");
            settingsClient = null;
        }
        nkm<SettingsTileState> settingsTileState = settingsClient.getSettingsTileState(this.zzb);
        final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfyv
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                SettingsTileState settingsTileState2 = (SettingsTileState) obj2;
                zzfyx zzfyxVar2 = zzfyxVar;
                zzfyxVar2.zzf.zzb(Boolean.valueOf(settingsTileState2.getZza()));
                zzboq zzboqVar = zzfyxVar2.zzg;
                String zzb = settingsTileState2.getZzb();
                if (zzb == null) {
                    zzb = "";
                }
                zzboqVar.zzb(zzb);
                zzfyxVar2.zze = false;
                return Unit.INSTANCE;
            }
        };
        settingsTileState.f(new qgd() { // from class: com.google.android.gms.internal.wear_companion.zzfyt
            @Override // com.oplus.aiunit.vision.qgd
            public final /* synthetic */ void onSuccess(Object obj2) {
                function1.invoke(obj2);
            }
        }).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzfyu
            @Override // com.oplus.aiunit.vision.tfd
            public final /* synthetic */ void onFailure(Exception exc) {
                zzfyw.zzb(zzfyxVar, exc);
            }
        });
        return Unit.INSTANCE;
    }
}

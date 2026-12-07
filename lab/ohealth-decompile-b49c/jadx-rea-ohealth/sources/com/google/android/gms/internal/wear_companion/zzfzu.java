package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.LockStatusApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzfzu implements LockScreenModel {
    public zzdts zza;
    public zzbmi zzb;
    public a zzc;
    private final String zzd;
    private final String[] zze;
    private Flow zzf;
    private Job zzg;
    private final zzboq zzh;
    private final ValueStream zzi;

    public zzfzu(String nodeId) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzd = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zze = zzbnfVar.zza("LockScreenModel", sb.toString());
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfzn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfzu.zze(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfzl
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfzu.zzf(this.zza);
            }
        }, null);
        this.zzh = zzboqVar;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzfzu.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        this.zzi = zzboqVar.zzc();
    }

    public static /* synthetic */ Unit zze(zzfzu zzfzuVar) {
        a aVar = zzfzuVar.zzc;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            aVar = null;
        }
        WatchSpecificSetting<com.google.android.clockwork.api.common.settings.zzad> SETTING_LOCK_STATUS = LockStatusApi.SETTING_LOCK_STATUS;
        Intrinsics.checkNotNullExpressionValue(SETTING_LOCK_STATUS, "SETTING_LOCK_STATUS");
        Flow flow = aVar.zzf(SETTING_LOCK_STATUS, zzfzuVar.zzd).toFlow();
        zzfzuVar.zzf = flow;
        if (flow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingFlow");
            flow = null;
        }
        zzfzuVar.zzg = FlowKt.launchIn(FlowKt.onEach(flow, new zzfzr(zzfzuVar, null)), CoroutineScopeKt.CoroutineScope(zzfzuVar.zzc().zza()));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzf(zzfzu zzfzuVar) {
        Job job = zzfzuVar.zzg;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingFlowJob");
            job = null;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel
    public final ValueStream<Result<LockScreenType, Unit>> getCurrentlyActiveLockScreen() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel
    public final SingleValueStream<Boolean> isLockScreenConfigurationSupported() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzc().zza()), null, null, new zzfzq(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.google.android.libraries.wear.common.stream.StreamDisposable] */
    @Override // com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel
    public final ValueStream<LockScreenConfigurationState> setLockScreen(final LockScreenType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String[] strArr = this.zze;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(type).length() + 44);
            Objects.toString(type);
            for (String str : StringsKt.chunked("Starting lock screen configuration for type ".concat(String.valueOf(type)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        final zzbpg zzbpgVar = new zzbpg(null);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.zzi.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfzm
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                Object zza = ((Result) obj).getZza();
                if (Result.m4803isSuccessimpl(zza) && ((LockScreenType) zza) == type) {
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    booleanRef.element = true;
                    if (booleanRef3.element) {
                        Ref.ObjectRef objectRef2 = objectRef;
                        zzbpgVar.zzb(LockScreenConfigurationState.CONFIGURED_NEW_LOCK_ON_WATCH);
                        StreamDisposable streamDisposable = (StreamDisposable) objectRef2.element;
                        if (streamDisposable != null) {
                            streamDisposable.dispose();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        FlowKt.launchIn(FlowKt.onCompletion(FlowKt.onEach(zzb().zza(this.zzd, type), new zzfzs(this, booleanRef2, booleanRef, zzbpgVar, null)), new zzfzt(booleanRef2, objectRef, null)), CoroutineScopeKt.CoroutineScope(zzc().zza()));
        return zzbpgVar.zzc();
    }

    public final String[] zza() {
        return this.zze;
    }

    public final zzdts zzb() {
        zzdts zzdtsVar = this.zza;
        if (zzdtsVar != null) {
            return zzdtsVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lockScreenManager");
        return null;
    }

    public final zzbmi zzc() {
        zzbmi zzbmiVar = this.zzb;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }
}

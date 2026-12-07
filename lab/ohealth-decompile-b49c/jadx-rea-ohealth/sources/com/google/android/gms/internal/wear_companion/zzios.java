package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzios extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziot zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ SettingSpec zzd;
    final /* synthetic */ zzbpg zze;
    final /* synthetic */ ValueStream zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzios(zziot zziotVar, String str, SettingSpec settingSpec, zzbpg zzbpgVar, ValueStream valueStream, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziotVar;
        this.zzc = str;
        this.zzd = settingSpec;
        this.zze = zzbpgVar;
        this.zzf = valueStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzios(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzios) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (r12.zzl(r4, r1, r2, r13) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SettingResult settingResultOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zziot zziotVar = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        obj = zziotVar.zzm(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        SettingResult settingResult = (SettingResult) obj;
        if (settingResult.getIsError()) {
            settingResultOf = SettingResult.INSTANCE.error();
        } else {
            SettingResult.Companion companion = SettingResult.INSTANCE;
            com.google.android.libraries.wear.protogen.manager.zze writer = settingResult.getWriter();
            zzr zzrVar = (zzr) settingResult.getValue();
            settingResultOf = companion.of(writer, zzrVar != null ? zziov.zza(zzrVar, this.zzd) : null);
        }
        zzbpg zzbpgVar = this.zze;
        zzbpgVar.zzb(settingResultOf);
        SettingSpec settingSpec = this.zzd;
        String str2 = this.zzc;
        zziot zziotVar2 = this.zzb;
        zzblv zzblvVar = zziotVar2.zzd;
        zzbjj zzbjjVar = zziotVar2.zze;
        zzr zzrVar2 = (zzr) settingResult.getValue();
        zziok zziokVar = new zziok(settingSpec, str2, zzblvVar, zzbjjVar, zzrVar2 != null ? zzrVar2.zzc() : 0L, settingResultOf.getValue(), zzbpgVar, zziotVar2.zzf);
        ConcurrentHashMap concurrentHashMapZza = zziotVar2.zza();
        ValueStream valueStream = this.zzf;
        concurrentHashMapZza.put(valueStream, zziokVar);
        this.zza = 2;
    }
}

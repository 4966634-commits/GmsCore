package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import com.google.android.libraries.wear.companion.watch.version.VersionInfoModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgos extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzgot zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgos(zzgot zzgotVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgotVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgos(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgos) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VersionInfoModel versionInfoModel;
        ValueStream<VersionInfo> versionInfo;
        zzgot zzgotVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb == 0) {
            ResultKt.throwOnFailure(obj);
            zzgot zzgotVar2 = this.zzc;
            Watch watchZzh = zzgotVar2.zzh();
            if (watchZzh != null && (versionInfoModel = watchZzh.getVersionInfoModel()) != null && (versionInfo = versionInfoModel.getVersionInfo()) != null) {
                Flow<VersionInfo> flow = versionInfo.toFlow();
                this.zza = zzgotVar2;
                this.zzb = 1;
                Object objFirst = FlowKt.first(flow, this);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objFirst;
                zzgotVar = zzgotVar2;
            }
            return Unit.INSTANCE;
        }
        zzgotVar = (zzgot) this.zza;
        ResultKt.throwOnFailure(obj);
        final VersionInfo versionInfo2 = (VersionInfo) obj;
        zzgotVar.zzi(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgor
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                zzixx zzixxVar = (zzixx) obj2;
                VersionInfo versionInfo3 = versionInfo2;
                zzixxVar.zzc(versionInfo3.getWcsVersionName());
                zzixxVar.zzd(versionInfo3.getBuildFingerprint());
                zzixxVar.zze(versionInfo3.getGmsCoreVersionName());
                zzixxVar.zzf(versionInfo3.getWearAndroidSdkVersion());
                Intrinsics.checkNotNullExpressionValue(zzixxVar, "setWatchAndroidSdkVersion(...)");
                return zzixxVar;
            }
        });
        return Unit.INSTANCE;
    }
}

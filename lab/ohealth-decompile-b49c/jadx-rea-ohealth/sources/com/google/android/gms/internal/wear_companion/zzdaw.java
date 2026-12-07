package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdaw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdbb zzb;
    final /* synthetic */ DataItem zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdaw(zzdbb zzdbbVar, DataItem dataItem, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdbbVar;
        this.zzc = dataItem;
        this.zzd = j;
        this.zze = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdaw(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdaw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzdaw zzdawVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzdawVar = this;
        } else {
            zzdbb zzdbbVar = this.zzb;
            DataItem dataItem = this.zzc;
            long j = this.zzd;
            long j2 = this.zze;
            this.zza = 1;
            zzdawVar = this;
            obj = zzdbbVar.zzT(dataItem, j, j2, zzdawVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (list == null) {
            zzdawVar.zzb.zzW(DeviceUsageMetricsModel.FailureReason.PROCESSING_FAILED);
        } else if (list.isEmpty()) {
            zzdbb zzdbbVar2 = zzdawVar.zzb;
            String[] strArr = zzdbbVar2.zzn;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Data is empty for specified dates", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzdbbVar2.zzV(list);
        } else {
            zzdawVar.zzb.zzV(list);
        }
        return Unit.INSTANCE;
    }
}

package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdan extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdbb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdan(zzdbb zzdbbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdbbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdan zzdanVar = new zzdan(this.zzb, continuation);
        zzdanVar.zza = obj;
        return zzdanVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdan) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            String[] strArr = this.zzb.zzm;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Cached disk usage metrics not found", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
            return Unit.INSTANCE;
        }
        if (zzbjbVar.zza().getPath() == null) {
            String[] strArr2 = this.zzb.zzm;
            if (Log.isLoggable(strArr2[0], 6)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                new StringBuilder(zzbjbVar.toString().length() + 31);
                zzbjbVar.toString();
                for (String str3 : StringsKt.chunked("Null path for cached dataItem: ".concat(zzbjbVar.toString()), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
            return Unit.INSTANCE;
        }
        try {
            zzaou zzaouVarZzd = zzaou.zzd(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzaouVarZzd, "parseFrom(...)");
            zzdbb zzdbbVar = this.zzb;
            DeviceUsageMetricsModel.DiskUsage diskUsageZzL = zzdbbVar.zzL(zzaouVarZzd);
            zzboq zzboqVar = zzdbbVar.zzp;
            if (zzboqVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diskUsageMetricsSource");
                zzboqVar = null;
            }
            zzboqVar.zzb(new DeviceUsageMetricsModel.MetricsResponse(new DeviceUsageMetricsModel.MetricsResponse.Status.Cached(false), diskUsageZzL));
        } catch (zzjkj unused) {
            String[] strArr3 = this.zzb.zzm;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str5 : StringsKt.chunked("Unable to parse cached DiskUsage proto", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.e(strArr3[0], sb3.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}

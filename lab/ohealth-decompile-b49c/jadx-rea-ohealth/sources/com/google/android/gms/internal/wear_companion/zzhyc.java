package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhyc extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzhyg zzc;
    final /* synthetic */ ProducerScope zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhyc(zzhyg zzhygVar, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhygVar;
        this.zzd = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhyc zzhycVar = new zzhyc(this.zzc, this.zzd, continuation);
        zzhycVar.zzb = obj;
        return zzhycVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhyc) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            DataItem dataItem = (DataItem) this.zzb;
            if (dataItem != null) {
                zzhyg zzhygVar = this.zzc;
                String[] strArr = zzhygVar.zzf;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str2 : StringsKt.chunked("data item read from data client", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                ProducerScope producerScope = this.zzd;
                VersionInfo versionInfoZzb = zzhyg.zzb(zzhygVar, dataItem);
                this.zza = 1;
                if (producerScope.send(versionInfoZzb, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                String[] strArr2 = this.zzc.zzf;
                String str4 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    for (String str5 : StringsKt.chunked("data item could not be read from data client", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str6 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.d(strArr2[0], sb2.toString());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

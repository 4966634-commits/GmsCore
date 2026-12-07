package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watchlicenses.LicensesResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzilo extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzilr zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzilo(zzilr zzilrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzilrVar;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzilo zziloVar = new zzilo(this.zzc, this.zzd, continuation);
        zziloVar.zzb = obj;
        return zziloVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzilo) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0182, code lost:
    
        if (r2.zzt(r14, r1, r13) == r0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbir zzbirVar;
        zzbir zzbirVar2;
        zzbpe zzbpeVar;
        LicensesResult licensesResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataItem dataItem = (DataItem) this.zzb;
            if (dataItem == null) {
                zzilr zzilrVar = this.zzc;
                String[] strArr = zzilrVar.zzm;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str2 : StringsKt.chunked("Data item not found, requesting licenses from watch ", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                zzile zzileVar = new zzile(zzilrVar, this.zzd);
                zzilrVar.zzb().zzc(zzilrVar.zzj, "/license/open_source_licence", zzileVar);
                zzbla zzblaVar = zzilrVar.zzc;
                if (zzblaVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageClient");
                    zzblaVar = null;
                }
                SingleValueStream singleValueStreamZzb = zzbla.zzb(zzblaVar, zzilrVar.zzj, "/license/request/open_source_license", null, null, 12, null);
                this.zzb = zzileVar;
                this.zza = 1;
                obj = singleValueStreamZzb.await(this);
                if (obj != coroutine_suspended) {
                    zzbirVar = zzileVar;
                    if (((SuccessOrFailure) obj).isSuccess()) {
                    }
                }
            } else {
                zzilr zzilrVar2 = this.zzc;
                String[] strArr2 = zzilrVar2.zzm;
                String str4 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    for (String str5 : StringsKt.chunked("Licenses data item already present", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str6 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.d(strArr2[0], sb2.toString());
                    }
                }
                zzbpe zzbpeVar2 = this.zzd;
                this.zza = 3;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzbirVar = (zzbir) this.zzb;
            ResultKt.throwOnFailure(obj);
            if (((SuccessOrFailure) obj).isSuccess()) {
                zzilr.zze(this.zzc, zzbirVar, this.zzd);
                return Unit.INSTANCE;
            }
            long j = zzils.zza;
            this.zzb = zzbirVar;
            this.zza = 2;
            if (DelayKt.m6353delayVtjQ1oo(j, this) != coroutine_suspended) {
                zzbirVar2 = zzbirVar;
                zzbpeVar = this.zzd;
                synchronized (zzbpeVar) {
                }
            }
            return coroutine_suspended;
        }
        if (i != 2) {
            ResultKt.throwOnFailure(obj);
        } else {
            zzbirVar2 = (zzbir) this.zzb;
            ResultKt.throwOnFailure(obj);
            zzbpeVar = this.zzd;
            synchronized (zzbpeVar) {
                licensesResult = (LicensesResult) zzbpeVar.zza();
            }
            if (licensesResult == null) {
                zzilr.zze(this.zzc, zzbirVar2, this.zzd);
            }
        }
        return Unit.INSTANCE;
    }
}

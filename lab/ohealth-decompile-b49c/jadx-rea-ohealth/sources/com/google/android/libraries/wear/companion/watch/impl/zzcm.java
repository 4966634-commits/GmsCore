package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbza;
import com.google.android.gms.internal.wear_companion.zzcwv;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.oplus.aiunit.vision.nkm;
import java.util.Objects;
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

/* loaded from: classes4.dex */
final class zzcm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcp zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcm(zzcp zzcpVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcpVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzcp zzcpVar, zzbza zzbzaVar) {
        String[] strArr = zzcpVar.zzP;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(zzbzaVar).length() + 34);
            Objects.toString(zzbzaVar);
            for (String str : StringsKt.chunked("Bluetooth adapter status changed: ".concat(String.valueOf(zzbzaVar)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzcpVar.zzJ((ConnectionState) zzcpVar.zzV.zza());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcm(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a4, code lost:
    
        if (r1.zzF(r11) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcp zzcpVar = this.zzb;
            nkm<Void> nkmVarAddConnectedNodesListener = zzcpVar.zzf.addConnectedNodesListener(zzcpVar.zzd());
            Intrinsics.checkNotNullExpressionValue(nkmVarAddConnectedNodesListener, "addConnectedNodesListener(...)");
            this.zza = 1;
            objZzb = zzbiy.zzb(nkmVarAddConnectedNodesListener, this);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            objZzb = ((Result) obj).getZza();
        }
        final zzcp zzcpVar2 = this.zzb;
        zzcpVar2.zzm.zza().subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzcl
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                return zzcm.zzb(zzcpVar2, (zzbza) obj2);
            }
        });
        zzcpVar2.zzS = new zzcwv(zzcpVar2, zzcpVar2.zzab);
        zzcwv zzcwvVar = zzcpVar2.zzS;
        if (zzcwvVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMonitor");
            zzcwvVar = null;
        }
        zzcwvVar.zzb();
        return Unit.INSTANCE;
        zzcp zzcpVar3 = this.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr = zzcpVar3.zzP;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to add connected nodes listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), exc);
                }
            }
        }
        this.zza = 2;
    }
}

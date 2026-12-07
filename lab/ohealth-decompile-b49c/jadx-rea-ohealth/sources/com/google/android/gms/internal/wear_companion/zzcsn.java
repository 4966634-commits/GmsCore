package com.google.android.gms.internal.wear_companion;

import android.companion.AssociationRequest;
import android.content.IntentSender;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzcsn extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ ComponentActivity zzb;
    final /* synthetic */ zzcsw zzc;
    final /* synthetic */ AssociationRequest zzd;
    final /* synthetic */ ActivityResultLauncher zze;
    final /* synthetic */ zzbpe zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsn(zzbpe zzbpeVar, ComponentActivity componentActivity, zzcsw zzcswVar, AssociationRequest associationRequest, ActivityResultLauncher activityResultLauncher, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzbpeVar;
        this.zzb = componentActivity;
        this.zzc = zzcswVar;
        this.zzd = associationRequest;
        this.zze = activityResultLauncher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcsn(this.zzf, this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcsn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcsm zzcsmVar = new zzcsm(this.zzc, this.zzb, this.zzd, null);
            this.zza = 1;
            obj = TimeoutKt.withTimeoutOrNull(30000L, zzcsmVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result result = (Result) obj;
        if (result == null) {
            String[] strArr = zzcsw.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Timed out waiting for discovery", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            this.zzf.zzb(new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzf));
            this.zzb.finish();
        } else {
            ActivityResultLauncher activityResultLauncher = this.zze;
            zzbpe zzbpeVar = this.zzf;
            ComponentActivity componentActivity = this.zzb;
            Object zza = result.getZza();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
            if (objM4798errorOrNullimpl == null) {
                IntentSender intentSender = (IntentSender) zza;
                String[] strArr2 = zzcsw.zzj;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str3 : StringsKt.chunked("Displaying device chooser", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.i(strArr2[0], sb2.toString());
                    }
                }
                activityResultLauncher.launch(new IntentSenderRequest.Builder(intentSender).build());
            } else {
                String[] strArr3 = zzcsw.zzj;
                if (Log.isLoggable(strArr3[0], 4)) {
                    for (String str5 : StringsKt.chunked("Failed to find device", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str6 = strArr3[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.i(strArr3[0], sb3.toString());
                    }
                }
                zzbpeVar.zzb(new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzb));
                componentActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }
}

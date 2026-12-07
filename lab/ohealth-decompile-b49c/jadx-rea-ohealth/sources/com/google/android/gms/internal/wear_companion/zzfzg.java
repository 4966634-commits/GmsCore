package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.activity.ComponentActivity;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfzg extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfzi zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzg(zzfzi zzfziVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfziVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfzg(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream<Boolean> singleValueStreamIsBackupSettingsSupported = this.zzb.isBackupSettingsSupported();
            this.zza = 1;
            obj = singleValueStreamIsBackupSettingsSupported.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            final zzfzi zzfziVar = this.zzb;
            final zzbpe zzbpeVar = this.zzc;
            zzdsw zzdswVar = zzfziVar.zzb;
            if (zzdswVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invisibleActivityProvider");
                zzdswVar = null;
            }
            zzdswVar.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfzc
                @Override // com.google.android.gms.internal.wear_companion.zzdsv
                public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                    zzfzi.zzh(zzfziVar, zzbpeVar, componentActivity, zzeVar);
                }
            });
            return Unit.INSTANCE;
        }
        String[] strArr = this.zzb.zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Backup settings is currently not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzc.zzb(SuccessOrFailure.FAILURE);
        return Unit.INSTANCE;
    }
}

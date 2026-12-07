package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.protogen.SettingSpec;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzinq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzins zzb;
    final /* synthetic */ SettingSpec zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzbpe zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzinq(zzins zzinsVar, SettingSpec settingSpec, String str, Object obj, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzinsVar;
        this.zzc = settingSpec;
        this.zzd = str;
        this.zze = obj;
        this.zzf = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzinq(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzinq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = this.zzd;
            Object obj2 = this.zze;
            String str2 = zzint.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(str.length() + 30 + String.valueOf(obj2).length());
                sb.append("Starting async job to set ");
                sb.append(str);
                sb.append(" to ");
                sb.append(obj2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzins zzinsVar = this.zzb;
            SettingSpec settingSpec = this.zzc;
            this.zza = 1;
            obj = zzinsVar.zzm(settingSpec, str, obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str3 = this.zzd;
        Object obj3 = this.zze;
        SuccessOrFailure successOrFailure = (SuccessOrFailure) obj;
        String str4 = zzint.zza;
        if (Log.isLoggable(str4, 4)) {
            StringBuilder sb2 = new StringBuilder(str3.length() + 37 + String.valueOf(obj3).length());
            sb2.append("Returning job result for setting ");
            sb2.append(str3);
            sb2.append(" to ");
            sb2.append(obj3);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str4, it2.next());
            }
        }
        this.zzf.zzb(successOrFailure);
        return Unit.INSTANCE;
    }
}

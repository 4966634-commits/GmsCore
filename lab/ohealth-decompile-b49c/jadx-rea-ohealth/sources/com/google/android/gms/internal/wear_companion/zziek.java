package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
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
final class zziek extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ zzaso zzf;
    final /* synthetic */ int zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziek(zzieq zzieqVar, zzbpe zzbpeVar, String str, int i, zzaso zzasoVar, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = zzbpeVar;
        this.zzd = str;
        this.zze = i;
        this.zzf = zzasoVar;
        this.zzg = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziek(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziek) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzieq zzieqVar = this.zzb;
            zzieqVar.zzG.zzb(LiveWatchFaceEditor.EditingState.CANNOT_EDIT);
            String str = this.zzd;
            int i2 = this.zze;
            zzaso zzasoVar = this.zzf;
            int i3 = this.zzg;
            long j = zzieq.zzO;
            zziej zziejVar = new zziej(zzieqVar, str, i2, zzasoVar, i3, null);
            this.zza = 1;
            obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zziejVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzibn zzibnVar = (zzibn) obj;
        if (zzibnVar instanceof zzibl) {
            zzieq zzieqVar2 = this.zzb;
            String[] strArr = zzieqVar2.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                zzibk zzibkVarZza = ((zzibl) zzibnVar).zza();
                new StringBuilder(String.valueOf(zzibkVarZza).length() + 25);
                Objects.toString(zzibkVarZza);
                for (String str2 : StringsKt.chunked("Resume edit: failed with ".concat(String.valueOf(zzibkVarZza)), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.w(strArr[0], sb.toString());
                }
            }
            this.zzc.zzb(SuccessOrFailure.FAILURE);
            zzieqVar2.zzJ(zzibc.zza);
        } else if (zzibnVar instanceof zzibm) {
            zzieq zzieqVar3 = this.zzb;
            String[] strArr2 = zzieqVar3.zzl;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked("Resume edit: succeeded", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            zzibm zzibmVar = (zzibm) zzibnVar;
            zzieqVar3.zzR(zzibmVar.zza(), zzibmVar.zzb());
            this.zzc.zzb(SuccessOrFailure.SUCCESS);
            zzieqVar3.zzG("session transfer");
        } else {
            if (zzibnVar != null) {
                throw new NoWhenBranchMatchedException();
            }
            zzieq zzieqVar4 = this.zzb;
            String[] strArr3 = zzieqVar4.zzl;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str6 : StringsKt.chunked("Resume edit: failed with timeout.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb3.append(str7);
                    sb3.append(" ");
                    sb3.append(str6);
                    Log.i(strArr3[0], sb3.toString());
                }
            }
            this.zzc.zzb(SuccessOrFailure.FAILURE);
            zzieqVar4.zzJ(zzibc.zza);
        }
        return Unit.INSTANCE;
    }
}

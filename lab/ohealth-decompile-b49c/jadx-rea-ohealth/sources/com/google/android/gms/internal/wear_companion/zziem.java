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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zziem extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzaso zze;
    final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziem(zzieq zzieqVar, zzbpe zzbpeVar, int i, zzaso zzasoVar, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = zzbpeVar;
        this.zzd = i;
        this.zze = zzasoVar;
        this.zzf = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziem(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziem) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x01e8, code lost:
    
        if (r14.zzW(r13) == r0) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzieq zzieqVar = this.zzb;
        zzieqVar.zzG.zzb(LiveWatchFaceEditor.EditingState.CANNOT_EDIT);
        int i2 = this.zzd;
        zzaso zzasoVar = this.zze;
        int i3 = this.zzf;
        long j = zzieq.zzO;
        zziel zzielVar = new zziel(zzieqVar, i2, zzasoVar, i3, null);
        this.zza = 1;
        obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzielVar, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzibj zzibjVar = (zzibj) obj;
        if (zzibjVar instanceof zzibh) {
            zzieq zzieqVar2 = this.zzb;
            String[] strArr = zzieqVar2.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                zzibg zzibgVarZza = ((zzibh) zzibjVar).zza();
                new StringBuilder(String.valueOf(zzibgVarZza).length() + 24);
                Objects.toString(zzibgVarZza);
                for (String str : StringsKt.chunked("Start edit: failed with ".concat(String.valueOf(zzibgVarZza)), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            zzbgf zzbgfVar = zzieqVar2.zzk;
            zzifh zzifhVar = zzifh.zzb;
            String strZzi = zzieqVar2.zzf.zzi();
            String str3 = zzieqVar2.zze;
            int favoriteId = zzieqVar2.zzb.getFavoriteId();
            zzibg zzibgVarZza2 = ((zzibh) zzibjVar).zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 19 + String.valueOf(favoriteId).length() + 27 + String.valueOf(zzibgVarZza2).length());
            sb2.append("nodeId=");
            sb2.append(str3);
            sb2.append(",favoriteId=");
            sb2.append(favoriteId);
            sb2.append(",error=SessionStartedError.");
            sb2.append(zzibgVarZza2);
            zzbgfVar.zza(zzifhVar, strZzi, sb2.toString());
            this.zzc.zzb(SuccessOrFailure.FAILURE);
            zzieqVar2.zzJ(zzibc.zza);
        } else if (Intrinsics.areEqual(zzibjVar, zzibi.zza)) {
            zzieq zzieqVar3 = this.zzb;
            String[] strArr2 = zzieqVar3.zzl;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked("Start edit: succeeded", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb3.append(str5);
                    sb3.append(" ");
                    sb3.append(str4);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            zzbgf zzbgfVar2 = zzieqVar3.zzk;
            zzifh zzifhVar2 = zzifh.zzc;
            String strZzi2 = zzieqVar3.zzf.zzi();
            String str6 = zzieqVar3.zze;
            int favoriteId2 = zzieqVar3.zzb.getFavoriteId();
            StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 19 + String.valueOf(favoriteId2).length());
            sb4.append("nodeId=");
            sb4.append(str6);
            sb4.append(",favoriteId=");
            sb4.append(favoriteId2);
            zzbgfVar2.zza(zzifhVar2, strZzi2, sb4.toString());
            this.zzc.zzb(SuccessOrFailure.SUCCESS);
            this.zza = 2;
        } else {
            if (zzibjVar != null) {
                throw new NoWhenBranchMatchedException();
            }
            zzieq zzieqVar4 = this.zzb;
            String[] strArr3 = zzieqVar4.zzl;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str7 : StringsKt.chunked("Start edit: failed with timeout.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str8 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb5.append(str8);
                    sb5.append(" ");
                    sb5.append(str7);
                    Log.i(strArr3[0], sb5.toString());
                }
            }
            zzbgf zzbgfVar3 = zzieqVar4.zzk;
            zzifh zzifhVar3 = zzifh.zzb;
            String strZzi3 = zzieqVar4.zzf.zzi();
            String str9 = zzieqVar4.zze;
            int favoriteId3 = zzieqVar4.zzb.getFavoriteId();
            StringBuilder sb6 = new StringBuilder(String.valueOf(str9).length() + 19 + String.valueOf(favoriteId3).length() + 34);
            sb6.append("nodeId=");
            sb6.append(str9);
            sb6.append(",favoriteId=");
            sb6.append(favoriteId3);
            sb6.append(",error=SessionStartedError.TIMEOUT");
            zzbgfVar3.zza(zzifhVar3, strZzi3, sb6.toString());
            this.zzc.zzb(SuccessOrFailure.FAILURE);
            zzieqVar4.zzJ(zzibc.zza);
        }
        return Unit.INSTANCE;
    }
}

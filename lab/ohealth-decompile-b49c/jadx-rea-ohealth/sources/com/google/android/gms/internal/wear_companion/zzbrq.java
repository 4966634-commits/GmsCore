package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.RemoveAccountsError;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.Iterator;
import java.util.Objects;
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
final class zzbrq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbrr zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrq(zzbrr zzbrrVar, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbrrVar;
        this.zzc = str;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbrq(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbrq zzbrqVar;
        ValueStream<WatchSetupStatus> setupStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzbrqVar = this;
        } else {
            zzbrr zzbrrVar = this.zzb;
            zzhxk zzhxkVarZzd = zzbrrVar.zzc().zzd();
            String peerId = zzhxkVarZzd != null ? zzhxkVarZzd.getPeerId() : null;
            zzhxk zzhxkVarZzd2 = zzbrrVar.zzc().zzd();
            WatchSetupStatus currentValue = (zzhxkVarZzd2 == null || (setupStatus = zzhxkVarZzd2.getSetupStatus()) == null) ? null : setupStatus.getCurrentValue();
            boolean zIsPhoneSwitching = zzbrrVar.zzc().isPhoneSwitching();
            String str = this.zzc;
            String str2 = zzbrs.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 47 + String.valueOf(peerId).length());
                sb.append("Node id: ");
                sb.append(str);
                sb.append(", Setup state internal watch peer id: ");
                sb.append(peerId);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            String str3 = zzbrs.zza;
            if (Log.isLoggable(str3, 4)) {
                new StringBuilder(String.valueOf(currentValue).length() + 20);
                Objects.toString(currentValue);
                Iterator<String> it2 = StringsKt.chunked("Watch setup status: ".concat(String.valueOf(currentValue)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            String str4 = zzbrs.zza;
            if (Log.isLoggable(str4, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(zIsPhoneSwitching).length() + 30);
                sb2.append("Phone switching is happening: ");
                sb2.append(zIsPhoneSwitching);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str4, it3.next());
                }
            }
            zzhxk zzhxkVarZzd3 = zzbrrVar.zzc().zzd();
            if (!Intrinsics.areEqual(zzhxkVarZzd3 != null ? zzhxkVarZzd3.getPeerId() : null, str) || currentValue != WatchSetupStatus.STARTED || zIsPhoneSwitching) {
                this.zzd.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.ERROR_REQUEST_NOT_ALLOWED, null, 2, null))));
                return Unit.INSTANCE;
            }
            String str5 = zzbrs.zza;
            if (Log.isLoggable(str5, 4)) {
                Iterator<String> it4 = StringsKt.chunked("Sending request to remove all accounts", 4064 - str5.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str5, it4.next());
                }
            }
            zzbla zzblaVarZzb = zzbrrVar.zzb();
            String strZza = zzy.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzad zzadVarZza = zzae.zza();
            zzadVarZza.zzb(true);
            byte[] bArrZzah = ((zzae) zzadVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            this.zza = 1;
            zzbrqVar = this;
            obj = zzbla.zzd(zzblaVarZzb, str, strZza, bArrZzah, null, zzbrqVar, 8, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzbrqVar.zzd.zzb(Result.m4794boximpl(zzbrqVar.zzb.zzi((byte[]) obj)));
        return Unit.INSTANCE;
    }
}

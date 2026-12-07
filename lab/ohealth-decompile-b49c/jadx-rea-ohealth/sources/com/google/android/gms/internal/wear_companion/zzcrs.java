package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.TelephonyClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcrs implements zzcrp {
    public static final zzcrq zza = new zzcrq(null);
    private static final String zzc;
    private final TelephonyClient zzb;

    static {
        String strZzb = zzbne.zzb("TelephonyClientWrapper");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzcrs(TelephonyClient telephonyClient) {
        Intrinsics.checkNotNullParameter(telephonyClient, "telephonyClient");
        this.zzb = telephonyClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzcrs zzcrsVar, Continuation continuation) {
        zzcrr zzcrrVar;
        Object objZzb;
        if (continuation instanceof zzcrr) {
            zzcrrVar = (zzcrr) continuation;
            int i = zzcrrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcrrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcrrVar = new zzcrr(zzcrsVar, continuation);
            }
        }
        Object obj = zzcrrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcrrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarSilenceRinger = zzcrsVar.zzb.silenceRinger();
            Intrinsics.checkNotNullExpressionValue(nkmVarSilenceRinger, "silenceRinger(...)");
            zzcrrVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarSilenceRinger, zzcrrVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to silence ringer", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcrp
    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }
}

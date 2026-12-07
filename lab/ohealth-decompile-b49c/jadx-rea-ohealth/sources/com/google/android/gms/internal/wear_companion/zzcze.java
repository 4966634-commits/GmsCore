package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzcze extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzczj zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcze(zzczj zzczjVar, String str, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzczjVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzcze(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzcze) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a1, code lost:
    
        if (r1.zza(r7, r2, r6) == r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzj;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = this.zzc;
            String str2 = zzczj.zzi;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Updating Restrictions on ConnectionRestrictions for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzczj zzczjVar = this.zzb;
            this.zza = 1;
            objZzj = zzczjVar.zzj(str, this);
            if (objZzj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            objZzj = ((Result) obj).getZza();
        }
        objZzj = Unit.INSTANCE;
        String str3 = this.zzc;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzj);
        if (objM4798errorOrNullimpl != null) {
            String str4 = zzczj.zzi;
            if (Log.isLoggable(str4, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Successfully updated ConnectionConfiguration for ".concat(String.valueOf(str3)), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str4, it2.next());
                }
            }
        } else {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str5 = zzczj.zzi;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Failed to update ConnectionConfiguration for ".concat(String.valueOf(str3)), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str5, it3.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
        zzczj zzczjVar2 = this.zzb;
        String str6 = this.zzc;
        if (Result.m4803isSuccessimpl(objZzj)) {
            String str7 = (String) objZzj;
            String str8 = zzczj.zzi;
            if (Log.isLoggable(str8, 4)) {
                Iterator<String> it4 = StringsKt.chunked("Updating ConnectionType to UNTETHERED for ".concat(String.valueOf(str6)), 4064 - str8.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str8, it4.next());
                }
            }
            com.google.android.libraries.wear.companion.setup.model.zza zzaVar = zzczjVar2.zzf;
            ConnectionType connectionType = ConnectionType.UNTETHERED;
            this.zza = 2;
        }
        String str32 = this.zzc;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzj);
        if (objM4798errorOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }
}

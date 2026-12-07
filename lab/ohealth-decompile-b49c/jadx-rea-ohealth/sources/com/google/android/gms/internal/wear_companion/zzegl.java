package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.session.SessionToken;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzegl extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzehb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzegl(zzehb zzehbVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzehbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzegl zzeglVar = new zzegl(this.zzc, continuation);
        zzeglVar.zzb = obj;
        return zzeglVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzegl) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SessionToken sessionToken;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            sessionToken = (SessionToken) this.zzb;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.zzb;
            SessionToken sessionToken2 = (SessionToken) pair.component1();
            zzeld zzeldVar = (zzeld) pair.component2();
            zzehb zzehbVar = this.zzc;
            this.zzb = sessionToken2;
            this.zza = 1;
            obj = zzehbVar.zze(sessionToken2, zzeldVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            sessionToken = sessionToken2;
        }
        zzegc zzegcVar = (zzegc) obj;
        if (zzegcVar == null) {
            return null;
        }
        String str = zzehb.zzf;
        if (Log.isLoggable(str, 4)) {
            String strZzb = zzegcVar.zzb();
            String packageName = sessionToken.getPackageName();
            int length = String.valueOf(strZzb).length();
            StringBuilder sb = new StringBuilder(length + 24 + String.valueOf(sessionToken).length() + 2 + String.valueOf(packageName).length() + 2);
            sb.append("Created controller ID=");
            sb.append(strZzb);
            sb.append(": ");
            sb.append(sessionToken);
            sb.append(" (");
            sb.append(packageName);
            sb.append(").");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return zzegcVar;
    }
}

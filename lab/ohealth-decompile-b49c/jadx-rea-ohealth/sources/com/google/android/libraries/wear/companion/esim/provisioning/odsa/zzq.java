package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdgx;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes4.dex */
public final class zzq {
    private final CoroutineScope zza;
    private Job zzb;
    private final AtomicBoolean zzc;

    public zzq(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zza = coroutineScope;
        this.zzc = new AtomicBoolean(false);
    }

    public final Object zza(zzt zztVar, Function1 function1, Continuation continuation) {
        boolean z = zztVar instanceof zzs;
        if (!this.zzc.compareAndSet(false, true)) {
            String strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, 5)) {
                Iterator<String> it = StringsKt.chunked("Cannot start a new polling job until the current one is finished or stopped.", 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.w(strZzb, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(zztVar).length() + 27);
            Objects.toString(zztVar);
            Iterator<String> it2 = StringsKt.chunked("poll executor started with ".concat(String.valueOf(zztVar)), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
        this.zzb = BuildersKt__Builders_commonKt.launch$default(this.zza, null, null, new zzo(zztVar, function1, this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzp zzpVar;
        if (continuation instanceof zzp) {
            zzpVar = (zzp) continuation;
            int i = zzpVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzpVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzpVar = new zzp(this, continuation);
            }
        }
        Object obj = zzpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzpVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = this.zzb;
            if (job != null) {
                zzpVar.zzc = 1;
                if (JobKt.cancelAndJoin(job, zzpVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.zzb = null;
        this.zzc.set(false);
        return Unit.INSTANCE;
    }
}

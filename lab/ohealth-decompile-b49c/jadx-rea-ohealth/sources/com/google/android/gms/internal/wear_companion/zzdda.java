package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdda extends SuspendLambda implements Function1 {
    Object zza;
    int zzb;
    final /* synthetic */ zzddj zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdda(zzddj zzddjVar, String str, Continuation continuation) {
        super(1, continuation);
        this.zzc = zzddjVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzdda(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzdda) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r9 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzddj zzddjVar = this.zzc;
            String str = this.zzd;
            zzdco zzdcoVar = zzddjVar.zzb;
            this.zzb = 1;
            obj = zzdcoVar.zzc(str, this);
        } else {
            if (i != 1) {
                it = (Iterator) this.zza;
                ResultKt.throwOnFailure(obj);
                while (it.hasNext()) {
                    zzdcn zzdcnVar = (zzdcn) it.next();
                    zzddj zzddjVar2 = this.zzc;
                    WatchProfileInfo watchProfileInfoZzl = zzddj.zzl(zzddjVar2, zzdcnVar);
                    String strZzd = zzdgx.zzd();
                    if (Log.isLoggable(strZzd, 4)) {
                        new StringBuilder(String.valueOf(zzdcnVar).length() + 37);
                        Objects.toString(zzdcnVar);
                        Iterator<String> it2 = StringsKt.chunked("Deleting temp profile cache for ODSA ".concat(String.valueOf(zzdcnVar)), 4064 - strZzd.length()).iterator();
                        while (it2.hasNext()) {
                            Log.i(strZzd, it2.next());
                        }
                    }
                    List list = (List) zzddjVar2.zzj().get(this.zzd);
                    if (list != null) {
                        Boxing.boxBoolean(list.remove(watchProfileInfoZzl));
                    }
                    zzdco zzdcoVar2 = zzddjVar2.zzb;
                    String str2 = zzdcnVar.zzb;
                    this.zza = it;
                    this.zzb = 2;
                    if (zzdcoVar2.zzd(str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.zzc.zzv(this.zzd);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            int i2 = ((zzdcn) obj2).zzg;
            if (i2 == 2 || i2 == 3) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            it = arrayList.iterator();
            while (it.hasNext()) {
            }
            this.zzc.zzv(this.zzd);
        }
        return Unit.INSTANCE;
    }
}

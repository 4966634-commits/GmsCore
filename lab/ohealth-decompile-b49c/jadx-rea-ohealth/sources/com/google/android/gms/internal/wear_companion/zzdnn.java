package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdnn {
    private final String zza;
    private final zzdks zzb;
    private zzdly zzc;

    public zzdnn(String peerId, zzdks odsaManager) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        this.zza = peerId;
        this.zzb = odsaManager;
        odsaManager.zzb();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzdnm zzdnmVar;
        if (continuation instanceof zzdnm) {
            zzdnmVar = (zzdnm) continuation;
            int i = zzdnmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdnmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdnmVar = new zzdnm(this, continuation);
            }
        }
        Object objZza = zzdnmVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdnmVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            if (this.zzc == null) {
                String strZzd = zzdgx.zzd();
                if (Log.isLoggable(strZzd, 3)) {
                    Iterator<String> it = StringsKt.chunked("Initializing ODSA parameters", 4064 - strZzd.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(strZzd, it.next());
                    }
                }
                zzdks zzdksVar = this.zzb;
                String str = this.zza;
                zzdnmVar.zzd = this;
                zzdnmVar.zzc = 1;
                objZza = zzdksVar.zza(str, zzdnmVar);
                if (objZza == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = zzdnmVar.zzd;
        ResultKt.throwOnFailure(objZza);
        this.zzc = (zzdly) objZza;
        return Unit.INSTANCE;
    }

    public final void zzb() {
        zzdly zzdlyVar = this.zzc;
        if (zzdlyVar != null) {
            this.zzb.zze(zzdlyVar);
            this.zzc = null;
        }
    }

    public final boolean zzc() {
        return this.zzc != null;
    }

    public final zzdly zzd() {
        return this.zzc;
    }
}

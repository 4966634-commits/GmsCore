package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.ConnectionState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzcfa extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcfb zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ byte[] zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcfa(zzcfb zzcfbVar, String str, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcfbVar;
        this.zzc = str;
        this.zzd = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcfa(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcfa) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcez zzcezVar = new zzcez(this.zzb.zzd.getPairedWatches().toFlow());
            this.zza = 1;
            obj = FlowKt.firstOrNull(zzcezVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (zzhxj.zza((zzhxk) obj2) == ConnectionState.BLUETOOTH) {
                    arrayList.add(obj2);
                }
            }
            zzcfb zzcfbVar = this.zzb;
            String str = this.zzc;
            byte[] bArr = this.zzd;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                zzcfbVar.zzn(((zzhxk) it.next()).getPeerId(), str, bArr, 0, 3);
            }
        }
        return Unit.INSTANCE;
    }
}

package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzbyb;
import com.google.android.gms.internal.wear_companion.zzbzc;
import com.google.android.gms.internal.wear_companion.zzhxh;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzbl extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzbr zzb;
    final /* synthetic */ zzbzc zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbl(zzbzc zzbzcVar, zzbr zzbrVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbzcVar;
        this.zzb = zzbrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbl(this.zzc, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r11 != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        if (r11 == r0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbzc zzbzcVar = this.zzc;
            zzbr zzbrVar = this.zzb;
            final zzbyb zzbybVarZza = zzbzcVar.zza();
            zzbrVar.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbk
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbyb zzbybVar = zzbybVarZza;
                    new StringBuilder(zzbybVar.toString().length() + 17);
                    zzbybVar.toString();
                    return "Unpairing watch: ".concat(zzbybVar.toString());
                }
            });
            Result<List<zzcp>, WatchApi.PairedWatchesError> currentValue = zzbrVar.getPairedWatches().getCurrentValue();
            zzcp zzcpVar = null;
            if (currentValue != null) {
                Object zza = currentValue.getZza();
                if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                    zza = null;
                }
                List list = (List) zza;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((zzcp) next).getMacAddress().orNull(), zzbybVarZza.zza())) {
                            zzcpVar = next;
                            break;
                        }
                    }
                    zzcpVar = zzcpVar;
                }
            }
            zzcp zzcpVar2 = zzcpVar;
            if (zzcpVar2 != null) {
                SingleValueStream singleValueStreamZzf = zzbrVar.zzf(zzcpVar2, false, (4 & 4) != 0, ((4 & 8) == 0) & false);
                this.zza = 1;
                obj = singleValueStreamZzf.await(this);
            } else {
                zzhxh zzhxhVar = zzbrVar.zzl;
                String strZzb = zzbzcVar.zzb();
                String strZza = zzbybVarZza.zza();
                this.zza = 2;
                obj = zzhxhVar.zzc(strZzb, strZza, this);
            }
            return coroutine_suspended;
        }
        if (i != 1) {
        }
        return Unit.INSTANCE;
    }
}

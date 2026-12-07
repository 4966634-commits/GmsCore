package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzedg implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzedm zzb;

    public zzedg(FlowCollector flowCollector, zzedm zzedmVar) {
        this.zzb = zzedmVar;
        this.zza = flowCollector;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x012d, code lost:
    
        if (r6.emit(r14, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzedf zzedfVar;
        zzeim zzeimVar;
        FlowCollector flowCollector;
        zzvo zzvoVarZzb;
        Iterator it;
        if (continuation instanceof zzedf) {
            zzedfVar = (zzedf) continuation;
            int i = zzedfVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzedfVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzedfVar = new zzedf(this, continuation);
            }
        }
        Object obj2 = zzedfVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzedfVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector2 = this.zza;
            zzeim zzeimVar2 = (zzeim) obj;
            zzebv zzebvVar = zzebv.zza;
            zzedfVar.zzf = zzeimVar2;
            zzedfVar.zzd = flowCollector2;
            zzedfVar.zzb = 1;
            if (flowCollector2.emit(zzebvVar, zzedfVar) != coroutine_suspended) {
                zzeimVar = zzeimVar2;
                flowCollector = flowCollector2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            zzvoVarZzb = zzedfVar.zzg;
            it = (Iterator) zzedfVar.zze;
            flowCollector = (FlowCollector) zzedfVar.zzd;
            zzeimVar = zzedfVar.zzf;
            ResultKt.throwOnFailure(obj2);
            while (true) {
                zzegc zzegcVar = null;
                if (it.hasNext()) {
                    this.zzb.zzt(zzeimVar);
                    String strZzc = zzvoVarZzb.zzc();
                    if (true != zzvoVarZzb.zzb()) {
                        strZzc = null;
                    }
                    zzebw zzebwVar = new zzebw(strZzc);
                    zzedfVar.zzf = null;
                    zzedfVar.zzd = null;
                    zzedfVar.zze = null;
                    zzedfVar.zzg = null;
                    zzedfVar.zzb = 3;
                } else {
                    zzyd zzydVar = (zzyd) it.next();
                    List listZzb = this.zzb.zzd.zzb();
                    if (listZzb != null) {
                        Iterator it2 = listZzb.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((zzegc) next).zzb(), zzydVar.zza())) {
                                zzegcVar = next;
                                break;
                            }
                        }
                        zzegcVar = zzegcVar;
                    }
                    if (zzegcVar == null) {
                        String str = zzedm.zzn;
                        if (Log.isLoggable(str, 5)) {
                            Iterator<String> it3 = StringsKt.chunked("Received command(s) for unknown session ".concat(String.valueOf(zzydVar.zza())), 4064 - str.length()).iterator();
                            while (it3.hasNext()) {
                                Log.w(str, it3.next());
                            }
                        }
                    } else {
                        Intrinsics.checkNotNull(zzydVar);
                        zzedfVar.zzf = zzeimVar;
                        zzedfVar.zzd = flowCollector;
                        zzedfVar.zze = it;
                        zzedfVar.zzg = zzvoVarZzb;
                        zzedfVar.zzb = 2;
                        if (zzegcVar.zzs(zzydVar, zzedfVar) == coroutine_suspended) {
                            break;
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
        FlowCollector flowCollector3 = (FlowCollector) zzedfVar.zzd;
        zzeim zzeimVar3 = zzedfVar.zzf;
        ResultKt.throwOnFailure(obj2);
        flowCollector = flowCollector3;
        zzeimVar = zzeimVar3;
        zzvoVarZzb = zzeimVar.zza().zzb();
        Intrinsics.checkNotNullExpressionValue(zzvoVarZzb, "getMediaCommandRequest(...)");
        it = zzvoVarZzb.zza().iterator();
        while (true) {
            zzegc zzegcVar2 = null;
            if (it.hasNext()) {
            }
        }
        return coroutine_suspended;
    }
}

package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzcvq extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ zzcvr zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcvq(zzcvr zzcvrVar, Continuation continuation) {
        super(2, continuation);
        this.zze = zzcvrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcvq(this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcvq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f3, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0186, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003e, code lost:
    
        if (r9 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f3 -> B:34:0x00f7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        zzcvr zzcvrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<Result<List<Watch>, WatchApi.PairedWatchesError>> flow = this.zze.zzb.getPairedWatches().toFlow();
            this.zzd = 1;
            obj = FlowKt.firstOrNull(flow, this);
        } else {
            if (i != 1) {
                String peerId = (String) this.zzc;
                it = (Iterator) this.zzb;
                zzcvrVar = (zzcvr) this.zza;
                ResultKt.throwOnFailure(obj);
                Object objZzi = ((Result) obj).getZza();
                if (Result.m4803isSuccessimpl(objZzi)) {
                    String str = zzcvs.zza;
                    if (Log.isLoggable(str, 3)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 29);
                        sb.append("Successfully migrated watch ");
                        sb.append(peerId);
                        sb.append(".");
                        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str, it2.next());
                        }
                    }
                }
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzi);
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    String str2 = zzcvs.zza;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it3 = StringsKt.chunked("Failed to migrate watch ".concat(String.valueOf(peerId)), 4064 - str2.length()).iterator();
                        while (it3.hasNext()) {
                            Log.w(str2, it3.next(), exc);
                        }
                    }
                }
                if (it.hasNext()) {
                    peerId = ((Watch) it.next()).getPeerId();
                    String str3 = zzcvs.zza;
                    if (Log.isLoggable(str3, 3)) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(peerId).length() + 50);
                        sb2.append("Migrating watch with peerId ");
                        sb2.append(peerId);
                        sb2.append(" to consent per watch.");
                        Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                        while (it4.hasNext()) {
                            Log.d(str3, it4.next());
                        }
                    }
                    zzcwp zzcwpVar = zzcvrVar.zzc;
                    this.zza = zzcvrVar;
                    this.zzb = it;
                    this.zzc = peerId;
                    this.zzd = 2;
                    objZzi = zzcwpVar.zzi(peerId, this);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Result result = (Result) obj;
        if (result != null) {
            Object zza = result.getZza();
            Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(zza);
            if (objM4798errorOrNullimpl2 != null) {
                String str4 = zzcvs.zza;
                if (Log.isLoggable(str4, 3)) {
                    Iterator<String> it5 = StringsKt.chunked("Something went wrong obtaining paired watches.", 4064 - str4.length()).iterator();
                    while (it5.hasNext()) {
                        Log.d(str4, it5.next());
                    }
                }
                zza = CollectionsKt.emptyList();
            }
            List list = (List) zza;
            if (list != null) {
                zzcvr zzcvrVar2 = this.zze;
                it = list.iterator();
                zzcvrVar = zzcvrVar2;
                if (it.hasNext()) {
                }
            }
        }
        return Unit.INSTANCE;
    }
}

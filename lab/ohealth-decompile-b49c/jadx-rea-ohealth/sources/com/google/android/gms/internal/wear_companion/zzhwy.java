package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzhwy implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Set zzb;
    final /* synthetic */ ProducerScope zzc;
    final /* synthetic */ zzhxe zzd;

    public zzhwy(Ref.ObjectRef objectRef, Set set, ProducerScope producerScope, zzhxe zzhxeVar) {
        this.zza = objectRef;
        this.zzb = set;
        this.zzc = producerScope;
        this.zzd = zzhxeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(List list, Continuation continuation) {
        zzhwx zzhwxVar;
        if (continuation instanceof zzhwx) {
            zzhwxVar = (zzhwx) continuation;
            int i = zzhwxVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhwxVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhwxVar = new zzhwx(this, continuation);
            }
        }
        Object obj = zzhwxVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhwxVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = (Job) this.zza.element;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Set set = this.zzb;
            set.retainAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Watch watch = (Watch) it.next();
                if (zzhxj.zza(watch).getZza()) {
                    set.add(watch);
                } else {
                    set.remove(watch);
                }
            }
            ProducerScope producerScope = this.zzc;
            List list2 = CollectionsKt.toList(set);
            zzhwxVar.zza = list;
            zzhwxVar.zzd = 1;
            if (producerScope.send(list2, zzhwxVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) zzhwxVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        List list3 = list;
        Ref.ObjectRef objectRef = this.zza;
        ProducerScope producerScope2 = this.zzc;
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(producerScope2, null, null, new zzhww(this.zzd, list3, this.zzb, producerScope2, null), 3, null);
        return Unit.INSTANCE;
    }
}

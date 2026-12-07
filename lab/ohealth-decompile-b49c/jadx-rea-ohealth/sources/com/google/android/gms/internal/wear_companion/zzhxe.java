package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhxe {
    public static final zzhwt zza = new zzhwt(null);
    private static final String zzd;
    private final WatchApi zzb;
    private final Flow zzc;

    static {
        String strZzb = zzbne.zzb("ConnectedWatches");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzhxe(WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzb = watchApi;
        this.zzc = FlowKt.channelFlow(new zzhxc(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[LOOP:0: B:31:0x0080->B:33:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(Iterable iterable, final Function2 function2, Continuation continuation) throws Throwable {
        zzhxd zzhxdVar;
        List list;
        Throwable th;
        Iterator it;
        if (continuation instanceof zzhxd) {
            zzhxdVar = (zzhxd) continuation;
            int i = zzhxdVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhxdVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhxdVar = new zzhxd(this, continuation);
            }
        }
        Object obj = zzhxdVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhxdVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                final Watch watch = (Watch) it2.next();
                arrayList.add(watch.isConnected().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhwu
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        ConnectionState it3 = (ConnectionState) obj2;
                        zzhwt zzhwtVar = zzhxe.zza;
                        Intrinsics.checkNotNullParameter(it3, "it");
                        function2.invoke(watch, it3);
                        return Unit.INSTANCE;
                    }
                }));
            }
            try {
                zzhxdVar.zza = arrayList;
                zzhxdVar.zzd = 1;
                if (DelayKt.awaitCancellation(zzhxdVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = arrayList;
            } catch (Throwable th2) {
                list = arrayList;
                th = th2;
                it = list.iterator();
                while (it.hasNext()) {
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) zzhxdVar.zza;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                it = list.iterator();
                while (it.hasNext()) {
                    ((StreamDisposable) it.next()).dispose();
                }
                throw th;
            }
        }
        throw new KotlinNothingValueException();
    }

    public final Flow zza() {
        return this.zzc;
    }
}

package com.heytap.health.devicemanager.util;

import com.google.android.libraries.wear.companion.watch.Watch;
import com.oplus.aiunit.vision.gp4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.util.WearOsHelper$clearAllWearosDevicesSync$2$1", f = "WearOsHelper.kt", i = {0, 0}, l = {218}, m = "invokeSuspend", n = {"$this$coroutineScope", "tasks"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nWearOsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOsHelper.kt\ncom/heytap/health/devicemanager/util/WearOsHelper$clearAllWearosDevicesSync$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1563#2:268\n1634#2,3:269\n*S KotlinDebug\n*F\n+ 1 WearOsHelper.kt\ncom/heytap/health/devicemanager/util/WearOsHelper$clearAllWearosDevicesSync$2$1\n*L\n182#1:268\n182#1:269,3\n*E\n"})
/* loaded from: classes10.dex */
public final class WearOsHelper$clearAllWearosDevicesSync$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Watch> $watchesToProcess;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WearOsHelper$clearAllWearosDevicesSync$2$1(List<? extends Watch> list, Continuation<? super WearOsHelper$clearAllWearosDevicesSync$2$1> continuation) {
        super(2, continuation);
        this.$watchesToProcess = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WearOsHelper$clearAllWearosDevicesSync$2$1 wearOsHelper$clearAllWearosDevicesSync$2$1 = new WearOsHelper$clearAllWearosDevicesSync$2$1(this.$watchesToProcess, continuation);
        wearOsHelper$clearAllWearosDevicesSync$2$1.L$0 = obj;
        return wearOsHelper$clearAllWearosDevicesSync$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Watch> list2 = this.$watchesToProcess;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1((Watch) it.next(), null), 2, null));
            }
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync waiting for all " + arrayList.size() + " parallel tasks to complete...");
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = arrayList;
            this.label = 1;
            if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        gp4.d("WearOsHelper", "clearAllWearosDevicesSync all " + list.size() + " tasks completed");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WearOsHelper$clearAllWearosDevicesSync$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

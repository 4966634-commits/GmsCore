package com.heytap.health.settings.me.minev2;

import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.a4p;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.GmsCacheDevicesHelperKt$checkGmsCacheDevices$1", f = "GmsCacheDevicesHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {38, 44}, m = "invokeSuspend", n = {"$this$launch", "asyncResultList", "resultList", "$this$forEach$iv", "element$iv", "deferred", "$i$f$forEach", "$i$a$-forEach-GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$2", "$this$launch", "asyncResultList", "resultList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nGmsCacheDevicesHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GmsCacheDevicesHelper.kt\ncom/heytap/health/settings/me/minev2/GmsCacheDevicesHelperKt$checkGmsCacheDevices$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1869#2,2:50\n1869#2,2:52\n*S KotlinDebug\n*F\n+ 1 GmsCacheDevicesHelper.kt\ncom/heytap/health/settings/me/minev2/GmsCacheDevicesHelperKt$checkGmsCacheDevices$1\n*L\n22#1:50,2\n37#1:52,2\n*E\n"})
/* loaded from: classes11.dex */
final class GmsCacheDevicesHelperKt$checkGmsCacheDevices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Watch> $pairedWatches;
    final /* synthetic */ clb $view;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.me.minev2.GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$3", f = "GmsCacheDevicesHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.settings.me.minev2.GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<a4p> $resultList;
        final /* synthetic */ clb $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(clb clbVar, List<a4p> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$resultList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(null, this.$resultList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GmsCacheDevicesHelperKt$checkGmsCacheDevices$1(List<? extends Watch> list, clb clbVar, Continuation<? super GmsCacheDevicesHelperKt$checkGmsCacheDevices$1> continuation) {
        super(2, continuation);
        this.$pairedWatches = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GmsCacheDevicesHelperKt$checkGmsCacheDevices$1 gmsCacheDevicesHelperKt$checkGmsCacheDevices$1 = new GmsCacheDevicesHelperKt$checkGmsCacheDevices$1(this.$pairedWatches, null, continuation);
        gmsCacheDevicesHelperKt$checkGmsCacheDevices$1.L$0 = obj;
        return gmsCacheDevicesHelperKt$checkGmsCacheDevices$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
    
        if (r15 == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0137, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r15, r2, r14) == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:25:0x00cf). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Iterable iterable;
        Iterable iterable2;
        List list;
        int i;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<Watch> list2 = this.$pairedWatches;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = CollectionsKt.toMutableList((Collection) this.$pairedWatches).iterator();
                while (it2.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1((Watch) it2.next(), null), 3, null));
                }
                ArrayList arrayList2 = new ArrayList();
                it = arrayList.iterator();
                iterable = arrayList;
                iterable2 = iterable;
                list = arrayList2;
                i = 0;
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                i = this.I$0;
                it = (Iterator) this.L$4;
                iterable = (Iterable) this.L$3;
                list = (List) this.L$2;
                iterable2 = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                a4p a4pVar = (a4p) obj;
                gp4.d("GMSCacheDevices", "getProductName result:" + (a4pVar != null ? a4pVar.getModel() : null));
                if (a4pVar != null && ((Boolean) ur5.e(a4pVar.getModel()).a(new Function1() { // from class: com.heytap.health.settings.me.minev2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(((DeviceModel) obj2).S5());
                    }
                })).booleanValue()) {
                    list.add(a4pVar);
                }
                if (it.hasNext()) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(null, list, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iterable2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 2;
                } else {
                    Object next = it.next();
                    Deferred deferred = (Deferred) next;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iterable2);
                    this.L$2 = list;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                    this.L$4 = it;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = deferred.await(this);
                }
                return coroutine_suspended;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GmsCacheDevicesHelperKt$checkGmsCacheDevices$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

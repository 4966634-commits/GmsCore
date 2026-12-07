package com.heytap.health.devicemanagerimpl.processor;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.kxl;
import com.oplus.aiunit.vision.vn0;
import com.oplus.aiunit.vision.z2h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/oplus/aiunit/vision/vn0;", "", "callback", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1", f = "DMLocalDeviceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDMLocalDeviceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n1563#2:382\n1634#2,3:383\n*S KotlinDebug\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1\n*L\n67#1:382\n67#1:383,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1 extends SuspendLambda implements Function2<Function1<? super Result<? extends vn0>, ? extends Unit>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1(Continuation<? super DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(Function1 function1, z2h z2hVar) {
        Result.Companion companion = Result.INSTANCE;
        vn0 vn0Var = new vn0();
        vn0Var.d((List) z2hVar.a(new ArrayList()));
        Iterable iterable = (Iterable) z2hVar.a(new ArrayList());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String model = ((UserDeviceInfo) it.next()).getModel();
            Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
            arrayList.add(new kxl(model, 1, "none"));
        }
        vn0Var.c(arrayList);
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(vn0Var)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1 dMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1 = new DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1(continuation);
        dMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1.L$0 = obj;
        return dMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<? super Result<? extends vn0>, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2((Function1<? super Result<? extends vn0>, Unit>) function1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Function1 function1 = (Function1) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DMLocalDeviceManager.a.H().j(new Function1() { // from class: com.heytap.health.devicemanagerimpl.processor.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1.invokeSuspend$lambda$2(function1, (z2h) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<? super Result<? extends vn0>, Unit> function1, Continuation<? super Unit> continuation) {
        return ((DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

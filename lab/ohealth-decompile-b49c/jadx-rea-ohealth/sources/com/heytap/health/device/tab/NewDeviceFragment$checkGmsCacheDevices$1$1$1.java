package com.heytap.health.device.tab;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.GmsCacheDeviceWrapper;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.NewDeviceFragment$checkGmsCacheDevices$1$1$1", f = "NewDeviceFragment.kt", i = {}, l = {479}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class NewDeviceFragment$checkGmsCacheDevices$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<GmsCacheDeviceWrapper> $resultList;
    final /* synthetic */ Watch $watch;
    int label;
    final /* synthetic */ NewDeviceFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDeviceFragment$checkGmsCacheDevices$1$1$1(Watch watch, NewDeviceFragment newDeviceFragment, List<GmsCacheDeviceWrapper> list, Continuation<? super NewDeviceFragment$checkGmsCacheDevices$1$1$1> continuation) {
        super(2, continuation);
        this.$watch = watch;
        this.this$0 = newDeviceFragment;
        this.$resultList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewDeviceFragment$checkGmsCacheDevices$1$1$1(this.$watch, this.this$0, this.$resultList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SingleValueStream<String> productName = this.$watch.getProductName();
            this.label = 1;
            obj = productName.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        gp4.d(this.this$0.TAG, "checkGmsCacheDevices model:" + str);
        if (((Boolean) ur5.e(str).a(new Function1() { // from class: com.heytap.health.device.tab.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(((DeviceModel) obj2).S5());
            }
        })).booleanValue()) {
            this.$resultList.add(new GmsCacheDeviceWrapper(this.$watch, str));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewDeviceFragment$checkGmsCacheDevices$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

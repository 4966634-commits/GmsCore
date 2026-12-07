package com.heytap.health.settings.me.minev2;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.oplus.aiunit.vision.a4p;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/a4p;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/a4p;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1", f = "GmsCacheDevicesHelper.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super a4p>, Object> {
    final /* synthetic */ Watch $watch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1(Watch watch, Continuation<? super GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$watch = watch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1(this.$watch, continuation);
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
        gp4.d("GMSCacheDevices", "getProductName result:" + str + " by " + d7b.a(this.$watch.getMacAddress().orNull()) + " ");
        return new a4p(this.$watch, str);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super a4p> continuation) {
        return ((GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

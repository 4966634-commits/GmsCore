package com.heytap.health.watch.watchface.business.flexible.util;

import android.content.Context;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider$skipPageForEnter$1", f = "FlexibleLaunchGuider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FlexibleLaunchGuider$skipPageForEnter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $createType;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleLaunchGuider$skipPageForEnter$1(int i, Proto.DeviceInfo deviceInfo, Context context, Continuation<? super FlexibleLaunchGuider$skipPageForEnter$1> continuation) {
        super(2, continuation);
        this.$createType = i;
        this.$deviceInfo = deviceInfo;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexibleLaunchGuider$skipPageForEnter$1(this.$createType, this.$deviceInfo, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<dc4> listW = eb4.a().w(this.$createType, this.$deviceInfo.getDeviceMac());
        hnp.a("FlexibleLaunchGuide", "skipPage records " + listW);
        if (listW == null) {
            return Unit.INSTANCE;
        }
        int i = this.$createType;
        if (i == 9) {
            FlexibleLaunchGuider.a.B(this.$context, this.$deviceInfo, listW);
        } else if (i == 10) {
            FlexibleLaunchGuider.a.F(this.$deviceInfo, listW);
        } else {
            hnp.g("FlexibleLaunchGuide", "not support skip.");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FlexibleLaunchGuider$skipPageForEnter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

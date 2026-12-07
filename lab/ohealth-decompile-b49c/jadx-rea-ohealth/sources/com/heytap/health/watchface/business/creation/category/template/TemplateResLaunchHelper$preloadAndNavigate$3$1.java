package com.heytap.health.watchface.business.creation.category.template;

import android.content.Context;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper$preloadAndNavigate$3$1", f = "TemplateResLaunchHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateResLaunchHelper$preloadAndNavigate$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $autoApply;
    final /* synthetic */ Context $context;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ TemplateResLaunchHelper.LaunchPlan $plan;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResLaunchHelper$preloadAndNavigate$3$1(Context context, TemplateResLaunchHelper.LaunchPlan aVar, Proto.DeviceInfo deviceInfo, boolean z, Continuation<? super TemplateResLaunchHelper$preloadAndNavigate$3$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$plan = aVar;
        this.$deviceInfo = deviceInfo;
        this.$autoApply = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateResLaunchHelper$preloadAndNavigate$3$1(this.$context, this.$plan, this.$deviceInfo, this.$autoApply, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateResLaunchHelper.a.c(this.$context, this.$plan, this.$deviceInfo, this.$autoApply);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateResLaunchHelper$preloadAndNavigate$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.heytap.health.watchface.business.creation.category.template;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine;
import com.oplus.aiunit.vision.qnm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/qnm;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/qnm;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1", f = "TemplateResLaunchHelper.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super qnm>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $deviceUnique;
    final /* synthetic */ TemplateResLaunchHelper.LaunchPlan $plan;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1(Context context, String str, TemplateResLaunchHelper.LaunchPlan aVar, Continuation<? super TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$deviceUnique = str;
        this.$plan = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1(this.$context, this.$deviceUnique, this.$plan, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TemplateEngine.Companion companion = TemplateEngine.INSTANCE;
        Context context = this.$context;
        String str = this.$deviceUnique;
        Intrinsics.checkNotNull(str);
        TemplateEngine templateEngineA = companion.a(context, str);
        String strC = this.$plan.getTemplateId();
        String strA = this.$plan.getConfigFileName();
        String strB = this.$plan.getOverrideRootDir();
        this.label = 1;
        Object objG = templateEngineA.g(strC, strA, strB, this);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super qnm> continuation) {
        return ((TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

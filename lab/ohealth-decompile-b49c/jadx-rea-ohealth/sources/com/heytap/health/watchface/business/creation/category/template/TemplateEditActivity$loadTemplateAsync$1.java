package com.heytap.health.watchface.business.creation.category.template;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateLoadResult;
import com.oplus.aiunit.vision.TemplateEditSessionContext;
import com.oplus.aiunit.vision.tkp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$loadTemplateAsync$1", f = "TemplateEditActivity.kt", i = {1}, l = {1364, 1372}, m = "invokeSuspend", n = {"templateLoadRootDir"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TemplateEditActivity$loadTemplateAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateEditSessionContext $session;
    Object L$0;
    int label;
    final /* synthetic */ TemplateEditActivity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "result", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$loadTemplateAsync$1$1", f = "TemplateEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$loadTemplateAsync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<TemplateLoadResult, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplateEditSessionContext $session;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TemplateEditActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditActivity templateEditActivity, TemplateEditSessionContext templateEditSessionContext, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = templateEditActivity;
            this.$session = templateEditSessionContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$session, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TemplateLoadResult templateLoadResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(templateLoadResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TemplateLoadResult templateLoadResult = (TemplateLoadResult) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.Dc(templateLoadResult, this.$session);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditActivity$loadTemplateAsync$1(TemplateEditActivity templateEditActivity, TemplateEditSessionContext templateEditSessionContext, Continuation<? super TemplateEditActivity$loadTemplateAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditActivity;
        this.$session = templateEditSessionContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditActivity$loadTemplateAsync$1(this.this$0, this.$session, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a5, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(r1, r4, r8) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.templateEngine == null) {
                String strB5 = tkp.a(((TemplateEditPresenter) this.this$0.k).s().getDeviceMac()).B5();
                TemplateEditActivity templateEditActivity = this.this$0;
                TemplateEngine.Companion companion = TemplateEngine.INSTANCE;
                Context applicationContext = templateEditActivity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Intrinsics.checkNotNull(strB5);
                templateEditActivity.templateEngine = companion.a(applicationContext, strB5);
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1 templateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1 = new TemplateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1(this.this$0, this.$session, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, templateEditActivity$loadTemplateAsync$1$templateLoadRootDir$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String str = (String) obj;
        TemplateEngine templateEngine = this.this$0.templateEngine;
        if (templateEngine != null && (r1 = templateEngine.i(this.$session.getTemplateId(), this.$session.getConfigFileName(), str)) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$session, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditActivity$loadTemplateAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

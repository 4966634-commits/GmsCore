package com.heytap.health.watchface.business.creation.category.template.engine;

import com.heytap.health.watchface.business.creation.category.template.engine.TemplateLoadResult;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine$observe$1", f = "TemplateEngine.kt", i = {0, 1, 2, 3, 3}, l = {79, 81, 81, 90}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow", "e"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class TemplateEngine$observe$1 extends SuspendLambda implements Function2<FlowCollector<? super TemplateLoadResult>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $configFileName;
    final /* synthetic */ String $overrideRootDir;
    final /* synthetic */ String $templateId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEngine$observe$1(TemplateEngine templateEngine, String str, String str2, String str3, Continuation<? super TemplateEngine$observe$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEngine;
        this.$templateId = str;
        this.$configFileName = str2;
        this.$overrideRootDir = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateEngine$observe$1 templateEngine$observe$1 = new TemplateEngine$observe$1(this.this$0, this.$templateId, this.$configFileName, this.$overrideRootDir, continuation);
        templateEngine$observe$1.L$0 = obj;
        return templateEngine$observe$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r2.emit(r5, r8) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        if (r0.emit(r2, r8) != r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            hnp.b("TemplateEngine", "observe templateId=" + this.$templateId + " config=" + this.$configFileName + " failed: " + th.getMessage());
            TemplateLoadResult.Failure failure = new TemplateLoadResult.Failure(th, TemplateLoadResult.Failure.Phase.INSTANCE.a(th));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(th);
            this.label = 4;
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateLoadResult.a aVar = TemplateLoadResult.a.a;
            this.L$0 = flowCollector2;
            this.label = 1;
            if (flowCollector2.emit(aVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$1;
            ResultKt.throwOnFailure(obj);
            TemplateLoadResult.Success bVar = new TemplateLoadResult.Success((qnm) obj);
            this.L$0 = flowCollector2;
            this.L$1 = null;
            this.label = 3;
        }
        TemplateEngine templateEngine = this.this$0;
        String str = this.$templateId;
        String str2 = this.$configFileName;
        String str3 = this.$overrideRootDir;
        this.L$0 = flowCollector2;
        this.L$1 = flowCollector2;
        this.label = 2;
        obj = templateEngine.g(str, str2, str3, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        flowCollector = flowCollector2;
        TemplateLoadResult.Success bVar2 = new TemplateLoadResult.Success((qnm) obj);
        this.L$0 = flowCollector2;
        this.L$1 = null;
        this.label = 3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super TemplateLoadResult> flowCollector, Continuation<? super Unit> continuation) {
        return ((TemplateEngine$observe$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

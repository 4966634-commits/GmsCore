package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.oplus.aiunit.vision.kym;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$runExportSession$2$exportContext$1", f = "TemplateVideoPackExporter.kt", i = {}, l = {1003}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$runExportSession$2$exportContext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplatePackExportContext>, Object> {
    final /* synthetic */ long $contextWaitMs;
    final /* synthetic */ kym $packEditorProvider;
    final /* synthetic */ int $slotIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$runExportSession$2$exportContext$1(kym kymVar, int i, long j, Continuation<? super TemplateVideoPackExporter$runExportSession$2$exportContext$1> continuation) {
        super(2, continuation);
        this.$packEditorProvider = kymVar;
        this.$slotIndex = i;
        this.$contextWaitMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoPackExporter$runExportSession$2$exportContext$1(this.$packEditorProvider, this.$slotIndex, this.$contextWaitMs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kym kymVar = this.$packEditorProvider;
            if (kymVar == null) {
                return null;
            }
            int i2 = this.$slotIndex;
            long j = this.$contextWaitMs;
            this.label = 1;
            obj = kymVar.R9(i2, j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (TemplatePackExportContext) obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplatePackExportContext> continuation) {
        return ((TemplateVideoPackExporter$runExportSession$2$exportContext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

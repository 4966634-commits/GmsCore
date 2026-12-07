package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate;
import com.oplus.aiunit.vision.mym;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3", f = "TemplatePackExportVpGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePackExportVpGate.a $freeze;
    final /* synthetic */ Ref.BooleanRef $freezeShown;
    int label;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3(TemplatePackExportVpGate templatePackExportVpGate, TemplatePackExportVpGate.a aVar, Ref.BooleanRef booleanRef, Continuation<? super TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3> continuation) {
        super(2, continuation);
        this.this$0 = templatePackExportVpGate;
        this.$freeze = aVar;
        this.$freezeShown = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3(this.this$0, this.$freeze, this.$freezeShown, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        mym mymVar = this.this$0.host;
        TemplatePreviewAdapter templatePreviewAdapter = mymVar instanceof TemplatePreviewAdapter ? (TemplatePreviewAdapter) mymVar : null;
        if (templatePreviewAdapter != null) {
            templatePreviewAdapter.w();
        }
        mym mymVar2 = this.this$0.host;
        TemplatePreviewAdapter templatePreviewAdapter2 = mymVar2 instanceof TemplatePreviewAdapter ? (TemplatePreviewAdapter) mymVar2 : null;
        if (templatePreviewAdapter2 != null) {
            templatePreviewAdapter2.I();
        }
        TemplatePackExportVpGate.a aVar = this.$freeze;
        if (aVar == null) {
            return null;
        }
        Ref.BooleanRef booleanRef = this.$freezeShown;
        aVar.getHolder().J0(aVar.getBitmap());
        booleanRef.element = true;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

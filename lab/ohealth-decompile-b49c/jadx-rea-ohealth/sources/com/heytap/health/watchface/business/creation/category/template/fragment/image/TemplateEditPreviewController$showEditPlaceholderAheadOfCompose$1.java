package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1", f = "TemplateEditPreviewController.kt", i = {0, 1, 2}, l = {309, 312, 313}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $template;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1(TemplateEditPreviewController templateEditPreviewController, TemplateImageItem templateImageItem, Continuation<? super TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$template = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1 templateEditPreviewController$showEditPlaceholderAheadOfCompose$1 = new TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1(this.this$0, this.$template, continuation);
        templateEditPreviewController$showEditPlaceholderAheadOfCompose$1.L$0 = obj;
        return templateEditPreviewController$showEditPlaceholderAheadOfCompose$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e4, code lost:
    
        if (r8 != r1) goto L54;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.K0(this.$template)) {
                    unit = Unit.INSTANCE;
                    return unit;
                }
                if (!this.this$0.editPlaceholderController.x()) {
                    TemplateEditPreviewController templateEditPreviewController = this.this$0;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (templateEditPreviewController.m0(this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                unit = Unit.INSTANCE;
                if (this.this$0.placeholderAheadJob != coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                    return unit;
                }
                return unit;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((Boolean) obj).getClass();
                    if (this.this$0.placeholderAheadJob == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                        this.this$0.placeholderAheadJob = null;
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                TemplateEditPreviewController templateEditPreviewController2 = this.this$0;
                TemplateImageItem templateImageItem = this.$template;
                this.L$0 = coroutineScope;
                this.label = 3;
                obj = templateEditPreviewController2.I1(templateImageItem, this);
            }
            if (this.this$0.K0(this.$template)) {
                unit = Unit.INSTANCE;
                if (this.this$0.placeholderAheadJob != coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                    return unit;
                }
            } else {
                if (!this.this$0.editPlaceholderController.x()) {
                    TemplateEditPreviewController.a aVar = this.this$0.callbacks;
                    this.L$0 = coroutineScope;
                    this.label = 2;
                    if (aVar.h(this) != coroutine_suspended) {
                        TemplateEditPreviewController templateEditPreviewController22 = this.this$0;
                        TemplateImageItem templateImageItem2 = this.$template;
                        this.L$0 = coroutineScope;
                        this.label = 3;
                        obj = templateEditPreviewController22.I1(templateImageItem2, this);
                    }
                    return coroutine_suspended;
                }
                unit = Unit.INSTANCE;
                if (this.this$0.placeholderAheadJob != coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                    return unit;
                }
            }
            return unit;
        } finally {
            if (this.this$0.placeholderAheadJob == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                this.this$0.placeholderAheadJob = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TemplateImageItem>>, Object> {
    final /* synthetic */ AtomicInteger $atomicTimeGen;
    final /* synthetic */ List<TemplateImageItem> $itemsToAdapt;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ int $timeGen;
    final /* synthetic */ Rect $timeRect;
    final /* synthetic */ String $workspaceRoot;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1(List<TemplateImageItem> list, AtomicInteger atomicInteger, int i, TemplateEditViewModel templateEditViewModel, Rect rect, int i2, int i3, String str, Continuation<? super TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1> continuation) {
        super(2, continuation);
        this.$itemsToAdapt = list;
        this.$atomicTimeGen = atomicInteger;
        this.$timeGen = i;
        this.this$0 = templateEditViewModel;
        this.$timeRect = rect;
        this.$screenW = i2;
        this.$screenH = i3;
        this.$workspaceRoot = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1(this.$itemsToAdapt, this.$atomicTimeGen, this.$timeGen, this.this$0, this.$timeRect, this.$screenW, this.$screenH, this.$workspaceRoot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TemplateImageItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TemplateImageItem>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<TemplateImageItem> list = this.$itemsToAdapt;
        AtomicInteger atomicInteger = this.$atomicTimeGen;
        int i = this.$timeGen;
        TemplateEditViewModel templateEditViewModel = this.this$0;
        Rect rect = this.$timeRect;
        int i2 = this.$screenW;
        int i3 = this.$screenH;
        String str = this.$workspaceRoot;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        for (TemplateImageItem templateImageItem : list) {
            if (atomicInteger.get() != i) {
                return null;
            }
            if (templateImageItem.isVideoSlot()) {
                listCreateListBuilder.add(templateImageItem);
            } else {
                TemplateImageItem templateImageItemA = templateEditViewModel.timeOverlapChecker.a(templateImageItem, rect, i2, i3, str);
                if (templateImageItemA != null) {
                    templateImageItem = templateImageItemA;
                }
                listCreateListBuilder.add(templateImageItem);
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TemplateImageItem>> continuation) {
        return ((TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

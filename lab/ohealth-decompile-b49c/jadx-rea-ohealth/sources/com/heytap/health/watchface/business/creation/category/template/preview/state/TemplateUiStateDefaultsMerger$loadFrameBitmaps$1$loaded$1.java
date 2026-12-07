package com.heytap.health.watchface.business.creation.category.template.preview.state;

import com.oplus.aiunit.vision.FrameSlot;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.l78;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/itm;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1", f = "TemplateUiStateDefaultsMerger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateUiStateDefaultsMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,456:1\n1563#2:457\n1634#2,3:458\n*S KotlinDebug\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1\n*L\n136#1:457\n136#1:458,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TemplateFrameItem>>, Object> {
    final /* synthetic */ com $loader;
    final /* synthetic */ l78 $palette;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1(l78 l78Var, com comVar, Continuation<? super TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1> continuation) {
        super(2, continuation);
        this.$palette = l78Var;
        this.$loader = comVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1(this.$palette, this.$loader, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TemplateFrameItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TemplateFrameItem>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<FrameSlot> listD = this.$palette.d();
        com comVar = this.$loader;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (FrameSlot frameSlot : listD) {
            arrayList.add(TemplateUiStateDefaultsMerger.a.g(frameSlot.getId(), frameSlot.getRelatedId(), frameSlot.j(), frameSlot.p(), frameSlot.f(), comVar, true));
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TemplateFrameItem>> continuation) {
        return ((TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

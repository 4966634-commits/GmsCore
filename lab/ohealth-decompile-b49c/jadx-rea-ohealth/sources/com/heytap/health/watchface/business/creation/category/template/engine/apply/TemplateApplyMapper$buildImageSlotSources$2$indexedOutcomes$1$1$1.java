package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.PackContext;
import com.oplus.aiunit.vision.TemplateSlotPackExportOutcome;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Pair;", "", "Lcom/oplus/aiunit/vision/l1n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1", f = "TemplateApplyMapper.kt", i = {}, l = {1804}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends TemplateSlotPackExportOutcome>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PackContext $ctx;
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isLinkage;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    Object L$0;
    int label;
    final /* synthetic */ TemplateApplyMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1(int i, TemplateApplyMapper templateApplyMapper, Context context, PackContext packContext, TemplateImageItem templateImageItem, int i2, int i3, String str, boolean z, Continuation<? super TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1> continuation) {
        super(2, continuation);
        this.$index = i;
        this.this$0 = templateApplyMapper;
        this.$context = context;
        this.$ctx = packContext;
        this.$item = templateImageItem;
        this.$screenW = i2;
        this.$screenH = i3;
        this.$packRoot = str;
        this.$isLinkage = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1(this.$index, this.this$0, this.$context, this.$ctx, this.$item, this.$screenW, this.$screenH, this.$packRoot, this.$isLinkage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends TemplateSlotPackExportOutcome>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Integer, TemplateSlotPackExportOutcome>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numBoxInt = Boxing.boxInt(this.$index);
            TemplateApplyMapper templateApplyMapper = this.this$0;
            Context context = this.$context;
            PackContext packContext = this.$ctx;
            int i2 = this.$index;
            TemplateImageItem templateImageItem = this.$item;
            int i3 = this.$screenW;
            int i4 = this.$screenH;
            String str = this.$packRoot;
            boolean z = this.$isLinkage;
            this.L$0 = numBoxInt;
            this.label = 1;
            Object objK0 = templateApplyMapper.k0(context, packContext, i2, templateImageItem, i3, i4, str, z, this);
            if (objK0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objK0;
            num = numBoxInt;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return TuplesKt.to(num, obj);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, TemplateSlotPackExportOutcome>> continuation) {
        return ((TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

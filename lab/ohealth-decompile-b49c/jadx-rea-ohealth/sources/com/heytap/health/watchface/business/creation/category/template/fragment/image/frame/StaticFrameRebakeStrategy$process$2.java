package com.heytap.health.watchface.business.creation.category.template.fragment.image.frame;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.f6l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.o78;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.frame.StaticFrameRebakeStrategy$process$2", f = "StaticFrameRebakeStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStaticFrameRebakeStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticFrameRebakeStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/frame/StaticFrameRebakeStrategy$process$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes2.dex */
final class StaticFrameRebakeStrategy$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ o78 $ctx;
    final /* synthetic */ TemplateImageItem $item;
    int label;
    final /* synthetic */ f6l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticFrameRebakeStrategy$process$2(o78 o78Var, TemplateImageItem templateImageItem, f6l f6lVar, Continuation<? super StaticFrameRebakeStrategy$process$2> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StaticFrameRebakeStrategy$process$2(null, this.$item, null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hnp.g("StaticFrameRebakeStrategy", "process failed: FrameSlotComposeContext is null");
        return this.$item;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((StaticFrameRebakeStrategy$process$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

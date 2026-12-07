package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.oplus.aiunit.vision.q83;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "", "", "<unused var>", "Lcom/oplus/aiunit/vision/q83$b;", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/q83$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy$prepareStrokeApply$1", f = "VideoEditActionStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy$prepareStrokeApply$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super q83.Cached>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActionStrategy$prepareStrokeApply$1(TemplateImageItem templateImageItem, Continuation<? super VideoEditActionStrategy$prepareStrokeApply$1> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActionStrategy$prepareStrokeApply$1(this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<? super Integer, ? extends Unit> function1, Continuation<? super q83.Cached> continuation) {
        return invoke2((Function1<? super Integer, Unit>) function1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new q83.Cached(false, this.$item, Boxing.boxInt(TemplateLivephotoVideoMatting.INSTANCE.d(Boxing.boxInt(-1001))));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<? super Integer, Unit> function1, Continuation<? super q83.Cached> continuation) {
        return ((VideoEditActionStrategy$prepareStrokeApply$1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

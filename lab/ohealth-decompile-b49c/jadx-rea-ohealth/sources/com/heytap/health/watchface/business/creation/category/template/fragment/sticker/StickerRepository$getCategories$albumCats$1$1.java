package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.Context;
import com.oplus.aiunit.vision.StickerCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/mel;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerRepository$getCategories$albumCats$1$1", f = "StickerRepository.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerRepository$getCategories$albumCats$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StickerCategory>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ StickerRepository $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerRepository$getCategories$albumCats$1$1(StickerRepository stickerRepository, Context context, Continuation<? super StickerRepository$getCategories$albumCats$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = stickerRepository;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerRepository$getCategories$albumCats$1$1(this.$this_runCatching, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StickerCategory>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StickerCategory>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        AidlStickerDataSource aidlStickerDataSourceE = this.$this_runCatching.e();
        Context context = this.$context;
        this.label = 1;
        Object objE = aidlStickerDataSourceE.e(context, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StickerCategory>> continuation) {
        return ((StickerRepository$getCategories$albumCats$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

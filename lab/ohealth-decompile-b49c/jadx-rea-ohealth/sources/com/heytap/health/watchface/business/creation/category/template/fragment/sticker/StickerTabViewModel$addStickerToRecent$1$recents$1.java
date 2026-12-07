package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import com.oplus.aiunit.vision.StickerSnapshot;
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

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/hfl;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerTabViewModel$addStickerToRecent$1$recents$1", f = "StickerTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerTabViewModel$addStickerToRecent$1$recents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StickerSnapshot>>, Object> {
    final /* synthetic */ StickerSnapshot $snapshot;
    int label;
    final /* synthetic */ StickerTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTabViewModel$addStickerToRecent$1$recents$1(StickerTabViewModel stickerTabViewModel, StickerSnapshot stickerSnapshot, Continuation<? super StickerTabViewModel$addStickerToRecent$1$recents$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerTabViewModel;
        this.$snapshot = stickerSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerTabViewModel$addStickerToRecent$1$recents$1(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StickerSnapshot>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StickerSnapshot>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.recentlyUsedRepo.b(this.$snapshot);
        return this.this$0.recentlyUsedRepo.e();
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StickerSnapshot>> continuation) {
        return ((StickerTabViewModel$addStickerToRecent$1$recents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

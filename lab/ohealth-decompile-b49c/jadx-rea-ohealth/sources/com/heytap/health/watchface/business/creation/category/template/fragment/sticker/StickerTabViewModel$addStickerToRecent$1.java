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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerTabViewModel$addStickerToRecent$1", f = "StickerTabViewModel.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerTabViewModel$addStickerToRecent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerSnapshot $snapshot;
    int label;
    final /* synthetic */ StickerTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTabViewModel$addStickerToRecent$1(StickerTabViewModel stickerTabViewModel, StickerSnapshot stickerSnapshot, Continuation<? super StickerTabViewModel$addStickerToRecent$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerTabViewModel;
        this.$snapshot = stickerSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerTabViewModel$addStickerToRecent$1(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            StickerTabViewModel$addStickerToRecent$1$recents$1 stickerTabViewModel$addStickerToRecent$1$recents$1 = new StickerTabViewModel$addStickerToRecent$1$recents$1(this.this$0, this.$snapshot, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, stickerTabViewModel$addStickerToRecent$1$recents$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StickerTabViewModel stickerTabViewModel = this.this$0;
        this.this$0._uiItems.setValue(stickerTabViewModel.w((List) obj, stickerTabViewModel.cachedCategories));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StickerTabViewModel$addStickerToRecent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.Context;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerTabViewModel$loadStickers$1", f = "StickerTabViewModel.kt", i = {0, 1, 1}, l = {46, 50}, m = "invokeSuspend", n = {"context", "context", "categories"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class StickerTabViewModel$loadStickers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StickerTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTabViewModel$loadStickers$1(StickerTabViewModel stickerTabViewModel, Continuation<? super StickerTabViewModel$loadStickers$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerTabViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerTabViewModel$loadStickers$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context contextA;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            contextA = jf8.a();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            StickerTabViewModel$loadStickers$1$categories$1 stickerTabViewModel$loadStickers$1$categories$1 = new StickerTabViewModel$loadStickers$1$categories$1(this.this$0, contextA, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(contextA);
            this.label = 1;
            obj = BuildersKt.withContext(io2, stickerTabViewModel$loadStickers$1$categories$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            List list2 = (List) obj;
            this.this$0.cachedCategories = list;
            StickerTabViewModel stickerTabViewModel = this.this$0;
            List listW = stickerTabViewModel.w(list2, stickerTabViewModel.cachedCategories);
            this.this$0._uiItems.setValue(listW);
            hnp.d("StickerTabViewModel", "loadStickers completed: total items count = " + listW.size() + " , recents:" + list2.size());
            return Unit.INSTANCE;
        }
        contextA = (Context) this.L$0;
        ResultKt.throwOnFailure(obj);
        List list3 = (List) obj;
        CoroutineDispatcher io3 = Dispatchers.getIO();
        StickerTabViewModel$loadStickers$1$recents$1 stickerTabViewModel$loadStickers$1$recents$1 = new StickerTabViewModel$loadStickers$1$recents$1(this.this$0, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(contextA);
        this.L$1 = list3;
        this.label = 2;
        Object objWithContext = BuildersKt.withContext(io3, stickerTabViewModel$loadStickers$1$recents$1, this);
        if (objWithContext != coroutine_suspended) {
            list = list3;
            obj = objWithContext;
            List list22 = (List) obj;
            this.this$0.cachedCategories = list;
            StickerTabViewModel stickerTabViewModel2 = this.this$0;
            List listW2 = stickerTabViewModel2.w(list22, stickerTabViewModel2.cachedCategories);
            this.this$0._uiItems.setValue(listW2);
            hnp.d("StickerTabViewModel", "loadStickers completed: total items count = " + listW2.size() + " , recents:" + list22.size());
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StickerTabViewModel$loadStickers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

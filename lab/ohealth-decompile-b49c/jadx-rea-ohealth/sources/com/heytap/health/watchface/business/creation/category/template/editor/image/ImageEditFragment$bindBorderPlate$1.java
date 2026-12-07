package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.BorderPlateView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$bindBorderPlate$1", f = "ImageEditFragment.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditFragment$bindBorderPlate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $border;
    final /* synthetic */ int $deviceH;
    final /* synthetic */ int $deviceW;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ List<TemplateImageItem> $others;
    final /* synthetic */ Bitmap $punchMask;
    int label;
    final /* synthetic */ ImageEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditFragment$bindBorderPlate$1(ImageEditFragment imageEditFragment, Bitmap bitmap, TemplateImageItem templateImageItem, Bitmap bitmap2, int i, int i2, List<TemplateImageItem> list, Continuation<? super ImageEditFragment$bindBorderPlate$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditFragment;
        this.$punchMask = bitmap;
        this.$item = templateImageItem;
        this.$border = bitmap2;
        this.$deviceW = i;
        this.$deviceH = i2;
        this.$others = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditFragment$bindBorderPlate$1(this.this$0, this.$punchMask, this.$item, this.$border, this.$deviceW, this.$deviceH, this.$others, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BorderPlateView borderPlateView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ImageEditFragment$bindBorderPlate$1$hydrated$1 imageEditFragment$bindBorderPlate$1$hydrated$1 = new ImageEditFragment$bindBorderPlate$1$hydrated$1(this.$others, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, imageEditFragment$bindBorderPlate$1$hydrated$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<TemplateImageItem> list = (List) obj;
        if (!this.this$0.isAdded() || this.this$0.getView() == null) {
            return Unit.INSTANCE;
        }
        BorderPlateView borderPlateView2 = this.this$0.borderPlateView;
        if (borderPlateView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPlateView");
            borderPlateView = null;
        } else {
            borderPlateView = borderPlateView2;
        }
        borderPlateView.d(list, this.$punchMask, this.$item.isCoop() ? null : this.$border, this.$deviceW, this.$deviceH);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageEditFragment$bindBorderPlate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.y9b;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/v9b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/v9b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1", f = "ImageEditActionStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nImageEditActionStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MaskOpaqueBounds>, Object> {
    final /* synthetic */ DetectRequest $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1(DetectRequest detectRequest, Continuation<? super ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1(this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap fgMask = this.$request.getItem().getFgMask();
        if (fgMask != null) {
            if (fgMask.isRecycled() || fgMask.getWidth() <= 0 || fgMask.getHeight() <= 0) {
                fgMask = null;
            }
            if (fgMask != null) {
                return y9b.a.a(fgMask);
            }
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MaskOpaqueBounds> continuation) {
        return ((ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

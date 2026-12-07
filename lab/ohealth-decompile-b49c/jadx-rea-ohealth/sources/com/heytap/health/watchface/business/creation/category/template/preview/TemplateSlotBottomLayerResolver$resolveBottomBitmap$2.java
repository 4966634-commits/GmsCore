package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.h1n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jom;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotBottomLayerResolver$resolveBottomBitmap$2", f = "TemplateSlotBottomLayerResolver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class TemplateSlotBottomLayerResolver$resolveBottomBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ boolean $includeBackground;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ boolean $preferOrigin;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ TemplateFrameItem $selectedFrame;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSlotBottomLayerResolver$resolveBottomBitmap$2(int i, int i2, boolean z, TemplateImageItem templateImageItem, boolean z2, TemplateFrameItem templateFrameItem, Continuation<? super TemplateSlotBottomLayerResolver$resolveBottomBitmap$2> continuation) {
        super(2, continuation);
        this.$screenW = i;
        this.$screenH = i2;
        this.$includeBackground = z;
        this.$item = templateImageItem;
        this.$preferOrigin = z2;
        this.$selectedFrame = templateFrameItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateSlotBottomLayerResolver$resolveBottomBitmap$2(this.$screenW, this.$screenH, this.$includeBackground, this.$item, this.$preferOrigin, this.$selectedFrame, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i2 = this.$screenW;
        if (i2 <= 0 || (i = this.$screenH) <= 0) {
            return null;
        }
        Bitmap bitmapE = this.$includeBackground ? h1n.a.e(this.$item, i2, i, this.$preferOrigin) : null;
        Bitmap bitmapD = h1n.a.d(bitmapE, this.$screenW, this.$screenH);
        jom jomVar = jom.a;
        Bitmap bitmapC = jomVar.c(this.$item, this.$selectedFrame);
        if (bitmapD == null && bitmapC == null) {
            return null;
        }
        Bitmap bitmapB = jomVar.b(bitmapD, bitmapC, this.$screenW, this.$screenH);
        if (bitmapB != null) {
            bitmapD = bitmapB;
        }
        String widgetId = this.$item.getWidgetId();
        boolean zIsVideoSlot = this.$item.isVideoSlot();
        boolean z = this.$includeBackground;
        Integer numBoxInt = bitmapE != null ? Boxing.boxInt(bitmapE.getWidth()) : null;
        Integer numBoxInt2 = bitmapE != null ? Boxing.boxInt(bitmapE.getHeight()) : null;
        Integer numBoxInt3 = bitmapD != null ? Boxing.boxInt(bitmapD.getWidth()) : null;
        Integer numBoxInt4 = bitmapD != null ? Boxing.boxInt(bitmapD.getHeight()) : null;
        Integer numBoxInt5 = bitmapC != null ? Boxing.boxInt(bitmapC.getWidth()) : null;
        Integer numBoxInt6 = bitmapC != null ? Boxing.boxInt(bitmapC.getHeight()) : null;
        hnp.a("TemplateSlotBottomLayer", "resolveBottomBitmap widgetId=" + widgetId + " video=" + zIsVideoSlot + " includeBg=" + z + " raw=" + numBoxInt + "x" + numBoxInt2 + " canvas=" + numBoxInt3 + "x" + numBoxInt4 + " border=" + numBoxInt5 + "x" + numBoxInt6 + " target=" + this.$screenW + "x" + this.$screenH);
        return bitmapD;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TemplateSlotBottomLayerResolver$resolveBottomBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

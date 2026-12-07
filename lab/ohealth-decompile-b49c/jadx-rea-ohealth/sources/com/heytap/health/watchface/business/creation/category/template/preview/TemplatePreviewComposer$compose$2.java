package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.gdn;
import com.oplus.aiunit.vision.in1;
import java.util.Iterator;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer$compose$2", f = "TemplatePreviewComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplatePreviewComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$compose$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n1#2:346\n1869#3,2:347\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$compose$2\n*L\n65#1:347,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewComposer$compose$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewComposer$compose$2(TemplatePreviewFrame templatePreviewFrame, Continuation<? super TemplatePreviewComposer$compose$2> continuation) {
        super(2, continuation);
        this.$frame = templatePreviewFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePreviewComposer$compose$2(this.$frame, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapV;
        Bitmap bitmap;
        TemplateTimeState time;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplatePreviewComposer templatePreviewComposer = TemplatePreviewComposer.a;
        Bitmap bitmapH = templatePreviewComposer.h(this.$frame, TemplatePreviewComposer.UnderlayCutoff.BEFORE_TOP_OVERLAYS);
        if (bitmapH == null) {
            return null;
        }
        int screenWidth = this.$frame.getScreenWidth();
        int screenHeight = this.$frame.getScreenHeight();
        TemplateStickerLayer sticker = this.$frame.getSticker();
        if (sticker != null && (bitmap = sticker.getBitmap()) != null) {
            TemplatePreviewFrame templatePreviewFrame = this.$frame;
            Bitmap bitmapV2 = in1.v(bitmapH, bitmap);
            if (bitmapV2 != null) {
                bitmapH = bitmapV2;
            }
            gdn gdnVar = gdn.a;
            if (gdnVar.b(templatePreviewFrame.getTime()) != null && (time = templatePreviewFrame.getTime()) != null) {
                gdnVar.a(bitmapH, time, screenWidth, screenHeight);
            }
            TemplateTimeState time2 = templatePreviewFrame.getTime();
            if (time2 != null) {
                Canvas canvas = new Canvas(bitmapH);
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                Unit unit = Unit.INSTANCE;
                templatePreviewComposer.k(canvas, time2, paint);
            }
        }
        Iterator<T> it = this.$frame.m().iterator();
        while (it.hasNext()) {
            Bitmap bitmapN = TemplatePreviewComposer.a.n((TemplateTopOverlayData) it.next(), screenWidth, screenHeight);
            if (bitmapN != null && (bitmapV = in1.v(bitmapH, bitmapN)) != null) {
                bitmapH = bitmapV;
            }
        }
        return bitmapH;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TemplatePreviewComposer$compose$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

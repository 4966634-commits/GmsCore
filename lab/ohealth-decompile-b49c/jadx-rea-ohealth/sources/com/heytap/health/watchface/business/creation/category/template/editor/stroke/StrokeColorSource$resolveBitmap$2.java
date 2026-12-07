package com.heytap.health.watchface.business.creation.category.template.editor.stroke;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ln1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.stroke.StrokeColorSource$resolveBitmap$2", f = "StrokeColorSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStrokeColorSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrokeColorSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/stroke/StrokeColorSource$resolveBitmap$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
/* loaded from: classes2.dex */
final class StrokeColorSource$resolveBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeColorSource$resolveBitmap$2(TemplateImageItem templateImageItem, Continuation<? super StrokeColorSource$resolveBitmap$2> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StrokeColorSource$resolveBitmap$2(this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap dofBitmap = this.$item.getDofBitmap();
        if (dofBitmap != null) {
            if (dofBitmap.isRecycled()) {
                dofBitmap = null;
            }
            if (dofBitmap != null) {
                return dofBitmap;
            }
        }
        String dofBitmapPath = this.$item.getDofBitmapPath();
        if (dofBitmapPath != null) {
            if (StringsKt.isBlank(dofBitmapPath)) {
                dofBitmapPath = null;
            }
            if (dofBitmapPath != null) {
                return ln1.b(dofBitmapPath);
            }
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((StrokeColorSource$resolveBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

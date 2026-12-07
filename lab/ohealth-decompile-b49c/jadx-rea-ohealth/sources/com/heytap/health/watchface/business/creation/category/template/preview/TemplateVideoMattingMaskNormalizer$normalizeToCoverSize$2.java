package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Size;
import com.oplus.aiunit.vision.hnp;
import java.io.FileNotFoundException;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2", f = "TemplateVideoMattingMaskNormalizer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateVideoMattingMaskNormalizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoMattingMaskNormalizer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Uri>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $coverUri;
    final /* synthetic */ Uri $maskUri;
    final /* synthetic */ List<Integer> $subjectBbox;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2(Context context, Uri uri, Uri uri2, List<Integer> list, Continuation<? super TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$coverUri = uri;
        this.$maskUri = uri2;
        this.$subjectBbox = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2(this.$context, this.$coverUri, this.$maskUri, this.$subjectBbox, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws TemplateVideoMattingException, FileNotFoundException {
        Rect rectI;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateVideoMattingMaskNormalizer templateVideoMattingMaskNormalizer = TemplateVideoMattingMaskNormalizer.a;
        Size sizeH = templateVideoMattingMaskNormalizer.h(this.$context, this.$coverUri);
        Bitmap bitmapE = templateVideoMattingMaskNormalizer.e(this.$context, this.$maskUri);
        if (bitmapE == null) {
            throw new TemplateVideoMattingException("无法解码封面 mask: " + this.$maskUri, null, 2, null);
        }
        try {
            if (bitmapE.getWidth() == sizeH.getWidth() && bitmapE.getHeight() == sizeH.getHeight()) {
                return this.$maskUri;
            }
            List<Integer> list = this.$subjectBbox;
            if (list == null || (rectI = templateVideoMattingMaskNormalizer.i(list)) == null) {
                throw new TemplateVideoMattingException("mask=" + bitmapE.getWidth() + "x" + bitmapE.getHeight() + " cover=" + sizeH.getWidth() + "x" + sizeH.getHeight() + "，缺少 brokenDims", null, 2, null);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeH.getWidth(), sizeH.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapE, rectI.left, rectI.top, (Paint) null);
            templateVideoMattingMaskNormalizer.g(this.$context, this.$maskUri, bitmapCreateBitmap);
            bitmapCreateBitmap.recycle();
            hnp.a("TemplateVideoMaskNorm", "normalized mask to " + sizeH.getWidth() + "x" + sizeH.getHeight() + " bbox=" + rectI);
            Uri uri = this.$maskUri;
            if (!bitmapE.isRecycled()) {
                bitmapE.recycle();
            }
            return uri;
        } finally {
            if (!bitmapE.isRecycled()) {
                bitmapE.recycle();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Uri> continuation) {
        return ((TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

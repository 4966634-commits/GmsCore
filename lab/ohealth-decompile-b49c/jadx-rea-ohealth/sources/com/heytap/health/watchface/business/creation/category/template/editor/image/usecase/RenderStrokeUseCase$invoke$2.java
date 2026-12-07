package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.net.Uri;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.RenderStrokeUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtStaticStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtStrokeParams;
import com.oplus.gallery.openapi.stroke.ExtStrokeResult;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.RenderStrokeUseCase$invoke$2", f = "RenderStrokeUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {98}, m = "invokeSuspend", n = {"$this$withContext", "mattedBitmap", TtmlNode.ATTR_TTS_ORIGIN, "outputDir", "maskPath", "resolvedContourPoints", "mattedFile", "mattedUri", "sdkRequest", "sourceWidth", "sourceHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class RenderStrokeUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RenderStrokeUseCase.Result>, Object> {
    final /* synthetic */ Path $contourPath;
    final /* synthetic */ List<List<Integer>> $contourPoints;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $params;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ RenderStrokeUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RenderStrokeUseCase$invoke$2(StrokeParams strokeParams, TemplateImageItem templateImageItem, Path path, RenderStrokeUseCase renderStrokeUseCase, nsh nshVar, List<? extends List<Integer>> list, Continuation<? super RenderStrokeUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$params = strokeParams;
        this.$item = templateImageItem;
        this.$contourPath = path;
        this.this$0 = renderStrokeUseCase;
        this.$fileStore = nshVar;
        this.$contourPoints = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit invokeSuspend$lambda$3(Bitmap bitmap, Ref.ObjectRef objectRef, File file) throws Throwable {
        in1.L(bitmap, file.getAbsolutePath());
        ?? absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        objectRef.element = absolutePath;
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RenderStrokeUseCase$invoke$2 renderStrokeUseCase$invoke$2 = new RenderStrokeUseCase$invoke$2(this.$params, this.$item, this.$contourPath, this.this$0, this.$fileStore, this.$contourPoints, continuation);
        renderStrokeUseCase$invoke$2.L$0 = obj;
        return renderStrokeUseCase$invoke$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int height;
        String str;
        Object objL;
        ExtStaticStrokeRequest extStaticStrokeRequest;
        int i;
        String str2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            yr6 yr6Var = yr6.a;
            StrokeParams strokeParams = this.$params;
            String strA = yr6Var.a(this.$item.getOrigin());
            String strA2 = yr6Var.a(this.$item.getDofBitmap());
            Path path = this.$contourPath;
            yr6Var.d("RenderStrokeUseCase", "invoke begin strokeParams=" + strokeParams + " origin=" + strA + " matted=" + strA2 + " contourPathEmpty=" + (path == null || path.isEmpty()));
            if (!this.$params.getEnabled()) {
                yr6Var.d("RenderStrokeUseCase", "invoke skip stroke disabled widgetId=" + this.$item.getWidgetId());
                return null;
            }
            Bitmap dofBitmap = this.$item.getDofBitmap();
            if (dofBitmap == null) {
                dofBitmap = this.this$0.i(this.$item.getDofBitmapPath());
            }
            if (dofBitmap == null || dofBitmap.isRecycled()) {
                yr6Var.c("RenderStrokeUseCase", "invoke matted bitmap invalid widgetId=" + this.$item.getWidgetId());
                return null;
            }
            Bitmap origin = this.$item.getOrigin();
            int width = origin != null ? origin.getWidth() : dofBitmap.getWidth();
            height = origin != null ? origin.getHeight() : dofBitmap.getHeight();
            if (width <= 0 || height <= 0) {
                yr6Var.c("RenderStrokeUseCase", "invoke invalid source size widgetId=" + this.$item.getWidgetId());
                return null;
            }
            String strC = osh.c(this.$fileStore);
            String dofMaskPath = this.$item.getDofMaskPath();
            if (dofMaskPath == null) {
                dofMaskPath = new File(strC, "template_matting_mask.txt").getAbsolutePath();
            }
            List listM = this.this$0.m(this.$contourPoints, this.$contourPath, dofMaskPath);
            if (listM.isEmpty()) {
                yr6Var.c("RenderStrokeUseCase", "invoke contour empty widgetId=" + this.$item.getWidgetId());
                return null;
            }
            File fileN = this.this$0.n(this.$item.getDofBitmapPath(), dofBitmap, strC);
            if (fileN == null) {
                yr6Var.c("RenderStrokeUseCase", "invoke resolve matted input failed widgetId=" + this.$item.getWidgetId());
                return null;
            }
            Uri uriI = this.this$0.dataSource.i(fileN);
            String str3 = dofMaskPath;
            str = null;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = uriI.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            ExtStaticStrokeRequest extStaticStrokeRequest2 = new ExtStaticStrokeRequest(string, string2, width, height, CollectionsKt.listOf(this.this$0.f(listM)), new ExtStrokeParams(this.$params.getColor(), this.$params.getStrokeWidth(), this.$params.getStrokeOffset(), this.$params.getStyle(), this.$params.getCapStyle()));
            GalleryStrokeDataSource galleryStrokeDataSource = this.this$0.dataSource;
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(dofBitmap);
            this.L$2 = SpillingKt.nullOutSpilledVariable(origin);
            this.L$3 = SpillingKt.nullOutSpilledVariable(strC);
            this.L$4 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$5 = SpillingKt.nullOutSpilledVariable(listM);
            this.L$6 = SpillingKt.nullOutSpilledVariable(fileN);
            this.L$7 = SpillingKt.nullOutSpilledVariable(uriI);
            this.L$8 = extStaticStrokeRequest2;
            this.I$0 = width;
            this.I$1 = height;
            this.label = 1;
            objL = galleryStrokeDataSource.l(extStaticStrokeRequest2, this);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
            extStaticStrokeRequest = extStaticStrokeRequest2;
            i = width;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$1;
            i = this.I$0;
            extStaticStrokeRequest = (ExtStaticStrokeRequest) this.L$8;
            ResultKt.throwOnFailure(obj);
            height = i3;
            str = null;
            objL = obj;
        }
        ExtStrokeResult extStrokeResult = (ExtStrokeResult) objL;
        if (extStrokeResult == null) {
            TemplateImageItem templateImageItem = this.$item;
            yr6.a.c("RenderStrokeUseCase", "invoke renderStaticStroke null widgetId=" + templateImageItem.getWidgetId() + " requestId=" + extStaticStrokeRequest.getRequestId());
            return str;
        }
        String outputImageUri = extStrokeResult.getOutputImageUri();
        if (outputImageUri == null || StringsKt.isBlank(outputImageUri)) {
            yr6.a.c("RenderStrokeUseCase", "invoke empty outputUri widgetId=" + this.$item.getWidgetId() + " requestId=" + extStaticStrokeRequest.getRequestId());
            return str;
        }
        final Bitmap bitmapB = ln1.b(outputImageUri);
        if (bitmapB == null) {
            TemplateImageItem templateImageItem2 = this.$item;
            yr6.a.c("RenderStrokeUseCase", "invoke decode fail uri=" + outputImageUri + " widgetId=" + templateImageItem2.getWidgetId());
            return str;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        osh.b(this.$fileStore, "template_matting_outline.png", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RenderStrokeUseCase$invoke$2.invokeSuspend$lambda$3(bitmapB, objectRef, (File) obj2);
            }
        });
        yr6.a.d("RenderStrokeUseCase", "invoke outline bitmap done =w:" + bitmapB.getWidth() + " h:" + bitmapB.getHeight() + " origin w:" + i + " h:" + height);
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("persisted");
            str2 = str;
        } else {
            str2 = (String) t;
        }
        return new RenderStrokeUseCase.Result(bitmapB, str2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RenderStrokeUseCase.Result> continuation) {
        return ((RenderStrokeUseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

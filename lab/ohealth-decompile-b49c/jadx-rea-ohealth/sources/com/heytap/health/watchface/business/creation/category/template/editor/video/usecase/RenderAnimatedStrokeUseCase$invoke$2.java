package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.video.api.BlackVideoExporter;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.RenderAnimatedStrokeUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.util.SdkStrokeMaskVideoCropper;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.BlackVideoExportResult;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.jjo;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeResult;
import com.oplus.gallery.openapi.stroke.ExtStrokeParams;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.RenderAnimatedStrokeUseCase$invoke$2", f = "RenderAnimatedStrokeUseCase.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {80, 114, 129}, m = "invokeSuspend", n = {"$this$withContext", "videoUri", "maskPath", "contoursPath", "trimFps", "$this$withContext", "videoUri", "maskPath", "contoursPath", "blackResult", "blackUri", "contoursUri", "request", "trimFps", "$this$withContext", "videoUri", "maskPath", "contoursPath", "blackResult", "blackUri", "contoursUri", "request", "strokeResult", "outputMaskUri", "strokeMaskFile", "trimFps"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
@SourceDebugExtension({"SMAP\nRenderAnimatedStrokeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderAnimatedStrokeUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase$invoke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
/* loaded from: classes2.dex */
public final class RenderAnimatedStrokeUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RenderAnimatedStrokeUseCase.Result>, Object> {
    final /* synthetic */ jql $artifacts;
    final /* synthetic */ Context $context;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $params;
    final /* synthetic */ String $videoKey;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ RenderAnimatedStrokeUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderAnimatedStrokeUseCase$invoke$2(TemplateImageItem templateImageItem, StrokeParams strokeParams, jql jqlVar, Context context, RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase, nsh nshVar, String str, Continuation<? super RenderAnimatedStrokeUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
        this.$params = strokeParams;
        this.$artifacts = jqlVar;
        this.$context = context;
        this.this$0 = renderAnimatedStrokeUseCase;
        this.$fileStore = nshVar;
        this.$videoKey = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static final Unit invokeSuspend$lambda$9$lambda$8(RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase, Context context, String str, Ref.ObjectRef objectRef, File file) throws FileNotFoundException {
        renderAnimatedStrokeUseCase.d(context, str, file);
        objectRef.element = file.getAbsolutePath();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RenderAnimatedStrokeUseCase$invoke$2 renderAnimatedStrokeUseCase$invoke$2 = new RenderAnimatedStrokeUseCase$invoke$2(this.$item, this.$params, this.$artifacts, this.$context, this.this$0, this.$fileStore, this.$videoKey, continuation);
        renderAnimatedStrokeUseCase$invoke$2.L$0 = obj;
        return renderAnimatedStrokeUseCase$invoke$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0392  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws FileNotFoundException {
        String str;
        Object objB;
        String str2;
        String str3;
        String str4;
        int i;
        Uri uriI;
        Uri uriI2;
        Object objL;
        BlackVideoExportResult blackVideoExportResult;
        int i2;
        ExtAnimatedStrokeRequest extAnimatedStrokeRequest;
        String str5;
        ExtAnimatedStrokeResult extAnimatedStrokeResult;
        File file;
        BlackVideoExportResult blackVideoExportResult2;
        ExtAnimatedStrokeResult extAnimatedStrokeResult2;
        final String outputCoverImageUri;
        String str6;
        RenderAnimatedStrokeUseCase$invoke$2 renderAnimatedStrokeUseCase$invoke$2 = this;
        CoroutineScope coroutineScope = (CoroutineScope) renderAnimatedStrokeUseCase$invoke$2.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = renderAnimatedStrokeUseCase$invoke$2.label;
        String strF = null;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String sourceUri = renderAnimatedStrokeUseCase$invoke$2.$item.getSourceUri();
            if (sourceUri != null) {
                if (StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    if (!renderAnimatedStrokeUseCase$invoke$2.$params.getEnabled()) {
                        yr6.a.d("RenderAnimatedStrokeUC", "invoke skip disabled widgetId=" + renderAnimatedStrokeUseCase$invoke$2.$item.getWidgetId());
                        return null;
                    }
                    String strK = e3n.k(renderAnimatedStrokeUseCase$invoke$2.$item);
                    if (strK != null) {
                        TemplateImageItem templateImageItem = renderAnimatedStrokeUseCase$invoke$2.$item;
                        StrokeParams strokeParams = renderAnimatedStrokeUseCase$invoke$2.$params;
                        jql jqlVar = renderAnimatedStrokeUseCase$invoke$2.$artifacts;
                        yr6.a.d("RenderAnimatedStrokeUC", "invoke stroke mask cache hit widgetId=" + templateImageItem.getWidgetId() + " style=" + strokeParams.getStyle() + " mask=" + strK);
                        String strokeCoverImagePath = templateImageItem.getStrokeCoverImagePath();
                        if (strokeCoverImagePath == null) {
                            d dVar = jqlVar instanceof d ? (d) jqlVar : null;
                            if (dVar != null) {
                                strF = dVar.F();
                            }
                        } else {
                            if (!new File(strokeCoverImagePath).isFile()) {
                                strokeCoverImagePath = null;
                            }
                            if (strokeCoverImagePath != null) {
                                strF = strokeCoverImagePath;
                            }
                        }
                        String strokeBlackSourceVideoPath = templateImageItem.getStrokeBlackSourceVideoPath();
                        if (strokeBlackSourceVideoPath == null) {
                            strokeBlackSourceVideoPath = "";
                        }
                        return new RenderAnimatedStrokeUseCase.Result(strK, strF, strokeBlackSourceVideoPath);
                    }
                    String strI = e3n.i(renderAnimatedStrokeUseCase$invoke$2.$item);
                    if (strI == null) {
                        String str7 = renderAnimatedStrokeUseCase$invoke$2.$videoKey;
                        yr6.a.c("RenderAnimatedStrokeUC", "invoke videoMaskUri missing key=" + str7);
                        return null;
                    }
                    String strG = renderAnimatedStrokeUseCase$invoke$2.$artifacts.g();
                    if (strG == null) {
                        String str8 = renderAnimatedStrokeUseCase$invoke$2.$videoKey;
                        yr6.a.c("RenderAnimatedStrokeUC", "invoke contours missing key=" + str8);
                        return null;
                    }
                    int iD = jjo.a.d(renderAnimatedStrokeUseCase$invoke$2.$context, sourceUri);
                    BlackVideoExporter blackVideoExporter = BlackVideoExporter.a;
                    Context context = renderAnimatedStrokeUseCase$invoke$2.$context;
                    Uri uriG = renderAnimatedStrokeUseCase$invoke$2.this$0.g(sourceUri);
                    File fileI = renderAnimatedStrokeUseCase$invoke$2.$artifacts.i();
                    String str9 = sourceUri;
                    Integer numBoxInt = Boxing.boxInt(iD);
                    renderAnimatedStrokeUseCase$invoke$2.L$0 = coroutineScope;
                    str = null;
                    renderAnimatedStrokeUseCase$invoke$2.L$1 = SpillingKt.nullOutSpilledVariable(str9);
                    renderAnimatedStrokeUseCase$invoke$2.L$2 = SpillingKt.nullOutSpilledVariable(strI);
                    renderAnimatedStrokeUseCase$invoke$2.L$3 = strG;
                    renderAnimatedStrokeUseCase$invoke$2.I$0 = iD;
                    renderAnimatedStrokeUseCase$invoke$2.label = 1;
                    objB = BlackVideoExporter.b(blackVideoExporter, context, uriG, fileI, numBoxInt, null, renderAnimatedStrokeUseCase$invoke$2, 16, null);
                    if (objB != coroutine_suspended) {
                        str2 = strG;
                        str3 = strI;
                        str4 = str9;
                        i = iD;
                    }
                    return coroutine_suspended;
                }
            }
            TemplateImageItem templateImageItem2 = renderAnimatedStrokeUseCase$invoke$2.$item;
            yr6.a.c("RenderAnimatedStrokeUC", "invoke missing sourceUri widgetId=" + templateImageItem2.getWidgetId());
            return null;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) renderAnimatedStrokeUseCase$invoke$2.L$10;
                extAnimatedStrokeResult2 = (ExtAnimatedStrokeResult) renderAnimatedStrokeUseCase$invoke$2.L$8;
                blackVideoExportResult2 = (BlackVideoExportResult) renderAnimatedStrokeUseCase$invoke$2.L$4;
                ResultKt.throwOnFailure(obj);
                str = null;
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                outputCoverImageUri = extAnimatedStrokeResult2.getOutputCoverImageUri();
                if (outputCoverImageUri == null) {
                    str6 = str;
                } else {
                    if (StringsKt.isBlank(outputCoverImageUri)) {
                        outputCoverImageUri = str;
                    }
                    if (outputCoverImageUri != null) {
                        nsh nshVar = renderAnimatedStrokeUseCase$invoke$2.$fileStore;
                        final RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase = renderAnimatedStrokeUseCase$invoke$2.this$0;
                        final Context context2 = renderAnimatedStrokeUseCase$invoke$2.$context;
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        osh.b(nshVar, "stroke_cover.png", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RenderAnimatedStrokeUseCase$invoke$2.invokeSuspend$lambda$9$lambda$8(renderAnimatedStrokeUseCase, context2, outputCoverImageUri, objectRef, (File) obj2);
                            }
                        });
                        str6 = (String) objectRef.element;
                    }
                }
                yr6.a.d("RenderAnimatedStrokeUC", "invoke done widgetId=" + renderAnimatedStrokeUseCase$invoke$2.$item.getWidgetId() + " mask=" + absolutePath + " cover=" + str6 + " black=" + blackVideoExportResult2.getOutputFile().getAbsolutePath());
                String absolutePath2 = blackVideoExportResult2.getOutputFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                return new RenderAnimatedStrokeUseCase.Result(absolutePath, str6, absolutePath2);
            }
            i2 = renderAnimatedStrokeUseCase$invoke$2.I$0;
            extAnimatedStrokeRequest = (ExtAnimatedStrokeRequest) renderAnimatedStrokeUseCase$invoke$2.L$7;
            uriI2 = (Uri) renderAnimatedStrokeUseCase$invoke$2.L$6;
            uriI = (Uri) renderAnimatedStrokeUseCase$invoke$2.L$5;
            BlackVideoExportResult blackVideoExportResult3 = (BlackVideoExportResult) renderAnimatedStrokeUseCase$invoke$2.L$4;
            str2 = (String) renderAnimatedStrokeUseCase$invoke$2.L$3;
            str3 = (String) renderAnimatedStrokeUseCase$invoke$2.L$2;
            String str10 = (String) renderAnimatedStrokeUseCase$invoke$2.L$1;
            ResultKt.throwOnFailure(obj);
            blackVideoExportResult = blackVideoExportResult3;
            str5 = str10;
            objL = obj;
            str = null;
            extAnimatedStrokeResult = (ExtAnimatedStrokeResult) objL;
            if (extAnimatedStrokeResult != null) {
                TemplateImageItem templateImageItem3 = renderAnimatedStrokeUseCase$invoke$2.$item;
                yr6.a.c("RenderAnimatedStrokeUC", "invoke gallery failed widgetId=" + templateImageItem3.getWidgetId());
                return str;
            }
            Uri uri = uriI2;
            String outputVideoMaskUri = extAnimatedStrokeResult.getOutputVideoMaskUri();
            if (outputVideoMaskUri == null || StringsKt.isBlank(outputVideoMaskUri)) {
                yr6.a.c("RenderAnimatedStrokeUC", "invoke empty outputVideoMaskUri widgetId=" + renderAnimatedStrokeUseCase$invoke$2.$item.getWidgetId());
                return str;
            }
            Uri uri2 = uriI;
            ExtAnimatedStrokeRequest extAnimatedStrokeRequest2 = extAnimatedStrokeRequest;
            File file2 = new File(VideoEditDraftIo.a.b(renderAnimatedStrokeUseCase$invoke$2.$fileStore), "stroke_mask_video.mp4");
            SdkStrokeMaskVideoCropper sdkStrokeMaskVideoCropper = SdkStrokeMaskVideoCropper.a;
            Context context3 = renderAnimatedStrokeUseCase$invoke$2.$context;
            String str11 = str5;
            int width = blackVideoExportResult.getWidth();
            String str12 = str2;
            int height = blackVideoExportResult.getHeight();
            int frameRate = blackVideoExportResult.getFrameRate();
            renderAnimatedStrokeUseCase$invoke$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            renderAnimatedStrokeUseCase$invoke$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
            renderAnimatedStrokeUseCase$invoke$2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            renderAnimatedStrokeUseCase$invoke$2.L$3 = SpillingKt.nullOutSpilledVariable(str12);
            renderAnimatedStrokeUseCase$invoke$2.L$4 = blackVideoExportResult;
            renderAnimatedStrokeUseCase$invoke$2.L$5 = SpillingKt.nullOutSpilledVariable(uri2);
            renderAnimatedStrokeUseCase$invoke$2.L$6 = SpillingKt.nullOutSpilledVariable(uri);
            renderAnimatedStrokeUseCase$invoke$2.L$7 = SpillingKt.nullOutSpilledVariable(extAnimatedStrokeRequest2);
            renderAnimatedStrokeUseCase$invoke$2.L$8 = extAnimatedStrokeResult;
            renderAnimatedStrokeUseCase$invoke$2.L$9 = SpillingKt.nullOutSpilledVariable(outputVideoMaskUri);
            renderAnimatedStrokeUseCase$invoke$2.L$10 = file2;
            renderAnimatedStrokeUseCase$invoke$2.I$0 = i2;
            renderAnimatedStrokeUseCase$invoke$2.label = 3;
            Object objB2 = sdkStrokeMaskVideoCropper.b(context3, outputVideoMaskUri, file2, width, height, frameRate, renderAnimatedStrokeUseCase$invoke$2);
            renderAnimatedStrokeUseCase$invoke$2 = renderAnimatedStrokeUseCase$invoke$2;
            if (objB2 != coroutine_suspended) {
                file = file2;
                blackVideoExportResult2 = blackVideoExportResult;
                extAnimatedStrokeResult2 = extAnimatedStrokeResult;
                String absolutePath3 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                outputCoverImageUri = extAnimatedStrokeResult2.getOutputCoverImageUri();
                if (outputCoverImageUri == null) {
                }
                yr6.a.d("RenderAnimatedStrokeUC", "invoke done widgetId=" + renderAnimatedStrokeUseCase$invoke$2.$item.getWidgetId() + " mask=" + absolutePath3 + " cover=" + str6 + " black=" + blackVideoExportResult2.getOutputFile().getAbsolutePath());
                String absolutePath22 = blackVideoExportResult2.getOutputFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath22, "getAbsolutePath(...)");
                return new RenderAnimatedStrokeUseCase.Result(absolutePath3, str6, absolutePath22);
            }
            return coroutine_suspended;
        }
        int i4 = renderAnimatedStrokeUseCase$invoke$2.I$0;
        String str13 = (String) renderAnimatedStrokeUseCase$invoke$2.L$3;
        String str14 = (String) renderAnimatedStrokeUseCase$invoke$2.L$2;
        String str15 = (String) renderAnimatedStrokeUseCase$invoke$2.L$1;
        ResultKt.throwOnFailure(obj);
        str2 = str13;
        str3 = str14;
        str4 = str15;
        str = null;
        i = i4;
        objB = obj;
        BlackVideoExportResult blackVideoExportResult4 = (BlackVideoExportResult) objB;
        uriI = renderAnimatedStrokeUseCase$invoke$2.this$0.dataSource.i(blackVideoExportResult4.getOutputFile());
        uriI2 = renderAnimatedStrokeUseCase$invoke$2.this$0.dataSource.i(new File(str2));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ExtAnimatedStrokeRequest extAnimatedStrokeRequest3 = new ExtAnimatedStrokeRequest(string, 1, null, null, null, 0, 0, uriI.toString(), blackVideoExportResult4.getWidth(), blackVideoExportResult4.getHeight(), blackVideoExportResult4.getFrameRate(), uriI.toString(), uriI2.toString(), 0.0f, 0.0f, new ExtStrokeParams(-1, renderAnimatedStrokeUseCase$invoke$2.$params.getStrokeWidth(), renderAnimatedStrokeUseCase$invoke$2.$params.getStrokeOffset(), renderAnimatedStrokeUseCase$invoke$2.$params.getStyle(), renderAnimatedStrokeUseCase$invoke$2.$params.getCapStyle()), 0, blackVideoExportResult4.getFrameRate(), 90236, null);
        yr6.a.b("RenderAnimatedStrokeUC", "request:" + extAnimatedStrokeRequest3);
        VideoGalleryStrokeDataSource videoGalleryStrokeDataSource = renderAnimatedStrokeUseCase$invoke$2.this$0.dataSource;
        renderAnimatedStrokeUseCase$invoke$2.L$0 = coroutineScope;
        renderAnimatedStrokeUseCase$invoke$2.L$1 = SpillingKt.nullOutSpilledVariable(str4);
        renderAnimatedStrokeUseCase$invoke$2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
        renderAnimatedStrokeUseCase$invoke$2.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        renderAnimatedStrokeUseCase$invoke$2.L$4 = blackVideoExportResult4;
        renderAnimatedStrokeUseCase$invoke$2.L$5 = SpillingKt.nullOutSpilledVariable(uriI);
        renderAnimatedStrokeUseCase$invoke$2.L$6 = SpillingKt.nullOutSpilledVariable(uriI2);
        renderAnimatedStrokeUseCase$invoke$2.L$7 = SpillingKt.nullOutSpilledVariable(extAnimatedStrokeRequest3);
        renderAnimatedStrokeUseCase$invoke$2.I$0 = i;
        renderAnimatedStrokeUseCase$invoke$2.label = 2;
        objL = videoGalleryStrokeDataSource.l(extAnimatedStrokeRequest3, renderAnimatedStrokeUseCase$invoke$2);
        if (objL != coroutine_suspended) {
            String str16 = str4;
            blackVideoExportResult = blackVideoExportResult4;
            i2 = i;
            extAnimatedStrokeRequest = extAnimatedStrokeRequest3;
            str5 = str16;
            extAnimatedStrokeResult = (ExtAnimatedStrokeResult) objL;
            if (extAnimatedStrokeResult != null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RenderAnimatedStrokeUseCase.Result> continuation) {
        return ((RenderAnimatedStrokeUseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

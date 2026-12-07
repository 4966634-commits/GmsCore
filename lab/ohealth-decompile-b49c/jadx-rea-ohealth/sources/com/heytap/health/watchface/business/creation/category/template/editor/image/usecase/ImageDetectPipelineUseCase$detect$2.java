package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.ImageDetectPipelineResult;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.fso;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.yr6;
import com.oplus.aiunit.vision.zj8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/o0a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/o0a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.ImageDetectPipelineUseCase$detect$2", f = "ImageDetectPipelineUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, l = {90, 105, 128, 132, 142, FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA2_VALUE, 240, 265}, m = "invokeSuspend", n = {"$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "local", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "local", "bgMaskOpaqueBounds", "result", "localDofSupported", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "local", "early", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "gatedRequest", "bgMaskDeferred", "mattingDeferred", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "gatedRequest", "bgMaskDeferred", "mattingDeferred", "bgMaskOpaqueBounds", "$this$coroutineScope", "currentItem", TtmlNode.ATTR_TTS_ORIGIN, "persisted", "gatedRequest", "bgMaskDeferred", "mattingDeferred", "bgMaskOpaqueBounds", "matting", "detectResult", "dofBitmap"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"})
/* loaded from: classes2.dex */
public final class ImageDetectPipelineUseCase$detect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageDetectPipelineResult>, Object> {
    final /* synthetic */ DetectRequest $request;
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
    final /* synthetic */ ImageDetectPipelineUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectPipelineUseCase$detect$2(DetectRequest detectRequest, ImageDetectPipelineUseCase imageDetectPipelineUseCase, Continuation<? super ImageDetectPipelineUseCase$detect$2> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
        this.this$0 = imageDetectPipelineUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageDetectPipelineUseCase$detect$2 imageDetectPipelineUseCase$detect$2 = new ImageDetectPipelineUseCase$detect$2(this.$request, this.this$0, continuation);
        imageDetectPipelineUseCase$detect$2.L$0 = obj;
        return imageDetectPipelineUseCase$detect$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0344, code lost:
    
        if (r0 == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x03d1, code lost:
    
        if (r1 == r7) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x06a8  */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem] */
    /* JADX WARN: Type inference failed for: r5v30, types: [T, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Ref.ObjectRef objectRef;
        Bitmap origin;
        DetectResult detectResult;
        Object objQ;
        String strA;
        Ref.ObjectRef objectRef2;
        boolean z2;
        Boolean boolBoxBoolean;
        ImageDetectPipelineUseCase$detect$2 imageDetectPipelineUseCase$detect$2;
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object objAwait;
        DetectResult detectResult2;
        DetectRequest detectRequest;
        Bitmap bitmap;
        Bitmap bitmap2;
        Object objWithContext;
        Ref.ObjectRef objectRef3;
        Object objWithContext2;
        DetectResult detectResult3;
        ImageDetectPipelineUseCase$detect$2 imageDetectPipelineUseCase$detect$22;
        Object objWithContext3;
        DetectResult detectResult4;
        Object objWithContext4;
        DetectResult detectResult5;
        Ref.ObjectRef objectRef4;
        Bitmap bitmap3;
        DetectResult detectResult6;
        MaskOpaqueBounds maskOpaqueBounds;
        DetectResult detectResult7;
        DetectResult detectResult8;
        Object objK;
        ImageDetectPipelineUseCase$detect$2 imageDetectPipelineUseCase$detect$23;
        Ref.ObjectRef objectRef5;
        Object objAwait2;
        MaskOpaqueBounds maskOpaqueBounds2;
        DetectRequest detectRequest2;
        DetectResult detectResult9;
        DetectResult detectResult10;
        Bitmap dofBitmap;
        Object objK2;
        Bitmap bitmap4;
        MaskOpaqueBounds maskOpaqueBounds3;
        DetectResult detectResultB;
        String maskFilePath;
        DetectResult detectResult11;
        DetectResult detectResultB2;
        ImageDetectPipelineUseCase$detect$2 imageDetectPipelineUseCase$detect$24 = this;
        CoroutineScope coroutineScope = (CoroutineScope) imageDetectPipelineUseCase$detect$24.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (imageDetectPipelineUseCase$detect$24.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                yr6 yr6Var = yr6.a;
                z = false;
                z = false;
                yr6Var.d("ImageDetectPipelineUseCase", "detect begin widgetId=" + imageDetectPipelineUseCase$detect$24.$request.getItem().getWidgetId() + " isNewImage=" + imageDetectPipelineUseCase$detect$24.$request.getIsNewImage() + " origin=" + yr6Var.a(imageDetectPipelineUseCase$detect$24.$request.getItem().getOrigin()) + " dof=" + yr6Var.a(imageDetectPipelineUseCase$detect$24.$request.getItem().getDofBitmap()) + " sourceUri=" + imageDetectPipelineUseCase$detect$24.$request.getItem().getSourceUri());
                objectRef = new Ref.ObjectRef();
                ?? item = imageDetectPipelineUseCase$detect$24.$request.getItem();
                objectRef.element = item;
                origin = item.getOrigin();
                if (origin == null || origin.isRecycled() || origin.getWidth() <= 0 || origin.getHeight() <= 0) {
                    yr6Var.c("ImageDetectPipelineUseCase", "detect origin null/invalid widgetId=" + ((TemplateImageItem) objectRef.element).getWidgetId());
                    return new ImageDetectPipelineResult(new DetectResult(Boxing.boxBoolean(false), ((TemplateImageItem) objectRef.element).getBgMask() != null ? Boxing.boxBoolean(false) : null, Boxing.boxBoolean(false), TemplateImageItem.copy$default((TemplateImageItem) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null), null, null, null, 0, 0, null, null, null, 4080, null), null, null, 4, null);
                }
                if (((TemplateImageItem) objectRef.element).getBgColor() == null) {
                    if (((TemplateImageItem) objectRef.element).isLinkage()) {
                        fso fsoVar = fso.a;
                        Application application = imageDetectPipelineUseCase$detect$24.this$0.app;
                        Intrinsics.checkNotNullExpressionValue(application, "access$getApp$p(...)");
                        Integer numC = fsoVar.c(application, origin);
                        strA = numC != null ? otm.a.a(numC.intValue()) : null;
                        fso fsoVar2 = fso.a;
                        Application application2 = imageDetectPipelineUseCase$detect$24.this$0.app;
                        Intrinsics.checkNotNullExpressionValue(application2, "access$getApp$p(...)");
                        Integer numA = fsoVar2.a(application2, origin);
                        String strA2 = numA == null ? otm.a.a(numA.intValue()) : null;
                        yr6Var.d("ImageDetectPipelineUseCase", "detect from WallpaperMonotoneCardBgResolver.lightMonotoneCardBackgroundArgb bgColor=" + strA + " timeColor=" + strA2);
                        T t = objectRef.element;
                        String str = strA;
                        objectRef.element = TemplateImageItem.copy$default((TemplateImageItem) t, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, str, MatchedColorInfo.copy$default(((TemplateImageItem) t).getMatchedColors(), null, strA2, str, 1, null), null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -769, 3, null);
                    } else {
                        fso fsoVar3 = fso.a;
                        Application application3 = imageDetectPipelineUseCase$detect$24.this$0.app;
                        Intrinsics.checkNotNullExpressionValue(application3, "access$getApp$p(...)");
                        Integer numE = fsoVar3.e(application3, origin);
                        if (numE != null) {
                            strA = otm.a.a(numE.intValue());
                        }
                        fso fsoVar22 = fso.a;
                        Application application22 = imageDetectPipelineUseCase$detect$24.this$0.app;
                        Intrinsics.checkNotNullExpressionValue(application22, "access$getApp$p(...)");
                        Integer numA2 = fsoVar22.a(application22, origin);
                        if (numA2 == null) {
                        }
                        yr6Var.d("ImageDetectPipelineUseCase", "detect from WallpaperMonotoneCardBgResolver.lightMonotoneCardBackgroundArgb bgColor=" + strA + " timeColor=" + strA2);
                        T t2 = objectRef.element;
                        String str2 = strA;
                        objectRef.element = TemplateImageItem.copy$default((TemplateImageItem) t2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, str2, MatchedColorInfo.copy$default(((TemplateImageItem) t2).getMatchedColors(), null, strA2, str2, 1, null), null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -769, 3, null);
                    }
                }
                if (!((TemplateImageItem) objectRef.element).getHasContentTransform()) {
                    yr6Var.d("ImageDetectPipelineUseCase", "detect skip restorePersisted widgetId=" + ((TemplateImageItem) objectRef.element).getWidgetId() + " reason=uninitializedTransform");
                    detectResult = null;
                    Bitmap bitmap5 = origin;
                    if (detectResult == null) {
                        yr6.a.d("ImageDetectPipelineUseCase", "detect restorePersisted widgetId=" + ((TemplateImageItem) objectRef.element).getWidgetId() + " mask=" + ((TemplateImageItem) objectRef.element).getDofMaskPath() + " person=" + ((TemplateImageItem) objectRef.element).getDofBitmapPath());
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$1 imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$1 = new ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$1(imageDetectPipelineUseCase$detect$24.this$0, objectRef, null);
                        imageDetectPipelineUseCase$detect$24.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        imageDetectPipelineUseCase$detect$24.L$1 = objectRef;
                        imageDetectPipelineUseCase$detect$24.L$2 = SpillingKt.nullOutSpilledVariable(bitmap5);
                        imageDetectPipelineUseCase$detect$24.L$3 = detectResult;
                        imageDetectPipelineUseCase$detect$24.label = 2;
                        objWithContext2 = BuildersKt.withContext(io2, imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$1, imageDetectPipelineUseCase$detect$24);
                        break;
                    } else {
                        MattingContourDataSource.Companion companion = MattingContourDataSource.INSTANCE;
                        Application application4 = imageDetectPipelineUseCase$detect$24.this$0.app;
                        Intrinsics.checkNotNullExpressionValue(application4, "access$getApp$p(...)");
                        if (companion.a(application4)) {
                            objectRef2 = objectRef;
                            z2 = true;
                            DetectRequest detectRequestB = DetectRequest.b(imageDetectPipelineUseCase$detect$24.$request, (TemplateImageItem) objectRef2.element, false, null, null, null, null, null, 126, null);
                            boolBoxBoolean = null;
                            imageDetectPipelineUseCase$detect$2 = imageDetectPipelineUseCase$detect$24;
                            coroutineScope = coroutineScope;
                            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new ImageDetectPipelineUseCase$detect$2$bgMaskDeferred$1(imageDetectPipelineUseCase$detect$24.this$0, objectRef2, null), 2, null);
                            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new ImageDetectPipelineUseCase$detect$2$mattingDeferred$1(imageDetectPipelineUseCase$detect$2.this$0, detectRequestB, bitmap5, null), 2, null);
                            imageDetectPipelineUseCase$detect$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            imageDetectPipelineUseCase$detect$2.L$1 = objectRef2;
                            imageDetectPipelineUseCase$detect$2.L$2 = bitmap5;
                            imageDetectPipelineUseCase$detect$2.L$3 = SpillingKt.nullOutSpilledVariable(detectResult);
                            imageDetectPipelineUseCase$detect$2.L$4 = SpillingKt.nullOutSpilledVariable(detectRequestB);
                            imageDetectPipelineUseCase$detect$2.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                            imageDetectPipelineUseCase$detect$2.L$6 = deferredAsync$default2;
                            imageDetectPipelineUseCase$detect$2.label = 7;
                            objAwait = deferredAsync$default.await(imageDetectPipelineUseCase$detect$2);
                            if (objAwait != coroutine_suspended) {
                                detectResult2 = detectResult;
                                detectRequest = detectRequestB;
                                bitmap = bitmap5;
                                MaskOpaqueBounds maskOpaqueBounds4 = (MaskOpaqueBounds) objAwait;
                                imageDetectPipelineUseCase$detect$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                imageDetectPipelineUseCase$detect$2.L$1 = objectRef2;
                                imageDetectPipelineUseCase$detect$2.L$2 = bitmap;
                                imageDetectPipelineUseCase$detect$2.L$3 = SpillingKt.nullOutSpilledVariable(detectResult2);
                                imageDetectPipelineUseCase$detect$2.L$4 = SpillingKt.nullOutSpilledVariable(detectRequest);
                                imageDetectPipelineUseCase$detect$2.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                imageDetectPipelineUseCase$detect$2.L$6 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                                imageDetectPipelineUseCase$detect$2.L$7 = maskOpaqueBounds4;
                                imageDetectPipelineUseCase$detect$2.label = 8;
                                objAwait2 = deferredAsync$default2.await(imageDetectPipelineUseCase$detect$2);
                                if (objAwait2 != coroutine_suspended) {
                                    DetectRequest detectRequest3 = detectRequest;
                                    maskOpaqueBounds2 = maskOpaqueBounds4;
                                    detectRequest2 = detectRequest3;
                                    detectResult9 = (DetectResult) objAwait2;
                                    if (detectResult9 == null) {
                                        detectResult10 = detectResult9;
                                    } else {
                                        boolean z3 = ((TemplateImageItem) objectRef2.element).getBgMask() != null ? z2 : z;
                                        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default((TemplateImageItem) objectRef2.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
                                        if (z3) {
                                            boolBoxBoolean = Boxing.boxBoolean(z);
                                        }
                                        detectResult10 = new DetectResult(Boxing.boxBoolean(z), boolBoxBoolean, Boxing.boxBoolean(z), templateImageItemCopy$default, null, null, null, bitmap.getWidth(), bitmap.getHeight(), null, null, null, 3696, null);
                                    }
                                    dofBitmap = detectResult10.getDofBitmap();
                                    if (dofBitmap == null) {
                                        dofBitmap = ((TemplateImageItem) objectRef2.element).getDofBitmap();
                                    }
                                    DetectResult detectResultI = imageDetectPipelineUseCase$detect$2.this$0.i(detectResult10, dofBitmap, detectResult9 == null ? z2 : z);
                                    DetectRequest detectRequest4 = detectRequest2;
                                    ImageDetectPipelineUseCase imageDetectPipelineUseCase = imageDetectPipelineUseCase$detect$2.this$0;
                                    Proto.DeviceInfo deviceInfo = imageDetectPipelineUseCase$detect$2.$request.getDeviceInfo();
                                    RectF timeRect = imageDetectPipelineUseCase$detect$2.$request.getTimeRect();
                                    imageDetectPipelineUseCase$detect$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    imageDetectPipelineUseCase$detect$2.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                                    imageDetectPipelineUseCase$detect$2.L$2 = SpillingKt.nullOutSpilledVariable(bitmap);
                                    imageDetectPipelineUseCase$detect$2.L$3 = SpillingKt.nullOutSpilledVariable(detectResult2);
                                    imageDetectPipelineUseCase$detect$2.L$4 = SpillingKt.nullOutSpilledVariable(detectRequest4);
                                    imageDetectPipelineUseCase$detect$2.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                    imageDetectPipelineUseCase$detect$2.L$6 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                                    imageDetectPipelineUseCase$detect$2.L$7 = maskOpaqueBounds2;
                                    imageDetectPipelineUseCase$detect$2.L$8 = SpillingKt.nullOutSpilledVariable(detectResult9);
                                    imageDetectPipelineUseCase$detect$2.L$9 = SpillingKt.nullOutSpilledVariable(detectResultI);
                                    imageDetectPipelineUseCase$detect$2.L$10 = dofBitmap;
                                    imageDetectPipelineUseCase$detect$2.label = 9;
                                    imageDetectPipelineUseCase$detect$24 = imageDetectPipelineUseCase$detect$2;
                                    Bitmap bitmap6 = dofBitmap;
                                    objK2 = imageDetectPipelineUseCase.k(bitmap6, detectResultI, deviceInfo, maskOpaqueBounds2, timeRect, imageDetectPipelineUseCase$detect$24);
                                    if (objK2 != coroutine_suspended) {
                                        bitmap4 = bitmap6;
                                        maskOpaqueBounds3 = maskOpaqueBounds2;
                                        Pair pair = (Pair) objK2;
                                        detectResultB = (DetectResult) pair.getFirst();
                                        maskFilePath = detectResultB.getMaskFilePath();
                                        if (maskFilePath != null && !StringsKt.isBlank(maskFilePath) && !Intrinsics.areEqual(detectResultB.getTemplateItem().getDofMaskPath(), maskFilePath)) {
                                            detectResultB = DetectResult.b(detectResultB, null, null, null, TemplateImageItem.copy$default(detectResultB.getTemplateItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, maskFilePath, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -8193, 3, null), null, null, null, 0, 0, null, null, null, 4087, null);
                                        }
                                        detectResult11 = detectResultB;
                                        if (bitmap4 == null && detectResult11.getTemplateItem().getDofBitmap() == null) {
                                            Bitmap bitmap7 = bitmap4;
                                            detectResultB2 = DetectResult.b(detectResult11, null, null, null, TemplateImageItem.copy$default(detectResult11.getTemplateItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, bitmap7, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -32769, 3, null), null, null, null, 0, 0, null, null, bitmap7, 2039, null);
                                        } else {
                                            detectResultB2 = detectResult11;
                                        }
                                        imageDetectPipelineUseCase$detect$24.this$0.p(imageDetectPipelineUseCase$detect$24.$request, maskOpaqueBounds3, detectResultB2);
                                        return new ImageDetectPipelineResult(detectResultB2, maskOpaqueBounds3, (SmartTransform) pair.getSecond());
                                    }
                                }
                            }
                        } else {
                            CoroutineDispatcher io3 = Dispatchers.getIO();
                            Ref.ObjectRef objectRef6 = objectRef;
                            ImageDetectPipelineUseCase$detect$2$local$1 imageDetectPipelineUseCase$detect$2$local$1 = new ImageDetectPipelineUseCase$detect$2$local$1(imageDetectPipelineUseCase$detect$24.this$0, imageDetectPipelineUseCase$detect$24.$request, objectRef6, bitmap5, null);
                            bitmap2 = bitmap5;
                            imageDetectPipelineUseCase$detect$24.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            imageDetectPipelineUseCase$detect$24.L$1 = objectRef6;
                            imageDetectPipelineUseCase$detect$24.L$2 = SpillingKt.nullOutSpilledVariable(bitmap2);
                            imageDetectPipelineUseCase$detect$24.L$3 = SpillingKt.nullOutSpilledVariable(detectResult);
                            imageDetectPipelineUseCase$detect$24.label = 3;
                            objWithContext = BuildersKt.withContext(io3, imageDetectPipelineUseCase$detect$2$local$1, imageDetectPipelineUseCase$detect$24);
                            if (objWithContext != coroutine_suspended) {
                                objectRef3 = objectRef6;
                                detectResult3 = (DetectResult) objWithContext;
                                if (detectResult3 == null) {
                                    CoroutineDispatcher io4 = Dispatchers.getIO();
                                    ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2 imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2 = new ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2(imageDetectPipelineUseCase$detect$24.this$0, objectRef3, null);
                                    imageDetectPipelineUseCase$detect$24.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    imageDetectPipelineUseCase$detect$24.L$1 = objectRef3;
                                    imageDetectPipelineUseCase$detect$24.L$2 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                    imageDetectPipelineUseCase$detect$24.L$3 = SpillingKt.nullOutSpilledVariable(detectResult);
                                    imageDetectPipelineUseCase$detect$24.L$4 = detectResult3;
                                    imageDetectPipelineUseCase$detect$24.label = 4;
                                    objWithContext4 = BuildersKt.withContext(io4, imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2, imageDetectPipelineUseCase$detect$24);
                                    if (objWithContext4 != coroutine_suspended) {
                                        detectResult5 = detectResult3;
                                        objectRef4 = objectRef3;
                                        bitmap3 = bitmap2;
                                        detectResult6 = detectResult;
                                        maskOpaqueBounds = (MaskOpaqueBounds) objWithContext4;
                                        int i = (!detectResult5.getTemplateItem().isSupportDofByMask() && imageDetectPipelineUseCase$detect$24.this$0.o(detectResult5.getDofBitmap()) && unb.b(detectResult5)) ? 1 : z;
                                        DetectResult detectResultB3 = DetectResult.b(detectResult5, i == 0 ? Boxing.boxBoolean(true) : null, null, null, null, null, null, null, 0, 0, null, null, null, 4088, null);
                                        detectResult7 = detectResult5;
                                        ImageDetectPipelineUseCase imageDetectPipelineUseCase2 = imageDetectPipelineUseCase$detect$24.this$0;
                                        Bitmap dofBitmap2 = detectResultB3.getDofBitmap();
                                        Proto.DeviceInfo deviceInfo2 = imageDetectPipelineUseCase$detect$24.$request.getDeviceInfo();
                                        RectF timeRect2 = imageDetectPipelineUseCase$detect$24.$request.getTimeRect();
                                        imageDetectPipelineUseCase$detect$24.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        imageDetectPipelineUseCase$detect$24.L$1 = objectRef4;
                                        imageDetectPipelineUseCase$detect$24.L$2 = SpillingKt.nullOutSpilledVariable(bitmap3);
                                        imageDetectPipelineUseCase$detect$24.L$3 = SpillingKt.nullOutSpilledVariable(detectResult6);
                                        imageDetectPipelineUseCase$detect$24.L$4 = detectResult7;
                                        imageDetectPipelineUseCase$detect$24.L$5 = maskOpaqueBounds;
                                        imageDetectPipelineUseCase$detect$24.L$6 = detectResultB3;
                                        imageDetectPipelineUseCase$detect$24.I$0 = i;
                                        imageDetectPipelineUseCase$detect$24.label = 5;
                                        detectResult8 = detectResultB3;
                                        objK = imageDetectPipelineUseCase2.k(dofBitmap2, detectResult8, deviceInfo2, maskOpaqueBounds, timeRect2, imageDetectPipelineUseCase$detect$24);
                                        imageDetectPipelineUseCase$detect$23 = imageDetectPipelineUseCase$detect$24;
                                        if (objK != coroutine_suspended) {
                                            objectRef5 = objectRef4;
                                            Pair pair2 = (Pair) objK;
                                            yr6 yr6Var2 = yr6.a;
                                            yr6Var2.d("ImageDetectPipelineUseCase", "capability widgetId=" + ((TemplateImageItem) objectRef5.element).getWidgetId() + " reason=localDofFallback contourReady=" + unb.b(detectResult7) + " supportsDof=" + detectResult8.getSupportsDof() + " dof=" + yr6Var2.a(detectResult7.getDofBitmap()) + " mask=" + detectResult7.getMaskFilePath());
                                            imageDetectPipelineUseCase$detect$23.this$0.p(imageDetectPipelineUseCase$detect$23.$request, maskOpaqueBounds, (DetectResult) pair2.getFirst());
                                            return new ImageDetectPipelineResult((DetectResult) pair2.getFirst(), maskOpaqueBounds, (SmartTransform) pair2.getSecond());
                                        }
                                    }
                                } else {
                                    imageDetectPipelineUseCase$detect$22 = imageDetectPipelineUseCase$detect$24;
                                    yr6.a.d("ImageDetectPipelineUseCase", "capability widgetId=" + ((TemplateImageItem) objectRef3.element).getWidgetId() + " reason=deviceUnsupported supportsDof=null supportsCutout=null supportsStroke=null");
                                    DetectResult detectResult12 = new DetectResult(null, null, null, TemplateImageItem.copy$default((TemplateImageItem) objectRef3.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null), null, null, null, 0, 0, null, null, null, 4080, null);
                                    CoroutineDispatcher io5 = Dispatchers.getIO();
                                    ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$3 imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$3 = new ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$3(imageDetectPipelineUseCase$detect$22.this$0, objectRef3, null);
                                    imageDetectPipelineUseCase$detect$22.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    imageDetectPipelineUseCase$detect$22.L$1 = objectRef3;
                                    imageDetectPipelineUseCase$detect$22.L$2 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                    imageDetectPipelineUseCase$detect$22.L$3 = SpillingKt.nullOutSpilledVariable(detectResult);
                                    imageDetectPipelineUseCase$detect$22.L$4 = SpillingKt.nullOutSpilledVariable(detectResult3);
                                    imageDetectPipelineUseCase$detect$22.L$5 = detectResult12;
                                    imageDetectPipelineUseCase$detect$22.label = 6;
                                    objWithContext3 = BuildersKt.withContext(io5, imageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$3, imageDetectPipelineUseCase$detect$22);
                                    if (objWithContext3 != coroutine_suspended) {
                                        detectResult4 = detectResult12;
                                        MaskOpaqueBounds maskOpaqueBounds5 = (MaskOpaqueBounds) objWithContext3;
                                        Pair pairJ = !((TemplateImageItem) objectRef3.element).getHasContentTransform() ? TuplesKt.to(detectResult4, null) : imageDetectPipelineUseCase$detect$22.this$0.j(detectResult4, imageDetectPipelineUseCase$detect$22.$request.getDeviceInfo().getScreenWidth(), imageDetectPipelineUseCase$detect$22.$request.getDeviceInfo().getScreenHeight(), maskOpaqueBounds5, "deviceUnsupported");
                                        return new ImageDetectPipelineResult((DetectResult) pairJ.component1(), maskOpaqueBounds5, (SmartTransform) pairJ.component2());
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                ImageContourRepository imageContourRepository = imageDetectPipelineUseCase$detect$24.this$0.contourRepository;
                DetectRequest detectRequestB2 = DetectRequest.b(imageDetectPipelineUseCase$detect$24.$request, (TemplateImageItem) objectRef.element, false, null, null, null, null, null, 126, null);
                imageDetectPipelineUseCase$detect$24.L$0 = coroutineScope;
                imageDetectPipelineUseCase$detect$24.L$1 = objectRef;
                imageDetectPipelineUseCase$detect$24.L$2 = origin;
                imageDetectPipelineUseCase$detect$24.label = 1;
                objQ = imageContourRepository.q(detectRequestB2, origin, imageDetectPipelineUseCase$detect$24);
                break;
                break;
            case 1:
                Bitmap bitmap8 = (Bitmap) imageDetectPipelineUseCase$detect$24.L$2;
                objectRef = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                origin = bitmap8;
                z = false;
                objQ = obj;
                detectResult = (DetectResult) objQ;
                Bitmap bitmap52 = origin;
                if (detectResult == null) {
                }
                return coroutine_suspended;
            case 2:
                detectResult = (DetectResult) imageDetectPipelineUseCase$detect$24.L$3;
                Ref.ObjectRef objectRef7 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef7;
                objWithContext2 = obj;
                MaskOpaqueBounds maskOpaqueBounds6 = (MaskOpaqueBounds) objWithContext2;
                return new ImageDetectPipelineResult(detectResult, maskOpaqueBounds6, ((TemplateImageItem) objectRef.element).isCoop() ? zj8.b(detectResult, imageDetectPipelineUseCase$detect$24.$request.getDeviceInfo().getScreenWidth(), imageDetectPipelineUseCase$detect$24.$request.getDeviceInfo().getScreenHeight(), maskOpaqueBounds6) : null);
            case 3:
                detectResult = (DetectResult) imageDetectPipelineUseCase$detect$24.L$3;
                Bitmap bitmap9 = (Bitmap) imageDetectPipelineUseCase$detect$24.L$2;
                objectRef3 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                bitmap2 = bitmap9;
                z = false;
                objWithContext = obj;
                detectResult3 = (DetectResult) objWithContext;
                if (detectResult3 == null) {
                }
                return coroutine_suspended;
            case 4:
                DetectResult detectResult13 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$4;
                detectResult6 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$3;
                bitmap3 = (Bitmap) imageDetectPipelineUseCase$detect$24.L$2;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                detectResult5 = detectResult13;
                objectRef4 = objectRef8;
                z = false;
                objWithContext4 = obj;
                maskOpaqueBounds = (MaskOpaqueBounds) objWithContext4;
                if (!detectResult5.getTemplateItem().isSupportDofByMask()) {
                    break;
                }
                DetectResult detectResultB32 = DetectResult.b(detectResult5, i == 0 ? Boxing.boxBoolean(true) : null, null, null, null, null, null, null, 0, 0, null, null, null, 4088, null);
                detectResult7 = detectResult5;
                ImageDetectPipelineUseCase imageDetectPipelineUseCase22 = imageDetectPipelineUseCase$detect$24.this$0;
                Bitmap dofBitmap22 = detectResultB32.getDofBitmap();
                Proto.DeviceInfo deviceInfo22 = imageDetectPipelineUseCase$detect$24.$request.getDeviceInfo();
                RectF timeRect22 = imageDetectPipelineUseCase$detect$24.$request.getTimeRect();
                imageDetectPipelineUseCase$detect$24.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                imageDetectPipelineUseCase$detect$24.L$1 = objectRef4;
                imageDetectPipelineUseCase$detect$24.L$2 = SpillingKt.nullOutSpilledVariable(bitmap3);
                imageDetectPipelineUseCase$detect$24.L$3 = SpillingKt.nullOutSpilledVariable(detectResult6);
                imageDetectPipelineUseCase$detect$24.L$4 = detectResult7;
                imageDetectPipelineUseCase$detect$24.L$5 = maskOpaqueBounds;
                imageDetectPipelineUseCase$detect$24.L$6 = detectResultB32;
                imageDetectPipelineUseCase$detect$24.I$0 = i;
                imageDetectPipelineUseCase$detect$24.label = 5;
                detectResult8 = detectResultB32;
                objK = imageDetectPipelineUseCase22.k(dofBitmap22, detectResult8, deviceInfo22, maskOpaqueBounds, timeRect22, imageDetectPipelineUseCase$detect$24);
                imageDetectPipelineUseCase$detect$23 = imageDetectPipelineUseCase$detect$24;
                if (objK != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                DetectResult detectResult14 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$6;
                MaskOpaqueBounds maskOpaqueBounds7 = (MaskOpaqueBounds) imageDetectPipelineUseCase$detect$24.L$5;
                DetectResult detectResult15 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$4;
                objectRef5 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                maskOpaqueBounds = maskOpaqueBounds7;
                detectResult7 = detectResult15;
                imageDetectPipelineUseCase$detect$23 = imageDetectPipelineUseCase$detect$24;
                detectResult8 = detectResult14;
                objK = obj;
                Pair pair22 = (Pair) objK;
                yr6 yr6Var22 = yr6.a;
                yr6Var22.d("ImageDetectPipelineUseCase", "capability widgetId=" + ((TemplateImageItem) objectRef5.element).getWidgetId() + " reason=localDofFallback contourReady=" + unb.b(detectResult7) + " supportsDof=" + detectResult8.getSupportsDof() + " dof=" + yr6Var22.a(detectResult7.getDofBitmap()) + " mask=" + detectResult7.getMaskFilePath());
                imageDetectPipelineUseCase$detect$23.this$0.p(imageDetectPipelineUseCase$detect$23.$request, maskOpaqueBounds, (DetectResult) pair22.getFirst());
                return new ImageDetectPipelineResult((DetectResult) pair22.getFirst(), maskOpaqueBounds, (SmartTransform) pair22.getSecond());
            case 6:
                DetectResult detectResult16 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$5;
                Ref.ObjectRef objectRef9 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                detectResult4 = detectResult16;
                objectRef3 = objectRef9;
                imageDetectPipelineUseCase$detect$22 = imageDetectPipelineUseCase$detect$24;
                objWithContext3 = obj;
                MaskOpaqueBounds maskOpaqueBounds52 = (MaskOpaqueBounds) objWithContext3;
                if (!((TemplateImageItem) objectRef3.element).getHasContentTransform()) {
                }
                return new ImageDetectPipelineResult((DetectResult) pairJ.component1(), maskOpaqueBounds52, (SmartTransform) pairJ.component2());
            case 7:
                Deferred deferred = (Deferred) imageDetectPipelineUseCase$detect$24.L$6;
                Deferred deferred2 = (Deferred) imageDetectPipelineUseCase$detect$24.L$5;
                DetectRequest detectRequest5 = (DetectRequest) imageDetectPipelineUseCase$detect$24.L$4;
                DetectResult detectResult17 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$3;
                Bitmap bitmap10 = (Bitmap) imageDetectPipelineUseCase$detect$24.L$2;
                Ref.ObjectRef objectRef10 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                deferredAsync$default = deferred2;
                imageDetectPipelineUseCase$detect$2 = imageDetectPipelineUseCase$detect$24;
                objectRef2 = objectRef10;
                boolBoxBoolean = null;
                z = false;
                z2 = true;
                deferredAsync$default2 = deferred;
                bitmap = bitmap10;
                detectResult2 = detectResult17;
                detectRequest = detectRequest5;
                objAwait = obj;
                MaskOpaqueBounds maskOpaqueBounds42 = (MaskOpaqueBounds) objAwait;
                imageDetectPipelineUseCase$detect$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                imageDetectPipelineUseCase$detect$2.L$1 = objectRef2;
                imageDetectPipelineUseCase$detect$2.L$2 = bitmap;
                imageDetectPipelineUseCase$detect$2.L$3 = SpillingKt.nullOutSpilledVariable(detectResult2);
                imageDetectPipelineUseCase$detect$2.L$4 = SpillingKt.nullOutSpilledVariable(detectRequest);
                imageDetectPipelineUseCase$detect$2.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                imageDetectPipelineUseCase$detect$2.L$6 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                imageDetectPipelineUseCase$detect$2.L$7 = maskOpaqueBounds42;
                imageDetectPipelineUseCase$detect$2.label = 8;
                objAwait2 = deferredAsync$default2.await(imageDetectPipelineUseCase$detect$2);
                if (objAwait2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                MaskOpaqueBounds maskOpaqueBounds8 = (MaskOpaqueBounds) imageDetectPipelineUseCase$detect$24.L$7;
                deferredAsync$default2 = (Deferred) imageDetectPipelineUseCase$detect$24.L$6;
                Deferred deferred3 = (Deferred) imageDetectPipelineUseCase$detect$24.L$5;
                DetectRequest detectRequest6 = (DetectRequest) imageDetectPipelineUseCase$detect$24.L$4;
                detectResult2 = (DetectResult) imageDetectPipelineUseCase$detect$24.L$3;
                bitmap = (Bitmap) imageDetectPipelineUseCase$detect$24.L$2;
                Ref.ObjectRef objectRef11 = (Ref.ObjectRef) imageDetectPipelineUseCase$detect$24.L$1;
                ResultKt.throwOnFailure(obj);
                maskOpaqueBounds2 = maskOpaqueBounds8;
                detectRequest2 = detectRequest6;
                deferredAsync$default = deferred3;
                objectRef2 = objectRef11;
                boolBoxBoolean = null;
                z = false;
                z2 = true;
                objAwait2 = obj;
                imageDetectPipelineUseCase$detect$2 = imageDetectPipelineUseCase$detect$24;
                detectResult9 = (DetectResult) objAwait2;
                if (detectResult9 == null) {
                }
                dofBitmap = detectResult10.getDofBitmap();
                if (dofBitmap == null) {
                }
                DetectResult detectResultI2 = imageDetectPipelineUseCase$detect$2.this$0.i(detectResult10, dofBitmap, detectResult9 == null ? z2 : z);
                DetectRequest detectRequest42 = detectRequest2;
                ImageDetectPipelineUseCase imageDetectPipelineUseCase3 = imageDetectPipelineUseCase$detect$2.this$0;
                Proto.DeviceInfo deviceInfo3 = imageDetectPipelineUseCase$detect$2.$request.getDeviceInfo();
                RectF timeRect3 = imageDetectPipelineUseCase$detect$2.$request.getTimeRect();
                imageDetectPipelineUseCase$detect$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                imageDetectPipelineUseCase$detect$2.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                imageDetectPipelineUseCase$detect$2.L$2 = SpillingKt.nullOutSpilledVariable(bitmap);
                imageDetectPipelineUseCase$detect$2.L$3 = SpillingKt.nullOutSpilledVariable(detectResult2);
                imageDetectPipelineUseCase$detect$2.L$4 = SpillingKt.nullOutSpilledVariable(detectRequest42);
                imageDetectPipelineUseCase$detect$2.L$5 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                imageDetectPipelineUseCase$detect$2.L$6 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                imageDetectPipelineUseCase$detect$2.L$7 = maskOpaqueBounds2;
                imageDetectPipelineUseCase$detect$2.L$8 = SpillingKt.nullOutSpilledVariable(detectResult9);
                imageDetectPipelineUseCase$detect$2.L$9 = SpillingKt.nullOutSpilledVariable(detectResultI2);
                imageDetectPipelineUseCase$detect$2.L$10 = dofBitmap;
                imageDetectPipelineUseCase$detect$2.label = 9;
                imageDetectPipelineUseCase$detect$24 = imageDetectPipelineUseCase$detect$2;
                Bitmap bitmap62 = dofBitmap;
                objK2 = imageDetectPipelineUseCase3.k(bitmap62, detectResultI2, deviceInfo3, maskOpaqueBounds2, timeRect3, imageDetectPipelineUseCase$detect$24);
                if (objK2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 9:
                Bitmap bitmap11 = (Bitmap) imageDetectPipelineUseCase$detect$24.L$10;
                maskOpaqueBounds3 = (MaskOpaqueBounds) imageDetectPipelineUseCase$detect$24.L$7;
                ResultKt.throwOnFailure(obj);
                bitmap4 = bitmap11;
                objK2 = obj;
                Pair pair3 = (Pair) objK2;
                detectResultB = (DetectResult) pair3.getFirst();
                maskFilePath = detectResultB.getMaskFilePath();
                if (maskFilePath != null) {
                    detectResultB = DetectResult.b(detectResultB, null, null, null, TemplateImageItem.copy$default(detectResultB.getTemplateItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, maskFilePath, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -8193, 3, null), null, null, null, 0, 0, null, null, null, 4087, null);
                    break;
                }
                detectResult11 = detectResultB;
                if (bitmap4 == null) {
                    detectResultB2 = detectResult11;
                    break;
                }
                imageDetectPipelineUseCase$detect$24.this$0.p(imageDetectPipelineUseCase$detect$24.$request, maskOpaqueBounds3, detectResultB2);
                return new ImageDetectPipelineResult(detectResultB2, maskOpaqueBounds3, (SmartTransform) pair3.getSecond());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageDetectPipelineResult> continuation) {
        return ((ImageDetectPipelineUseCase$detect$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

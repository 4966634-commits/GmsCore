package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.strategy.LegacySmartLayoutStrategy;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.ImageDetectPipelineResult;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.a0a;
import com.oplus.aiunit.vision.chj;
import com.oplus.aiunit.vision.fhj;
import com.oplus.aiunit.vision.ghj;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.yj8;
import com.oplus.aiunit.vision.yr6;
import com.oplus.aiunit.vision.zj8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 D2\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b\u001f\u0010 JG\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020$2\b\u0010.\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b/\u00100R\u001c\u00105\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006E"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ap5;", "request", "Lcom/oplus/aiunit/vision/o0a;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/ap5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "q", "Landroid/graphics/Bitmap;", "bitmap", "", "o", "(Landroid/graphics/Bitmap;)Z", "Lcom/oplus/aiunit/vision/bp5;", ResourcesUtil.ResourceType.RAW, "dofBitmap", "hadMatting", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/bp5;Landroid/graphics/Bitmap;Z)Lcom/oplus/aiunit/vision/bp5;", "result", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Landroid/graphics/RectF;", "timeRect", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/phj;", "k", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/bp5;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/oplus/aiunit/vision/v9b;Landroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "screenW", "screenH", "", "reason", "j", "(Lcom/oplus/aiunit/vision/bp5;IILcom/oplus/aiunit/vision/v9b;Ljava/lang/String;)Lkotlin/Pair;", "maskBounds", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/ap5;Lcom/oplus/aiunit/vision/v9b;Lcom/oplus/aiunit/vision/bp5;)V", "bounds", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/v9b;)Ljava/lang/String;", "rect", "n", "(Landroid/graphics/RectF;)Ljava/lang/String;", "Landroid/app/Application;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Application;", zzfjs.zzaA, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository;", "contourRepository", "Lcom/oplus/aiunit/vision/a0a;", "c", "Lcom/oplus/aiunit/vision/a0a;", "bgMaskRepository", "Lcom/oplus/aiunit/vision/fhj;", "d", "Lcom/oplus/aiunit/vision/fhj;", "legacySmartLayoutStrategy", "e", "groupSmartLayoutStrategy", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageDetectPipelineUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDetectPipelineUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,567:1\n1#2:568\n1573#3:569\n1604#3,4:570\n*S KotlinDebug\n*F\n+ 1 ImageDetectPipelineUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase\n*L\n534#1:569\n534#1:570,4\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageDetectPipelineUseCase {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final Application app;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ImageContourRepository contourRepository;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a0a bgMaskRepository;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final fhj legacySmartLayoutStrategy;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final fhj groupSmartLayoutStrategy;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageDetectPipelineUseCase() {
        Application app = jf8.b();
        this.app = app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.contourRepository = new ImageContourRepository(app);
        this.bgMaskRepository = new a0a();
        this.legacySmartLayoutStrategy = new LegacySmartLayoutStrategy(null, 1, 0 == true ? 1 : 0);
        this.groupSmartLayoutStrategy = new yj8();
    }

    public final DetectResult i(DetectResult raw, Bitmap dofBitmap, boolean hadMatting) {
        Boolean bool;
        String widgetId = raw.getTemplateItem().getWidgetId();
        boolean z = raw.getTemplateItem().getBgMask() != null;
        String str = !z ? "noBgMask" : null;
        String str2 = !hadMatting ? "noSubject" : !o(dofBitmap) ? "dofBitmap null or invalid" : !unb.b(raw) ? "contour invalid" : null;
        boolean zIsCoop = raw.getTemplateItem().isCoop();
        if (str2 != null) {
            DetectResult detectResultB = DetectResult.b(raw, raw.getTemplateItem().isSupportDofByMask() ? raw.getSupportsDof() : null, (zIsCoop || !z) ? null : Boolean.FALSE, Boolean.FALSE, zIsCoop ? raw.getTemplateItem() : TemplateImageItem.copy$default(raw.getTemplateItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -5, 3, null), null, null, null, 0, 0, null, null, null, 4080, null);
            yr6 yr6Var = yr6.a;
            if (str == null) {
                str = "n/a";
            }
            yr6Var.f("ImageDetectPipelineUseCase", "capability widgetId=" + widgetId + " reason=" + str2 + " cutoutReason=" + str + " isCoop=" + zIsCoop + " supportsDof=" + detectResultB.getSupportsDof() + " supportsCutout=" + detectResultB.getSupportsCutout() + " supportsStroke=" + detectResultB.getSupportsStroke());
            return detectResultB;
        }
        if (zIsCoop || !z) {
            bool = null;
        } else {
            Boolean supportsCutout = raw.getSupportsCutout();
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(supportsCutout, bool2)) {
                bool2 = Boolean.FALSE;
            }
            bool = bool2;
        }
        DetectResult detectResultB2 = DetectResult.b(raw, raw.getTemplateItem().isSupportDofByMask() ? raw.getSupportsDof() : null, bool, Boolean.TRUE, null, null, null, null, 0, 0, null, null, null, 4088, null);
        yr6 yr6Var2 = yr6.a;
        if (str == null) {
            str = "n/a";
        }
        yr6Var2.d("ImageDetectPipelineUseCase", "capability widgetId=" + widgetId + " reason=ok cutoutReason=" + str + " isCoop=" + zIsCoop + " supportsDof=" + detectResultB2.getSupportsDof() + " supportsCutout=" + detectResultB2.getSupportsCutout() + " supportsStroke=" + detectResultB2.getSupportsStroke() + " hasBgMask=" + z);
        return detectResultB2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<DetectResult, SmartTransform> j(DetectResult result, int screenW, int screenH, MaskOpaqueBounds bgMaskOpaqueBounds, String reason) {
        TemplateImageItem templateItem = result.getTemplateItem();
        Bitmap origin = templateItem.getOrigin();
        if (origin == null || origin.isRecycled()) {
            origin = null;
        }
        Bitmap dofBitmap = templateItem.getDofBitmap();
        if (dofBitmap == null) {
            dofBitmap = result.getDofBitmap();
            if (dofBitmap == null || dofBitmap.isRecycled()) {
                dofBitmap = null;
            }
        } else {
            if (dofBitmap.isRecycled()) {
                dofBitmap = null;
            }
            if (dofBitmap == null) {
            }
        }
        int height = 0;
        int width = (origin == null || origin.getWidth() <= 0) ? (dofBitmap == null || dofBitmap.getWidth() <= 0) ? 0 : dofBitmap.getWidth() : origin.getWidth();
        if (origin != null && origin.getHeight() > 0) {
            height = origin.getHeight();
        } else if (dofBitmap != null && dofBitmap.getHeight() > 0) {
            height = dofBitmap.getHeight();
        }
        if (width <= 0 || height <= 0 || screenW <= 0 || screenH <= 0) {
            yr6.a.f("ImageDetectPipelineUseCase", "smartLayout fitCenter abort widgetId=" + templateItem.getWidgetId() + " reason=" + reason + " img=" + width + "x" + height + " screen=" + screenW + "x" + screenH);
            return TuplesKt.to(result, null);
        }
        RectF rectFD = chj.d(bgMaskOpaqueBounds, screenW, screenH);
        SmartTransform smartTransformB = chj.b(width, height, rectFD);
        if (smartTransformB == null) {
            yr6.a.f("ImageDetectPipelineUseCase", "smartLayout fitCenter compute fail widgetId=" + templateItem.getWidgetId() + " reason=" + reason + " limit=" + rectFD);
            return TuplesKt.to(result, null);
        }
        yr6.a.d("ImageDetectPipelineUseCase", "smartLayout fitCenter widgetId=" + templateItem.getWidgetId() + " reason=" + reason + " img=" + width + "x" + height + " limit=(" + rectFD.left + Consistents.CONTACT_DOS + rectFD.top + Consistents.CONTACT_DOS + rectFD.right + Consistents.CONTACT_DOS + rectFD.bottom + ") scale=" + smartTransformB.getScale() + " txTy=(" + smartTransformB.getOffsetX() + Consistents.CONTACT_DOS + smartTransformB.getOffsetY() + ")");
        return TuplesKt.to(ghj.b(result, smartTransformB, screenW, screenH, templateItem.isCoop() ? Boolean.TRUE : null, null, 32, null), smartTransformB);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Bitmap bitmap, DetectResult detectResult, Proto.DeviceInfo deviceInfo, MaskOpaqueBounds maskOpaqueBounds, RectF rectF, Continuation<? super Pair<DetectResult, SmartTransform>> continuation) {
        ImageDetectPipelineUseCase$applySmartLayoutIfNeeded$1 imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1;
        TemplateImageItem templateImageItem;
        Bitmap bitmap2;
        ImageDetectPipelineUseCase imageDetectPipelineUseCase;
        String str;
        String str2;
        String str3;
        RectF rectF2;
        Bitmap bitmap3;
        int i;
        String str4;
        int i2;
        DetectResult detectResult2;
        MaskOpaqueBounds maskOpaqueBounds2;
        if (continuation instanceof ImageDetectPipelineUseCase$applySmartLayoutIfNeeded$1) {
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1 = (ImageDetectPipelineUseCase$applySmartLayoutIfNeeded$1) continuation;
            int i3 = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1.label = i3 - Integer.MIN_VALUE;
            } else {
                imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1 = new ImageDetectPipelineUseCase$applySmartLayoutIfNeeded$1(this, continuation);
            }
        }
        ImageDetectPipelineUseCase$applySmartLayoutIfNeeded$1 imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12 = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$1;
        Object obj = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateImageItem templateItem = detectResult.getTemplateItem();
            String widgetId = templateItem.getWidgetId();
            if (bitmap == null || !o(bitmap)) {
                templateImageItem = templateItem;
                bitmap2 = null;
            } else {
                templateImageItem = templateItem;
                bitmap2 = bitmap;
            }
            int screenWidth = deviceInfo.getScreenWidth();
            int screenHeight = deviceInfo.getScreenHeight();
            yr6 yr6Var = yr6.a;
            TemplateImageItem templateImageItem2 = templateImageItem;
            yr6Var.d("ImageDetectPipelineUseCase", "smartLayout enter widgetId=" + widgetId + " userImageReplaced=" + templateImageItem.getUserImageReplaced() + " contentScale=" + templateImageItem.getContentScale() + " contentTxTy=(" + templateImageItem2.getContentTranslateX() + Consistents.CONTACT_DOS + templateImageItem2.getContentTranslateY() + ") hasContour=" + unb.b(detectResult) + " supportsDof=" + detectResult.getSupportsDof() + " bgMask=" + m(maskOpaqueBounds) + " timeRect=" + n(rectF));
            String str5 = bitmap2 == null ? "dofBitmap null" : !unb.b(detectResult) ? "contour invalid" : templateImageItem2.getHasContentTransform() ? "already has transform" : null;
            if (str5 != null) {
                yr6Var.f("ImageDetectPipelineUseCase", "smartLayout skip widgetId=" + widgetId + " reason=" + str5 + " dof=" + yr6Var.a(bitmap2) + " bgMask=" + m(maskOpaqueBounds) + " timeRect=" + n(rectF));
                if (templateImageItem2.getHasContentTransform() || !templateImageItem2.getUserImageReplaced()) {
                    return TuplesKt.to(detectResult, (templateImageItem2.isCoop() && templateImageItem2.getHasContentTransform()) ? zj8.b(detectResult, screenWidth, screenHeight, maskOpaqueBounds) : null);
                }
                if (Intrinsics.areEqual(str5, "contour invalid")) {
                    str5 = "contour invalid → CenterCrop end";
                }
                return j(detectResult, screenWidth, screenHeight, maskOpaqueBounds, str5);
            }
            imageDetectPipelineUseCase = this;
            str = " dof=";
            str2 = "smartLayout skip widgetId=";
            fhj fhjVar = templateImageItem2.isCoop() ? imageDetectPipelineUseCase.groupSmartLayoutStrategy : imageDetectPipelineUseCase.legacySmartLayoutStrategy;
            String str6 = str5;
            String str7 = templateImageItem2.isCoop() ? ImageElement.CONTENT_TYPE_COOP : "legacy";
            fhj fhjVar2 = fhjVar;
            StringBuilder sb = new StringBuilder();
            str3 = Consistents.CONTACT_DOS;
            sb.append("smartLayout strategy=");
            sb.append(str7);
            sb.append(" widgetId=");
            sb.append(widgetId);
            yr6Var.d("ImageDetectPipelineUseCase", sb.toString());
            Intrinsics.checkNotNull(bitmap2);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$1 = detectResult;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$2 = SpillingKt.nullOutSpilledVariable(deviceInfo);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$3 = maskOpaqueBounds;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$4 = rectF;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$6 = widgetId;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$7 = bitmap2;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$8 = SpillingKt.nullOutSpilledVariable(str6);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$9 = SpillingKt.nullOutSpilledVariable(fhjVar2);
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.I$0 = screenWidth;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.I$1 = screenHeight;
            imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.label = 1;
            Object objA = fhjVar2.a(bitmap2, detectResult, screenWidth, screenHeight, maskOpaqueBounds, rectF, imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            rectF2 = rectF;
            bitmap3 = bitmap2;
            i = screenHeight;
            str4 = widgetId;
            i2 = screenWidth;
            detectResult2 = detectResult;
            obj = objA;
            maskOpaqueBounds2 = maskOpaqueBounds;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.I$1;
            i2 = imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.I$0;
            bitmap3 = (Bitmap) imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$7;
            str4 = (String) imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$6;
            rectF2 = (RectF) imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$4;
            MaskOpaqueBounds maskOpaqueBounds3 = (MaskOpaqueBounds) imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$3;
            detectResult2 = (DetectResult) imageDetectPipelineUseCase$applySmartLayoutIfNeeded$12.L$1;
            ResultKt.throwOnFailure(obj);
            imageDetectPipelineUseCase = this;
            maskOpaqueBounds2 = maskOpaqueBounds3;
            str = " dof=";
            str2 = "smartLayout skip widgetId=";
            str3 = Consistents.CONTACT_DOS;
        }
        Pair pair = (Pair) obj;
        DetectResult detectResult3 = (DetectResult) pair.component1();
        SmartTransform smartTransform = (SmartTransform) pair.component2();
        if (smartTransform == null) {
            yr6.a.f("ImageDetectPipelineUseCase", str2 + str4 + " reason=compute null bgMask=" + imageDetectPipelineUseCase.m(maskOpaqueBounds2) + " timeRect=" + imageDetectPipelineUseCase.n(rectF2));
            return imageDetectPipelineUseCase.j(detectResult2, i2, i, maskOpaqueBounds2, "compute null");
        }
        yr6 yr6Var2 = yr6.a;
        yr6Var2.d("ImageDetectPipelineUseCase", "smartLayout ok widgetId=" + str4 + " container=" + i2 + "x" + i + str + yr6Var2.a(bitmap3) + " scale=" + smartTransform.getScale() + " transformTxTy=(" + smartTransform.getOffsetX() + str3 + smartTransform.getOffsetY() + ") layout=" + smartTransform.getTimeSide() + " faceQuadrant=" + smartTransform.getFaceQuadrant() + " faceRect=" + smartTransform.getFaceRect() + " displayAreaRect=" + smartTransform.getDisplayAreaRect());
        return TuplesKt.to(detectResult3, smartTransform);
    }

    @Nullable
    public final Object l(@NotNull DetectRequest ap5Var, @NotNull Continuation<? super ImageDetectPipelineResult> continuation) {
        return CoroutineScopeKt.coroutineScope(new ImageDetectPipelineUseCase$detect$2(ap5Var, this, null), continuation);
    }

    public final String m(MaskOpaqueBounds bounds) {
        if (bounds == null) {
            return AbstractJsonLexerKt.NULL;
        }
        RectF rect = bounds.getRect();
        return "mask=" + bounds.getWidth() + "x" + bounds.getHeight() + " opaque=[l=" + ((int) rect.left) + ",t=" + ((int) rect.top) + ",r=" + ((int) rect.right) + ",b=" + ((int) rect.bottom) + "]";
    }

    public final String n(RectF rect) {
        if (rect == null) {
            return AbstractJsonLexerKt.NULL;
        }
        return "rect=[l=" + ((int) rect.left) + ",t=" + ((int) rect.top) + ",r=" + ((int) rect.right) + ",b=" + ((int) rect.bottom) + "] w=" + rect.width() + " h=" + rect.height();
    }

    public final boolean o(Bitmap bitmap) {
        return bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(DetectRequest request, MaskOpaqueBounds maskBounds, DetectResult result) {
        String str;
        if (maskBounds != null) {
            RectF rect = maskBounds.getRect();
            str = "mask=" + maskBounds.getWidth() + "x" + maskBounds.getHeight() + " opaqueRect=[l=" + ((int) rect.left) + ",t=" + ((int) rect.top) + ",r=" + ((int) rect.right) + ",b=" + ((int) rect.bottom) + "]";
            if (str == null) {
                str = "mask=null";
            }
        }
        result.i();
        boolean zB = unb.b(result);
        yr6.a.d("ImageDetectPipelineUseCase", "detect ok widgetId=" + request.getItem().getWidgetId() + " " + str + " contourReady=" + zB + " contourSize=" + result.getImageWidth() + "x" + result.getImageHeight() + " supportsDof=" + result.getSupportsDof() + " supportsCutout=" + result.getSupportsCutout() + " supportsStroke=" + result.getSupportsStroke() + " personSubject=null");
    }

    public final void q() {
        this.contourRepository.j();
    }
}

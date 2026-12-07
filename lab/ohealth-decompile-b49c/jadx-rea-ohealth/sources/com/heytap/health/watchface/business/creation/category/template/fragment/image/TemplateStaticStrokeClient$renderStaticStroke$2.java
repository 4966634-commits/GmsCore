package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ln1;
import com.oplus.gallery.openapi.stroke.ExtContourSubject;
import com.oplus.gallery.openapi.stroke.ExtStaticStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtStrokeParams;
import com.oplus.gallery.openapi.stroke.ExtStrokeResult;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$renderStaticStroke$2", f = "TemplateStaticStrokeClient.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}, m = "invokeSuspend", n = {"$this$withContext", "maskPointsPath", "contourPoints", "$this$withContext", "maskPointsPath", "contourPoints", NotificationCompat.CATEGORY_SERVICE, "styles", "mattedFile", "mattedUri", "subject", "request"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
@SourceDebugExtension({"SMAP\nTemplateStaticStrokeClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$renderStaticStroke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateStaticStrokeClient$renderStaticStroke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult>, Object> {
    final /* synthetic */ Bitmap $mattedBitmap;
    final /* synthetic */ String $mattedImagePath;
    final /* synthetic */ String $outputDirPath;
    final /* synthetic */ int $sourceImageHeight;
    final /* synthetic */ int $sourceImageWidth;
    final /* synthetic */ TemplateStrokeParams $strokeParams;
    final /* synthetic */ String $widgetId;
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
    final /* synthetic */ TemplateStaticStrokeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateStaticStrokeClient$renderStaticStroke$2(TemplateStrokeParams templateStrokeParams, String str, Bitmap bitmap, int i, int i2, String str2, TemplateStaticStrokeClient templateStaticStrokeClient, String str3, Continuation<? super TemplateStaticStrokeClient$renderStaticStroke$2> continuation) {
        super(2, continuation);
        this.$strokeParams = templateStrokeParams;
        this.$widgetId = str;
        this.$mattedBitmap = bitmap;
        this.$sourceImageWidth = i;
        this.$sourceImageHeight = i2;
        this.$outputDirPath = str2;
        this.this$0 = templateStaticStrokeClient;
        this.$mattedImagePath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateStaticStrokeClient$renderStaticStroke$2 templateStaticStrokeClient$renderStaticStroke$2 = new TemplateStaticStrokeClient$renderStaticStroke$2(this.$strokeParams, this.$widgetId, this.$mattedBitmap, this.$sourceImageWidth, this.$sourceImageHeight, this.$outputDirPath, this.this$0, this.$mattedImagePath, continuation);
        templateStaticStrokeClient$renderStaticStroke$2.L$0 = obj;
        return templateStaticStrokeClient$renderStaticStroke$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x02b2, code lost:
    
        if (r1 == r3) goto L59;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<Integer> list;
        String str;
        String str2;
        Object objK;
        String str3;
        List<PointF> list2;
        Object objR;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$strokeParams.getEnabled()) {
                hnp.a("strokePreview", "renderStaticStroke skip: stroke disabled widgetId=" + this.$widgetId);
                return null;
            }
            if (this.$mattedBitmap.isRecycled() || this.$sourceImageWidth <= 0 || this.$sourceImageHeight <= 0) {
                hnp.g("strokePreview", "renderStaticStroke invalid input widgetId=" + this.$widgetId + " recycled=" + this.$mattedBitmap.isRecycled() + " src=" + this.$sourceImageWidth + "x" + this.$sourceImageHeight);
                return null;
            }
            String str4 = this.$outputDirPath;
            String absolutePath = str4 != null ? new File(str4, "template_matting_mask.txt").getAbsolutePath() : null;
            List<PointF> listB = TemplateStaticStrokeClient.INSTANCE.b(absolutePath);
            if (listB.isEmpty()) {
                hnp.g("strokePreview", "renderStaticStroke contour empty path=" + absolutePath + " widgetId=" + this.$widgetId);
                StringBuilder sb = new StringBuilder();
                sb.append("renderStaticStroke contour empty path=");
                sb.append(absolutePath);
                hnp.g("strokePreview", sb.toString());
                return null;
            }
            String str5 = this.$widgetId;
            int style = this.$strokeParams.getStyle();
            float strokeWidth = this.$strokeParams.getStrokeWidth();
            list = null;
            String strM6201toStringV7xB4Y4 = UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(this.$strokeParams.getColor()), 16);
            int size = listB.size();
            int i2 = this.$sourceImageWidth;
            String str6 = absolutePath;
            int i3 = this.$sourceImageHeight;
            str = " widgetId=";
            StringBuilder sb2 = new StringBuilder();
            str2 = "toString(...)";
            sb2.append("renderStaticStroke start widgetId=");
            sb2.append(str5);
            sb2.append(" style=");
            sb2.append(style);
            sb2.append(" width=");
            sb2.append(strokeWidth);
            sb2.append(" color=#");
            sb2.append(strM6201toStringV7xB4Y4);
            sb2.append(" contourN=");
            sb2.append(size);
            sb2.append(" src=");
            sb2.append(i2);
            sb2.append("x");
            sb2.append(i3);
            hnp.d("strokePreview", sb2.toString());
            TemplateStaticStrokeClient templateStaticStrokeClient = this.this$0;
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            this.L$2 = listB;
            this.label = 1;
            objK = templateStaticStrokeClient.k(this);
            if (objK != coroutine_suspended) {
                str3 = str6;
                list2 = listB;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                objR = obj;
                str = " widgetId=";
                list = null;
                ExtStrokeResult extStrokeResult = (ExtStrokeResult) objR;
                if (extStrokeResult == null) {
                    return list;
                }
                String outputImageUri = extStrokeResult.getOutputImageUri();
                if (outputImageUri != null && !StringsKt.isBlank(outputImageUri)) {
                    Bitmap bitmapB = ln1.b(outputImageUri);
                    if (bitmapB == null) {
                        hnp.g("strokePreview", "renderStaticStroke decode fail uri=" + outputImageUri + str + this.$widgetId);
                        return list;
                    }
                    String strM = this.this$0.m(bitmapB, this.$outputDirPath, this.$widgetId);
                    hnp.a("strokePreview", "renderStaticStroke persistBorderBitmap=" + strM);
                    if (strM == null) {
                        hnp.g("strokePreview", "renderStaticStroke persist fail widgetId=" + this.$widgetId);
                        return list;
                    }
                    hnp.d("strokePreview", "renderStaticStroke done widgetId=" + this.$widgetId + " bmp=" + bitmapB.getWidth() + "x" + bitmapB.getHeight() + " path=" + strM);
                    return new TemplateStaticStrokeClient.StrokeRenderResult(bitmapB, strM);
                }
                hnp.g("strokePreview", "renderStaticStroke empty outputUri widgetId=" + this.$widgetId);
                return list;
            } catch (Exception e) {
                e = e;
                list = null;
                hnp.b("strokePreview", "renderStaticStroke failed: " + e.getMessage());
                return list;
            }
        }
        list2 = (List) this.L$2;
        str3 = (String) this.L$1;
        ResultKt.throwOnFailure(obj);
        str2 = "toString(...)";
        str = " widgetId=";
        list = null;
        objK = obj;
        IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = (IExtGalleryStrokeOpenService) objK;
        if (iExtGalleryStrokeOpenService == null) {
            hnp.g("strokePreview", "renderStaticStroke bindService failed widgetId=" + this.$widgetId);
            return list;
        }
        try {
            int[] supportedStrokeStyles = iExtGalleryStrokeOpenService.getSupportedStrokeStyles();
            List<Integer> list3 = supportedStrokeStyles != null ? ArraysKt.toList(supportedStrokeStyles) : list;
            if (list3 == null) {
                list3 = CollectionsKt.emptyList();
            }
            if (!list3.contains(Boxing.boxInt(this.$strokeParams.getStyle()))) {
                hnp.g("strokePreview", "renderStaticStroke unsupported style=" + this.$strokeParams.getStyle() + " styles=" + list3);
                return list;
            }
            File fileP = this.this$0.p(this.$mattedImagePath, this.$mattedBitmap, this.$outputDirPath);
            if (fileP == null) {
                hnp.g("strokePreview", "renderStaticStroke resolve matted input failed widgetId=" + this.$widgetId);
                return list;
            }
            hnp.d("strokePreview", "renderStaticStroke reuse matted input path=" + fileP.getAbsolutePath());
            Uri uriL = this.this$0.l(fileP);
            ExtContourSubject extContourSubjectA = TemplateStaticStrokeClient.INSTANCE.a(list2);
            String string = UUID.randomUUID().toString();
            String str7 = str2;
            Intrinsics.checkNotNullExpressionValue(string, str7);
            String string2 = uriL.toString();
            Intrinsics.checkNotNullExpressionValue(string2, str7);
            ExtStaticStrokeRequest extStaticStrokeRequest = new ExtStaticStrokeRequest(string, string2, this.$sourceImageWidth, this.$sourceImageHeight, CollectionsKt.listOf(extContourSubjectA), new ExtStrokeParams(this.$strokeParams.getColor(), this.$strokeParams.getStrokeWidth(), this.$strokeParams.getStrokeOffset(), this.$strokeParams.getStyle(), this.$strokeParams.getCapStyle()));
            TemplateStaticStrokeClient templateStaticStrokeClient2 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(iExtGalleryStrokeOpenService);
            this.L$4 = SpillingKt.nullOutSpilledVariable(list3);
            this.L$5 = SpillingKt.nullOutSpilledVariable(fileP);
            this.L$6 = SpillingKt.nullOutSpilledVariable(uriL);
            this.L$7 = SpillingKt.nullOutSpilledVariable(extContourSubjectA);
            this.L$8 = SpillingKt.nullOutSpilledVariable(extStaticStrokeRequest);
            this.label = 2;
            objR = templateStaticStrokeClient2.r(iExtGalleryStrokeOpenService, extStaticStrokeRequest, this);
        } catch (Exception e2) {
            e = e2;
            hnp.b("strokePreview", "renderStaticStroke failed: " + e.getMessage());
            return list;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult> continuation) {
        return ((TemplateStaticStrokeClient$renderStaticStroke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

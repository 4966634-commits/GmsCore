package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.health.video.api.VideoExporter;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ExportEncodingSpec;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.TemplateDepthExportPaths;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.iom;
import com.oplus.aiunit.vision.kho;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.xgo;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/fpm;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/fpm;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker$exportVideoFromEditor$2", f = "TemplateImageSaveRebaker.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {94, 99}, m = "invokeSuspend", n = {"$this$withContext", "exportW", "exportH", "$this$withContext", "exporter", "exportW", "exportH", "previousPreviewGl"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateImageSaveRebaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageSaveRebaker.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$exportVideoFromEditor$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,777:1\n1#2:778\n*E\n"})
/* loaded from: classes2.dex */
final class TemplateImageSaveRebaker$exportVideoFromEditor$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateDepthExportPaths>, Object> {
    final /* synthetic */ Bitmap $border;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ xgo $editor;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ boolean $mergeBorder;
    final /* synthetic */ File $outputRoot;
    final /* synthetic */ int $slotHeight;
    final /* synthetic */ int $slotWidth;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateImageSaveRebaker$exportVideoFromEditor$2(File file, int i, int i2, xgo xgoVar, Context context, boolean z, TemplateImageItem templateImageItem, boolean z2, Bitmap bitmap, Continuation<? super TemplateImageSaveRebaker$exportVideoFromEditor$2> continuation) {
        super(2, continuation);
        this.$outputRoot = file;
        this.$slotWidth = i;
        this.$slotHeight = i2;
        this.$editor = xgoVar;
        this.$context = context;
        this.$dofEnabled = z;
        this.$item = templateImageItem;
        this.$mergeBorder = z2;
        this.$border = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateImageSaveRebaker$exportVideoFromEditor$2 templateImageSaveRebaker$exportVideoFromEditor$2 = new TemplateImageSaveRebaker$exportVideoFromEditor$2(this.$outputRoot, this.$slotWidth, this.$slotHeight, this.$editor, this.$context, this.$dofEnabled, this.$item, this.$mergeBorder, this.$border, continuation);
        templateImageSaveRebaker$exportVideoFromEditor$2.L$0 = obj;
        return templateImageSaveRebaker$exportVideoFromEditor$2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:(1:(10:6|70|7|8|28|(1:30)(1:31)|(1:33)(1:35)|36|37|(2:45|46)(2:47|(2:66|67)(5:55|(1:57)(1:58)|(1:60)|61|(1:63)(2:64|65))))(2:13|14))(1:15))(5:16|(1:18)|19|(1:22)|26)|23|73|24|(7:27|28|(0)(0)|(0)(0)|36|37|(0)(0))|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0120, code lost:
    
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0123, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0124, code lost:
    
        r5 = r9;
        r2 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0111 A[Catch: all -> 0x002a, Exception -> 0x002d, TRY_LEAVE, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x0023, B:28:0x0109, B:33:0x0111), top: B:70:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        int i2;
        boolean z;
        int i3;
        Object objB;
        ExportFramesResult value;
        ib7.DepthSequence depthSequence;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$outputRoot.exists()) {
                FilesKt.deleteRecursively(this.$outputRoot);
            }
            this.$outputRoot.mkdirs();
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$slotWidth, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$slotHeight, 1);
            xgo xgoVar = this.$editor;
            this.L$0 = coroutineScope;
            this.I$0 = iCoerceAtLeast;
            this.I$1 = iCoerceAtLeast2;
            this.label = 1;
            if (xgoVar.F(this) != coroutine_suspended) {
                i = iCoerceAtLeast;
                i2 = iCoerceAtLeast2;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.Z$0;
            i2 = this.I$1;
            i3 = this.I$0;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                    objB = obj;
                    depthSequence = (ib7.DepthSequence) objB;
                    if (depthSequence != null) {
                        depthSequence = null;
                    }
                    value = depthSequence == null ? depthSequence.getValue() : null;
                    iho.a.k(z);
                } catch (Exception e) {
                    e = e;
                    hnp.g("TemplateImageSaveRebaker", "exportVideoFromEditor live-previewGl failed widgetId=" + this.$item.getWidgetId() + ": " + e.getMessage());
                    iho.a.k(z);
                    value = null;
                    int i5 = i2;
                    int i6 = i3;
                    if (value != null) {
                    }
                }
                int i52 = i2;
                int i62 = i3;
                if (value != null) {
                    hnp.g("TemplateImageSaveRebaker", "exportVideoFromEditor live-previewGl failed widgetId=" + this.$item.getWidgetId());
                    return null;
                }
                TemplateImageSaveRebaker templateImageSaveRebaker = TemplateImageSaveRebaker.a;
                String strF = templateImageSaveRebaker.f(value.getPortraitDir());
                String strF2 = templateImageSaveRebaker.f(value.getBgDir());
                if ((strF == null || StringsKt.isBlank(strF)) && (strF2 == null || StringsKt.isBlank(strF2))) {
                    hnp.g("TemplateImageSaveRebaker", "exportVideoFromEditor missing frames widgetId=" + this.$item.getWidgetId());
                    return null;
                }
                hnp.d("TemplateImageSaveRebaker", "exportVideoFromEditor live-previewGl exportSize=" + i62 + "x" + i52 + " compositeMasked=" + this.$dofEnabled + " portraitBytes=" + (strF != null ? Boxing.boxLong(new File(strF).length()) : null) + " bgBytes=" + (strF2 != null ? Boxing.boxLong(new File(strF2).length()) : null));
                TemplateDepthExportPaths templateDepthExportPaths = new TemplateDepthExportPaths(strF, strF2, null, 4, null);
                return !this.$mergeBorder ? templateDepthExportPaths : iom.b(iom.a, templateDepthExportPaths, this.$border, i62, i52, this.$dofEnabled, false, 32, null);
            } catch (Throwable th) {
                th = th;
                iho.a.k(z);
                throw th;
            }
        }
        i2 = this.I$1;
        i = this.I$0;
        ResultKt.throwOnFailure(obj);
        iho ihoVar = iho.a;
        boolean zB = ihoVar.b();
        ihoVar.k(true);
        xgo xgoVar2 = this.$editor;
        Context applicationContext = this.$context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        VideoExporter videoExporterA = kho.a(xgoVar2, applicationContext);
        eb7.a.Sequence sequence = new eb7.a.Sequence(this.$editor, new ExportTimeRange(0L, Boxing.boxLong(0L), 1), new ExportResolution(Boxing.boxInt(i), Boxing.boxInt(i2)), new sa7.a.Sequence(this.$outputRoot, null, null, "frame_%06d", 6, null), new ExportEncodingSpec(ExportImageFormat.PNG, 524288, null, 4, null), false, true, this.$dofEnabled, false, null, null, 1824, null);
        TemplateImageSaveRebaker$exportVideoFromEditor$2$sequence$result$1 templateImageSaveRebaker$exportVideoFromEditor$2$sequence$result$1 = new TemplateImageSaveRebaker$exportVideoFromEditor$2$sequence$result$1(null);
        this.L$0 = coroutineScope;
        this.L$1 = SpillingKt.nullOutSpilledVariable(videoExporterA);
        this.I$0 = i;
        this.I$1 = i2;
        this.Z$0 = zB;
        this.label = 2;
        objB = videoExporterA.b(sequence, templateImageSaveRebaker$exportVideoFromEditor$2$sequence$result$1, this);
        if (objB != coroutine_suspended) {
            i3 = i;
            z = zB;
            depthSequence = (ib7.DepthSequence) objB;
            if (depthSequence != null) {
            }
            if (depthSequence == null) {
            }
            iho.a.k(z);
            int i522 = i2;
            int i622 = i3;
            if (value != null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateDepthExportPaths> continuation) {
        return ((TemplateImageSaveRebaker$exportVideoFromEditor$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

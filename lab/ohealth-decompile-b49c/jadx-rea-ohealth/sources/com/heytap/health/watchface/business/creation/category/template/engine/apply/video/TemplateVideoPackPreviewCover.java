package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportContext;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.a;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.ExportTrackOutput;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.bw7;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.oym;
import com.oplus.aiunit.vision.p3a;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qtm;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ@\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J'\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010\u001d2\u0006\u0010,\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u00108J%\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e092\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoPackPreviewCover;", "Lcom/oplus/aiunit/vision/oym;", "<init>", "()V", "Lcom/oplus/aiunit/vision/nym;", Constants.EXTRA_PARAMS, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nym;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "imagePalette", "", "exportW", "exportH", "f", "(Lcom/oplus/aiunit/vision/nym;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/oplus/aiunit/vision/nym;Ljava/util/List;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;", "exported", "outputPath", "", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;Ljava/lang/String;)Z", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Ljava/io/File;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;Lcom/heytap/health/video/api/ExportFrameTrack;)Ljava/io/File;", "file", "Landroid/graphics/Bitmap;", "e", "(Ljava/io/File;)Landroid/graphics/Bitmap;", "bitmap", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;Ljava/lang/String;)Z", "editorSlotIndex", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "n", "(Lcom/oplus/aiunit/vision/nym;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "dir", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Ljava/io/File;", "source", "k", "(Ljava/io/File;Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "o", "(Lcom/oplus/aiunit/vision/azm;Ljava/util/List;)I", "videoItemIndex", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/azm;I)I", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;)Lkotlin/Pair;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoPackPreviewCover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackPreviewCover.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoPackPreviewCover\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,412:1\n295#2,2:413\n1999#2,14:415\n1563#2:430\n1634#2,3:431\n1563#2:434\n1634#2,3:435\n295#2,2:438\n2423#2,14:443\n295#2,2:457\n360#2,7:459\n360#2,7:466\n360#2,7:473\n1#3:429\n3829#4:440\n4344#4,2:441\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackPreviewCover.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoPackPreviewCover\n*L\n99#1:413,2\n100#1:415,14\n223#1:430\n223#1:431,3\n233#1:434\n233#1:435,3\n281#1:438,2\n329#1:443,14\n377#1:457,2\n380#1:459,7\n383#1:466,7\n386#1:473,7\n321#1:440\n321#1:441,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackPreviewCover implements oym {

    @NotNull
    public static final TemplateVideoPackPreviewCover a = new TemplateVideoPackPreviewCover();

    @Override // com.oplus.aiunit.vision.oym
    @Nullable
    public Object a(@NotNull TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoPackPreviewCover$exportCover$2(templatePackPreviewCoverExportParams, null), continuation);
    }

    public final Bitmap e(File file) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a0  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, List<TemplateImageItem> list, a aVar, int i, int i2, Continuation<? super String> continuation) {
        TemplateVideoPackPreviewCover$exportMultiFlatCover$1 templateVideoPackPreviewCover$exportMultiFlatCover$1;
        Object next;
        TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams2;
        int i3;
        int i4;
        TemplateImageItem next2;
        com assetLoader;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof TemplateVideoPackPreviewCover$exportMultiFlatCover$1) {
            templateVideoPackPreviewCover$exportMultiFlatCover$1 = (TemplateVideoPackPreviewCover$exportMultiFlatCover$1) continuation;
            int i5 = templateVideoPackPreviewCover$exportMultiFlatCover$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                templateVideoPackPreviewCover$exportMultiFlatCover$1.label = i5 - Integer.MIN_VALUE;
            } else {
                templateVideoPackPreviewCover$exportMultiFlatCover$1 = new TemplateVideoPackPreviewCover$exportMultiFlatCover$1(this, continuation);
            }
        }
        Object objJ = templateVideoPackPreviewCover$exportMultiFlatCover$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = templateVideoPackPreviewCover$exportMultiFlatCover$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objJ);
            List<TemplateImageItem> listC = (aVar == null || (assetLoader = templatePackPreviewCoverExportParams.getTemplate().getAssetLoader()) == null) ? null : qtm.a.c(aVar, assetLoader);
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            List<TemplateImageItem> list2 = listC;
            String strJ = aVar != null ? aVar.j() : null;
            List<TemplateImageItem> list3 = list;
            Iterator it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((TemplateImageItem) next).getWidgetId(), strJ)) {
                    break;
                }
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) next;
            if (templateImageItem == null) {
                Iterator it2 = list3.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        TemplateImageItem templateImageItem2 = (TemplateImageItem) next2;
                        int widthPx = templateImageItem2.getWidthPx() * templateImageItem2.getHeightPx();
                        do {
                            Object next3 = it2.next();
                            TemplateImageItem templateImageItem3 = (TemplateImageItem) next3;
                            int widthPx2 = templateImageItem3.getWidthPx() * templateImageItem3.getHeightPx();
                            next2 = next2;
                            if (widthPx < widthPx2) {
                                next2 = next3;
                                widthPx = widthPx2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = 0;
                }
                templateImageItem = next2;
                if (templateImageItem == null) {
                    templateImageItem = (TemplateImageItem) CollectionsKt.first((List) list);
                }
            }
            d.SlotOverlayBundle slotOverlayBundleK = d.k(d.a, templatePackPreviewCoverExportParams.getState(), templatePackPreviewCoverExportParams.getTemplate().getTextPalette(), true, false, 8, null);
            File fileU = q1n.a.u(templatePackPreviewCoverExportParams.getTemplateTempDirPath(), templatePackPreviewCoverExportParams.getPackageName(), templatePackPreviewCoverExportParams.getTemplate().j());
            try {
                Result.Companion companion = Result.INSTANCE;
                TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
                Context context = templatePackPreviewCoverExportParams.getContext();
                String templateTempDirPath = templatePackPreviewCoverExportParams.getTemplateTempDirPath();
                String absolutePath = fileU.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String templateRootDirPath = templatePackPreviewCoverExportParams.getTemplateRootDirPath();
                kym packEditorProvider = templatePackPreviewCoverExportParams.getPackEditorProvider();
                OverlayScene overlayScene = OverlayScene.PREVIEW_COVER;
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$0 = templatePackPreviewCoverExportParams;
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$4 = SpillingKt.nullOutSpilledVariable(strJ);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$6 = SpillingKt.nullOutSpilledVariable(slotOverlayBundleK);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$7 = SpillingKt.nullOutSpilledVariable(fileU);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.L$8 = SpillingKt.nullOutSpilledVariable(this);
                templateVideoPackPreviewCover$exportMultiFlatCover$1.I$0 = i;
                templateVideoPackPreviewCover$exportMultiFlatCover$1.I$1 = i2;
                templateVideoPackPreviewCover$exportMultiFlatCover$1.I$2 = 0;
                templateVideoPackPreviewCover$exportMultiFlatCover$1.label = 1;
                objJ = templateVideoPackExporter.J(context, list, list2, templateImageItem, i, i2, strJ, templateTempDirPath, absolutePath, templateRootDirPath, (16384 & 1024) != 0 ? null : packEditorProvider, (16384 & 2048) != 0 ? null : slotOverlayBundleK, (16384 & 4096) != 0 ? false : true, (16384 & 8192) != 0 ? OverlayScene.EXPORT_PACK : overlayScene, (16384 & 16384) != 0 ? null : null, templateVideoPackPreviewCover$exportMultiFlatCover$1);
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
                templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams;
                i3 = i;
                i4 = i2;
            } catch (Throwable th) {
                th = th;
                templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams;
                i3 = i;
                i4 = i2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = templateVideoPackPreviewCover$exportMultiFlatCover$1.I$1;
            i3 = templateVideoPackPreviewCover$exportMultiFlatCover$1.I$0;
            templatePackPreviewCoverExportParams2 = (TemplatePackPreviewCoverExportParams) templateVideoPackPreviewCover$exportMultiFlatCover$1.L$0;
            try {
                ResultKt.throwOnFailure(objJ);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl((TemplateVideoPackExporter.SlotDepthExport) objJ);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover multi flatComposite failed: " + thM4892exceptionOrNullimpl.getMessage());
            return "";
        }
        TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) objM4889constructorimpl;
        File fileH = h(slotDepthExport.getPortraitDir());
        if (fileH == null && (fileH = h(slotDepthExport.getBgDir())) == null) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover multi frame missing bg=" + slotDepthExport.getBgDir() + " portrait=" + slotDepthExport.getPortraitDir() + " source=" + slotDepthExport.getExportSource());
            return "";
        }
        if (!k(fileH, templatePackPreviewCoverExportParams2.getOutputPath())) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover multi promote failed src=" + fileH.getAbsolutePath());
            return "";
        }
        hnp.d("TemplateVideoPackPreviewCover", "exportCover saved preview=" + templatePackPreviewCoverExportParams2.getOutputPath() + " source=multi-flatComposite exportSource=" + slotDepthExport.getExportSource() + " size=" + i3 + "x" + i4 + " page=" + templatePackPreviewCoverExportParams2.getFrame().getPageId() + " frame=" + fileH.getName());
        String outputPath = templatePackPreviewCoverExportParams2.getOutputPath();
        String str = new File(outputPath).exists() ? outputPath : null;
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x034e A[Catch: all -> 0x0219, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0219, blocks: (B:66:0x01c6, B:68:0x01cc, B:71:0x01dc, B:72:0x01ef, B:74:0x01f5, B:77:0x021c, B:84:0x0273, B:85:0x0296, B:87:0x029c, B:88:0x02c8, B:101:0x034e, B:65:0x01bb), top: B:128:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cc A[Catch: all -> 0x0219, TRY_LEAVE, TryCatch #6 {all -> 0x0219, blocks: (B:66:0x01c6, B:68:0x01cc, B:71:0x01dc, B:72:0x01ef, B:74:0x01f5, B:77:0x021c, B:84:0x0273, B:85:0x0296, B:87:0x029c, B:88:0x02c8, B:101:0x034e, B:65:0x01bb), top: B:128:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, List<TemplateImageItem> list, int i, int i2, Continuation<? super String> continuation) {
        TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1 templateVideoPackPreviewCover$exportSingleSlotFlatCover$1;
        int iL;
        String str;
        File file;
        int i3;
        int i4;
        File file2;
        TemplateImageItem templateImageItem;
        int i5;
        TemplateMultiStandaloneExport templateMultiStandaloneExport;
        TemplateMultiStandaloneExport.Params bVar;
        Object objG;
        int i6;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams;
        if (continuation instanceof TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1) {
            templateVideoPackPreviewCover$exportSingleSlotFlatCover$1 = (TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1) continuation;
            int i7 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.label = i7 - Integer.MIN_VALUE;
            } else {
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1 = new TemplateVideoPackPreviewCover$exportSingleSlotFlatCover$1(this, continuation);
            }
        }
        Object obj = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            int iO = o(templatePackPreviewCoverExportParams2.getFrame(), list);
            if (iO < 0 || iO >= list.size() || !list.get(iO).isVideoSlot()) {
                hnp.g("TemplateVideoPackPreviewCover", "exportCover skip, no video slot target=" + iO + " page=" + templatePackPreviewCoverExportParams2.getFrame().getPageId());
                return "";
            }
            TemplateImageItem templateImageItem2 = list.get(iO);
            iL = l(templatePackPreviewCoverExportParams2.getFrame(), iO);
            d.SlotOverlayBundle slotOverlayBundleM = d.m(d.a, templatePackPreviewCoverExportParams2.getState(), templateImageItem2, iO, templatePackPreviewCoverExportParams2.getTemplate().getTextPalette(), list.size(), true, false, 64, null);
            TemplatePackExportSnapshot templatePackExportSnapshotN = n(templatePackPreviewCoverExportParams2, iL, templateImageItem2);
            File fileU = q1n.a.u(templatePackPreviewCoverExportParams2.getTemplateTempDirPath(), templatePackPreviewCoverExportParams2.getPackageName(), templatePackPreviewCoverExportParams2.getTemplate().j());
            File file3 = new File(fileU, "preview_cover_s" + iL);
            if (file3.exists()) {
                FilesKt.deleteRecursively(file3);
            }
            file3.mkdirs();
            try {
                Result.Companion companion = Result.INSTANCE;
                templateMultiStandaloneExport = TemplateMultiStandaloneExport.a;
                str = " page=";
                try {
                    try {
                        try {
                            bVar = new TemplateMultiStandaloneExport.Params(templatePackPreviewCoverExportParams2.getContext(), CollectionsKt.listOf(templateImageItem2), CollectionsKt.emptyList(), templateImageItem2, i, i2, file3, new ExportTimeRange(0L, Boxing.boxLong(0L), 1), templatePackExportSnapshotN, slotOverlayBundleM, OverlayScene.PREVIEW_COVER, true, null, false, 4096, null);
                            file = file3;
                        } catch (Throwable th) {
                            th = th;
                            templateImageItem2 = templateImageItem2;
                            i3 = i;
                            i4 = i2;
                            file = file3;
                            file2 = file;
                            templateImageItem = templateImageItem2;
                            i5 = iO;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            i6 = i4;
                            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                            if (thM4892exceptionOrNullimpl != null) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = i;
                        i4 = i2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i3 = i;
                    file = file3;
                }
            } catch (Throwable th4) {
                th = th4;
                str = " page=";
                file = file3;
            }
            try {
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$0 = templatePackPreviewCoverExportParams2;
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$2 = templateImageItem2;
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$3 = SpillingKt.nullOutSpilledVariable(slotOverlayBundleM);
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$4 = SpillingKt.nullOutSpilledVariable(templatePackExportSnapshotN);
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$5 = SpillingKt.nullOutSpilledVariable(fileU);
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$6 = file;
                templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$7 = SpillingKt.nullOutSpilledVariable(this);
                i3 = i;
                try {
                    templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$0 = i3;
                    i4 = i2;
                    try {
                        templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$1 = i4;
                        templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$2 = iO;
                        templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$3 = iL;
                        templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$4 = 0;
                        templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.label = 1;
                        objG = templateMultiStandaloneExport.g(bVar, templateVideoPackPreviewCover$exportSingleSlotFlatCover$1);
                        if (objG == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        file2 = file;
                        i6 = i4;
                        templateImageItem = templateImageItem2;
                        i5 = iO;
                    } catch (Throwable th5) {
                        th = th5;
                        file2 = file;
                        templateImageItem = templateImageItem2;
                        i5 = iO;
                        Result.Companion companion22 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        i6 = i4;
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl != null) {
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i4 = i2;
                    file2 = file;
                    templateImageItem = templateImageItem2;
                    i5 = iO;
                    Result.Companion companion222 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    i6 = i4;
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                i3 = i;
                i4 = i2;
                file2 = file;
                templateImageItem = templateImageItem2;
                i5 = iO;
                Result.Companion companion2222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                i6 = i4;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i9 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$3;
            i5 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$2;
            i6 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$1;
            int i10 = templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.I$0;
            file2 = (File) templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$6;
            templateImageItem = (TemplateImageItem) templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$2;
            TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams3 = (TemplatePackPreviewCoverExportParams) templateVideoPackPreviewCover$exportSingleSlotFlatCover$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objG = obj;
                str = " page=";
                i3 = i10;
                iL = i9;
                templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams3;
            } catch (Throwable th8) {
                th = th8;
                iL = i9;
                templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams3;
                str = " page=";
                i3 = i10;
                i4 = i6;
                try {
                    Result.Companion companion22222 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    i6 = i4;
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                } catch (Throwable th9) {
                    if (file2.exists() && !FilesKt.deleteRecursively(file2)) {
                        hnp.g("TemplateVideoPackPreviewCover", "exportCover cleanup failed path=" + file2.getAbsolutePath());
                    }
                    throw th9;
                }
            }
        }
        try {
            objM4889constructorimpl = Result.m4889constructorimpl((TemplateMultiStandaloneExport.Result) objG);
        } catch (Throwable th10) {
            th = th10;
            i4 = i6;
            Result.Companion companion222222 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            i6 = i4;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover overlayStandalone failed: " + thM4892exceptionOrNullimpl.getMessage());
            if (file2.exists() && !FilesKt.deleteRecursively(file2)) {
                hnp.g("TemplateVideoPackPreviewCover", "exportCover cleanup failed path=" + file2.getAbsolutePath());
            }
            return "";
        }
        TemplateMultiStandaloneExport.Result cVar = (TemplateMultiStandaloneExport.Result) objM4889constructorimpl;
        if (!j(cVar, templatePackPreviewCoverExportParams2.getOutputPath())) {
            List<ExportTrackOutput> listB = cVar.b();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            for (ExportTrackOutput exportTrackOutput : listB) {
                arrayList.add(exportTrackOutput.getTrack() + ":" + exportTrackOutput.getFrameCount());
            }
            hnp.g("TemplateVideoPackPreviewCover", "exportCover flatten/promote failed slot=" + iL + " outputs=" + arrayList + " bg=" + cVar.getBgDir() + " portrait=" + cVar.getPortraitDir());
            if (file2.exists() && !FilesKt.deleteRecursively(file2)) {
                hnp.g("TemplateVideoPackPreviewCover", "exportCover cleanup failed path=" + file2.getAbsolutePath());
            }
            return "";
        }
        String outputPath = templatePackPreviewCoverExportParams2.getOutputPath();
        String widgetId = templateImageItem.getWidgetId();
        String pageId = templatePackPreviewCoverExportParams2.getFrame().getPageId();
        List<ExportTrackOutput> listB2 = cVar.b();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
        Iterator it = listB2.iterator();
        while (it.hasNext()) {
            ExportTrackOutput exportTrackOutput2 = (ExportTrackOutput) it.next();
            Iterator it2 = it;
            arrayList2.add(exportTrackOutput2.getTrack() + ":" + exportTrackOutput2.getFrameCount());
            it = it2;
            templatePackPreviewCoverExportParams2 = templatePackPreviewCoverExportParams2;
        }
        hnp.d("TemplateVideoPackPreviewCover", "exportCover saved preview=" + outputPath + " source=standalone-flat editorSlot=" + iL + " videoItem=" + i5 + " widgetId=" + widgetId + " size=" + i3 + "x" + i6 + str + pageId + " tracks=" + arrayList2);
        String outputPath2 = templatePackPreviewCoverExportParams2.getOutputPath();
        if (!new File(outputPath2).exists()) {
            outputPath2 = null;
        }
        String str2 = outputPath2 != null ? outputPath2 : "";
        if (file2.exists() && !FilesKt.deleteRecursively(file2)) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover cleanup failed path=" + file2.getAbsolutePath());
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File h(File dir) {
        File[] fileArrListFiles = dir.listFiles();
        Object next = null;
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (!StringsKt.endsWith(name, ".png", true)) {
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt.endsWith(name2, ".jpg", true)) {
                        String name3 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (!StringsKt.endsWith(name3, ".jpeg", true)) {
                            String name4 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                            if (StringsKt.endsWith(name4, ".webp", true)) {
                                arrayList.add(file);
                            }
                        }
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String name5 = ((File) next).getName();
                do {
                    Object next2 = it.next();
                    String name6 = ((File) next2).getName();
                    if (name5.compareTo(name6) > 0) {
                        next = next2;
                        name5 = name6;
                    }
                } while (it.hasNext());
            }
        }
        return (File) next;
    }

    public final File i(TemplateMultiStandaloneExport.Result exported, ExportFrameTrack track) {
        Object next;
        File frameDir;
        Iterator<T> it = exported.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ExportTrackOutput exportTrackOutput = (ExportTrackOutput) next;
            if (exportTrackOutput.getTrack() == track && exportTrackOutput.getFrameCount() > 0) {
                break;
            }
        }
        ExportTrackOutput exportTrackOutput2 = (ExportTrackOutput) next;
        if (exportTrackOutput2 == null || (frameDir = exportTrackOutput2.getFrameDir()) == null) {
            return null;
        }
        return a.h(frameDir);
    }

    public final boolean j(TemplateMultiStandaloneExport.Result exported, String outputPath) {
        File fileI = i(exported, ExportFrameTrack.BACKGROUND);
        if (fileI == null) {
            fileI = h(exported.getBgDir());
        }
        File fileI2 = i(exported, ExportFrameTrack.PORTRAIT);
        if (fileI2 == null) {
            fileI2 = h(exported.getPortraitDir());
        }
        if (fileI == null || fileI2 == null) {
            if (fileI2 != null) {
                fileI = fileI2;
            } else if (fileI == null) {
                return false;
            }
            return k(fileI, outputPath);
        }
        Bitmap bitmapE = e(fileI);
        Bitmap bitmapE2 = e(fileI2);
        Bitmap bitmapC = bw7.a.c(bitmapE, bitmapE2);
        if (bitmapE != null) {
            if (bitmapE.isRecycled() || bitmapE == bitmapC) {
                bitmapE = null;
            }
            if (bitmapE != null) {
                bitmapE.recycle();
            }
        }
        if (bitmapE2 != null) {
            if (bitmapE2.isRecycled() || bitmapE2 == bitmapC) {
                bitmapE2 = null;
            }
            if (bitmapE2 != null) {
                bitmapE2.recycle();
            }
        }
        if (bitmapC != null && !bitmapC.isRecycled()) {
            boolean zP = p(bitmapC, outputPath);
            if (!bitmapC.isRecycled()) {
                bitmapC.recycle();
            }
            return zP;
        }
        hnp.g("TemplateVideoPackPreviewCover", "exportCover mergeFlatTopLeft failed bg=" + fileI + " portrait=" + fileI2);
        return false;
    }

    public final boolean k(File source, String outputPath) {
        Object objM4889constructorimpl;
        if (!source.isFile() || !source.canRead()) {
            return false;
        }
        File file = new File(outputPath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (file.exists() && !file.delete()) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover promote delete dest failed path=" + outputPath);
        }
        if (!Intrinsics.areEqual(source.getAbsolutePath(), file.getAbsolutePath()) && !source.renameTo(file)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FilesKt.copyTo$default(source, file, true, 0, 4, null);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(file.exists()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateVideoPackPreviewCover", "exportCover promote copy failed: " + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }
        return file.exists();
    }

    public final int l(TemplatePreviewFrame frame, int videoItemIndex) {
        if (!frame.getIsMultiImage()) {
            return videoItemIndex;
        }
        if (StringsKt.toIntOrNull(StringsKt.removePrefix(frame.getPageId(), (CharSequence) "PageId")) != null) {
            return RangesKt.coerceAtLeast(r0.intValue() - 1, 0);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, Integer> m(a imagePalette) {
        int iIntValue;
        int iIntValue2;
        p3a p3aVarI;
        TemplateRect templateRectB = (imagePalette == null || (p3aVarI = imagePalette.i()) == null) ? null : p3aVarI.getRect();
        if (templateRectB != null) {
            Integer numValueOf = Integer.valueOf(templateRectB.getW());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : TemplateImageItem.DEFAULT_WIDTH;
        }
        if (templateRectB != null) {
            Integer numValueOf2 = Integer.valueOf(templateRectB.getH());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            iIntValue2 = num != null ? num.intValue() : TemplateImageItem.DEFAULT_HEIGHT;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    public final TemplatePackExportSnapshot n(TemplatePackPreviewCoverExportParams params, int editorSlotIndex, TemplateImageItem item) {
        TemplatePackExportSnapshot snapshot;
        TemplatePackExportContext templatePackExportContextW7;
        TemplatePackExportSnapshot templatePackExportSnapshotG;
        kym packEditorProvider = params.getPackEditorProvider();
        if (packEditorProvider == null || (snapshot = packEditorProvider.d8(editorSlotIndex)) == null) {
            kym packEditorProvider2 = params.getPackEditorProvider();
            snapshot = (packEditorProvider2 == null || (templatePackExportContextW7 = packEditorProvider2.w7(editorSlotIndex)) == null) ? null : templatePackExportContextW7.getSnapshot();
        }
        return (snapshot == null || (templatePackExportSnapshotG = snapshot.g(item)) == null) ? TemplatePackExportSnapshot.INSTANCE.a(item) : templatePackExportSnapshotG;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(TemplatePreviewFrame frame, List<TemplateImageItem> imageItems) {
        Object next;
        Integer numValueOf;
        if (!frame.getIsMultiImage()) {
            Integer numValueOf2 = StringsKt.toIntOrNull(StringsKt.removePrefix(frame.getPageId(), (CharSequence) "PageId")) != null ? Integer.valueOf(r7.intValue() - 1) : null;
            if (numValueOf2 != null && CollectionsKt.getIndices(imageItems).contains(numValueOf2.intValue()) && imageItems.get(numValueOf2.intValue()).isVideoSlot()) {
                return numValueOf2.intValue();
            }
        }
        Iterator<T> it = frame.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TemplateImageItem) next).isVideoSlot()) {
                break;
            }
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) next;
        int i = 0;
        if (templateImageItem != null) {
            String widgetId = templateImageItem.getWidgetId();
            if (widgetId == null) {
                numValueOf = null;
                if (numValueOf == null) {
                    return numValueOf.intValue();
                }
                Iterator<TemplateImageItem> it2 = imageItems.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it2.next() == templateImageItem) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 0) {
                    return i2;
                }
            } else {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null) {
                    Iterator<TemplateImageItem> it3 = imageItems.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        TemplateImageItem next2 = it3.next();
                        if (Intrinsics.areEqual(next2.getWidgetId(), widgetId) && next2.isVideoSlot()) {
                            break;
                        }
                        i3++;
                    }
                    numValueOf = Integer.valueOf(i3);
                    if (numValueOf.intValue() < 0) {
                    }
                    if (numValueOf == null) {
                    }
                }
            }
        }
        Iterator<TemplateImageItem> it4 = imageItems.iterator();
        while (true) {
            if (!it4.hasNext()) {
                i = -1;
                break;
            }
            if (it4.next().isVideoSlot()) {
                break;
            }
            i++;
        }
        Integer numValueOf3 = Integer.valueOf(i);
        Integer num = numValueOf3.intValue() >= 0 ? numValueOf3 : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final boolean p(Bitmap bitmap, String outputPath) {
        Object objM4889constructorimpl;
        File file = new File(outputPath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(file.exists() && file.length() > 0));
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover writePng failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }
}

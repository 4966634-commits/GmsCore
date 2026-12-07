package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateSlotPackBuildParams;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateSlotPackExportParams;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/n3n;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/k;", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;", "Lcom/oplus/aiunit/vision/m1n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;)Lcom/oplus/aiunit/vision/m1n;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "depth", "", "bgSpacingMs", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;I)I", "result", "", "isLinkage", "f", "(Lcom/oplus/aiunit/vision/m1n;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;Z)Lcom/oplus/aiunit/vision/m1n;", "slotIndex", "", "packRoot", "", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)V", "path", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoSlotPack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoSlotPack.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoSlotPack\n+ 2 VideoPackExportStageTimer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n23#2,6:247\n23#2,6:253\n1#3:259\n*S KotlinDebug\n*F\n+ 1 TemplateVideoSlotPack.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoSlotPack\n*L\n68#1:247,6\n93#1:253,6\n*E\n"})
/* loaded from: classes2.dex */
public final class n3n implements com.heytap.health.watchface.business.creation.category.template.engine.apply.k {

    @NotNull
    public static final n3n a = new n3n();

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.k
    @NotNull
    public TemplateSlotPackResult a(@NotNull TemplateSlotPackBuildParams params) throws Throwable {
        TemplateVideoPackExporter.VideoSequencePackResult videoSequencePackResultB;
        String str;
        TemplateImageItem templateImageItem;
        VideoPackExportStageTimer videoPackExportStageTimer;
        boolean z;
        int i;
        TemplateSlotPackResult templateSlotPackResultF;
        boolean z2;
        List listListOf;
        TemplateSlotPackResult templateSlotPackResult;
        List<String> listListOf2;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        TemplateVideoPackExporter.SlotDepthExport depth = params.getDepth();
        TemplateImageItem item = params.getItem();
        int slotIndex = params.getSlotIndex();
        String packRoot = params.getPackRoot();
        boolean isLinkage = params.getIsLinkage();
        boolean slotContentOnBackground = params.getSlotContentOnBackground();
        VideoPackExportStageTimer videoPackExportStageTimer2 = depth.getIsVideo() ? new VideoPackExportStageTimer(slotIndex, "buildPackResult") : null;
        r3e r3eVar = r3e.a;
        d.SlotOverlayBundle overlayBundle = params.getOverlayBundle();
        PackLayerAssignment packLayerAssignmentH = r3eVar.h(item, (overlayBundle != null ? overlayBundle.getSticker() : null) != null, params.getIsMultiTemplate(), isLinkage);
        if (videoPackExportStageTimer2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    try {
                        str2 = "copyVideoSequenceToPack";
                        try {
                            TemplateVideoPackExporter.VideoSequencePackResult videoSequencePackResultB2 = TemplateVideoPackExporter.a.B(params.getContext(), depth, item, slotIndex, packRoot, slotContentOnBackground, packLayerAssignmentH, params.getOverlayBundle());
                            str = packRoot;
                            templateImageItem = item;
                            videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - jCurrentTimeMillis);
                            videoSequencePackResultB = videoSequencePackResultB2;
                        } catch (Throwable th) {
                            th = th;
                            videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - jCurrentTimeMillis);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = "copyVideoSequenceToPack";
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = "copyVideoSequenceToPack";
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = "copyVideoSequenceToPack";
            }
        } else {
            videoSequencePackResultB = TemplateVideoPackExporter.a.B(params.getContext(), depth, item, slotIndex, packRoot, slotContentOnBackground, packLayerAssignmentH, params.getOverlayBundle());
            str = packRoot;
            templateImageItem = item;
        }
        if (videoPackExportStageTimer2 != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                a.c(templateImageItem, slotIndex, str);
                Unit unit = Unit.INSTANCE;
            } finally {
                videoPackExportStageTimer2.d("copyVideoStaticBgCover", System.currentTimeMillis() - jCurrentTimeMillis2);
            }
        } else {
            c(templateImageItem, slotIndex, str);
        }
        VideoPackExportStageTimer videoPackExportStageTimer3 = videoPackExportStageTimer2;
        int frameSpacingMs = videoSequencePackResultB.getFrameSpacingMs();
        int iD = d(templateImageItem, depth, frameSpacingMs);
        String strO = q1n.a.O(slotIndex);
        if (isLinkage) {
            if (com.heytap.health.watchface.business.creation.category.template.engine.apply.b.r(com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a, templateImageItem, false, 2, null) && depth.getDofEnabled()) {
                List<String> listA = videoSequencePackResultB.a();
                if (listA.isEmpty()) {
                    String strE = a.e(templateImageItem.getBgPath(), str);
                    if (strE == null || (listListOf2 = CollectionsKt.listOf(strE)) == null) {
                        listListOf2 = CollectionsKt.listOf(strO + "/bg_" + slotIndex + ".png");
                    }
                    listA = listListOf2;
                }
                z2 = true;
                z = isLinkage;
                videoPackExportStageTimer = videoPackExportStageTimer3;
                templateSlotPackResult = new TemplateSlotPackResult(slotIndex, templateImageItem, CollectionsKt.take(listA, 1), null, videoSequencePackResultB.c(), null, 0, frameSpacingMs, 40, null);
            } else {
                videoPackExportStageTimer = videoPackExportStageTimer3;
                z2 = true;
                if (!templateImageItem.getFrameSplit() || depth.getDofEnabled()) {
                    String str3 = (String) CollectionsKt.firstOrNull((List) videoSequencePackResultB.c());
                    if (str3 == null || (listListOf = CollectionsKt.listOf(str3)) == null) {
                        listListOf = CollectionsKt.listOf(strO + "/bg_" + slotIndex + ".png");
                    }
                    List<String> listTake = depth.getDofEnabled() ? CollectionsKt.take(videoSequencePackResultB.c(), 1) : videoSequencePackResultB.c();
                    z = isLinkage;
                    templateSlotPackResult = new TemplateSlotPackResult(slotIndex, templateImageItem, listListOf, null, listTake, null, frameSpacingMs, frameSpacingMs, 40, null);
                } else {
                    z = isLinkage;
                    templateSlotPackResult = new TemplateSlotPackResult(slotIndex, templateImageItem, videoSequencePackResultB.a(), null, videoSequencePackResultB.c(), null, frameSpacingMs, 0, 40, null);
                    frameSpacingMs = frameSpacingMs;
                }
            }
            templateSlotPackResultF = f(templateSlotPackResult, params, z2);
            i = frameSpacingMs;
        } else {
            videoPackExportStageTimer = videoPackExportStageTimer3;
            boolean z3 = com.heytap.health.watchface.business.creation.category.template.engine.apply.b.r(com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a, templateImageItem, false, 2, null) && depth.getDofEnabled();
            List<String> listC = packLayerAssignmentH.e() ? videoSequencePackResultB.c() : CollectionsKt.emptyList();
            z = isLinkage;
            List<String> listTake2 = z3 ? CollectionsKt.take(videoSequencePackResultB.a(), 1) : videoSequencePackResultB.a();
            int i2 = z3 ? 0 : frameSpacingMs;
            if (listC.isEmpty()) {
                iD = 0;
            }
            int i3 = iD;
            List<String> list = listTake2;
            i = frameSpacingMs;
            templateSlotPackResultF = f(new TemplateSlotPackResult(slotIndex, templateImageItem, list, null, listC, null, i2, i3, 40, null), params, false);
        }
        VideoPackExportStageTimer videoPackExportStageTimer4 = videoPackExportStageTimer;
        if (videoPackExportStageTimer4 != null) {
            videoPackExportStageTimer4.b("bgFrames=" + videoSequencePackResultB.a().size() + " portraitFrames=" + videoSequencePackResultB.c().size() + " dual=" + packLayerAssignmentH.e() + " spacingMs=" + i + " linkage=" + z);
        }
        return templateSlotPackResultF;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.k
    @Nullable
    public Object b(@NotNull TemplateSlotPackExportParams templateSlotPackExportParams, @NotNull Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return TemplateVideoPackExporter.a.L(templateSlotPackExportParams.getContext(), templateSlotPackExportParams.getItem(), templateSlotPackExportParams.getSlotIndex(), templateSlotPackExportParams.getScreenW(), templateSlotPackExportParams.getScreenH(), templateSlotPackExportParams.getTemplateTempDirPath(), templateSlotPackExportParams.getPackRoot(), templateSlotPackExportParams.getTemplateRootDirPath(), (2048 & 256) != 0 ? null : templateSlotPackExportParams.getPackEditorProvider(), (2048 & 512) != 0 ? null : templateSlotPackExportParams.getOverlayBundle(), (2048 & 1024) != 0 ? false : templateSlotPackExportParams.getSingleFrameExport(), (2048 & 2048) != 0 ? OverlayScene.EXPORT_PACK : null, (2048 & 4096) != 0 ? false : templateSlotPackExportParams.getIsLinkage(), (2048 & 8192) != 0 ? null : com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a.c(), continuation);
    }

    public final void c(TemplateImageItem item, int slotIndex, String packRoot) {
        String bgPath;
        if (item.isVideoSlot() || (bgPath = item.getBgPath()) == null) {
            return;
        }
        if (StringsKt.isBlank(bgPath)) {
            bgPath = null;
        }
        if (bgPath == null || TemplateImageSaveRebaker.a.h(bgPath)) {
            return;
        }
        File file = new File(bgPath);
        if (file.exists()) {
            File fileN = q1n.a.N(packRoot, slotIndex);
            ep7 ep7Var = ep7.a;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = fileN.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            if (ep7Var.d(absolutePath, absolutePath2, "bg_" + slotIndex + ".png")) {
                return;
            }
            hnp.g("TemplateVideoSlotPack", "copyVideoStaticBgCover failed slot=" + slotIndex + " src=" + bgPath);
        }
    }

    public final int d(TemplateImageItem item, TemplateVideoPackExporter.SlotDepthExport depth, int bgSpacingMs) {
        if (!item.getFrameSplit() || depth.getDofEnabled()) {
            return bgSpacingMs;
        }
        return 0;
    }

    public final String e(String path, String packRoot) {
        if (path != null && !StringsKt.isBlank(path)) {
            File file = new File(packRoot);
            File file2 = new File(path);
            if (!file2.exists()) {
                return null;
            }
            String absolutePath = file.getAbsolutePath();
            String absolutePath2 = file2.getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath2);
            Intrinsics.checkNotNull(absolutePath);
            if (StringsKt.startsWith$default(absolutePath2, absolutePath, false, 2, (Object) null)) {
                String strRemovePrefix = StringsKt.removePrefix(absolutePath2, (CharSequence) absolutePath);
                char c = File.separatorChar;
                return StringsKt.replace$default(StringsKt.trimStart(strRemovePrefix, c), c, '/', false, 4, (Object) null);
            }
        }
        return null;
    }

    public final TemplateSlotPackResult f(TemplateSlotPackResult result, TemplateSlotPackBuildParams params, boolean isLinkage) {
        bpm bpmVar = bpm.a;
        String packRoot = params.getPackRoot();
        int slotIndex = params.getSlotIndex();
        TemplateImageItem item = params.getItem();
        File portraitDir = params.getDepth().getPortraitDir();
        d.SlotOverlayBundle overlayBundle = params.getOverlayBundle();
        boolean z = false;
        if (overlayBundle != null && overlayBundle.d()) {
            z = true;
        }
        return TemplateSlotPackResult.b(result, 0, null, null, null, null, CollectionsKt.listOf(bpmVar.y(packRoot, slotIndex, item, portraitDir, z, params.getSlotContentOnBackground(), isLinkage, params.getEditableWorkspaceRoot(), params.getExportMode())), 0, 0, 223, null);
    }
}

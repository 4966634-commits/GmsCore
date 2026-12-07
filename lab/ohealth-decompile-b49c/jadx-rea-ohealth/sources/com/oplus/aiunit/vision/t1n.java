package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateSlotPackBuildParams;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateSlotPackExportParams;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.bpm;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/t1n;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/k;", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;", "Lcom/oplus/aiunit/vision/m1n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;)Lcom/oplus/aiunit/vision/m1n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateStaticSlotPack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStaticSlotPack.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/static/TemplateStaticSlotPack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes2.dex */
public final class t1n implements com.heytap.health.watchface.business.creation.category.template.engine.apply.k {

    @NotNull
    public static final t1n a = new t1n();

    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.k
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TemplateSlotPackResult a(@NotNull TemplateSlotPackBuildParams params) {
        boolean z;
        boolean z2;
        TemplateImageItem templateImageItem;
        String str;
        TemplateStickerLayer sticker;
        TemplateStickerLayer sticker2;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getIncludeFaceKitAssets()) {
            dom.a.b(params.getItem(), "fg_kit_" + params.getSlotIndex() + ".png");
        }
        TemplateVideoPackExporter.SlotDepthExport depth = params.getDepth();
        TemplateImageItem item = params.getItem();
        int slotIndex = params.getSlotIndex();
        String packRoot = params.getPackRoot();
        d.SlotOverlayBundle overlayBundle = params.getOverlayBundle();
        com.heytap.health.watchface.business.creation.category.template.engine.apply.b bVar = com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a;
        boolean zO = bVar.o(item, params.getIsMultiTemplate(), params.getIsLinkage());
        int i = 0;
        boolean z3 = overlayBundle != null && overlayBundle.d();
        if (params.getIncludeFaceKitAssets()) {
            if (bVar.j(item, (overlayBundle == null || (sticker2 = overlayBundle.getSticker()) == null || (bitmap = sticker2.getBitmap()) == null || !(bitmap.isRecycled() ^ true)) ? false : true, params.getIsLinkage(), params.getIsMultiTemplate())) {
                z = true;
                z2 = true;
            }
        } else {
            z = true;
            z2 = false;
        }
        TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
        String templateRootDirPath = params.getTemplateRootDirPath();
        boolean z4 = (!zO || z3) ? false : z;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!z2 || overlayBundle == null) {
            templateImageItem = item;
            str = packRoot;
            sticker = null;
        } else {
            sticker = overlayBundle.getSticker();
            templateImageItem = item;
            str = packRoot;
        }
        TemplateVideoPackExporter.SequencePackResult sequencePackResultY = templateVideoPackExporter.y(depth, templateImageItem, slotIndex, str, templateRootDirPath, z4, sticker);
        String str2 = str;
        TemplateImageItem templateImageItem2 = templateImageItem;
        if (zO && !z3) {
            bpm.PlaceholderPaths aVarX = bpm.a.x(str2, slotIndex, params.getExportMode());
            return new TemplateSlotPackResult(slotIndex, templateImageItem2, sequencePackResultY.a(), null, CollectionsKt.listOf(aVarX.getKitRelPath()), CollectionsKt.listOf(aVarX.getPureRelPath()), sequencePackResultY.getFrameSpacingMs(), 0, 8, null);
        }
        TemplateVideoPackExporter.SequencePackResult sequencePackResultZ = params.getIncludeFaceKitAssets() ? templateVideoPackExporter.z(depth, templateImageItem2, slotIndex, str2) : new TemplateVideoPackExporter.SequencePackResult(CollectionsKt.emptyList(), i, 2, defaultConstructorMarker);
        String strY = bpm.a.y(str2, slotIndex, templateImageItem2, depth.getPortraitDir(), z3, zO, params.getIsLinkage(), params.getEditableWorkspaceRoot(), params.getExportMode());
        TemplateSlotPackResult templateSlotPackResult = new TemplateSlotPackResult(slotIndex, templateImageItem2, sequencePackResultY.a(), z2 ? CollectionsKt.listOf(q1n.a.g(slotIndex)) : CollectionsKt.emptyList(), sequencePackResultZ.a(), CollectionsKt.listOf(strY), sequencePackResultY.getFrameSpacingMs(), sequencePackResultZ.getFrameSpacingMs());
        if (bVar.n(templateImageItem2, params.getIsLinkage())) {
            gva.a.h(slotIndex, depth.getDofEnabled(), str2, templateSlotPackResult.c(), templateSlotPackResult.f(), strY);
        }
        return templateSlotPackResult;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.k
    @Nullable
    public Object b(@NotNull TemplateSlotPackExportParams templateSlotPackExportParams, @NotNull Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return TemplateVideoPackExporter.a.L(templateSlotPackExportParams.getContext(), templateSlotPackExportParams.getItem(), templateSlotPackExportParams.getSlotIndex(), templateSlotPackExportParams.getScreenW(), templateSlotPackExportParams.getScreenH(), templateSlotPackExportParams.getTemplateTempDirPath(), templateSlotPackExportParams.getPackRoot(), templateSlotPackExportParams.getTemplateRootDirPath(), (2048 & 256) != 0 ? null : templateSlotPackExportParams.getPackEditorProvider(), (2048 & 512) != 0 ? null : templateSlotPackExportParams.getOverlayBundle(), (2048 & 1024) != 0 ? false : false, (2048 & 2048) != 0 ? OverlayScene.EXPORT_PACK : null, (2048 & 4096) != 0 ? false : templateSlotPackExportParams.getIsLinkage(), (2048 & 8192) != 0 ? null : null, continuation);
    }
}

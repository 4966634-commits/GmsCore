package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ?\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b&\u0010$J\u001f\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/i1n;", "", "<init>", "()V", "", "rel", "Lcom/oplus/aiunit/vision/com;", "loader", "f", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/com;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmap", "", "c", "(Landroid/graphics/Bitmap;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/p3a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/qnm;)Lcom/oplus/aiunit/vision/p3a;", "Lcom/oplus/aiunit/vision/itm;", "selectedFrame", "slot", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;)Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "j", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/itm;)Ljava/util/List;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "d", "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;)Landroid/graphics/Bitmap;", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotMaskLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotMaskLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMaskLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1#2:175\n295#3,2:176\n*S KotlinDebug\n*F\n+ 1 TemplateSlotMaskLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMaskLoader\n*L\n28#1:176,2\n*E\n"})
/* loaded from: classes2.dex */
public final class i1n {

    @NotNull
    public static final i1n a = new i1n();

    @Nullable
    public final p3a a(@NotNull TemplateImageItem item, @Nullable qnm template) {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        List<p3a> listL;
        Intrinsics.checkNotNullParameter(item, "item");
        Object obj = null;
        if (template == null || (imagePalette = template.getImagePalette()) == null || (listL = imagePalette.l()) == null) {
            return null;
        }
        for (Object obj2 : listL) {
            p3a p3aVar = (p3a) obj2;
            if ((item.getWidgetId() != null && Intrinsics.areEqual(p3aVar.getWidgetId(), item.getWidgetId())) || ((item.getRelatedId() != null && Intrinsics.areEqual(p3aVar.getRelatedId(), item.getRelatedId())) || (item.getSourceUri() != null && Intrinsics.areEqual(p3aVar.getDefaultSrcRel(), item.getSourceUri())))) {
                obj = obj2;
                break;
            }
        }
        return (p3a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043 A[PHI: r1
  0x0043: PHI (r1v2 android.graphics.Bitmap) = (r1v1 android.graphics.Bitmap), (r1v13 android.graphics.Bitmap), (r1v14 android.graphics.Bitmap) binds: [B:3:0x002b, B:9:0x003b, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem b(@NotNull TemplateImageItem item, @NotNull qnm template, @Nullable TemplateFrameItem selectedFrame) {
        Bitmap bitmap;
        boolean zE;
        String strC;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(template, "template");
        p3a p3aVarA = a(item, template);
        com assetLoader = template.getAssetLoader();
        Bitmap bitmapG = g(item, template, selectedFrame, p3aVarA, assetLoader);
        Bitmap bitmapH = h(item, template, selectedFrame, p3aVarA, assetLoader);
        Bitmap bitmapJ = j(item, template, selectedFrame, p3aVarA, assetLoader);
        Bitmap border = item.getBorder();
        String str = null;
        if (border != null) {
            bitmap = border;
        } else {
            border = (p3aVarA == null || (strC = p3aVarA.getBorderRel()) == null) ? null : assetLoader.a(strC);
            if (border == null) {
                if (selectedFrame != null) {
                    border = selectedFrame.g();
                    bitmap = border;
                } else {
                    bitmap = null;
                }
            }
        }
        String bgShadeMask = item.getBgShadeMask();
        if (bgShadeMask == null) {
            bgShadeMask = selectedFrame != null ? selectedFrame.d() : null;
            if (bgShadeMask == null) {
                com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template.getImagePalette();
                bgShadeMask = imagePalette != null ? imagePalette.getElementBgShadeMaskPath() : null;
            }
        }
        if (item.getBgShadeMask() != null) {
            zE = item.getBgShadeNotTint();
        } else if (selectedFrame == null) {
            zE = false;
        } else {
            TemplateFrameItem itmVar = selectedFrame.d() != null ? selectedFrame : null;
            if (itmVar != null) {
                zE = itmVar.e();
            }
        }
        String overlayMaskPath = item.getOverlayMaskPath();
        if (overlayMaskPath == null) {
            overlayMaskPath = f(p3aVarA != null ? p3aVarA.getOverlayMaskRel() : null, assetLoader);
        }
        String bgMaskPath = item.getBgMaskPath();
        if (bgMaskPath == null) {
            bgMaskPath = f(p3aVarA != null ? p3aVarA.getBgMaskRel() : null, assetLoader);
            if (bgMaskPath == null && (selectedFrame == null || (bgMaskPath = selectedFrame.b()) == null || StringsKt.isBlank(bgMaskPath))) {
                bgMaskPath = null;
            }
        }
        String fgMaskPath = item.getFgMaskPath();
        if (fgMaskPath == null) {
            fgMaskPath = f(p3aVarA != null ? p3aVarA.getFgMaskRel() : null, assetLoader);
            if (fgMaskPath == null && (selectedFrame == null || (fgMaskPath = selectedFrame.h()) == null || StringsKt.isBlank(fgMaskPath))) {
                fgMaskPath = null;
            }
        }
        String videoFgMaskPath = item.getVideoFgMaskPath();
        if (videoFgMaskPath == null) {
            videoFgMaskPath = f(p3aVarA != null ? p3aVarA.getVideoFgMaskRel() : null, assetLoader);
            if (videoFgMaskPath == null && (selectedFrame == null || (videoFgMaskPath = selectedFrame.p()) == null || StringsKt.isBlank(videoFgMaskPath))) {
                videoFgMaskPath = null;
            }
        }
        String borderPath = item.getBorderPath();
        if (borderPath == null) {
            String strF = f(p3aVarA != null ? p3aVarA.getBorderRel() : null, assetLoader);
            if (strF != null || (selectedFrame != null && (strF = selectedFrame.f()) != null && !StringsKt.isBlank(strF))) {
                str = strF;
            }
        } else {
            str = borderPath;
        }
        List<TemplateGuideLine> listI = i(p3aVarA, selectedFrame);
        if (bitmapG == item.getBgMask() && bitmapH == item.getFgMask() && bitmapJ == item.getVideoFgMask() && bitmap == item.getBorder() && Intrinsics.areEqual(bgShadeMask, item.getBgShadeMask()) && zE == item.getBgShadeNotTint() && Intrinsics.areEqual(overlayMaskPath, item.getOverlayMaskPath()) && Intrinsics.areEqual(bgMaskPath, item.getBgMaskPath()) && Intrinsics.areEqual(fgMaskPath, item.getFgMaskPath()) && Intrinsics.areEqual(videoFgMaskPath, item.getVideoFgMaskPath()) && Intrinsics.areEqual(str, item.getBorderPath()) && Intrinsics.areEqual(listI, item.getGuideLines())) {
            return item;
        }
        return TemplateImageItem.copy$default(item, null, null, overlayMaskPath, bgMaskPath, fgMaskPath, videoFgMaskPath, str, null, null, bitmapG, bitmapH, bitmapJ, bitmap, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, bgShadeMask, zE, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, listI, -7805, -3073, 1, null);
    }

    public final boolean c(@Nullable Bitmap bitmap) {
        return bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    @Nullable
    public final Bitmap d(@NotNull p3a slot, @NotNull com loader) {
        String strT;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (!slot.getPenetrationEnabled() || (strT = slot.getFgMaskRel()) == null) {
            return null;
        }
        return loader.a(strT);
    }

    @Nullable
    public final Bitmap e(@NotNull p3a slot, @NotNull com loader) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(loader, "loader");
        String strE = slot.getVideoFgMaskRel();
        if (strE != null) {
            return loader.a(strE);
        }
        return null;
    }

    @Nullable
    public final String f(@Nullable String rel, @NotNull com loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (rel == null) {
            return null;
        }
        if (StringsKt.isBlank(rel)) {
            rel = null;
        }
        if (rel == null) {
            return null;
        }
        if (new File(rel).isAbsolute()) {
            return rel;
        }
        File fileC = loader.c(rel);
        if (fileC != null) {
            return fileC.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public final Bitmap g(@NotNull TemplateImageItem item, @NotNull qnm template, @Nullable TemplateFrameItem selectedFrame, @Nullable p3a slot, @NotNull com loader) {
        String strB;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Bitmap bgMask = item.getBgMask();
        if (bgMask != null) {
            return bgMask;
        }
        Bitmap bitmapA = (slot == null || (strB = slot.getBgMaskRel()) == null) ? null : loader.a(strB);
        if (bitmapA != null) {
            return bitmapA;
        }
        if (selectedFrame != null) {
            return selectedFrame.c();
        }
        return null;
    }

    @Nullable
    public final Bitmap h(@NotNull TemplateImageItem item, @NotNull qnm template, @Nullable TemplateFrameItem selectedFrame, @Nullable p3a slot, @NotNull com loader) {
        String strT;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Bitmap fgMask = item.getFgMask();
        if (fgMask != null) {
            return fgMask;
        }
        Bitmap bitmapA = (slot == null || (strT = slot.getFgMaskRel()) == null) ? null : loader.a(strT);
        if (bitmapA != null) {
            return bitmapA;
        }
        if (selectedFrame != null) {
            return selectedFrame.i();
        }
        return null;
    }

    @NotNull
    public final List<TemplateGuideLine> i(@Nullable p3a slot, @Nullable TemplateFrameItem selectedFrame) {
        List<TemplateLine> listU;
        List<TemplateGuideLine> listJ;
        List<TemplateGuideLine> listB = null;
        if (selectedFrame != null && (listJ = selectedFrame.j()) != null) {
            if (listJ.isEmpty()) {
                listJ = null;
            }
            if (listJ != null) {
                return listJ;
            }
        }
        if (slot != null && (listU = slot.u()) != null) {
            listB = ntm.b(listU);
        }
        return listB == null ? CollectionsKt.emptyList() : listB;
    }

    @Nullable
    public final Bitmap j(@NotNull TemplateImageItem item, @NotNull qnm template, @Nullable TemplateFrameItem selectedFrame, @Nullable p3a slot, @NotNull com loader) {
        Bitmap bitmapQ;
        String strE;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Bitmap videoFgMask = item.getVideoFgMask();
        if (videoFgMask != null) {
            return videoFgMask;
        }
        Bitmap bitmapA = (slot == null || (strE = slot.getVideoFgMaskRel()) == null) ? null : loader.a(strE);
        if (bitmapA != null) {
            return bitmapA;
        }
        if (selectedFrame == null || (bitmapQ = selectedFrame.q()) == null || !a.c(bitmapQ)) {
            return null;
        }
        return bitmapQ;
    }

    @Nullable
    public final Bitmap k(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bgMask = item.getBgMask();
        if (bgMask == null || !a.c(bgMask)) {
            return null;
        }
        return bgMask;
    }

    @Nullable
    public final Bitmap l(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap fgMask = item.getFgMask();
        if (fgMask == null || !a.c(fgMask)) {
            return null;
        }
        return fgMask;
    }

    @Nullable
    public final Bitmap m(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap videoFgMask = item.getVideoFgMask();
        if (videoFgMask == null || !a.c(videoFgMask)) {
            return null;
        }
        return videoFgMask;
    }
}

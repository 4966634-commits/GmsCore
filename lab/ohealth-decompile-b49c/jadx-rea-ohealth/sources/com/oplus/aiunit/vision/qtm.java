package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b%\u0010&Jc\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010\u0015J)\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/qtm;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/p3a;", "slot", "Lcom/oplus/aiunit/vision/com;", "loader", "", "dataSourceId", "", "isMultiPalette", "videoDof", "frameSplit", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "contentType", "Lcom/oplus/aiunit/vision/hen;", "timePalette", "timeStyleId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "f", "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;Ljava/lang/String;ZZZLcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;Lcom/oplus/aiunit/vision/hen;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "palette", "Lcom/oplus/aiunit/vision/l78;", "framePalette", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;Lcom/oplus/aiunit/vision/com;Lcom/oplus/aiunit/vision/l78;Lcom/oplus/aiunit/vision/hen;Ljava/lang/String;)Ljava/util/List;", "items", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;Lcom/oplus/aiunit/vision/com;Ljava/util/List;)Ljava/util/List;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;Lcom/oplus/aiunit/vision/com;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/hen;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "j", "item", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "reason", "k", "(Lcom/oplus/aiunit/vision/p3a;Lcom/oplus/aiunit/vision/com;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageItemFactory.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItemFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n1#2:360\n1#2:373\n1#2:391\n295#3,2:361\n1617#3,9:363\n1869#3:372\n1870#3:374\n1626#3:375\n1573#3:376\n1604#3,4:377\n1617#3,9:381\n1869#3:390\n1870#3:392\n1626#3:393\n*S KotlinDebug\n*F\n+ 1 TemplateImageItemFactory.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItemFactory\n*L\n278#1:373\n354#1:391\n136#1:361,2\n278#1:363,9\n278#1:372\n278#1:374\n278#1:375\n308#1:376\n308#1:377,4\n354#1:381,9\n354#1:390\n354#1:392\n354#1:393\n*E\n"})
/* loaded from: classes2.dex */
public final class qtm {

    @NotNull
    public static final qtm a = new qtm();

    public static /* synthetic */ List b(qtm qtmVar, com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar, com comVar, l78 l78Var, hen henVar, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            l78Var = null;
        }
        if ((i & 8) != 0) {
            henVar = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return qtmVar.a(aVar, comVar, l78Var, henVar, str);
    }

    public static /* synthetic */ TemplateImageItem g(qtm qtmVar, p3a p3aVar, com comVar, String str, boolean z, boolean z2, boolean z3, ImageContentType imageContentType, hen henVar, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = false;
        }
        if ((i & 64) != 0) {
            imageContentType = ImageContentType.NORMAL;
        }
        if ((i & 128) != 0) {
            henVar = null;
        }
        if ((i & 256) != 0) {
            str2 = null;
        }
        return qtmVar.f(p3aVar, comVar, str, z, z2, z3, imageContentType, henVar, str2);
    }

    public static /* synthetic */ TemplateImageItem i(qtm qtmVar, p3a p3aVar, com comVar, ImageContentType imageContentType, int i, Object obj) {
        if ((i & 4) != 0) {
            imageContentType = ImageContentType.NORMAL;
        }
        return qtmVar.h(p3aVar, comVar, imageContentType);
    }

    @NotNull
    public final List<TemplateImageItem> a(@NotNull com.heytap.health.watchface.business.creation.category.template.engine.palette.a palette, @NotNull com loader, @Nullable l78 framePalette, @Nullable hen timePalette, @Nullable String timeStyleId) {
        ArrayList arrayList;
        List<TemplateImageItem> listB;
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(loader, "loader");
        String strD = palette.getContentType().isMulti() ? null : palette.d();
        boolean zIsMulti = palette.getContentType().isMulti();
        List<p3a> listE = palette.e();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            TemplateImageItem templateImageItemF = a.f((p3a) it.next(), loader, strD, zIsMulti, palette.getSupportsVideoDof(), palette.getSupportsFrameSplit(), palette.getContentType(), timePalette, timeStyleId);
            if (templateImageItemF != null) {
                arrayList2.add(templateImageItemF);
            }
        }
        if (framePalette != null) {
            arrayList = arrayList2;
            listB = jtm.b(jtm.a, arrayList, framePalette, loader, false, 8, null);
            if (listB == null) {
            }
            return e(palette, loader, listB);
        }
        arrayList = arrayList2;
        listB = arrayList;
        return e(palette, loader, listB);
    }

    @NotNull
    public final List<TemplateImageItem> c(@NotNull com.heytap.health.watchface.business.creation.category.template.engine.palette.a palette, @NotNull com loader) {
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (!palette.getContentType().isMulti()) {
            return CollectionsKt.emptyList();
        }
        List<p3a> listG = palette.g();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            TemplateImageItem templateImageItemH = a.h((p3a) it.next(), loader, palette.getContentType());
            if (templateImageItemH != null) {
                arrayList.add(templateImageItemH);
            }
        }
        return arrayList;
    }

    public final TemplateImageItem d(TemplateImageItem item, p3a slot, com loader) {
        if (item.getLocked() || item.getEditVersion() > 0 || item.getUserImageReplaced()) {
            return item;
        }
        String defaultFgRel = slot != null ? slot.getDefaultFgRel() : null;
        String fgPath = item.getFgPath();
        if (fgPath == null || !new File(fgPath).exists()) {
            fgPath = null;
        }
        if (fgPath == null) {
            fgPath = k(slot, loader, "enrichMulti");
        }
        String str = fgPath;
        if (defaultFgRel != null && !StringsKt.isBlank(defaultFgRel) && str == null) {
            String widgetId = item.getWidgetId();
            File fileC = loader.c(defaultFgRel);
            hnp.g("TemplateImageItemFactory", "multi fgPath missing widgetId=" + widgetId + " rel=" + defaultFgRel + " root=" + (fileC != null ? fileC.getAbsolutePath() : null));
        }
        return TemplateImageItem.copy$default(item, null, str, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, true, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1073741827, -1, 3, null);
    }

    @NotNull
    public final List<TemplateImageItem> e(@NotNull com.heytap.health.watchface.business.creation.category.template.engine.palette.a palette, @NotNull com loader, @NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(items, "items");
        if (!palette.getContentType().isMulti()) {
            return items;
        }
        List<p3a> listE = palette.e();
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.d((TemplateImageItem) obj, (p3a) CollectionsKt.getOrNull(listE, i), loader));
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0175  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem f(@NotNull p3a slot, @NotNull com loader, @Nullable String dataSourceId, boolean isMultiPalette, boolean videoDof, boolean frameSplit, @NotNull ImageContentType contentType, @Nullable hen timePalette, @Nullable String timeStyleId) {
        Bitmap bitmapA;
        boolean defaultDofEnabled;
        boolean z;
        String absolutePath;
        String defaultBgRel;
        String absolutePath2;
        File fileC;
        File fileC2;
        File fileC3;
        File fileC4;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (slot.getLocked()) {
            return h(slot, loader, contentType);
        }
        if (slot.getIsVideoSlot()) {
            return j(slot, loader, dataSourceId, isMultiPalette, videoDof, frameSplit, contentType, timePalette, timeStyleId);
        }
        String defaultSrcRel = slot.getDefaultSrcRel();
        if (defaultSrcRel == null || (bitmapA = loader.a(defaultSrcRel)) == null) {
            return null;
        }
        MatchedColorInfo matchedColorInfoL = l(slot, timePalette, timeStyleId);
        String overlayMaskRel = slot.getOverlayMaskRel();
        Bitmap bitmapA2 = overlayMaskRel != null ? loader.a(overlayMaskRel) : null;
        String bgMaskRel = slot.getBgMaskRel();
        Bitmap bitmapA3 = bgMaskRel != null ? loader.a(bgMaskRel) : null;
        i1n i1nVar = i1n.a;
        Bitmap bitmapD = i1nVar.d(slot, loader);
        Bitmap bitmapE = i1nVar.e(slot, loader);
        String borderRel = slot.getBorderRel();
        Bitmap bitmapA4 = borderRel != null ? loader.a(borderRel) : null;
        boolean penetrationEnabled = slot.getPenetrationEnabled();
        String defaultFgRel = slot.getDefaultFgRel();
        String absolutePath3 = (defaultFgRel == null || (fileC4 = loader.c(defaultFgRel)) == null) ? null : fileC4.getAbsolutePath();
        if (isMultiPalette) {
            defaultDofEnabled = slot.getDefaultDofEnabled();
        } else {
            if ((slot.getDefaultDofEnabled() && absolutePath3 != null && !StringsKt.isBlank(absolutePath3)) || (penetrationEnabled && slot.getDefaultDofEnabled())) {
                z = true;
                File fileC5 = loader.c(defaultSrcRel);
                absolutePath = fileC5 == null ? fileC5.getAbsolutePath() : null;
                defaultBgRel = slot.getDefaultBgRel();
                if (defaultBgRel != null || (fileC3 = loader.c(defaultBgRel)) == null || (absolutePath2 = fileC3.getAbsolutePath()) == null) {
                    absolutePath2 = absolutePath;
                }
                if (!isMultiPalette) {
                    absolutePath3 = k(slot, loader, "fromImageSlot");
                } else if (penetrationEnabled && z) {
                    absolutePath3 = k(slot, loader, "fromImageSlot");
                } else if (absolutePath3 == null || StringsKt.isBlank(absolutePath3)) {
                    absolutePath3 = null;
                }
                String defaultBgShadeMaskRel = slot.getDefaultBgShadeMaskRel();
                String absolutePath4 = (defaultBgShadeMaskRel != null || (fileC2 = loader.c(defaultBgShadeMaskRel)) == null) ? null : fileC2.getAbsolutePath();
                String defaultDofBitmapRel = slot.getDefaultDofBitmapRel();
                String absolutePath5 = (defaultDofBitmapRel != null || (fileC = loader.c(defaultDofBitmapRel)) == null) ? null : fileC.getAbsolutePath();
                String defaultDofBitmapRel2 = slot.getDefaultDofBitmapRel();
                Bitmap bitmapA5 = defaultDofBitmapRel2 != null ? loader.a(defaultDofBitmapRel2) : null;
                String strF = i1nVar.f(slot.getOverlayMaskRel(), loader);
                String strF2 = i1nVar.f(slot.getBgMaskRel(), loader);
                String strF3 = i1nVar.f(slot.getFgMaskRel(), loader);
                String strF4 = i1nVar.f(slot.getVideoFgMaskRel(), loader);
                String strF5 = i1nVar.f(slot.getBorderRel(), loader);
                boolean defaultCutoutEnabled = slot.getDefaultCutoutEnabled();
                return slot.a(new TemplateImageItem(absolutePath2, absolutePath3, strF, strF2, strF3, strF4, strF5, bitmapA2, bitmapA, bitmapA3, bitmapD, bitmapE, bitmapA4, !z ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : FrontBgStatus.NOT_ADJUST, 0, 0, 0, 0, null, null, null, null, absolutePath != null ? defaultSrcRel : absolutePath, null, false, absolutePath, null, false, z, penetrationEnabled, isMultiPalette, contentType, false, slot.getEdgeLimit(), defaultCutoutEnabled, slot.getDefaultContentScale(), slot.getDefaultContentTranslateX(), slot.getDefaultContentTranslateY(), 0, 0, slot.getDefaultBgColorHex(), matchedColorInfoL, absolutePath4, false, absolutePath5, null, 0L, bitmapA5, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, videoDof, frameSplit, null, null, null, null, null, null, 230670336, -201365312, 3, null), dataSourceId);
            }
            defaultDofEnabled = false;
        }
        z = defaultDofEnabled;
        File fileC52 = loader.c(defaultSrcRel);
        if (fileC52 == null) {
        }
        defaultBgRel = slot.getDefaultBgRel();
        if (defaultBgRel != null) {
            absolutePath2 = absolutePath;
        }
        if (!isMultiPalette) {
        }
        String defaultBgShadeMaskRel2 = slot.getDefaultBgShadeMaskRel();
        if (defaultBgShadeMaskRel2 != null) {
        }
        String defaultDofBitmapRel3 = slot.getDefaultDofBitmapRel();
        if (defaultDofBitmapRel3 != null) {
        }
        String defaultDofBitmapRel22 = slot.getDefaultDofBitmapRel();
        Bitmap bitmapA52 = defaultDofBitmapRel22 != null ? loader.a(defaultDofBitmapRel22) : null;
        String strF6 = i1nVar.f(slot.getOverlayMaskRel(), loader);
        String strF22 = i1nVar.f(slot.getBgMaskRel(), loader);
        String strF32 = i1nVar.f(slot.getFgMaskRel(), loader);
        String strF42 = i1nVar.f(slot.getVideoFgMaskRel(), loader);
        String strF52 = i1nVar.f(slot.getBorderRel(), loader);
        boolean defaultCutoutEnabled2 = slot.getDefaultCutoutEnabled();
        return slot.a(new TemplateImageItem(absolutePath2, absolutePath3, strF6, strF22, strF32, strF42, strF52, bitmapA2, bitmapA, bitmapA3, bitmapD, bitmapE, bitmapA4, !z ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : FrontBgStatus.NOT_ADJUST, 0, 0, 0, 0, null, null, null, null, absolutePath != null ? defaultSrcRel : absolutePath, null, false, absolutePath, null, false, z, penetrationEnabled, isMultiPalette, contentType, false, slot.getEdgeLimit(), defaultCutoutEnabled2, slot.getDefaultContentScale(), slot.getDefaultContentTranslateX(), slot.getDefaultContentTranslateY(), 0, 0, slot.getDefaultBgColorHex(), matchedColorInfoL, absolutePath4, false, absolutePath5, null, 0L, bitmapA52, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, videoDof, frameSplit, null, null, null, null, null, null, 230670336, -201365312, 3, null), dataSourceId);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem h(@NotNull p3a slot, @NotNull com loader, @NotNull ImageContentType contentType) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        String defaultBgRel = slot.getDefaultBgRel();
        if (defaultBgRel == null) {
            defaultBgRel = slot.getDefaultSrcRel();
            if (defaultBgRel == null) {
                return null;
            }
        } else {
            if (StringsKt.isBlank(defaultBgRel)) {
                defaultBgRel = null;
            }
            if (defaultBgRel == null) {
            }
        }
        Bitmap bitmapA = loader.a(defaultBgRel);
        if (bitmapA == null) {
            return null;
        }
        String borderRel = slot.getBorderRel();
        Bitmap bitmapA2 = borderRel != null ? loader.a(borderRel) : null;
        File fileC = loader.c(defaultBgRel);
        String absolutePath = fileC != null ? fileC.getAbsolutePath() : null;
        String strF = i1n.a.f(slot.getBorderRel(), loader);
        boolean defaultCutoutEnabled = slot.getDefaultCutoutEnabled();
        FrontBgStatus frontBgStatus = FrontBgStatus.NOT_ADJUST;
        float defaultContentScale = slot.getDefaultContentScale();
        float defaultContentTranslateX = slot.getDefaultContentTranslateX();
        float defaultContentTranslateY = slot.getDefaultContentTranslateY();
        String str = absolutePath == null ? defaultBgRel : absolutePath;
        String widgetId = slot.getWidgetId();
        TemplateRect rect = slot.getRect();
        int x = rect != null ? rect.getX() : 0;
        TemplateRect rect2 = slot.getRect();
        String str2 = absolutePath;
        return slot.a(new TemplateImageItem(str2, null, null, null, null, null, strF, null, bitmapA, null, null, null, bitmapA2, frontBgStatus, x, rect2 != null ? rect2.getY() : 0, slot.getWidthPx(), slot.getHeightPx(), widgetId, null, null, null, str, null, false, str2, null, false, false, false, false, contentType, true, false, defaultCutoutEnabled, defaultContentScale, defaultContentTranslateX, defaultContentTranslateY, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, 230166204, -62, 3, null), null);
    }

    public final TemplateImageItem j(p3a slot, com loader, String dataSourceId, boolean isMultiPalette, boolean videoDof, boolean frameSplit, ImageContentType contentType, hen timePalette, String timeStyleId) {
        Bitmap bitmapA;
        qtm qtmVar;
        hen henVar;
        String str;
        File fileC;
        File fileC2;
        File fileC3;
        File fileC4;
        File fileC5;
        File fileC6;
        File fileC7;
        String defaultSrcRel = slot.getDefaultSrcRel();
        String absolutePath = null;
        if (defaultSrcRel == null) {
            return null;
        }
        File fileC8 = loader.c(defaultSrcRel);
        String absolutePath2 = fileC8 != null ? fileC8.getAbsolutePath() : null;
        if (absolutePath2 == null || StringsKt.isBlank(absolutePath2)) {
            hnp.g("TemplateImageItemFactory", "fromVideoSlot miss video rel=" + defaultSrcRel + " widgetId=" + slot.getWidgetId());
            return null;
        }
        String coverRel = slot.getCoverRel();
        String absolutePath3 = (coverRel == null || (fileC7 = loader.c(coverRel)) == null) ? null : fileC7.getAbsolutePath();
        String defaultBgRel = slot.getDefaultBgRel();
        String absolutePath4 = (defaultBgRel == null || (fileC6 = loader.c(defaultBgRel)) == null) ? null : fileC6.getAbsolutePath();
        i1n i1nVar = i1n.a;
        Bitmap bitmapE = i1nVar.e(slot, loader);
        String bgMaskRel = slot.getBgMaskRel();
        Bitmap bitmapA2 = bgMaskRel != null ? loader.a(bgMaskRel) : null;
        String borderRel = slot.getBorderRel();
        Bitmap bitmapA3 = borderRel != null ? loader.a(borderRel) : null;
        String defaultBgShadeMaskRel = slot.getDefaultBgShadeMaskRel();
        String absolutePath5 = (defaultBgShadeMaskRel == null || (fileC5 = loader.c(defaultBgShadeMaskRel)) == null) ? null : fileC5.getAbsolutePath();
        String defaultDofBitmapRel = slot.getDefaultDofBitmapRel();
        String absolutePath6 = (defaultDofBitmapRel == null || (fileC4 = loader.c(defaultDofBitmapRel)) == null) ? null : fileC4.getAbsolutePath();
        String defaultDofBitmapRel2 = slot.getDefaultDofBitmapRel();
        if (defaultDofBitmapRel2 != null) {
            bitmapA = loader.a(defaultDofBitmapRel2);
            henVar = timePalette;
            str = timeStyleId;
            qtmVar = this;
        } else {
            bitmapA = null;
            qtmVar = this;
            henVar = timePalette;
            str = timeStyleId;
        }
        MatchedColorInfo matchedColorInfoL = qtmVar.l(slot, henVar, str);
        String strF = i1nVar.f(slot.getBgMaskRel(), loader);
        String strF2 = i1nVar.f(slot.getVideoFgMaskRel(), loader);
        String strF3 = i1nVar.f(slot.getBorderRel(), loader);
        boolean defaultDofEnabled = slot.getDefaultDofEnabled();
        boolean defaultCutoutEnabled = slot.getDefaultCutoutEnabled();
        boolean penetrationEnabled = slot.getPenetrationEnabled();
        boolean edgeLimit = slot.getEdgeLimit();
        FrontBgStatus frontBgStatus = slot.getDefaultDofEnabled() ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : FrontBgStatus.NOT_ADJUST;
        float defaultContentScale = slot.getDefaultContentScale();
        float defaultContentTranslateX = slot.getDefaultContentTranslateX();
        float defaultContentTranslateY = slot.getDefaultContentTranslateY();
        int defaultContentViewWidth = slot.getDefaultContentViewWidth();
        int defaultContentViewHeight = slot.getDefaultContentViewHeight();
        TemplateSlotMediaType templateSlotMediaTypeC = q3a.a.c(slot.getMediaType());
        if (!templateSlotMediaTypeC.isVideoLike()) {
            templateSlotMediaTypeC = null;
        }
        if (templateSlotMediaTypeC == null) {
            templateSlotMediaTypeC = TemplateSlotMediaType.VIDEO;
        }
        TemplateSlotMediaType templateSlotMediaType = templateSlotMediaTypeC;
        String videoMaskUriRel = slot.getVideoMaskUriRel();
        String absolutePath7 = (videoMaskUriRel == null || (fileC3 = loader.c(videoMaskUriRel)) == null) ? null : fileC3.getAbsolutePath();
        String videoStrokeMaskUriRel = slot.getVideoStrokeMaskUriRel();
        String absolutePath8 = (videoStrokeMaskUriRel == null || (fileC2 = loader.c(videoStrokeMaskUriRel)) == null) ? null : fileC2.getAbsolutePath();
        String videoFusedUriRel = slot.getVideoFusedUriRel();
        if (videoFusedUriRel != null && (fileC = loader.c(videoFusedUriRel)) != null) {
            absolutePath = fileC.getAbsolutePath();
        }
        return rtm.d(slot.a(new TemplateImageItem(absolutePath4, null, null, strF, null, strF2, strF3, null, null, bitmapA2, null, bitmapE, bitmapA3, frontBgStatus, 0, 0, 0, 0, null, null, null, null, absolutePath2, absolutePath3, false, null, absolutePath2, true, defaultDofEnabled, penetrationEnabled, isMultiPalette, contentType, false, edgeLimit, defaultCutoutEnabled, defaultContentScale, defaultContentTranslateX, defaultContentTranslateY, defaultContentViewWidth, defaultContentViewHeight, slot.getDefaultBgColorHex(), matchedColorInfoL, absolutePath5, false, absolutePath6, null, 0L, bitmapA, templateSlotMediaType, absolutePath7, absolutePath8, absolutePath, slot.getVideoFusionModeName(), 0.0f, 0.0f, 0.0f, 0.0f, null, videoDof, frameSplit, null, null, null, null, null, null, 20956308, -203397120, 3, null), dataSourceId));
    }

    public final String k(p3a slot, com loader, String reason) {
        String defaultFgRel;
        if (slot != null && (defaultFgRel = slot.getDefaultFgRel()) != null) {
            if (StringsKt.isBlank(defaultFgRel)) {
                defaultFgRel = null;
            }
            if (defaultFgRel != null) {
                File fileC = loader.c(defaultFgRel);
                absolutePath = fileC != null ? fileC.getAbsolutePath() : null;
                if (absolutePath == null) {
                    hnp.g("TemplateImageItemFactory", reason + " fgPath resolve miss widgetId=" + slot.getWidgetId() + " rel=" + defaultFgRel);
                }
            }
        }
        return absolutePath;
    }

    public final MatchedColorInfo l(p3a slot, hen timePalette, String timeStyleId) {
        TimeStyleChoice timeStyleChoiceL;
        ColorChoice next;
        MatchedColorInfo defaultMatchedColor = slot.getDefaultMatchedColor();
        if (timePalette == null || (timeStyleChoiceL = timePalette.l(timeStyleId)) == null || !timeStyleChoiceL.getSupportColor()) {
            return defaultMatchedColor.withBgFallback(slot.getDefaultBgColorHex());
        }
        String time = defaultMatchedColor.getTime();
        if (time != null && !StringsKt.isBlank(time)) {
            hnp.d("TemplateImageItemFactory", "resolveMatchedColor matched config =" + defaultMatchedColor);
            return defaultMatchedColor;
        }
        Iterator<ColorChoice> it = timePalette.d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.equals(next.getId(), "AUTO", true)) {
                break;
            }
        }
        ColorChoice colorChoice = next;
        String rawValue = colorChoice != null ? colorChoice.getRawValue() : null;
        hnp.d("TemplateImageItemFactory", "resolveMatchedColor autoValue=" + rawValue);
        if (rawValue == null) {
            rawValue = slot.getDefaultBgColorHex();
        }
        return new MatchedColorInfo(timeStyleId, rawValue, slot.getDefaultBgColorHex());
    }
}

package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jtm;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/mtm;", "sub", "", "onlyIfMissing", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/mtm;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "items", "Lcom/oplus/aiunit/vision/l78;", "framePalette", "Lcom/oplus/aiunit/vision/com;", "loader", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/l78;Lcom/oplus/aiunit/vision/com;Z)Ljava/util/List;", "", "index", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "d", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/itm;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateFrameMaskApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateFrameMaskApplier.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameMaskApplier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1#2:157\n1573#3:158\n1604#3,4:159\n1563#3:163\n1634#3,3:164\n*S KotlinDebug\n*F\n+ 1 TemplateFrameMaskApplier.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameMaskApplier\n*L\n111#1:158\n111#1:159,4\n116#1:163\n116#1:164,3\n*E\n"})
/* loaded from: classes2.dex */
public final class jtm {

    @NotNull
    public static final jtm a = new jtm();

    public static /* synthetic */ List b(jtm jtmVar, List list, l78 l78Var, com comVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return jtmVar.a(list, l78Var, comVar, z);
    }

    public static final TemplateFrameSubContent c(FrameSlot n78Var, com comVar, int i) {
        List<FrameSubSlot> listM = n78Var.m();
        if (i >= listM.size()) {
            return null;
        }
        return TemplateUiStateDefaultsMerger.a.p(listM.get(i), comVar, true, n78Var.f());
    }

    @NotNull
    public final List<TemplateImageItem> a(@NotNull List<TemplateImageItem> items, @NotNull l78 framePalette, @NotNull com loader, boolean onlyIfMissing) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(framePalette, "framePalette");
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (!items.isEmpty()) {
            Iterator<T> it = framePalette.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((FrameSlot) next).getId(), framePalette.getCurrentId())) {
                    break;
                }
            }
            FrameSlot n78Var = (FrameSlot) next;
            if (n78Var != null) {
                int i = 0;
                if (items.size() == n78Var.m().size() && !n78Var.m().isEmpty()) {
                    List<TemplateImageItem> list = items;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(a.e((TemplateImageItem) obj, c(n78Var, loader, i), onlyIfMissing));
                        i = i2;
                    }
                    return arrayList;
                }
                TemplateFrameSubContent templateFrameSubContentC = c(n78Var, loader, 0);
                if (templateFrameSubContentC != null) {
                    List<TemplateImageItem> list2 = items;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        TemplateImageItem templateImageItemE = a.e((TemplateImageItem) it2.next(), templateFrameSubContentC, onlyIfMissing);
                        if (templateImageItemE.isVideoSlot() && (i = i + 1) > 6) {
                            hnp.d("TemplateFrameMaskApplier", "applyFrame overQuota freeze widgetId=" + templateImageItemE.getWidgetId() + " count=" + i + " max=6");
                            templateImageItemE = TemplateImageItem.copy$default(templateImageItemE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -16777217, -1, 3, null);
                        }
                        arrayList2.add(templateImageItemE);
                    }
                    return arrayList2;
                }
            }
        }
        return items;
    }

    @NotNull
    public final TemplateImageItem d(int index, @NotNull TemplateImageItem item, @NotNull TemplateFrameItem frameItem, boolean onlyIfMissing) {
        TemplateFrameSubContent templateFrameSubContent;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frameItem, "frameItem");
        if (frameItem.o().size() <= 1 || frameItem.o().size() <= index) {
            templateFrameSubContent = (TemplateFrameSubContent) CollectionsKt.firstOrNull((List) frameItem.o());
            if (templateFrameSubContent == null) {
                return item;
            }
        } else {
            templateFrameSubContent = frameItem.o().get(index);
        }
        return e(item, templateFrameSubContent, onlyIfMissing);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0188  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem e(@NotNull TemplateImageItem item, @Nullable TemplateFrameSubContent sub, boolean onlyIfMissing) {
        String border;
        String str;
        String bgShadeMask;
        List<TemplateGuideLine> guideLines;
        Intrinsics.checkNotNullParameter(item, "item");
        if (sub == null) {
            return item;
        }
        Bitmap bgMaskBitmap = (!onlyIfMissing || item.getBgMask() == null) ? sub.getBgMaskBitmap() : item.getBgMask();
        Bitmap borderBitmap = (!onlyIfMissing || item.getBorder() == null) ? sub.getBorderBitmap() : item.getBorder();
        Bitmap videoFgMaskBitmap = (!onlyIfMissing || item.getVideoFgMask() == null) ? sub.getVideoFgMaskBitmap() : item.getVideoFgMask();
        Bitmap fgMaskBitmap = (!onlyIfMissing || item.getFgMask() == null) ? sub.getFgMaskBitmap() : item.getFgMask();
        boolean z = fgMaskBitmap != null && (fgMaskBitmap.isRecycled() ^ true);
        boolean z2 = videoFgMaskBitmap != null && (videoFgMaskBitmap.isRecycled() ^ true);
        String videoFgMask = sub.getVideoFgMask();
        if (videoFgMask == null) {
            videoFgMask = item.getVideoFgMaskPath();
        } else {
            if (StringsKt.isBlank(videoFgMask)) {
                videoFgMask = null;
            }
            if (videoFgMask == null) {
            }
        }
        String str2 = videoFgMask;
        String bgMask = sub.getBgMask();
        if (bgMask == null) {
            bgMask = item.getBgMaskPath();
        } else {
            if (StringsKt.isBlank(bgMask)) {
                bgMask = null;
            }
            if (bgMask == null) {
            }
        }
        String str3 = bgMask;
        String fgMask = sub.getFgMask();
        if (fgMask == null) {
            fgMask = item.getFgMaskPath();
        } else {
            if (StringsKt.isBlank(fgMask)) {
                fgMask = null;
            }
            if (fgMask == null) {
            }
        }
        String str4 = fgMask;
        if (!onlyIfMissing || item.getBorderPath() == null) {
            border = sub.getBorder();
            if (border == null || StringsKt.isBlank(border)) {
                str = null;
            }
            bgShadeMask = sub.getBgShadeMask();
            if (bgShadeMask == null) {
                bgShadeMask = item.getBgShadeMask();
            }
            String str5 = bgShadeMask;
            boolean bgShadeNotTint = sub.getBgShadeMask() == null ? sub.getBgShadeNotTint() : item.getBgShadeNotTint();
            List<TemplateGuideLine> listI = sub.i();
            guideLines = listI.isEmpty() ? null : listI;
            if (guideLines == null) {
                guideLines = item.getGuideLines();
            }
            return TemplateImageItem.copy$default(TemplateImageItem.copy$default(item, null, null, null, str3, str4, str2, str, null, null, bgMaskBitmap, fgMaskBitmap, videoFgMaskBitmap, borderBitmap, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, z, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, str5, bgShadeNotTint, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, guideLines, -536878713, -3073, 1, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, (!z2 || z) ? item.getDofEnabled() : false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        }
        border = item.getBorderPath();
        str = border;
        bgShadeMask = sub.getBgShadeMask();
        if (bgShadeMask == null) {
        }
        String str52 = bgShadeMask;
        boolean bgShadeNotTint2 = sub.getBgShadeMask() == null ? sub.getBgShadeNotTint() : item.getBgShadeNotTint();
        List<TemplateGuideLine> listI2 = sub.i();
        if (listI2.isEmpty()) {
        }
        if (guideLines == null) {
        }
        return TemplateImageItem.copy$default(TemplateImageItem.copy$default(item, null, null, null, str3, str4, str2, str, null, null, bgMaskBitmap, fgMaskBitmap, videoFgMaskBitmap, borderBitmap, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, z, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, str52, bgShadeNotTint2, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, guideLines, -536878713, -3073, 1, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, (!z2 || z) ? item.getDofEnabled() : false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
    }
}

package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ5\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ[\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\b2$\u0010!\u001a \u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/vum;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "index", "", "packagedRootDir", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "items", "j", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Landroid/graphics/Bitmap;", "existing", "path", "k", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;", "packRoot", "slotIndex", "layerPrefix", "", "allowSlotFallback", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)Ljava/lang/String;", "o", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Ljava/lang/String;", TtmlNode.TAG_P, "n", "Lkotlin/Function3;", "fallback", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Lkotlin/jvm/functions/Function3;)Ljava/lang/String;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateInstallImageHydrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateInstallImageHydrator.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallImageHydrator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n1#2:304\n1573#3:305\n1604#3,4:306\n*S KotlinDebug\n*F\n+ 1 TemplateInstallImageHydrator.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallImageHydrator\n*L\n182#1:305\n182#1:306,4\n*E\n"})
/* loaded from: classes2.dex */
public final class vum {

    @NotNull
    public static final vum a = new vum();

    public static final String g(String str, String str2, int i) {
        return pym.a.g(str, str2, i);
    }

    public static final String h(String str, String str2, int i) {
        return pym.a.m(str, str2, i);
    }

    public static final String i(String str, String str2, int i) {
        return pym.a.f(str, str2, i);
    }

    public final Bitmap d(TemplateImageItem item, int slotIndex, String packRoot) {
        List listListOfNotNull;
        String str;
        Object objM4889constructorimpl;
        Bitmap bitmap;
        if (item.isVideoType()) {
            pym pymVar = pym.a;
            listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{pymVar.o(item.getCover(), packRoot), pymVar.j(packRoot, item.getWidgetId(), slotIndex, "src"), pymVar.o(item.getPresetImagePath(), packRoot), stm.a.n(item), pymVar.o(item.getFgPath(), packRoot), pymVar.o(item.getBgPath(), packRoot)});
        } else {
            pym pymVar2 = pym.a;
            listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{pymVar2.o(item.getSourceUri(), packRoot), pymVar2.o(item.getUserImagePath(), packRoot), pymVar2.o(item.getPresetImagePath(), packRoot), stm.a.n(item), pymVar2.o(item.getFgPath(), packRoot), pymVar2.o(item.getBgPath(), packRoot), pymVar2.j(packRoot, item.getWidgetId(), slotIndex, "src")});
        }
        Iterator it = CollectionsKt.distinct(listListOfNotNull).iterator();
        do {
            if (!it.hasNext()) {
                hnp.g("TemplateInstallImageHydrator", "decodeOrigin miss widgetId=" + item.getWidgetId() + " packRoot=" + packRoot + " bg=" + item.getBgPath() + " fg=" + item.getFgPath() + " src=" + item.getSourceUri() + " cover=" + item.getCover());
                return null;
            }
            str = (String) it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            bitmap = (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        } while (bitmap == null);
        hnp.d("TemplateInstallImageHydrator", "decodeOrigin ok widgetId=" + item.getWidgetId() + " from=" + str);
        return bitmap;
    }

    public final boolean e(TemplateImageItem item) {
        Boolean boolValueOf;
        String bgPath = item.getBgPath();
        Boolean boolValueOf2 = null;
        if (bgPath != null) {
            boolValueOf = Boolean.valueOf(pym.a.o(bgPath, null) != null || new File(bgPath).exists());
        } else {
            boolValueOf = null;
        }
        String fgPath = item.getFgPath();
        if (fgPath != null) {
            boolValueOf2 = Boolean.valueOf(pym.a.o(fgPath, null) != null || new File(fgPath).exists());
        }
        Boolean bool = Boolean.TRUE;
        return Intrinsics.areEqual(boolValueOf, bool) || Intrinsics.areEqual(boolValueOf2, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0345  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem f(@NotNull TemplateImageItem item, int index, @Nullable String packagedRootDir) throws IOException {
        String strO;
        String str;
        String strO2;
        String str2;
        String str3;
        String str4;
        vum vumVar;
        String str5;
        String str6;
        Bitmap bitmapD;
        Intrinsics.checkNotNullParameter(item, "item");
        pym pymVar = pym.a;
        String strC = pymVar.c(CollectionsKt.listOf(packagedRootDir), CollectionsKt.listOf(item));
        Integer numE = pymVar.e(item.getBgPath());
        int iIntValue = (numE == null && (numE = pymVar.e(item.getFgPath())) == null) ? index : numE.intValue();
        String str7 = strC;
        String strL = l(item.getBgPath(), str7, iIntValue, "bg", !item.isVideoSlot());
        String strL2 = l(item.getFgPath(), str7, iIntValue, "fg", false);
        if (item.isVideoType()) {
            strO = p(item.getSourceUri(), item, iIntValue, str7);
            if (strO == null) {
                strO = item.getSourceUri();
            }
        } else {
            strO = o(item.getSourceUri(), item, iIntValue, str7);
            if (strO == null) {
                strO = item.getSourceUri();
            }
        }
        String str8 = strO;
        if (item.isVideoType()) {
            String strO3 = o(item.getCover(), item, iIntValue, str7);
            if (strO3 == null) {
                strO3 = item.getCover();
            }
            str = strO3;
        } else {
            str = null;
        }
        if (item.isVideoType()) {
            strO2 = p(item.getUserImagePath(), item, iIntValue, str7);
            if (strO2 == null) {
                strO2 = item.getUserImagePath();
            }
        } else {
            strO2 = o(item.getUserImagePath(), item, iIntValue, str7);
            if (strO2 == null) {
                strO2 = item.getUserImagePath();
            }
        }
        String str9 = strO2;
        if (item.isVideoType()) {
            String strN = n(item.getVideoFusedUri(), item, iIntValue, str7);
            if (strN == null) {
                strN = item.getVideoFusedUri();
            }
            str2 = strN;
        } else {
            str2 = null;
        }
        if (item.isVideoType()) {
            String strM = m(item.getVideoMaskUri(), item, iIntValue, str7, new Function3() { // from class: com.oplus.aiunit.vision.sum
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return vum.g((String) obj, (String) obj2, ((Integer) obj3).intValue());
                }
            });
            str7 = str7;
            if (strM == null) {
                strM = item.getVideoMaskUri();
            }
            str3 = strM;
        } else {
            str3 = null;
        }
        if (item.isVideoType()) {
            String str10 = str7;
            String strM2 = m(item.getVideoStrokeMaskUri(), item, iIntValue, str10, new Function3() { // from class: com.oplus.aiunit.vision.tum
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return vum.h((String) obj, (String) obj2, ((Integer) obj3).intValue());
                }
            });
            str7 = str10;
            if (strM2 == null) {
                strM2 = item.getVideoStrokeMaskUri();
            }
            str4 = strM2;
        } else {
            str4 = null;
        }
        if (item.isVideoType()) {
            vumVar = this;
            String str11 = str7;
            String strM3 = vumVar.m(item.getStrokeBlackSourceVideoPath(), item, iIntValue, str11, new Function3() { // from class: com.oplus.aiunit.vision.uum
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return vum.i((String) obj, (String) obj2, ((Integer) obj3).intValue());
                }
            });
            str7 = str11;
            if (strM3 == null) {
                strM3 = item.getStrokeBlackSourceVideoPath();
            }
            str5 = strM3;
        } else {
            vumVar = this;
            str5 = null;
        }
        if (item.isVideoType()) {
            String strO4 = pymVar.o(item.getStrokeCoverImagePath(), str7);
            if (strO4 == null && (strO4 = pymVar.l(str7, item.getWidgetId(), iIntValue)) == null) {
                strO4 = item.getStrokeCoverImagePath();
            }
            str6 = strO4;
        } else {
            str6 = null;
        }
        String strO5 = pymVar.o(item.getPresetImagePath(), str7);
        if (strO5 == null) {
            strO5 = item.getPresetImagePath();
        }
        String str12 = strO5;
        String strO6 = pymVar.o(item.getDofBitmapPath(), str7);
        if (strO6 == null) {
            strO6 = (item.getDofEnabled() || item.getCutoutEnabled()) ? pymVar.j(str7, item.getWidgetId(), iIntValue, "dof") : item.getDofBitmapPath();
        }
        String str13 = strO6;
        String strO7 = pymVar.o(item.getBorderDofBitmapPath(), str7);
        if (strO7 == null) {
            strO7 = item.getStrokeParams().getEnabled() ? pymVar.j(str7, item.getWidgetId(), iIntValue, "stroke_border") : item.getBorderDofBitmapPath();
        }
        String str14 = strO7;
        String str15 = str7;
        int i = iIntValue;
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(item, strL, strL2, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str8, str, false, str12, str9, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, str13, null, 0L, null, item.getMediaType(), str3, str4, str2, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, str14, str6, str5, null, null, -113246212, 535883775, 3, null);
        TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, templateImageItemCopy$default.isVideoSlot() ? g3n.a.i(templateImageItemCopy$default) : templateImageItemCopy$default.getDofEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        Bitmap origin = templateImageItemCopy$default2.getOrigin();
        if (origin == null) {
            bitmapD = vumVar.d(templateImageItemCopy$default2, i, str15);
        } else {
            bitmapD = origin.isRecycled() ? null : origin;
            if (bitmapD == null) {
            }
        }
        Bitmap bitmap = bitmapD;
        long editVersion = 0;
        if (templateImageItemCopy$default2.getEditVersion() > 0) {
            editVersion = templateImageItemCopy$default2.getEditVersion();
        } else if (vumVar.e(templateImageItemCopy$default2)) {
            editVersion = 1;
        }
        return TemplateImageItem.copy$default(templateImageItemCopy$default2, null, null, null, null, null, null, null, null, bitmap, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, editVersion, vumVar.k(templateImageItemCopy$default2.getDofBitmap(), templateImageItemCopy$default2.getDofBitmapPath()), null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, vumVar.k(templateImageItemCopy$default2.getBorderDofBitmap(), templateImageItemCopy$default2.getBorderDofBitmapPath()), null, -257, -49153, 2, null);
    }

    @NotNull
    public final List<TemplateImageItem> j(@NotNull List<TemplateImageItem> items, @Nullable String packagedRootDir) {
        Intrinsics.checkNotNullParameter(items, "items");
        String strC = pym.a.c(CollectionsKt.listOf(packagedRootDir), items);
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.f((TemplateImageItem) obj, i, strC));
            i = i2;
        }
        return arrayList;
    }

    public final Bitmap k(Bitmap existing, String path) {
        if (existing != null) {
            if (existing.isRecycled() || existing.getWidth() <= 0 || existing.getHeight() <= 0) {
                existing = null;
            }
            if (existing != null) {
                return existing;
            }
        }
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path != null) {
            return ln1.b(path);
        }
        return null;
    }

    public final String l(String path, String packRoot, int slotIndex, String layerPrefix, boolean allowSlotFallback) {
        String strP;
        if (path != null && !StringsKt.isBlank(path)) {
            pym pymVar = pym.a;
            String strO = pymVar.o(path, packRoot);
            return strO != null ? strO : (!allowSlotFallback || packRoot == null || StringsKt.isBlank(packRoot) || (strP = pymVar.p(packRoot, slotIndex, layerPrefix)) == null) ? path : strP;
        }
        if (!allowSlotFallback || packRoot == null) {
            return null;
        }
        if (StringsKt.isBlank(packRoot)) {
            packRoot = null;
        }
        if (packRoot != null) {
            return pym.a.p(packRoot, slotIndex, layerPrefix);
        }
        return null;
    }

    public final String m(String path, TemplateImageItem item, int slotIndex, String packRoot, Function3<? super String, ? super String, ? super Integer, String> fallback) {
        String strO = pym.a.o(path, packRoot);
        return strO != null ? strO : fallback.invoke(packRoot, item.getWidgetId(), Integer.valueOf(slotIndex));
    }

    public final String n(String path, TemplateImageItem item, int slotIndex, String packRoot) {
        pym pymVar = pym.a;
        String strO = pymVar.o(path, packRoot);
        return strO != null ? strO : pymVar.i(packRoot, item.getWidgetId(), slotIndex);
    }

    public final String o(String path, TemplateImageItem item, int slotIndex, String packRoot) throws IOException {
        String strE;
        pym pymVar = pym.a;
        String strO = pymVar.o(path, packRoot);
        if (strO != null) {
            return strO;
        }
        String strJ = pymVar.j(packRoot, item.getWidgetId(), slotIndex, "src");
        if (strJ != null) {
            return strJ;
        }
        if (!item.getUserImageReplaced() || (strE = jvm.a.e(packRoot, item)) == null) {
            return null;
        }
        return strE;
    }

    public final String p(String path, TemplateImageItem item, int slotIndex, String packRoot) {
        pym pymVar = pym.a;
        String strO = pymVar.o(path, packRoot);
        return strO != null ? strO : pymVar.n(packRoot, item.getWidgetId(), slotIndex);
    }
}

package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b \u0010!J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b#\u0010$JI\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u00101J#\u00102\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b2\u00101J\u001f\u00104\u001a\u0002032\u0006\u0010\u0015\u001a\u0002032\u0006\u0010\u0016\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J/\u00108\u001a\u0004\u0018\u00010\b2\b\u00106\u001a\u0004\u0018\u00010\b2\b\u00107\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b8\u00109J/\u0010=\u001a\u00020:2\u0006\u0010\u0015\u001a\u00020:2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0010H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/pum;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/x2n;", "state", "", "restoredPackagedRootDir", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;)Lcom/oplus/aiunit/vision/x2n;", "Lcom/oplus/aiunit/vision/qnm;", "template", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/f2n;", "slots", "c", "(Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;)Ljava/util/List;", "current", "restored", "k", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ltm;", "selectedFrameId", "n", "(Lcom/oplus/aiunit/vision/ltm;Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;)Lcom/oplus/aiunit/vision/ltm;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "restoredItems", "packRoot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Ljava/util/List;", "items", "d", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "palette", "Lcom/oplus/aiunit/vision/com;", "loader", "Lcom/oplus/aiunit/vision/l78;", "framePalette", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;Lcom/oplus/aiunit/vision/com;Ljava/util/List;Ljava/lang/String;Lcom/oplus/aiunit/vision/l78;)Ljava/util/List;", "preset", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "candidate", "fallback", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/z4n;", "Lcom/oplus/aiunit/vision/x4n;", "restoredSlots", "j", "(Lcom/oplus/aiunit/vision/z4n;Lcom/oplus/aiunit/vision/qnm;Ljava/util/List;)Lcom/oplus/aiunit/vision/z4n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateInstallConfigRestoreMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateInstallConfigRestoreMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateInstallConfigRestoreMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1#2:503\n1761#3,3:504\n295#3,2:507\n295#3,2:509\n1208#3,2:511\n1236#3,4:513\n1563#3:517\n1634#3,3:518\n1761#3,3:521\n1761#3,3:524\n295#3,2:527\n295#3,2:529\n774#3:531\n865#3,2:532\n1208#3,2:534\n1236#3,4:536\n1573#3:540\n1604#3,4:541\n1208#3,2:545\n1236#3,4:547\n1563#3:551\n1634#3,3:552\n1208#3,2:555\n1236#3,4:557\n1563#3:561\n1634#3,2:562\n295#3,2:564\n295#3,2:566\n295#3,2:568\n1636#3:570\n*S KotlinDebug\n*F\n+ 1 TemplateInstallConfigRestoreMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateInstallConfigRestoreMapper\n*L\n51#1:504,3\n53#1:507,2\n77#1:509,2\n112#1:511,2\n112#1:513,4\n113#1:517\n113#1:518,3\n151#1:521,3\n152#1:524,3\n165#1:527,2\n172#1:529,2\n200#1:531\n200#1:532,2\n201#1:534,2\n201#1:536,4\n202#1:540\n202#1:541,4\n254#1:545,2\n254#1:547,4\n256#1:551\n256#1:552,3\n462#1:555,2\n462#1:557,4\n463#1:561\n463#1:562,2\n465#1:564,2\n471#1:566,2\n472#1:568,2\n463#1:570\n*E\n"})
/* loaded from: classes2.dex */
public final class pum {

    @NotNull
    public static final pum a = new pum();

    public static /* synthetic */ String f(pum pumVar, TemplateInstallConfig templateInstallConfig, qnm qnmVar, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return pumVar.e(templateInstallConfig, qnmVar, str);
    }

    public final List<TemplateImageItem> a(List<TemplateImageItem> restoredItems, qnm template, String packRoot) throws IOException {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        com assetLoader;
        String str;
        int i;
        if (template != null && (imagePalette = template.getImagePalette()) != null && (assetLoader = template.getAssetLoader()) != null) {
            l78 framePalette = template.getFramePalette();
            if (restoredItems.isEmpty()) {
                restoredItems = qtm.b(qtm.a, imagePalette, assetLoader, framePalette, null, null, 24, null);
                str = packRoot;
            } else {
                ImageContentType contentType = imagePalette.getContentType();
                if (contentType.isMulti() || contentType.isLinkage()) {
                    str = packRoot;
                    List listB = qtm.b(qtm.a, imagePalette, assetLoader, framePalette, null, null, 24, null);
                    if (!listB.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = restoredItems.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            String widgetId = ((TemplateImageItem) next).getWidgetId();
                            if (((widgetId == null || StringsKt.isBlank(widgetId)) ? 1 : 0) == 0) {
                                arrayList.add(next);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
                        for (Object obj : arrayList) {
                            linkedHashMap.put(((TemplateImageItem) obj).getWidgetId(), obj);
                        }
                        List list = listB;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (Object obj2 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            TemplateImageItem templateImageItemH = (TemplateImageItem) obj2;
                            TemplateImageItem templateImageItem = (TemplateImageItem) linkedHashMap.get(templateImageItemH.getWidgetId());
                            if (templateImageItem == null) {
                                templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(restoredItems, i);
                            }
                            if (templateImageItem != null) {
                                templateImageItemH = a.h(templateImageItemH, templateImageItem, str);
                            }
                            arrayList2.add(templateImageItemH);
                            i = i2;
                        }
                        restoredItems = qtm.a.e(imagePalette, assetLoader, arrayList2);
                    }
                } else {
                    restoredItems = g(imagePalette, assetLoader, restoredItems, packRoot, framePalette);
                    str = packRoot;
                }
            }
            return d(restoredItems, str);
        }
        return d(restoredItems, packRoot);
    }

    public final String b(String candidate, String fallback, String packRoot) {
        pym pymVar = pym.a;
        String strO = pymVar.o(candidate, packRoot);
        if (strO != null) {
            return strO;
        }
        String strO2 = pymVar.o(fallback, packRoot);
        return strO2 != null ? strO2 : (candidate == null || StringsKt.isBlank(candidate) || !new File(candidate).exists()) ? fallback : candidate;
    }

    public final List<TemplateTextState> c(List<TemplateTextState> slots, qnm template) {
        n7n textPalette;
        TextSlot textSlot;
        String align;
        TemplateTextState templateTextStateB;
        if (template != null && (textPalette = template.getTextPalette()) != null) {
            List<TextSlot> listJ = textPalette.j();
            if (!listJ.isEmpty()) {
                List<TextSlot> list = listJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(((TextSlot) obj).getSlotId(), obj);
                }
                List<TemplateTextState> list2 = slots;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (TemplateTextState templateTextState : list2) {
                    TextSlot textSlot2 = (TextSlot) linkedHashMap.get(templateTextState.getSlotId());
                    if (textSlot2 == null) {
                        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringAfterLast$default(templateTextState.getSlotId(), '_', (String) null, 2, (Object) null));
                        textSlot = (TextSlot) CollectionsKt.getOrNull(listJ, intOrNull != null ? intOrNull.intValue() : -1);
                    } else {
                        textSlot = textSlot2;
                    }
                    if (textSlot == null) {
                        templateTextStateB = TemplateTextState.b(templateTextState, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, textPalette.e(), textPalette.f(), textPalette.getDrawableSpacing(), null, false, textPalette.getForceNoTint(), 13107199, null);
                    } else {
                        Float maxFontSize = textSlot.getMaxFontSize();
                        Float minFontSize = textSlot.getMinFontSize();
                        Float maxWidth = textSlot.getMaxWidth();
                        String strE = textPalette.e();
                        String strF = textPalette.f();
                        Float drawableSpacing = textPalette.getDrawableSpacing();
                        boolean forceNoTint = textPalette.getForceNoTint();
                        if (textSlot2 == null || (align = textSlot2.getAlign()) == null) {
                            align = templateTextState.getAlign();
                        }
                        templateTextStateB = TemplateTextState.b(templateTextState, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, maxFontSize, minFontSize, maxWidth, strE, strF, drawableSpacing, align, textSlot.getSupportColor(), forceNoTint, 65535, null);
                    }
                    arrayList.add(templateTextStateB);
                }
                return arrayList;
            }
        }
        return slots;
    }

    public final List<TemplateImageItem> d(List<TemplateImageItem> items, String packRoot) {
        return vum.a.j(items, pym.a.c(CollectionsKt.listOfNotNull(packRoot), items));
    }

    @Nullable
    public final String e(@NotNull TemplateInstallConfig config, @Nullable qnm template, @Nullable String restoredPackagedRootDir) {
        Intrinsics.checkNotNullParameter(config, "config");
        pym pymVar = pym.a;
        List<String> listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{restoredPackagedRootDir, template != null ? template.getRootDir() : null});
        List<TemplateImageItem> image = config.getImage();
        if (image == null) {
            image = CollectionsKt.emptyList();
        }
        return pymVar.c(listListOfNotNull, image);
    }

    public final List<TemplateImageItem> g(com.heytap.health.watchface.business.creation.category.template.engine.palette.a palette, com loader, List<TemplateImageItem> restoredItems, String packRoot, l78 framePalette) throws IOException {
        TemplateImageItem templateImageItemCopy$default;
        List listB = qtm.b(qtm.a, palette, loader, framePalette, null, null, 24, null);
        if (listB.isEmpty()) {
            return restoredItems;
        }
        List list = listB;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((TemplateImageItem) obj).getWidgetId(), obj);
        }
        String strD = palette.d();
        List<TemplateImageItem> list2 = restoredItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (TemplateImageItem templateImageItem : list2) {
            TemplateImageItem templateImageItem2 = (TemplateImageItem) linkedHashMap.get(templateImageItem.getWidgetId());
            if (templateImageItem2 != null) {
                templateImageItemCopy$default = a.h(templateImageItem2, templateImageItem, packRoot);
            } else {
                TemplateImageItem templateImageItemB = palette.b(templateImageItem, strD);
                String widgetId = templateImageItem.getWidgetId();
                if (widgetId == null) {
                    widgetId = templateImageItemB.getWidgetId();
                }
                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemB, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, widgetId, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -262145, -1, 3, null);
            }
            arrayList.add(templateImageItemCopy$default);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[PHI: r3
  0x0018: PHI (r3v9 android.graphics.Bitmap) = (r3v1 android.graphics.Bitmap), (r3v10 android.graphics.Bitmap) binds: [B:14:0x0024, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem h(TemplateImageItem preset, TemplateImageItem restored, String packRoot) throws IOException {
        Bitmap bitmap;
        String sourceUri;
        String presetImagePath;
        String fgPath;
        String bgPath;
        Bitmap origin = restored.getOrigin();
        if (origin == null) {
            origin = preset.getOrigin();
            bitmap = (origin == null || origin.isRecycled()) ? null : origin;
        } else {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin == null) {
            }
        }
        boolean zIsVideoType = restored.isVideoType();
        String widgetId = restored.getWidgetId();
        if (widgetId == null) {
            widgetId = preset.getWidgetId();
        }
        String str = widgetId;
        String relatedId = restored.getRelatedId();
        if (relatedId == null) {
            relatedId = preset.getRelatedId();
        }
        String str2 = relatedId;
        String strB = (zIsVideoType && ((bgPath = restored.getBgPath()) == null || StringsKt.isBlank(bgPath))) ? null : b(restored.getBgPath(), preset.getBgPath(), packRoot);
        String strB2 = (zIsVideoType && ((fgPath = restored.getFgPath()) == null || StringsKt.isBlank(fgPath))) ? null : b(restored.getFgPath(), preset.getFgPath(), packRoot);
        boolean z = preset.getBehindTime() || restored.getBehindTime();
        if (restored.getUserImageReplaced()) {
            sourceUri = m(restored, packRoot);
        } else {
            sourceUri = restored.getSourceUri();
            if (sourceUri == null) {
                sourceUri = preset.getSourceUri();
            }
        }
        String str3 = sourceUri;
        String strL = restored.getMediaType().isVideoLike() ? l(restored, packRoot) : restored.getCover();
        boolean motionEnabled = restored.getMotionEnabled();
        if (restored.getUserImageReplaced()) {
            presetImagePath = restored.getPresetImagePath();
        } else {
            presetImagePath = restored.getPresetImagePath();
            if (presetImagePath == null) {
                presetImagePath = preset.getPresetImagePath();
            }
        }
        String str4 = presetImagePath;
        String strB3 = b(restored.getUserImagePath(), preset.getUserImagePath(), packRoot);
        boolean userImageReplaced = restored.getUserImageReplaced();
        boolean dofEnabled = restored.getDofEnabled();
        boolean cutoutEnabled = restored.getCutoutEnabled();
        float contentScale = restored.getContentScale();
        float contentTranslateX = restored.getContentTranslateX();
        float contentTranslateY = restored.getContentTranslateY();
        int contentViewWidth = restored.getContentViewWidth();
        int contentViewHeight = restored.getContentViewHeight();
        String bgColor = restored.getBgColor();
        MatchedColorInfo matched = restored.getMatched();
        if (matched == null) {
            matched = preset.getMatched();
        }
        MatchedColorInfo matchedColorInfo = matched;
        Bitmap dofBitmap = restored.getDofBitmap();
        Bitmap bitmap2 = (dofBitmap == null || dofBitmap.isRecycled()) ? null : dofBitmap;
        Bitmap borderDofBitmap = restored.getBorderDofBitmap();
        Bitmap bitmap3 = (borderDofBitmap == null || borderDofBitmap.isRecycled()) ? null : borderDofBitmap;
        String strB4 = zIsVideoType ? b(restored.getDofBitmapPath(), null, packRoot) : b(restored.getDofBitmapPath(), preset.getDofBitmapPath(), packRoot);
        String strB5 = zIsVideoType ? b(restored.getDofMaskPath(), null, packRoot) : b(restored.getDofMaskPath(), preset.getDofMaskPath(), packRoot);
        TemplateStrokeParams strokeParams = restored.getStrokeParams();
        String strB6 = zIsVideoType ? b(restored.getBorderDofBitmapPath(), null, packRoot) : b(restored.getBorderDofBitmapPath(), preset.getBorderDofBitmapPath(), packRoot);
        long editVersion = restored.getEditVersion();
        FrontBgStatus fgStatus = restored.getFgStatus();
        float textureWindowVisibleW = restored.getTextureWindowVisibleW();
        float textureWindowVisibleH = restored.getTextureWindowVisibleH();
        float textureWindowPanX = restored.getTextureWindowPanX();
        float textureWindowPanY = restored.getTextureWindowPanY();
        TemplateSlotMediaType mediaType = restored.getMediaType();
        String videoMaskUri = restored.getVideoMaskUri();
        String videoStrokeMaskUri = restored.getVideoStrokeMaskUri();
        String videoFusedUri = restored.getVideoFusedUri();
        String videoFusionModeName = restored.getVideoFusionModeName();
        String videoContentKey = restored.getVideoContentKey();
        String strB7 = b(restored.getStrokeCoverImagePath(), preset.getStrokeCoverImagePath(), packRoot);
        String strokeBlackSourceVideoPath = restored.getStrokeBlackSourceVideoPath();
        int positionX = (restored.getPositionX() != 0 || restored.getWidthPx() > 0) ? restored.getPositionX() : preset.getPositionX();
        int positionY = (restored.getPositionY() != 0 || restored.getHeightPx() > 0) ? restored.getPositionY() : preset.getPositionY();
        Integer numValueOf = Integer.valueOf(restored.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : preset.getWidthPx();
        Integer numValueOf2 = Integer.valueOf(restored.getHeightPx());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        return rtm.d(TemplateImageItem.copy$default(preset, strB, strB2, null, null, null, null, null, null, bitmap, null, null, null, null, fgStatus, positionX, positionY, iIntValue, num != null ? num.intValue() : preset.getHeightPx(), str, str2, null, null, str3, strL, motionEnabled, str4, strB3, userImageReplaced, dofEnabled, false, z, null, false, false, cutoutEnabled, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, bgColor, matchedColorInfo, null, false, strB4, strB5, editVersion, bitmap2, mediaType, videoMaskUri, videoStrokeMaskUri, videoFusedUri, videoFusionModeName, textureWindowVisibleW, textureWindowVisibleH, textureWindowPanX, textureWindowPanY, videoContentKey, false, false, strokeParams, strB6, strB7, strokeBlackSourceVideoPath, bitmap3, null, -1607459076, 201329667, 2, null));
    }

    public final TemplateTimeState i(TemplateTimeState current, TemplateTimeState restored) {
        if (restored.getTimeStyleId() == null && restored.getFontId() == null && restored.getFontWeightId() == null && restored.getColorHex() == null && restored.getFinalColorHex() == null && restored.getSource() == null && restored.getStyleType() == null && restored.getStartX() == null && restored.getStartY() == null && restored.getWidth() == null && restored.getHeight() == null && restored.getTimeBgStartX() == null && restored.getTimeBgStartY() == null && restored.getTimeBgWidth() == null && restored.getTimeBgHeight() == null) {
            return TemplateTimeState.copy$default(current, null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 253887, null);
        }
        String timeStyleId = restored.getTimeStyleId();
        if (timeStyleId == null) {
            timeStyleId = current.getTimeStyleId();
        }
        String str = timeStyleId;
        String fontId = restored.getFontId();
        if (fontId == null) {
            fontId = current.getFontId();
        }
        String str2 = fontId;
        String fontWeightId = restored.getFontWeightId();
        if (fontWeightId == null) {
            fontWeightId = current.getFontWeightId();
        }
        String str3 = fontWeightId;
        String colorHex = restored.getColorHex();
        if (colorHex == null) {
            colorHex = current.getColorHex();
        }
        String str4 = colorHex;
        float colorShade = restored.getColorShade();
        String finalColorHex = restored.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = current.getFinalColorHex();
        }
        String str5 = finalColorHex;
        String source = restored.getSource();
        if (source == null) {
            source = current.getSource();
        }
        String str6 = source;
        String styleType = restored.getStyleType();
        if (styleType == null) {
            styleType = current.getStyleType();
        }
        String str7 = styleType;
        Float startX = restored.getStartX();
        if (startX == null) {
            startX = current.getStartX();
        }
        Float f = startX;
        Float startY = restored.getStartY();
        if (startY == null) {
            startY = current.getStartY();
        }
        Float f2 = startY;
        Float width = restored.getWidth();
        if (width == null) {
            width = current.getWidth();
        }
        Float f3 = width;
        Float height = restored.getHeight();
        if (height == null) {
            height = current.getHeight();
        }
        Float f4 = height;
        Float timeBgStartX = restored.getTimeBgStartX();
        if (timeBgStartX == null) {
            timeBgStartX = current.getTimeBgStartX();
        }
        Float f5 = timeBgStartX;
        Float timeBgStartY = restored.getTimeBgStartY();
        if (timeBgStartY == null) {
            timeBgStartY = current.getTimeBgStartY();
        }
        Float f6 = timeBgStartY;
        Float timeBgWidth = restored.getTimeBgWidth();
        if (timeBgWidth == null) {
            timeBgWidth = current.getTimeBgWidth();
        }
        Float f7 = timeBgWidth;
        Float timeBgHeight = restored.getTimeBgHeight();
        if (timeBgHeight == null) {
            timeBgHeight = current.getTimeBgHeight();
        }
        return current.copy(str, str2, str3, str4, colorShade, str5, null, str6, f, f2, f3, f4, str7, null, f5, f6, f7, timeBgHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014e A[PHI: r6
  0x014e: PHI (r6v22 java.lang.String) = (r6v8 java.lang.String), (r6v27 java.lang.String) binds: [B:82:0x0162, B:75:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateWidgetState j(TemplateWidgetState current, qnm template, List<TemplateWidgetSlotState> restoredSlots) {
        rpp widgetPalette;
        Object next;
        Object next2;
        String providerNameId;
        String previewPath;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer textSize;
        String preview;
        Object next3;
        if (restoredSlots.isEmpty() || template == null || (widgetPalette = template.getWidgetPalette()) == null) {
            return current;
        }
        List<TemplateWidgetSlotState> list = restoredSlots;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((TemplateWidgetSlotState) obj).getSlotId(), obj);
        }
        List<WidgetSlot> listD = widgetPalette.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (WidgetSlot widgetSlot : listD) {
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) linkedHashMap.get(widgetSlot.getSlotId());
            Iterator<T> it = current.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((TemplateWidgetSlotState) next).getSlotId(), widgetSlot.getSlotId())) {
                    break;
                }
            }
            TemplateWidgetSlotState templateWidgetSlotState2 = (TemplateWidgetSlotState) next;
            int iD = spp.a.d(templateWidgetSlotState != null ? templateWidgetSlotState.getProviderId() : templateWidgetSlotState2 != null ? templateWidgetSlotState2.getProviderId() : widgetSlot.getCurrentProviderId(), templateWidgetSlotState != null ? templateWidgetSlotState.getProviderNameId() : null);
            Iterator<T> it2 = widgetSlot.e().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (((WidgetOption) next2).getProviderId() == iD) {
                    break;
                }
            }
            WidgetOption widgetOption = (WidgetOption) next2;
            if (widgetOption == null) {
                Iterator<T> it3 = widgetSlot.e().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (((WidgetOption) next3).getProviderId() == widgetSlot.getCurrentProviderId()) {
                        break;
                    }
                }
                widgetOption = (WidgetOption) next3;
                if (widgetOption == null) {
                    widgetOption = (WidgetOption) CollectionsKt.firstOrNull((List) widgetSlot.e());
                }
            }
            spp sppVar = spp.a;
            if (widgetOption != null) {
                iD = widgetOption.getProviderId();
            }
            if (widgetOption == null || (providerNameId = widgetOption.getNameId()) == null) {
                providerNameId = templateWidgetSlotState != null ? templateWidgetSlotState.getProviderNameId() : null;
            }
            int iD2 = sppVar.d(iD, providerNameId);
            if (widgetOption == null || (preview = widgetOption.getPreview()) == null) {
                str = (templateWidgetSlotState == null || (previewPath = templateWidgetSlotState.getPreviewPath()) == null || !new File(previewPath).exists()) ? null : previewPath;
            } else {
                if (StringsKt.isBlank(preview)) {
                    preview = null;
                }
                if (preview != null) {
                    File fileC = template.getAssetLoader().c(preview);
                    previewPath = fileC != null ? fileC.getAbsolutePath() : null;
                    if (previewPath == null) {
                    }
                }
            }
            String slotId = widgetSlot.getSlotId();
            String nameId = widgetSlot.getNameId();
            String widgetId = widgetSlot.getWidgetId();
            if (widgetOption != null && (providerNameId = widgetOption.getNameId()) != null) {
                str2 = providerNameId;
            } else if (templateWidgetSlotState != null) {
                String providerNameId2 = templateWidgetSlotState.getProviderNameId();
                str2 = providerNameId2;
            } else {
                str2 = null;
            }
            if (widgetOption != null && (font = widgetOption.getFont()) != null) {
                str3 = font;
            } else if (templateWidgetSlotState != null) {
                String font = templateWidgetSlotState.getFont();
                str3 = font;
            } else {
                str3 = null;
            }
            if (widgetOption != null && (color = widgetOption.getColor()) != null) {
                str4 = color;
            } else if (templateWidgetSlotState != null) {
                String color = templateWidgetSlotState.getColor();
                str4 = color;
            } else {
                str4 = null;
            }
            if (widgetOption != null && (align = widgetOption.getAlign()) != null) {
                str5 = align;
            } else if (templateWidgetSlotState != null) {
                String align = templateWidgetSlotState.getAlign();
                str5 = align;
            } else {
                str5 = null;
            }
            arrayList.add(new TemplateWidgetSlotState(slotId, nameId, widgetId, iD2, str2, str3, str4, str5, (widgetOption == null || (textSize = widgetOption.getTextSize()) == null) ? templateWidgetSlotState != null ? templateWidgetSlotState.getTextSize() : null : textSize, str, widgetSlot.getPositionX(), widgetSlot.getPositionY(), widgetSlot.getWidth(), widgetSlot.getHeight(), (sppVar.b(iD2) || str == null || StringsKt.isBlank(str)) ? false : true));
        }
        return current.a(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k(qnm template, String current, String restored) {
        if (template != null) {
            DataSource dataSource = template.getConfig().getDataSource();
            String str = null;
            List<DataSourceCategory> options = dataSource != null ? dataSource.getOptions() : null;
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            if (!options.isEmpty()) {
                if (restored != null) {
                    List<DataSourceCategory> list = options;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        restored = null;
                        if (restored != null) {
                        }
                    } else {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((DataSourceCategory) it.next()).getCategoryId(), restored)) {
                                break;
                            }
                        }
                        restored = null;
                        if (restored != null) {
                            return restored;
                        }
                    }
                }
                if (current != null) {
                    List<DataSourceCategory> list2 = options;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        current = null;
                        str = current;
                    } else {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((DataSourceCategory) it2.next()).getCategoryId(), current)) {
                                break;
                            }
                        }
                        current = null;
                        str = current;
                    }
                }
                return str == null ? TemplateUiStateDefaultsMerger.a.v(template) : str;
            }
            if (restored != null) {
                return restored;
            }
        } else if (restored != null) {
            return restored;
        }
        return current;
    }

    public final String l(TemplateImageItem restored, String packRoot) {
        String strB = b(restored.getCover(), null, packRoot);
        if (strB != null) {
            return strB;
        }
        String strK = pym.k(pym.a, packRoot, restored.getWidgetId(), 0, null, 8, null);
        return strK != null ? strK : restored.getCover();
    }

    public final String m(TemplateImageItem restored, String packRoot) throws IOException {
        String strB = b(restored.getSourceUri(), null, packRoot);
        if (strB != null) {
            return strB;
        }
        if (restored.isVideoType()) {
            String strN = pym.a.n(packRoot, restored.getWidgetId(), 0);
            return strN != null ? strN : restored.getSourceUri();
        }
        String strK = pym.k(pym.a, packRoot, restored.getWidgetId(), 0, null, 8, null);
        return strK != null ? strK : jvm.a.e(packRoot, restored);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateFrameState n(TemplateFrameState current, String selectedFrameId, qnm template) {
        TemplateFrameItem selectedItem;
        Object next;
        Object next2;
        l78 framePalette = template != null ? template.getFramePalette() : null;
        if (framePalette != null && !framePalette.getShowTab()) {
            String strE = framePalette.e();
            Iterator<T> it = current.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (Intrinsics.areEqual(((TemplateFrameItem) next2).getId(), strE)) {
                    break;
                }
            }
            TemplateFrameItem selectedItem2 = (TemplateFrameItem) next2;
            if (selectedItem2 == null && (selectedItem2 = (TemplateFrameItem) CollectionsKt.firstOrNull((List) current.c())) == null) {
                selectedItem2 = current.getSelectedItem();
            }
            return TemplateFrameState.b(current, null, selectedItem2, 1, null);
        }
        if (selectedFrameId == null) {
            selectedItem = current.getSelectedItem();
        } else {
            if (StringsKt.isBlank(selectedFrameId)) {
                selectedFrameId = null;
            }
            if (selectedFrameId != null) {
                Iterator<T> it2 = current.c().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (Intrinsics.areEqual(((TemplateFrameItem) next).getId(), selectedFrameId)) {
                        break;
                    }
                }
                selectedItem = (TemplateFrameItem) next;
                if (selectedItem == null) {
                }
            }
        }
        return TemplateFrameState.b(current, null, selectedItem, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateUiState o(@NotNull TemplateInstallConfig config, @NotNull TemplateUiState state, @Nullable String restoredPackagedRootDir) throws IOException {
        Object next;
        Object next2;
        String timeColorStyleCurrent;
        n7n textPalette;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        qnm template = state.getTemplate();
        String strE = e(config, template, restoredPackagedRootDir);
        List<TemplateImageItem> listA = a(config.getImage(), template, strE);
        TemplateStickerLayer templateStickerLayerB = w1n.a.b(config.getStickerSnapshots(), strE);
        List<TemplateTextState> textSlots = config.getTextSlots();
        if (textSlots.isEmpty()) {
            textSlots = null;
        }
        if (textSlots == null) {
            textSlots = state.o();
        }
        List<TemplateTextState> listC = c(textSlots, template);
        String selectedTextSlotId = config.getSelectedTextSlotId();
        if (selectedTextSlotId != null) {
            List<TemplateTextState> list = listC;
            if ((list instanceof Collection) && list.isEmpty()) {
                selectedTextSlotId = null;
                if (selectedTextSlotId == null) {
                }
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((TemplateTextState) it.next()).getSlotId(), selectedTextSlotId)) {
                        break;
                    }
                }
                selectedTextSlotId = null;
                if (selectedTextSlotId == null) {
                    selectedTextSlotId = state.getSelectedTextSlotId();
                }
            }
        }
        Iterator<T> it2 = listC.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), selectedTextSlotId)) {
                break;
            }
        }
        TemplateTextState text = (TemplateTextState) next;
        if (text == null && (text = (TemplateTextState) CollectionsKt.firstOrNull((List) listC)) == null) {
            text = state.getText();
        }
        TemplateTimeState templateTimeStateI = i(state.getTimeRender().f(), config.getTime());
        String strK = k(template, state.getDataSourceCategoryId(), config.getDataSourceCategoryId());
        nva nvaVar = nva.a;
        if (nvaVar.e(template) && !listA.isEmpty()) {
            List<TextSlot> listJ = (template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.j();
            if (listJ == null) {
                listJ = CollectionsKt.emptyList();
            }
            listC = nvaVar.b(listC, listA, listJ, template);
        }
        Iterator<T> it3 = listC.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            if (Intrinsics.areEqual(((TemplateTextState) next2).getSlotId(), selectedTextSlotId)) {
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) next2;
        if (templateTextState == null) {
            TemplateTextState templateTextState2 = (TemplateTextState) CollectionsKt.firstOrNull((List) listC);
            if (templateTextState2 != null) {
                text = templateTextState2;
            }
        } else {
            text = templateTextState;
        }
        TemplateTimeRenderState templateTimeRenderStateH = TemplateTimeRenderState.b(state.getTimeRender(), TimeRenderMode.NORMAL, null, null, null, 12, null).h(templateTimeStateI);
        String slotId = text.getSlotId();
        if (StringsKt.isBlank(slotId)) {
            slotId = state.getSelectedTextSlotId();
        }
        TemplateImageState templateImageState = !listA.isEmpty() ? new TemplateImageState(listA) : state.getImage();
        TemplateFrameState templateFrameStateN = n(state.getFrame(), config.getSelectedFrameId(), template);
        TemplateWidgetState templateWidgetStateJ = j(state.getWidget(), template, config.getWidgetSlots());
        if (templateStickerLayerB == null) {
            templateStickerLayerB = state.getSticker();
        }
        TemplateStickerLayer templateStickerLayer = templateStickerLayerB;
        TemplateMultiCompositeState templateMultiCompositeState = new TemplateMultiCompositeState(null, null, null, 0L, null, 31, null);
        String textColorStyleCurrent = config.getTextColorStyleCurrent();
        if (textColorStyleCurrent == null) {
            textColorStyleCurrent = state.getTextColorStyleCurrent();
        } else {
            if (StringsKt.isBlank(textColorStyleCurrent)) {
                textColorStyleCurrent = null;
            }
            if (textColorStyleCurrent == null) {
            }
        }
        String str = textColorStyleCurrent;
        String timeColorStyleCurrent2 = config.getTimeColorStyleCurrent();
        if (timeColorStyleCurrent2 == null) {
            timeColorStyleCurrent = state.getTimeColorStyleCurrent();
        } else {
            timeColorStyleCurrent = StringsKt.isBlank(timeColorStyleCurrent2) ? null : timeColorStyleCurrent2;
            if (timeColorStyleCurrent == null) {
            }
        }
        return TemplateUiState.b(state, null, null, strK, templateImageState, templateTimeRenderStateH, text, listC, slotId, 0, null, 0, null, null, templateFrameStateN, templateWidgetStateJ, templateStickerLayer, templateMultiCompositeState, null, str, timeColorStyleCurrent, 139011, null);
    }
}

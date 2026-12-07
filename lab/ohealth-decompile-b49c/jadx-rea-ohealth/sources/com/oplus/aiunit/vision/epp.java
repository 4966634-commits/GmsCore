package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetBgDrawable;
import com.heytap.health.watchface.business.creation.category.template.preview.OverlayRole;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/epp;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/x4n;", "slotStates", "Lcom/oplus/aiunit/vision/tpp;", "paletteSlots", "Lcom/oplus/aiunit/vision/com;", "assetLoader", "", "isLinkageTemplate", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/com;Z)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetBgOverlayResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetBgOverlayResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/WidgetBgOverlayResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1208#2,2:59\n1236#2,4:61\n1617#2,9:65\n1869#2:74\n1870#2:77\n1626#2:78\n1#3:75\n1#3:76\n*S KotlinDebug\n*F\n+ 1 WidgetBgOverlayResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/WidgetBgOverlayResolver\n*L\n21#1:59,2\n21#1:61,4\n22#1:65,9\n22#1:74\n22#1:77\n22#1:78\n22#1:76\n*E\n"})
/* loaded from: classes2.dex */
public final class epp {

    @NotNull
    public static final epp a = new epp();

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018f  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateTopOverlayData> a(@NotNull List<TemplateWidgetSlotState> slotStates, @Nullable List<WidgetSlot> paletteSlots, @NotNull com assetLoader, boolean isLinkageTemplate) {
        WidgetSlot widgetSlot;
        WidgetBgDrawable bgDrawable;
        String path;
        Iterator it;
        com assetLoader2 = assetLoader;
        Intrinsics.checkNotNullParameter(slotStates, "slotStates");
        Intrinsics.checkNotNullParameter(assetLoader2, "assetLoader");
        if (isLinkageTemplate) {
            return CollectionsKt.emptyList();
        }
        List<WidgetSlot> listEmptyList = paletteSlots == null ? CollectionsKt.emptyList() : paletteSlots;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listEmptyList, 10)), 16));
        for (Object obj : listEmptyList) {
            linkedHashMap.put(((WidgetSlot) obj).getSlotId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = slotStates.iterator();
        while (it2.hasNext()) {
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) it2.next();
            TemplateTopOverlayData templateTopOverlayData = null;
            if (templateWidgetSlotState.getProviderId() != 0 && (widgetSlot = (WidgetSlot) linkedHashMap.get(templateWidgetSlotState.getSlotId())) != null && !widgetSlot.getIsLinkage() && (bgDrawable = widgetSlot.getBgDrawable()) != null && (path = bgDrawable.getPath()) != null) {
                if (StringsKt.isBlank(path)) {
                    path = null;
                }
                if (path != null) {
                    TemplateRect position = bgDrawable.getPosition();
                    if (position == null) {
                        it = it2;
                        hnp.g("WidgetBgOverlayResolver", "invalid bgDrawable position slotId=" + templateWidgetSlotState.getSlotId());
                    } else {
                        if (position.getW() <= 0 || position.getH() <= 0) {
                            position = null;
                        }
                        if (position != null) {
                            File fileC = assetLoader2.c(path);
                            if (fileC == null) {
                                hnp.g("WidgetBgOverlayResolver", "bgDrawable asset unavailable slotId=" + templateWidgetSlotState.getSlotId() + " path=" + path);
                                it = it2;
                            } else {
                                it = it2;
                                hnp.d("WidgetBgOverlayResolver", "resolve bgDrawable slotId=" + templateWidgetSlotState.getSlotId() + " providerId=" + templateWidgetSlotState.getProviderId() + " path=" + fileC.getAbsolutePath() + " rect=" + position.getX() + Consistents.CONTACT_DOS + position.getY() + Consistents.CONTACT_DOS + position.getW() + "x" + position.getH());
                                templateTopOverlayData = new TemplateTopOverlayData(templateWidgetSlotState.getSlotId(), OverlayRole.WIDGET_BG, null, fileC.getAbsolutePath(), null, null, null, null, null, null, Float.valueOf((float) position.getX()), Float.valueOf((float) position.getY()), Float.valueOf((float) position.getW()), Float.valueOf((float) position.getH()), null, null, null, null, null, false, null, null, 4178932, null);
                            }
                        }
                    }
                } else {
                    it = it2;
                }
            }
            if (templateTopOverlayData != null) {
                arrayList.add(templateTopOverlayData);
            }
            it2 = it;
            assetLoader2 = assetLoader;
        }
        return arrayList;
    }
}

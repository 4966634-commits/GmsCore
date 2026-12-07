package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.zyd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "b", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "", "c", "(Ljava/util/List;)Z", "item", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "old", "new", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraChromeOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/ExtraChromeOverlaysKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1563#2:137\n1634#2,3:138\n1761#2,3:141\n*S KotlinDebug\n*F\n+ 1 ExtraChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/ExtraChromeOverlaysKt\n*L\n113#1:137\n113#1:138,3\n114#1:141,3\n*E\n"})
/* loaded from: classes2.dex */
public final class uc7 {
    public static final boolean a(TemplateImageItem templateImageItem) {
        String sourceUri;
        return (!templateImageItem.isVideoSlot() || (sourceUri = templateImageItem.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) ? false : true;
    }

    @NotNull
    public static final zyd b(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        List<TemplateImageItem> listE = previous.e();
        List<TemplateImageItem> listE2 = current.e();
        if (listE.size() != listE2.size()) {
            return zyd.a.a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = listE.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            TemplateImageItem templateImageItem = listE.get(i);
            TemplateImageItem templateImageItem2 = listE2.get(i);
            if (!Intrinsics.areEqual(templateImageItem, templateImageItem2)) {
                if (!Intrinsics.areEqual(templateImageItem.getWidgetId(), templateImageItem2.getWidgetId()) || a(templateImageItem) != a(templateImageItem2)) {
                    return zyd.a.a;
                }
                if (a(templateImageItem2) && d(templateImageItem, templateImageItem2)) {
                    return zyd.a.a;
                }
                String widgetId = templateImageItem2.getWidgetId();
                if (widgetId == null || StringsKt.isBlank(widgetId)) {
                    z = true;
                } else {
                    linkedHashSet.add(widgetId);
                }
            }
        }
        return (!linkedHashSet.isEmpty() || z) ? (z || !c(listE2)) ? new zyd.Incremental(null) : new zyd.Incremental(linkedHashSet) : zyd.c.a;
    }

    public static final boolean c(List<TemplateImageItem> list) {
        List<TemplateImageItem> list2 = list;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateImageItem) it.next()).getWidgetId());
        }
        if (!arrayList.isEmpty()) {
            for (String str : arrayList) {
                if (str == null || StringsKt.isBlank(str)) {
                    return false;
                }
            }
        }
        return arrayList.size() == CollectionsKt.toSet(arrayList).size();
    }

    public static final boolean d(TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2) {
        if (!Intrinsics.areEqual(templateImageItem.getVideoContentKey(), templateImageItem2.getVideoContentKey())) {
            return true;
        }
        d4n d4nVar = d4n.a;
        if (Intrinsics.areEqual(d4nVar.C(templateImageItem), d4nVar.C(templateImageItem2))) {
            return !Intrinsics.areEqual(d4nVar.B(templateImageItem), d4nVar.B(templateImageItem2));
        }
        return true;
    }
}

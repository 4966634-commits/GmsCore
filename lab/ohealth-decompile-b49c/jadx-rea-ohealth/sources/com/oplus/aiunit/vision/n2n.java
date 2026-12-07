package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "previous", "current", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/List;)Ljava/util/Set;", "overlays", "", "b", "(Ljava/util/List;)Z", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateTopOverlayData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateTopOverlayData.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTopOverlayDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1208#2,2:113\n1236#2,4:115\n1208#2,2:119\n1236#2,4:121\n1563#2:125\n1634#2,3:126\n*S KotlinDebug\n*F\n+ 1 TemplateTopOverlayData.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTopOverlayDataKt\n*L\n96#1:113,2\n96#1:115,4\n97#1:119,2\n97#1:121,4\n109#1:125\n109#1:126,3\n*E\n"})
/* loaded from: classes2.dex */
public final class n2n {
    @Nullable
    public static final Set<String> a(@NotNull List<TemplateTopOverlayData> previous, @NotNull List<TemplateTopOverlayData> current) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(previous, current)) {
            return SetsKt.emptySet();
        }
        if (!b(previous) || !b(current)) {
            return null;
        }
        List<TemplateTopOverlayData> list = previous;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((TemplateTopOverlayData) obj).y(), obj);
        }
        List<TemplateTopOverlayData> list2 = current;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj2 : list2) {
            linkedHashMap2.put(((TemplateTopOverlayData) obj2).y(), obj2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            if (!Intrinsics.areEqual(linkedHashMap.get(str), (TemplateTopOverlayData) entry.getValue())) {
                linkedHashSet.add(str);
            }
        }
        for (String str2 : linkedHashMap.keySet()) {
            if (!linkedHashMap2.containsKey(str2)) {
                linkedHashSet.add(str2);
            }
        }
        return linkedHashSet;
    }

    public static final boolean b(List<TemplateTopOverlayData> list) {
        List<TemplateTopOverlayData> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateTopOverlayData) it.next()).y());
        }
        return arrayList.size() == CollectionsKt.toSet(arrayList).size();
    }
}

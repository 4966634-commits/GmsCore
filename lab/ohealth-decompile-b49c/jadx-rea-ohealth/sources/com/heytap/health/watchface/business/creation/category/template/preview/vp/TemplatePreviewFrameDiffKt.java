package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.DiffUtil;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0005\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u000b\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "oldOverlays", "newOverlays", "", "b", "(Ljava/util/List;Ljava/util/List;)Z", "Lcom/oplus/aiunit/vision/azm;", "oldItem", "newItem", "j", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Z", CmcdData.STREAMING_FORMAT_HLS, "g", "f", TypedValues.AttributesType.S_FRAME, "", "c", "(Lcom/oplus/aiunit/vision/azm;)J", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "e", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "TEMPLATE_PREVIEW_FRAME_DIFF", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewFrameDiff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewFrameDiff.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewFrameDiffKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1208#2,2:186\n1236#2,4:188\n1208#2,2:192\n1236#2,4:194\n1563#2:198\n1634#2,3:199\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewFrameDiff.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewFrameDiffKt\n*L\n93#1:186,2\n93#1:188,4\n94#1:192,2\n94#1:194,4\n138#1:198\n138#1:199,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewFrameDiffKt {

    @NotNull
    public static final DiffUtil.ItemCallback<TemplatePreviewFrame> a = new DiffUtil.ItemCallback<TemplatePreviewFrame>() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewFrameDiffKt$TEMPLATE_PREVIEW_FRAME_DIFF$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(TemplatePreviewFrame oldItem, TemplatePreviewFrame newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getImagesRevision() != newItem.getImagesRevision() || oldItem.getIsMultiImage() != newItem.getIsMultiImage() || oldItem.d().size() != newItem.d().size()) {
                return false;
            }
            List<TemplateImageItem> listD = oldItem.d();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(((TemplateImageItem) it.next()).getBgPath());
            }
            List<TemplateImageItem> listD2 = newItem.d();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD2, 10));
            Iterator<T> it2 = listD2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TemplateImageItem) it2.next()).getBgPath());
            }
            return Intrinsics.areEqual(arrayList, arrayList2) && Intrinsics.areEqual(oldItem.getTime(), newItem.getTime()) && TemplatePreviewFrameDiffKt.b(oldItem.m(), newItem.m()) && Intrinsics.areEqual(oldItem.getSticker(), newItem.getSticker()) && oldItem.getScreenWidth() == newItem.getScreenWidth() && oldItem.getScreenHeight() == newItem.getScreenHeight();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(TemplatePreviewFrame oldItem, TemplatePreviewFrame newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getPageId(), newItem.getPageId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Object getChangePayload(TemplatePreviewFrame oldItem, TemplatePreviewFrame newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (areContentsTheSame(oldItem, newItem)) {
                return null;
            }
            if (TemplatePreviewFrameDiffKt.i(oldItem, newItem)) {
                return "refresh_overlay_layers";
            }
            if (!TemplatePreviewFrameDiffKt.h(oldItem, newItem)) {
                return (!TemplatePreviewFrameDiffKt.j(oldItem, newItem) && TemplatePreviewFrameDiffKt.g(oldItem, newItem)) ? "focus_rerender_bind" : "track_refresh_bind";
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) newItem.e());
            return (newItem.getIsMultiImage() || templateImageItem == null || !templateImageItem.isVideoSlot()) ? "track_refresh_bind" : "live_mask_recompose";
        }
    };

    public static final boolean b(List<TemplateTopOverlayData> list, List<TemplateTopOverlayData> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static final long c(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        g gVar = g.a;
        return gVar.c(frame.e()) + gVar.c(frame.d());
    }

    public static final long d(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        g gVar = g.a;
        return gVar.d(frame.e()) + gVar.d(frame.d());
    }

    @NotNull
    public static final DiffUtil.ItemCallback<TemplatePreviewFrame> e() {
        return a;
    }

    public static final boolean f(@NotNull TemplatePreviewFrame oldItem, @NotNull TemplatePreviewFrame newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (oldItem.getIsMultiImage() != newItem.getIsMultiImage() || oldItem.d().size() != newItem.d().size()) {
            return false;
        }
        List<TemplateImageItem> listD = oldItem.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateImageItem) it.next()).getBgPath());
        }
        List<TemplateImageItem> listD2 = newItem.d();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD2, 10));
        Iterator<T> it2 = listD2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TemplateImageItem) it2.next()).getBgPath());
        }
        return Intrinsics.areEqual(arrayList, arrayList2) && Intrinsics.areEqual(oldItem.getTime(), newItem.getTime()) && b(oldItem.m(), newItem.m()) && Intrinsics.areEqual(oldItem.getSticker(), newItem.getSticker()) && oldItem.getScreenWidth() == newItem.getScreenWidth() && oldItem.getScreenHeight() == newItem.getScreenHeight();
    }

    public static final boolean g(@NotNull TemplatePreviewFrame oldItem, @NotNull TemplatePreviewFrame newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (Intrinsics.areEqual(oldItem.getPageId(), newItem.getPageId()) && c(oldItem) == c(newItem) && d(oldItem) != d(newItem)) {
            return f(oldItem, newItem);
        }
        return false;
    }

    public static final boolean h(@NotNull TemplatePreviewFrame oldItem, @NotNull TemplatePreviewFrame newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (Intrinsics.areEqual(oldItem.getPageId(), newItem.getPageId()) && c(oldItem) != c(newItem) && d(oldItem) == d(newItem)) {
            return f(oldItem, newItem);
        }
        return false;
    }

    public static final boolean i(@NotNull TemplatePreviewFrame oldItem, @NotNull TemplatePreviewFrame newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (Intrinsics.areEqual(oldItem.getPageId(), newItem.getPageId()) && Intrinsics.areEqual(oldItem.getTitle(), newItem.getTitle()) && oldItem.getScreenWidth() == newItem.getScreenWidth() && oldItem.getScreenHeight() == newItem.getScreenHeight() && Intrinsics.areEqual(oldItem.e(), newItem.e())) {
            return (Intrinsics.areEqual(oldItem.getTime(), newItem.getTime()) && b(oldItem.m(), newItem.m()) && Intrinsics.areEqual(oldItem.getSticker(), newItem.getSticker())) ? false : true;
        }
        return false;
    }

    public static final boolean j(@NotNull TemplatePreviewFrame oldItem, @NotNull TemplatePreviewFrame newItem) {
        TemplateImageItem templateImageItem;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (!Intrinsics.areEqual(oldItem.getPageId(), newItem.getPageId())) {
            return false;
        }
        if (!oldItem.getIsMultiImage() && !newItem.getIsMultiImage()) {
            TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) oldItem.e());
            if (templateImageItem2 == null || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) newItem.e())) == null || !templateImageItem.isVideoSlot()) {
                return false;
            }
            if (templateImageItem2.isVideoSlot()) {
                return !Intrinsics.areEqual(templateImageItem2.getSourceUri(), templateImageItem.getSourceUri());
            }
            return true;
        }
        List<TemplateImageItem> listE = oldItem.e();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listE, 10)), 16));
        for (Object obj : listE) {
            linkedHashMap.put(((TemplateImageItem) obj).getWidgetId(), obj);
        }
        List<TemplateImageItem> listE2 = newItem.e();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listE2, 10)), 16));
        for (Object obj2 : listE2) {
            linkedHashMap2.put(((TemplateImageItem) obj2).getWidgetId(), obj2);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            TemplateImageItem templateImageItem3 = (TemplateImageItem) entry.getValue();
            TemplateImageItem templateImageItem4 = (TemplateImageItem) linkedHashMap.get(str);
            if (templateImageItem4 != null) {
                if (templateImageItem4.isVideoSlot() != templateImageItem3.isVideoSlot()) {
                    return true;
                }
                if (templateImageItem3.isVideoSlot() && !Intrinsics.areEqual(templateImageItem4.getSourceUri(), templateImageItem3.getSourceUri())) {
                    return true;
                }
            }
        }
        return dzm.a(oldItem) != dzm.a(newItem);
    }
}

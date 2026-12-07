package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010#\n\u0002\b%\n\u0002\u0010%\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0019\u001a\u00020\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u0003R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,\"\u0004\b-\u0010.R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b*\u00106\"\u0004\b7\u00108R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0015\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010E\u001a\u0004\bD\u0010G\"\u0004\bJ\u0010IR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010K\u001a\u0004\b4\u0010L\"\u0004\bM\u0010NR.\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010P\u001a\u0004\b9\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/oplus/aiunit/vision/kum;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "", "scopedRoot", "", "allocatedWidgetIds", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "timeRenderMode", "", "supportsVideoDof", "supportsFrameSplit", "", "maxImageCount", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;ZZI)V", "b", "", "Ljava/util/List;", "e", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "items", "c", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "setScopedRoot", "(Ljava/lang/String;)V", "", "d", "Ljava/util/Set;", "()Ljava/util/Set;", "setAllocatedWidgetIds", "(Ljava/util/Set;)V", "Lcom/oplus/aiunit/vision/qnm;", "k", "()Lcom/oplus/aiunit/vision/qnm;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/qnm;)V", "f", "Lcom/oplus/aiunit/vision/itm;", "()Lcom/oplus/aiunit/vision/itm;", "n", "(Lcom/oplus/aiunit/vision/itm;)V", "g", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "setTimeRenderMode", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "j", "()Z", "setSupportsVideoDof", "(Z)V", "setSupportsFrameSplit", "I", "()I", "setMaxImageCount", "(I)V", "", "Ljava/util/Map;", "()Ljava/util/Map;", "setPendingSmartLayoutStyleByWidgetId", "(Ljava/util/Map;)V", "pendingSmartLayoutStyleByWidgetId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class kum {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static String scopedRoot;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static qnm template;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static TemplateFrameItem frameItem;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static TemplateTimeState timeState;

    /* renamed from: i, reason: from kotlin metadata */
    public static boolean supportsVideoDof;

    /* renamed from: j, reason: from kotlin metadata */
    public static boolean supportsFrameSplit;

    @NotNull
    public static final kum a = new kum();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static List<TemplateImageItem> items = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static Set<String> allocatedWidgetIds = new LinkedHashSet();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static TimeRenderMode timeRenderMode = TimeRenderMode.SMART;

    /* renamed from: k, reason: from kotlin metadata */
    public static int maxImageCount = 10;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static Map<String, String> pendingSmartLayoutStyleByWidgetId = new LinkedHashMap();
    public static final int m = 8;

    public final void a(@NotNull List<TemplateImageItem> imageItems, @Nullable String scopedRoot2, @NotNull Set<String> allocatedWidgetIds2, @Nullable qnm template2, @Nullable TemplateFrameItem frameItem2, @Nullable TemplateTimeState timeState2, @NotNull TimeRenderMode timeRenderMode2, boolean supportsVideoDof2, boolean supportsFrameSplit2, int maxImageCount2) {
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        Intrinsics.checkNotNullParameter(allocatedWidgetIds2, "allocatedWidgetIds");
        Intrinsics.checkNotNullParameter(timeRenderMode2, "timeRenderMode");
        items = CollectionsKt.toMutableList((Collection) imageItems);
        scopedRoot = scopedRoot2;
        allocatedWidgetIds = CollectionsKt.toMutableSet(allocatedWidgetIds2);
        template = template2;
        frameItem = frameItem2;
        timeState = timeState2;
        timeRenderMode = timeRenderMode2;
        supportsVideoDof = supportsVideoDof2;
        supportsFrameSplit = supportsFrameSplit2;
        maxImageCount = RangesKt.coerceAtLeast(maxImageCount2, 1);
        pendingSmartLayoutStyleByWidgetId = new LinkedHashMap();
    }

    public final void b() {
        items = new ArrayList();
        scopedRoot = null;
        allocatedWidgetIds = new LinkedHashSet();
        template = null;
        frameItem = null;
        timeState = null;
        timeRenderMode = TimeRenderMode.SMART;
        supportsVideoDof = false;
        supportsFrameSplit = false;
        maxImageCount = 10;
        pendingSmartLayoutStyleByWidgetId = new LinkedHashMap();
    }

    @NotNull
    public final Set<String> c() {
        return allocatedWidgetIds;
    }

    @Nullable
    public final TemplateFrameItem d() {
        return frameItem;
    }

    @NotNull
    public final List<TemplateImageItem> e() {
        return items;
    }

    public final int f() {
        return maxImageCount;
    }

    @NotNull
    public final Map<String, String> g() {
        return pendingSmartLayoutStyleByWidgetId;
    }

    @Nullable
    public final String h() {
        return scopedRoot;
    }

    public final boolean i() {
        return supportsFrameSplit;
    }

    public final boolean j() {
        return supportsVideoDof;
    }

    @Nullable
    public final qnm k() {
        return template;
    }

    @NotNull
    public final TimeRenderMode l() {
        return timeRenderMode;
    }

    @Nullable
    public final TemplateTimeState m() {
        return timeState;
    }

    public final void n(@Nullable TemplateFrameItem templateFrameItem) {
        frameItem = templateFrameItem;
    }

    public final void o(@NotNull List<TemplateImageItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        items = list;
    }

    public final void p(@Nullable qnm qnmVar) {
        template = qnmVar;
    }

    public final void q(@Nullable TemplateTimeState templateTimeState) {
        timeState = templateTimeState;
    }
}

package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b \u0010!J;\u0010'\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+JE\u0010,\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b.\u0010+J\r\u00100\u001a\u00020/¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u0019H\u0002¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b>\u0010=R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010?R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010BR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010BR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010AR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010BR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010AR#\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190E8\u0006¢\u0006\f\n\u0004\b\u001d\u0010F\u001a\u0004\bD\u0010GR#\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00190I8\u0006¢\u0006\f\n\u0004\b*\u0010J\u001a\u0004\bC\u0010KR\u0016\u0010N\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010M¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/nm5;", "", "Landroid/widget/FrameLayout;", "betweenHost", "topHost", "", "portraitLayerZ", "Lkotlin/Function1;", "", "", "onReleaseGlOverlay", "Lkotlin/Function0;", "onRequestSync", "onHierarchyChanged", "onClearEditHistory", "Landroid/view/View;", "onGlVideoAdded", "onGlVideoStructureChanged", "onSelectionIdCleared", "<init>", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "view", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/view/View;)Z", "Lcom/oplus/aiunit/vision/mm5;", "n", "(Landroid/view/View;)Lcom/oplus/aiunit/vision/mm5;", "layerZ", "k", "(I)Landroid/widget/FrameLayout;", "onAfterClear", "e", "(Lkotlin/jvm/functions/Function0;)V", "", "alpha", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "overlayId", CmcdData.STREAM_TYPE_LIVE, "(J)Z", "o", "(JLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Boolean;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Z", "b", "Lcom/oplus/aiunit/vision/fm5;", "c", "()Lcom/oplus/aiunit/vision/fm5;", "toFront", CmcdData.OBJECT_TYPE_MANIFEST, "(JZ)Z", "host", "f", "(Landroid/widget/FrameLayout;)V", "newSlot", "j", "(Landroid/widget/FrameLayout;Lcom/oplus/aiunit/vision/mm5;)I", "Landroid/widget/FrameLayout;", "getBetweenHost", "()Landroid/widget/FrameLayout;", "getTopHost", "I", "d", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "g", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/IdentityHashMap;", "Ljava/util/IdentityHashMap;", "()Ljava/util/IdentityHashMap;", "slotByView", "", "Ljava/util/Map;", "()Ljava/util/Map;", "slotById", "J", "nextOverlayId", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthOverlaySlotRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthOverlaySlotRegistry.kt\ncom/heytap/health/video/depth/overlay/DepthOverlaySlotRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,287:1\n1#2:288\n1#2:305\n463#3:289\n413#3:290\n1252#4,4:291\n1617#4,9:295\n1869#4:304\n1870#4:306\n1626#4:307\n*S KotlinDebug\n*F\n+ 1 DepthOverlaySlotRegistry.kt\ncom/heytap/health/video/depth/overlay/DepthOverlaySlotRegistry\n*L\n200#1:305\n201#1:289\n201#1:290\n201#1:291,4\n200#1:295,9\n200#1:304\n200#1:306\n200#1:307\n*E\n"})
/* loaded from: classes10.dex */
public final class nm5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout betweenHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout topHost;

    /* renamed from: c, reason: from kotlin metadata */
    public final int portraitLayerZ;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Unit> onReleaseGlOverlay;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onRequestSync;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onHierarchyChanged;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onClearEditHistory;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<View, Unit> onGlVideoAdded;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onGlVideoStructureChanged;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Unit> onSelectionIdCleared;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<View, DepthOverlaySlot> slotByView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, DepthOverlaySlot> slotById;

    /* renamed from: m, reason: from kotlin metadata */
    public long nextOverlayId;

    /* JADX WARN: Multi-variable type inference failed */
    public nm5(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost, int i, @NotNull Function1<? super Long, Unit> onReleaseGlOverlay, @NotNull Function0<Unit> onRequestSync, @NotNull Function0<Unit> onHierarchyChanged, @NotNull Function0<Unit> onClearEditHistory, @NotNull Function1<? super View, Unit> onGlVideoAdded, @NotNull Function0<Unit> onGlVideoStructureChanged, @NotNull Function1<? super Long, Unit> onSelectionIdCleared) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        Intrinsics.checkNotNullParameter(onReleaseGlOverlay, "onReleaseGlOverlay");
        Intrinsics.checkNotNullParameter(onRequestSync, "onRequestSync");
        Intrinsics.checkNotNullParameter(onHierarchyChanged, "onHierarchyChanged");
        Intrinsics.checkNotNullParameter(onClearEditHistory, "onClearEditHistory");
        Intrinsics.checkNotNullParameter(onGlVideoAdded, "onGlVideoAdded");
        Intrinsics.checkNotNullParameter(onGlVideoStructureChanged, "onGlVideoStructureChanged");
        Intrinsics.checkNotNullParameter(onSelectionIdCleared, "onSelectionIdCleared");
        this.betweenHost = betweenHost;
        this.topHost = topHost;
        this.portraitLayerZ = i;
        this.onReleaseGlOverlay = onReleaseGlOverlay;
        this.onRequestSync = onRequestSync;
        this.onHierarchyChanged = onHierarchyChanged;
        this.onClearEditHistory = onClearEditHistory;
        this.onGlVideoAdded = onGlVideoAdded;
        this.onGlVideoStructureChanged = onGlVideoStructureChanged;
        this.onSelectionIdCleared = onSelectionIdCleared;
        this.slotByView = new IdentityHashMap<>();
        this.slotById = new LinkedHashMap();
        this.nextOverlayId = 1L;
    }

    public static final List<Long> d(nm5 nm5Var, FrameLayout frameLayout) {
        IntRange intRangeUntil = RangesKt.until(0, frameLayout.getChildCount());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            DepthOverlaySlot depthOverlaySlot = nm5Var.slotByView.get(frameLayout.getChildAt(((IntIterator) it).nextInt()));
            Long lValueOf = depthOverlaySlot != null ? Long.valueOf(depthOverlaySlot.getId()) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        return arrayList;
    }

    public final long a(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.onClearEditHistory.invoke();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        long j = this.nextOverlayId;
        this.nextOverlayId = 1 + j;
        DepthOverlaySlot depthOverlaySlot = new DepthOverlaySlot(j, view, layerZ, RangesKt.coerceIn(alpha, 0.0f, 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, hm5.a(includeInExport, exportTrack == null ? DepthOverlayExportTrack.FOREGROUND : exportTrack), 240, null);
        this.slotByView.put(depthOverlaySlot.getView(), depthOverlaySlot);
        this.slotById.put(Long.valueOf(depthOverlaySlot.getId()), depthOverlaySlot);
        FrameLayout frameLayoutK = k(layerZ);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        frameLayoutK.addView(view, j(frameLayoutK, depthOverlaySlot), layoutParams2);
        if (!(view instanceof ExoOverlayVideoView)) {
            this.onRequestSync.invoke();
            return j;
        }
        this.onGlVideoStructureChanged.invoke();
        this.onGlVideoAdded.invoke(view);
        return j;
    }

    public final boolean b(long overlayId) {
        return m(overlayId, true);
    }

    @NotNull
    public final DepthOverlayEditSnapshot c() {
        Map<Long, DepthOverlaySlot> map = this.slotById;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            DepthOverlaySlot depthOverlaySlot = (DepthOverlaySlot) entry.getValue();
            linkedHashMap.put(key, new DepthOverlaySlotStateRecord(depthOverlaySlot.getOffsetXPx(), depthOverlaySlot.getOffsetYPx(), depthOverlaySlot.getScale(), depthOverlaySlot.getRotationDeg(), depthOverlaySlot.getLayerZ(), depthOverlaySlot.getAlpha(), depthOverlaySlot.getView().getParent() == this.topHost, depthOverlaySlot.getExportTrack()));
        }
        return new DepthOverlayEditSnapshot(d(this, this.betweenHost), d(this, this.topHost), linkedHashMap);
    }

    public final void e(@NotNull Function0<Unit> onAfterClear) {
        Intrinsics.checkNotNullParameter(onAfterClear, "onAfterClear");
        f(this.betweenHost);
        f(this.topHost);
        onAfterClear.invoke();
        this.onRequestSync.invoke();
    }

    public final void f(FrameLayout host) {
        while (host.getChildCount() > 0) {
            View childAt = host.getChildAt(0);
            DepthOverlaySlot depthOverlaySlot = this.slotByView.get(childAt);
            if (depthOverlaySlot != null) {
                this.onReleaseGlOverlay.invoke(Long.valueOf(depthOverlaySlot.getId()));
            }
            host.removeView(childAt);
            DepthOverlaySlot depthOverlaySlotRemove = this.slotByView.remove(childAt);
            if (depthOverlaySlotRemove != null) {
                this.slotById.remove(Long.valueOf(depthOverlaySlotRemove.getId()));
            }
        }
        this.onClearEditHistory.invoke();
    }

    @NotNull
    public final Map<Long, DepthOverlaySlot> g() {
        return this.slotById;
    }

    @NotNull
    public final IdentityHashMap<View, DepthOverlaySlot> h() {
        return this.slotByView;
    }

    public final boolean i(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.slotByView.containsKey(view);
    }

    public final int j(FrameLayout host, DepthOverlaySlot newSlot) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            DepthOverlaySlot depthOverlaySlot = this.slotByView.get(host.getChildAt(i));
            if (depthOverlaySlot != null && (newSlot.getLayerZ() < depthOverlaySlot.getLayerZ() || (newSlot.getLayerZ() == depthOverlaySlot.getLayerZ() && newSlot.getId() < depthOverlaySlot.getId()))) {
                return i;
            }
        }
        return host.getChildCount();
    }

    @NotNull
    public final FrameLayout k(int layerZ) {
        return layerZ > this.portraitLayerZ ? this.topHost : this.betweenHost;
    }

    public final boolean l(long overlayId) {
        this.onClearEditHistory.invoke();
        DepthOverlaySlot depthOverlaySlotRemove = this.slotById.remove(Long.valueOf(overlayId));
        if (depthOverlaySlotRemove == null) {
            return false;
        }
        this.onReleaseGlOverlay.invoke(Long.valueOf(overlayId));
        this.slotByView.remove(depthOverlaySlotRemove.getView());
        ViewParent parent = depthOverlaySlotRemove.getView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(depthOverlaySlotRemove.getView());
        }
        this.onSelectionIdCleared.invoke(Long.valueOf(overlayId));
        if (depthOverlaySlotRemove.getView() instanceof ExoOverlayVideoView) {
            this.onGlVideoStructureChanged.invoke();
            return true;
        }
        this.onRequestSync.invoke();
        return true;
    }

    public final boolean m(long overlayId, boolean toFront) {
        DepthOverlaySlot depthOverlaySlot = this.slotById.get(Long.valueOf(overlayId));
        int i = 0;
        if (depthOverlaySlot == null) {
            return false;
        }
        ViewParent parent = depthOverlaySlot.getView().getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout == null) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = depthOverlaySlot.getView().getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        if (toFront) {
            int childCount = frameLayout.getChildCount();
            int layerZ = Integer.MIN_VALUE;
            while (i < childCount) {
                DepthOverlaySlot depthOverlaySlot2 = this.slotByView.get(frameLayout.getChildAt(i));
                if (depthOverlaySlot2 != null) {
                    layerZ = Math.max(layerZ, depthOverlaySlot2.getLayerZ());
                }
                i++;
            }
            if (layerZ == Integer.MIN_VALUE) {
                layerZ = depthOverlaySlot.getLayerZ();
            }
            depthOverlaySlot.m(layerZ + 1);
        } else {
            int childCount2 = frameLayout.getChildCount();
            int layerZ2 = Integer.MAX_VALUE;
            while (i < childCount2) {
                DepthOverlaySlot depthOverlaySlot3 = this.slotByView.get(frameLayout.getChildAt(i));
                if (depthOverlaySlot3 != null) {
                    layerZ2 = Math.min(layerZ2, depthOverlaySlot3.getLayerZ());
                }
                i++;
            }
            if (layerZ2 == Integer.MAX_VALUE) {
                layerZ2 = depthOverlaySlot.getLayerZ();
            }
            depthOverlaySlot.m(layerZ2 - 1);
        }
        frameLayout.removeView(depthOverlaySlot.getView());
        frameLayout.addView(depthOverlaySlot.getView(), j(frameLayout, depthOverlaySlot), layoutParams2);
        this.onHierarchyChanged.invoke();
        return true;
    }

    @Nullable
    public final DepthOverlaySlot n(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.slotByView.get(view);
    }

    public final boolean o(long overlayId, @Nullable Integer layerZ, @Nullable Float alpha, @Nullable Boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        FrameLayout.LayoutParams layoutParams;
        DepthOverlaySlot depthOverlaySlot = this.slotById.get(Long.valueOf(overlayId));
        if (depthOverlaySlot == null) {
            return false;
        }
        if (alpha != null) {
            depthOverlaySlot.k(RangesKt.coerceIn(alpha.floatValue(), 0.0f, 1.0f));
        }
        if (exportTrack != null) {
            depthOverlaySlot.l(exportTrack);
        } else if (includeInExport != null) {
            depthOverlaySlot.l(includeInExport.booleanValue() ? DepthOverlayExportTrack.FOREGROUND : DepthOverlayExportTrack.PREVIEW_ONLY);
        }
        if (layerZ == null) {
            this.onRequestSync.invoke();
            return true;
        }
        FrameLayout frameLayoutK = k(layerZ.intValue());
        ViewParent parent = depthOverlaySlot.getView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (depthOverlaySlot.getLayerZ() == layerZ.intValue() && Intrinsics.areEqual(viewGroup, frameLayoutK)) {
            frameLayoutK.removeView(depthOverlaySlot.getView());
            ViewGroup.LayoutParams layoutParams2 = depthOverlaySlot.getView().getLayoutParams();
            layoutParams = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            frameLayoutK.addView(depthOverlaySlot.getView(), j(frameLayoutK, depthOverlaySlot), layoutParams);
        } else {
            if (viewGroup != null) {
                viewGroup.removeView(depthOverlaySlot.getView());
            }
            depthOverlaySlot.m(layerZ.intValue());
            ViewGroup.LayoutParams layoutParams3 = depthOverlaySlot.getView().getLayoutParams();
            layoutParams = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            frameLayoutK.addView(depthOverlaySlot.getView(), j(frameLayoutK, depthOverlaySlot), layoutParams);
        }
        this.onHierarchyChanged.invoke();
        return true;
    }

    public /* synthetic */ nm5(FrameLayout frameLayout, FrameLayout frameLayout2, int i, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function1 function12, Function0 function04, Function1 function13, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(frameLayout, frameLayout2, (i2 & 4) != 0 ? 10 : i, function1, function0, function02, function03, function12, function04, function13);
    }
}

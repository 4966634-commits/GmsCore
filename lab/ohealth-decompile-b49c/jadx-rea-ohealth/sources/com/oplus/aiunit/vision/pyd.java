package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.TextChromeOverlay;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.WidgetBackgroundChromeOverlay;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.WidgetBottomChromeOverlay;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.WidgetTopChromeOverlay;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.nzd;
import com.oplus.aiunit.vision.pyd;
import com.oplus.aiunit.vision.zyd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001LB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019Ju\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010$0\"2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&\u0018\u00010\"2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\u00020.2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b/\u00100Jy\u00109\u001a\u0002082\u0006\u0010\u001b\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u00103\u001a\u00020&2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u00104\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b9\u0010:J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020=052\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020&H\u0000¢\u0006\u0004\bB\u0010CR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0006058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010J¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/pyd;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "Lcom/oplus/aiunit/vision/lom;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Lcom/oplus/aiunit/vision/lom;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Landroid/graphics/Bitmap;", "borderBitmap", "shadeBackground", "Lcom/oplus/aiunit/vision/lyd;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/q3e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/lyd;", "previous", "current", "Lcom/oplus/aiunit/vision/p63;", "n", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/p63;", "Landroid/content/Context;", "context", "build", "", "hostWidth", "hostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "callbacks", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "allowId", "", "", "topOverlayKeys", "", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/lyd;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/Set;)V", "Lcom/oplus/aiunit/vision/vyd;", "c", "(Lcom/oplus/aiunit/vision/lyd;II)Lcom/oplus/aiunit/vision/vyd;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "depthEffectEnabled", "widgetId", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "images", "Lcom/oplus/aiunit/vision/uyd;", "j", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;ZLandroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/q3e;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/util/List;)Lcom/oplus/aiunit/vision/uyd;", "Lcom/oplus/aiunit/vision/jyd;", HttpHeaders.CTX, "Lcom/oplus/aiunit/vision/hyd;", "g", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "layerZ", "maskedSlotVideo", CmcdData.STREAM_TYPE_LIVE, "(IZ)I", "b", "Ljava/util/List;", "getAll", "()Ljava/util/List;", TtmlNode.COMBINE_ALL, "", "Ljava/util/Map;", "byId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayChromeCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayChromeCatalog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayChromeCatalog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1761#2,3:375\n1869#2,2:378\n1869#2,2:380\n1869#2:382\n1878#2,3:383\n1870#2:386\n774#2:387\n865#2,2:388\n1869#2,2:390\n1563#2:392\n1634#2,3:393\n1056#2:396\n1208#2,2:397\n1236#2,4:399\n1#3:403\n*S KotlinDebug\n*F\n+ 1 OverlayChromeCatalog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayChromeCatalog\n*L\n76#1:375,3\n194#1:378,2\n210#1:380,2\n310#1:382\n327#1:383,3\n310#1:386\n336#1:387\n336#1:388,2\n337#1:390,2\n347#1:392\n347#1:393,3\n46#1:396\n49#1:397,2\n49#1:399,4\n*E\n"})
/* loaded from: classes2.dex */
public final class pyd {

    @NotNull
    public static final pyd a = new pyd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<lom> all;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<PackLayerComponentId, lom> byId;
    public static final int d;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/pyd$a;", "", "", "z", "Lcom/oplus/aiunit/vision/hyd;", "blit", "<init>", "(ILcom/oplus/aiunit/vision/hyd;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lcom/oplus/aiunit/vision/hyd;", "()Lcom/oplus/aiunit/vision/hyd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pyd$a, reason: from toString */
    public static final /* data */ class OrderedBlit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int z;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OverlayBlit blit;

        public OrderedBlit(int i, @NotNull OverlayBlit blit) {
            Intrinsics.checkNotNullParameter(blit, "blit");
            this.z = i;
            this.blit = blit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OverlayBlit getBlit() {
            return this.blit;
        }

        /* renamed from: b, reason: from getter */
        public final int getZ() {
            return this.z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderedBlit)) {
                return false;
            }
            OrderedBlit orderedBlit = (OrderedBlit) other;
            return this.z == orderedBlit.z && Intrinsics.areEqual(this.blit, orderedBlit.blit);
        }

        public int hashCode() {
            return (Integer.hashCode(this.z) * 31) + this.blit.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderedBlit(z=" + this.z + ", blit=" + this.blit + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PackLayerComponentId.values().length];
            try {
                iArr[PackLayerComponentId.TIME_BG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackLayerComponentId.TIME_DIGITS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackLayerComponentId.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_BG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PackLayerComponentId.STICKER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_BORDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_BLACK_PLATE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_SHADE_BG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PackLayerComponentId.MULTI_SLOT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ExportFrameTrack.values().length];
            try {
                iArr2[ExportFrameTrack.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ExportFrameTrack.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OverlayChromeCatalog.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayChromeCatalog\n*L\n1#1,328:1\n46#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((lom) t).e()), Integer.valueOf(((lom) t2).e()));
        }
    }

    static {
        List<lom> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.listOf((Object[]) new lom[]{nn1.a, l8i.a, q78.a, ilc.a, hdn.a, qy1.a, TextChromeOverlay.a, WidgetBackgroundChromeOverlay.a, WidgetBottomChromeOverlay.a, WidgetTopChromeOverlay.a, oel.a, ndn.a}), new c());
        all = listSortedWith;
        List<lom> list = listSortedWith;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((lom) obj).getId(), obj);
        }
        if (linkedHashMap.size() != all.size()) {
            throw new IllegalStateException("duplicate Overlay id in OverlayChromeCatalog");
        }
        byId = linkedHashMap;
        d = 8;
    }

    public static /* synthetic */ OverlayBuildContext f(pyd pydVar, OverlayScene overlayScene, TemplatePreviewFrame templatePreviewFrame, PackLayerAssignment packLayerAssignment, Bitmap bitmap, Bitmap bitmap2, int i, Object obj) {
        if ((i & 8) != 0) {
            bitmap = null;
        }
        if ((i & 16) != 0) {
            bitmap2 = null;
        }
        return pydVar.e(overlayScene, templatePreviewFrame, packLayerAssignment, bitmap, bitmap2);
    }

    public static final Comparable h(OrderedBlit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(a.l(it.getZ(), it.getBlit().getSource() instanceof nzd.MaskedSlotVideo));
    }

    public static final Comparable i(OrderedBlit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OverlayExportBundle k(pyd pydVar, Context context, d.SlotOverlayBundle aVar, int i, int i2, OverlayScene overlayScene, boolean z, Bitmap bitmap, PackLayerAssignment packLayerAssignment, String str, Bitmap bitmap2, List list, int i3, Object obj) {
        if ((i3 & 256) != 0) {
            str = null;
        }
        if ((i3 & 512) != 0) {
            bitmap2 = null;
        }
        if ((i3 & 1024) != 0) {
            list = CollectionsKt.emptyList();
        }
        return pydVar.j(context, aVar, i, i2, overlayScene, z, bitmap, packLayerAssignment, str, bitmap2, list);
    }

    @NotNull
    public final vyd c(@NotNull OverlayBuildContext build, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(build, "build");
        vyd vydVar = new vyd(build, RangesKt.coerceAtLeast(hostWidth, 1), RangesKt.coerceAtLeast(hostHeight, 1), new ArrayList(), null, 16, null);
        for (lom lomVar : all) {
            if (lomVar.a(build)) {
                lomVar.f(vydVar);
            }
        }
        return vydVar;
    }

    public final void d(@NotNull Context context, @NotNull OverlayBuildContext build, int hostWidth, int hostHeight, @NotNull TemplatePackExportOverlayBinder.a callbacks, @NotNull Function1<? super TemplateTopOverlayData, ? extends Typeface> resolveTypeface, @Nullable Function1<? super PackLayerComponentId, Boolean> allowId, @Nullable Set<String> topOverlayKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        OverlayBindContext overlayBindContext = new OverlayBindContext(build, context, RangesKt.coerceAtLeast(hostWidth, 1), RangesKt.coerceAtLeast(hostHeight, 1), callbacks, resolveTypeface, topOverlayKeys);
        for (lom lomVar : all) {
            if (allowId == null || allowId.invoke(lomVar.getId()).booleanValue()) {
                if (lomVar.h(build)) {
                    lomVar.d(overlayBindContext);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final OverlayBuildContext e(@NotNull OverlayScene scene, @NotNull TemplatePreviewFrame frame, @Nullable PackLayerAssignment assignment, @Nullable Bitmap borderBitmap, @Nullable Bitmap shadeBackground) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (scene.isOfflineExport()) {
            List<TemplateTopOverlayData> listM = frame.m();
            ajn ajnVar = ajn.a;
            if ((listM instanceof Collection) && listM.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = listM.iterator();
                while (it.hasNext()) {
                    if (ajnVar.e((TemplateTopOverlayData) it.next())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
        }
        return new OverlayBuildContext(scene, frame, assignment, borderBitmap, shadeBackground, z, frame.a(), false, false, RendererCapabilities.DECODER_SUPPORT_MASK, null);
    }

    @NotNull
    public final List<OverlayBlit> g(@NotNull OverlayBlitExpandContext ctx) {
        List<PackLayerComponentId> listB;
        lom lomVarM;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = b.$EnumSwitchMapping$1[ctx.getTrack().ordinal()];
        if (i == 1) {
            listB = ctx.getAssignment().b();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listB = ctx.getAssignment().c();
        }
        List<PackLayerComponentId> list = listB;
        Set set = CollectionsKt.toSet(list);
        ArrayList arrayList = new ArrayList();
        for (PackLayerComponentId packLayerComponentId : list) {
            if (packLayerComponentId != PackLayerComponentId.MAIN_VIDEO_BASE && packLayerComponentId != PackLayerComponentId.MAIN_VIDEO_PORTRAIT && (lomVarM = a.m(packLayerComponentId)) != null) {
                List<OverlayBlit> listB2 = lomVarM.b(ctx);
                List<TaggedOverlayExportLayer> listK = ctx.k(packLayerComponentId);
                int layerZ = jym.a.H0(packLayerComponentId, OverlayBuildContext.b(OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, OverlayScene.EXPORT_PACK, ctx.getAssignment().a(PackLayerComponentId.MULTI_SLOT), false, false, false, ctx.getAssignment(), null, false, 220, null), null, null, null, null, ctx.getShadeBackground(), false, false, false, false, 495, null)).getLayerZ();
                int i2 = 0;
                for (Object obj : listB2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(new OrderedBlit(i2 < listK.size() ? listK.get(i2).getLayer().getLayerZ() : layerZ, (OverlayBlit) obj));
                    i2 = i3;
                }
            }
        }
        List<TaggedOverlayExportLayer> listF = ctx.f();
        ArrayList<TaggedOverlayExportLayer> arrayList2 = new ArrayList();
        for (Object obj2 : listF) {
            TaggedOverlayExportLayer taggedOverlayExportLayer = (TaggedOverlayExportLayer) obj2;
            if (!set.contains(taggedOverlayExportLayer.getComponentId()) && taggedOverlayExportLayer.getLayer().getExportTrack() == ctx.getOverlayTrack()) {
                arrayList2.add(obj2);
            }
        }
        for (TaggedOverlayExportLayer taggedOverlayExportLayer2 : arrayList2) {
            OverlayBlit overlayBlitC = iyd.c(iyd.a, taggedOverlayExportLayer2.getLayer(), ctx.i(), ctx.j(), null, 8, null);
            if (overlayBlitC != null) {
                arrayList.add(new OrderedBlit(taggedOverlayExportLayer2.getLayer().getLayerZ(), overlayBlitC));
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.nyd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return pyd.h((pyd.OrderedBlit) obj3);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.oyd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return pyd.i((pyd.OrderedBlit) obj3);
            }
        }));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList3.add(((OrderedBlit) it.next()).getBlit());
        }
        return arrayList3;
    }

    @NotNull
    public final OverlayExportBundle j(@NotNull Context context, @Nullable d.SlotOverlayBundle overlayBundle, int hostWidth, int hostHeight, @NotNull OverlayScene scene, boolean depthEffectEnabled, @Nullable Bitmap borderBitmap, @NotNull PackLayerAssignment assignment, @Nullable String widgetId, @Nullable Bitmap shadeBackground, @NotNull List<TemplateImageItem> images) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(images, "images");
        vyd vydVarC = c(e(scene, TemplatePackExportOverlayBinder.a.j(overlayBundle == null ? new d.SlotOverlayBundle(null, CollectionsKt.emptyList(), null) : overlayBundle, hostWidth, hostHeight, assignment.a(PackLayerComponentId.MULTI_SLOT), images), assignment, borderBitmap, shadeBackground), hostWidth, hostHeight);
        if (vydVarC.e().isEmpty()) {
            hnp.a("OverlayChromeCatalog", "buildExportSnapshot empty widgetId=" + widgetId);
            return new OverlayExportBundle(null, CollectionsKt.emptyList());
        }
        hnp.d("OverlayChromeCatalog", "buildExportSnapshot widgetId=" + widgetId + " layers=" + vydVarC.e().size() + " host=" + hostWidth + "x" + hostHeight + " bg=" + assignment.b() + " fg=" + assignment.c());
        return new OverlayExportBundle(new TopOverlayExportSnapshot(hostWidth, hostHeight, CollectionsKt.toList(vydVarC.e()), depthEffectEnabled, false, 0, 0, 0.0f, 0.0f, 496, null), CollectionsKt.toList(vydVarC.f()));
    }

    public final int l(int layerZ, boolean maskedSlotVideo) {
        PreviewComposeBand previewComposeBandA = km5.a.a(layerZ);
        if (previewComposeBandA == PreviewComposeBand.UNDER_VIDEO) {
            return 0;
        }
        if (previewComposeBandA == PreviewComposeBand.SLOT_BACK) {
            return 1;
        }
        if (maskedSlotVideo && layerZ <= 10) {
            return 2;
        }
        if (previewComposeBandA == PreviewComposeBand.MIDDLE) {
            return 3;
        }
        return maskedSlotVideo ? 4 : 5;
    }

    @Nullable
    public final lom m(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return byId.get(id);
    }

    @NotNull
    public final ChromeRefreshDecision n(@Nullable TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        Set set;
        TemplatePreviewFrame templatePreviewFrame = previous;
        Intrinsics.checkNotNullParameter(current, "current");
        if (templatePreviewFrame == null || !Intrinsics.areEqual(templatePreviewFrame.getPageId(), current.getPageId())) {
            return new ChromeRefreshDecision(true, VpOverlayRefreshPlan.INSTANCE.a());
        }
        Set linkedHashSet = new LinkedHashSet();
        Set linkedHashSet2 = new LinkedHashSet();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        for (lom lomVar : all) {
            zyd zydVarC = lomVar.c(templatePreviewFrame, current);
            if (Intrinsics.areEqual(zydVarC, zyd.c.a)) {
                templatePreviewFrame = previous;
            } else {
                if (!Intrinsics.areEqual(zydVarC, zyd.a.a)) {
                    if (!(zydVarC instanceof zyd.Incremental)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    switch (b.$EnumSwitchMapping$0[lomVar.getId().ordinal()]) {
                        case 1:
                            templatePreviewFrame = previous;
                            z4 = true;
                            continue;
                        case 2:
                            templatePreviewFrame = previous;
                            z6 = true;
                            continue;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            Set<String> setA = ((zyd.Incremental) zydVarC).a();
                            if (setA == null) {
                                templatePreviewFrame = previous;
                                z2 = true;
                            } else {
                                CollectionsKt.addAll(linkedHashSet, setA);
                                templatePreviewFrame = previous;
                            }
                            z5 = true;
                            continue;
                        case 7:
                            templatePreviewFrame = previous;
                            z7 = true;
                            continue;
                        case 8:
                        case 9:
                            templatePreviewFrame = previous;
                            z8 = true;
                            continue;
                        case 10:
                            templatePreviewFrame = previous;
                            z10 = true;
                            continue;
                        case 11:
                            Set<String> setA2 = ((zyd.Incremental) zydVarC).a();
                            if (setA2 == null) {
                                templatePreviewFrame = previous;
                                z3 = true;
                            } else {
                                CollectionsKt.addAll(linkedHashSet2, setA2);
                                templatePreviewFrame = previous;
                            }
                            z9 = true;
                            continue;
                    }
                }
                templatePreviewFrame = previous;
                z = true;
            }
        }
        if (z) {
            return new ChromeRefreshDecision(true, VpOverlayRefreshPlan.INSTANCE.a());
        }
        if (!z5) {
            linkedHashSet = SetsKt.emptySet();
        } else if (z2) {
            linkedHashSet = null;
        }
        if (z9) {
            if (z3) {
                set = null;
            }
            return new ChromeRefreshDecision(false, new VpOverlayRefreshPlan(z4, z6, z5, z7, z8, z10, z9, linkedHashSet, set));
        }
        linkedHashSet2 = SetsKt.emptySet();
        set = linkedHashSet2;
        return new ChromeRefreshDecision(false, new VpOverlayRefreshPlan(z4, z6, z5, z7, z8, z10, z9, linkedHashSet, set));
    }
}

package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.TemplateScopedTimeColor;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.TextColorDecision;
import com.oplus.aiunit.vision.TextColorOption;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.epp;
import com.oplus.aiunit.vision.gen;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.jzm;
import com.oplus.aiunit.vision.m7n;
import com.oplus.aiunit.vision.n6n;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qpp;
import com.oplus.aiunit.vision.qva;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.w4n;
import com.oplus.aiunit.vision.w53;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJM\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001a\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J)\u0010-\u001a\u00020+2\u0006\u0010\r\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.JG\u00101\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020%0\u00042\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104J!\u00107\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J;\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/f2n;", "unlinkedTextSlots", "", "slotIndex", "totalImageSlots", "f", "(Ljava/util/List;II)Ljava/util/List;", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/n7n;", "textPalette", "", "includeWidgetOverlaysInExport", "includeWidgetBackgroundInExport", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILcom/oplus/aiunit/vision/n7n;IZZ)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "n", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Ljava/util/List;", "j", "(Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/n7n;ZZ)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlays", "o", "(Ljava/util/List;ZZ)Ljava/util/List;", "c", "(Ljava/util/List;Z)Ljava/util/List;", "slot", "d", "(Lcom/oplus/aiunit/vision/f2n;)Z", "Lcom/oplus/aiunit/vision/m6n;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/n7n;)Ljava/util/List;", "q", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/List;", "image", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", TtmlNode.RUBY_BASE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "options", "imageItems", "g", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/f2n;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "Lcom/oplus/aiunit/vision/c0n;", "scoped", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/c0n;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "", "scopedKey", "imageKey", "slots", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateExportOverlayResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateExportOverlayResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportOverlayResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,411:1\n1#2:412\n1#2:427\n1#2:492\n1563#3:413\n1634#3,3:414\n1617#3,9:417\n1869#3:426\n1870#3:428\n1626#3:429\n774#3:430\n865#3,2:431\n774#3:433\n865#3,2:434\n1491#3:436\n1516#3,3:437\n1519#3,3:447\n774#3:450\n865#3,2:451\n1491#3:453\n1516#3,3:454\n1519#3,3:464\n774#3:467\n865#3,2:468\n1761#3,3:470\n774#3:473\n865#3,2:474\n1563#3:476\n1634#3,3:477\n295#3,2:480\n1617#3,9:482\n1869#3:491\n1870#3:493\n1626#3:494\n774#3:495\n865#3,2:496\n1563#3:498\n1634#3,3:499\n1563#3:502\n1634#3,3:503\n1563#3:506\n1634#3,3:507\n382#4,7:440\n382#4,7:457\n*S KotlinDebug\n*F\n+ 1 TemplateExportOverlayResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportOverlayResolver\n*L\n99#1:427\n234#1:492\n89#1:413\n89#1:414,3\n99#1:417,9\n99#1:426\n99#1:428\n99#1:429\n179#1:430\n179#1:431,2\n182#1:433\n182#1:434,2\n183#1:436\n183#1:437,3\n183#1:447,3\n185#1:450\n185#1:451,2\n186#1:453\n186#1:454,3\n186#1:464,3\n187#1:467\n187#1:468,2\n205#1:470,3\n208#1:473\n208#1:474,2\n231#1:476\n231#1:477,3\n232#1:480,2\n234#1:482,9\n234#1:491\n234#1:493\n234#1:494\n293#1:495\n293#1:496,2\n308#1:498\n308#1:499,3\n312#1:502\n312#1:503,3\n404#1:506\n404#1:507,3\n183#1:440,7\n186#1:457,7\n*E\n"})
/* loaded from: classes2.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "topOverlays", "Lcom/oplus/aiunit/vision/x1n;", "sticker", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;Lcom/oplus/aiunit/vision/x1n;)V", "", "d", "()Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/x1n;", "()Lcom/oplus/aiunit/vision/x1n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateExportOverlayResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateExportOverlayResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportOverlayResolver$SlotOverlayBundle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,411:1\n1#2:412\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.d$a, reason: from toString */
    public static final /* data */ class SlotOverlayBundle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateTimeState time;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateTopOverlayData> topOverlays;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateStickerLayer sticker;

        public SlotOverlayBundle(@Nullable TemplateTimeState templateTimeState, @NotNull List<TemplateTopOverlayData> topOverlays, @Nullable TemplateStickerLayer templateStickerLayer) {
            Intrinsics.checkNotNullParameter(topOverlays, "topOverlays");
            this.time = templateTimeState;
            this.topOverlays = topOverlays;
            this.sticker = templateStickerLayer;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final TemplateStickerLayer getSticker() {
            return this.sticker;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final TemplateTimeState getTime() {
            return this.time;
        }

        @NotNull
        public final List<TemplateTopOverlayData> c() {
            return this.topOverlays;
        }

        public final boolean d() {
            Bitmap bitmap;
            Bitmap timeBgBp;
            TemplateTimeState templateTimeState = this.time;
            boolean z = (templateTimeState == null || (timeBgBp = templateTimeState.getTimeBgBp()) == null || !(timeBgBp.isRecycled() ^ true)) ? false : true;
            boolean zIsEmpty = this.topOverlays.isEmpty();
            TemplateStickerLayer templateStickerLayer = this.sticker;
            return z || !zIsEmpty || (templateStickerLayer != null && (bitmap = templateStickerLayer.getBitmap()) != null && (bitmap.isRecycled() ^ true));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotOverlayBundle)) {
                return false;
            }
            SlotOverlayBundle slotOverlayBundle = (SlotOverlayBundle) other;
            return Intrinsics.areEqual(this.time, slotOverlayBundle.time) && Intrinsics.areEqual(this.topOverlays, slotOverlayBundle.topOverlays) && Intrinsics.areEqual(this.sticker, slotOverlayBundle.sticker);
        }

        public int hashCode() {
            TemplateTimeState templateTimeState = this.time;
            int iHashCode = (((templateTimeState == null ? 0 : templateTimeState.hashCode()) * 31) + this.topOverlays.hashCode()) * 31;
            TemplateStickerLayer templateStickerLayer = this.sticker;
            return iHashCode + (templateStickerLayer != null ? templateStickerLayer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SlotOverlayBundle(time=" + this.time + ", topOverlays=" + this.topOverlays + ", sticker=" + this.sticker + ")";
        }
    }

    public static /* synthetic */ TemplateTextState h(d dVar, TemplateUiState templateUiState, TemplateImageItem templateImageItem, TemplateTextState templateTextState, List list, List list2, int i, Object obj) {
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return dVar.g(templateUiState, templateImageItem, templateTextState, list, list2);
    }

    public static /* synthetic */ SlotOverlayBundle k(d dVar, TemplateUiState templateUiState, n7n n7nVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return dVar.j(templateUiState, n7nVar, z, z2);
    }

    public static /* synthetic */ SlotOverlayBundle m(d dVar, TemplateUiState templateUiState, TemplateImageItem templateImageItem, int i, n7n n7nVar, int i2, boolean z, boolean z2, int i3, Object obj) {
        boolean z3;
        d dVar2;
        TemplateUiState templateUiState2;
        TemplateImageItem templateImageItem2;
        int i4;
        n7n n7nVar2;
        if ((i3 & 16) != 0) {
            i2 = templateUiState.getImage().b().size();
        }
        int i5 = i2;
        boolean z4 = (i3 & 32) != 0 ? false : z;
        if ((i3 & 64) != 0) {
            z3 = false;
            templateUiState2 = templateUiState;
            templateImageItem2 = templateImageItem;
            i4 = i;
            n7nVar2 = n7nVar;
            dVar2 = dVar;
        } else {
            z3 = z2;
            dVar2 = dVar;
            templateUiState2 = templateUiState;
            templateImageItem2 = templateImageItem;
            i4 = i;
            n7nVar2 = n7nVar;
        }
        return dVar2.l(templateUiState2, templateImageItem2, i4, n7nVar2, i5, z4, z3);
    }

    public final List<TemplateTextState> a(TemplateUiState state, String scopedKey, String imageKey, List<TemplateTextState> slots) {
        Map<String, String> map;
        n7n textPalette;
        qnm template = state.getTemplate();
        if (((template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.getForceTintColorHex()) != null || (((map = state.p().get(scopedKey)) == null && (map = state.p().get(imageKey)) == null) || map.isEmpty())) {
            return slots;
        }
        List<TemplateTextState> list = slots;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TemplateTextState templateTextStateB : list) {
            String str = map.get(templateTextStateB.getSlotId());
            if (str != null && !StringsKt.isBlank(str)) {
                templateTextStateB = TemplateTextState.b(templateTextStateB, null, null, null, 0, null, null, str, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
            }
            arrayList.add(templateTextStateB);
        }
        return arrayList;
    }

    public final TemplateTimeState b(TemplateTimeState base, TemplateScopedTimeColor scoped) {
        Integer numC;
        if (scoped == null) {
            return base;
        }
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(base, null, null, null, scoped.getColorHex(), scoped.getColorShade(), scoped.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
        String finalColorHex = scoped.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = scoped.getColorHex();
        }
        if (finalColorHex != null && !StringsKt.isBlank(finalColorHex) && (numC = otm.a.c(finalColorHex)) != null) {
            int iIntValue = numC.intValue();
            Bitmap timeBp = base.getTimeBp();
            if (timeBp != null) {
                if (timeBp.isRecycled()) {
                    timeBp = null;
                }
                if (timeBp != null) {
                    return TemplateTimeState.copy$default(templateTimeStateCopy$default, null, null, null, null, 0.0f, null, in1.d(timeBp, iIntValue), null, null, null, null, null, null, null, null, null, null, null, 262079, null);
                }
            }
        }
        return templateTimeStateCopy$default;
    }

    public final List<TemplateTopOverlayData> c(List<TemplateTopOverlayData> overlays, boolean includeWidgetBackgroundInExport) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : overlays) {
            TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) obj;
            if (jym.a.I0(templateTopOverlayData, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, OverlayScene.EXPORT_PACK, false, false, false, false, null, CollectionsKt.listOf(templateTopOverlayData), includeWidgetBackgroundInExport, 62, null)).d()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean d(TemplateTextState slot) {
        String text = slot.getText();
        return !(text == null || StringsKt.isBlank(text));
    }

    public final boolean e(TemplateImageItem image) {
        Bitmap origin = image.getOrigin();
        if (origin != null && !origin.isRecycled()) {
            return true;
        }
        Bitmap dofBitmap = image.getDofBitmap();
        return (dofBitmap == null || dofBitmap.isRecycled()) ? false : true;
    }

    @NotNull
    public final List<TemplateTextState> f(@NotNull List<TemplateTextState> unlinkedTextSlots, int slotIndex, int totalImageSlots) {
        List<TemplateTextState> listListOf;
        Intrinsics.checkNotNullParameter(unlinkedTextSlots, "unlinkedTextSlots");
        if (unlinkedTextSlots.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (unlinkedTextSlots.size() == 1) {
            return unlinkedTextSlots;
        }
        if (unlinkedTextSlots.size() == RangesKt.coerceAtLeast(totalImageSlots, 1)) {
            TemplateTextState templateTextState = (TemplateTextState) CollectionsKt.getOrNull(unlinkedTextSlots, slotIndex);
            listListOf = templateTextState != null ? CollectionsKt.listOf(templateTextState) : null;
            return listListOf == null ? CollectionsKt.emptyList() : listListOf;
        }
        TemplateTextState templateTextState2 = (TemplateTextState) CollectionsKt.getOrNull(unlinkedTextSlots, slotIndex);
        listListOf = templateTextState2 != null ? CollectionsKt.listOf(templateTextState2) : null;
        return listListOf == null ? CollectionsKt.emptyList() : listListOf;
    }

    public final TemplateTextState g(TemplateUiState state, TemplateImageItem image, TemplateTextState slot, List<TextColorOption> options, List<TemplateImageItem> imageItems) {
        String paintHex;
        n7n textPalette;
        m7n m7nVar = m7n.a;
        String textColorStyleCurrent = state.getTextColorStyleCurrent();
        qnm template = state.getTemplate();
        TextColorDecision textColorDecisionB = m7nVar.b(image, slot, textColorStyleCurrent, options, imageItems, (template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.getForceTintColorHex());
        if (textColorDecisionB.getTab() == TextColorTab.AUTO || textColorDecisionB.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionB.getPaintHex();
        } else {
            paintHex = textColorDecisionB.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(slot.getColorHex(), options);
            }
        }
        return TemplateTextState.b(slot, null, null, null, 0, null, null, paintHex, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
    }

    public final TemplateTimeState i(TemplateUiState state, TemplateImageItem image, TemplateTimeState base) {
        String defaultColorHex;
        TemplateImageItem templateImageItem;
        String str;
        String paintHex;
        List<TextColorOption> listQ = q(state);
        qnm template = state.getTemplate();
        hen timePalette = template != null ? template.getTimePalette() : null;
        TimeStyleChoice timeStyleChoiceL = timePalette != null ? timePalette.l(base.getTimeStyleId()) : null;
        boolean z = false;
        if (timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor()) {
            z = true;
        }
        String colorHex = base.getColorHex();
        if (colorHex == null) {
            colorHex = base.getFinalColorHex();
        }
        String str2 = colorHex;
        gen genVar = gen.a;
        String timeColorStyleCurrent = state.getTimeColorStyleCurrent();
        String forceTintColorHex = timePalette != null ? timePalette.getForceTintColorHex() : null;
        if (timeStyleChoiceL != null) {
            defaultColorHex = timeStyleChoiceL.getDefaultColorHex();
            str = timeColorStyleCurrent;
            templateImageItem = image;
        } else {
            defaultColorHex = null;
            templateImageItem = image;
            str = timeColorStyleCurrent;
        }
        TextColorDecision textColorDecisionC = genVar.c(templateImageItem, z, str, listQ, str2, forceTintColorHex, defaultColorHex);
        if (!z || textColorDecisionC.getTab() == TextColorTab.AUTO || textColorDecisionC.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionC.getPaintHex();
        } else {
            paintHex = textColorDecisionC.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(str2, listQ);
            }
        }
        return genVar.a(base, paintHex);
    }

    @NotNull
    public final SlotOverlayBundle j(@NotNull TemplateUiState state, @Nullable n7n textPalette, boolean includeWidgetOverlaysInExport, boolean includeWidgetBackgroundInExport) {
        List<TemplateTopOverlayData> listEmptyList;
        Object next;
        hen timePalette;
        com assetLoader;
        Intrinsics.checkNotNullParameter(state, "state");
        List<TemplateImageItem> listB = jzm.a.b(state);
        qnm template = state.getTemplate();
        TemplateScopedTimeColor templateScopedTimeColor = null;
        if (template == null || (assetLoader = template.getAssetLoader()) == null) {
            listEmptyList = null;
        } else {
            epp eppVar = epp.a;
            List<TemplateWidgetSlotState> listB2 = state.getWidget().b();
            rpp widgetPalette = state.getTemplate().getWidgetPalette();
            listEmptyList = eppVar.a(listB2, widgetPalette != null ? widgetPalette.d() : null, assetLoader, nva.a.e(state.getTemplate()));
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TemplateWidgetSlotState> listB3 = state.getWidget().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB3, 10));
        Iterator<T> it = listB3.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateWidgetSlotState) it.next()).getSlotId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        Iterator<T> it2 = listB.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (e((TemplateImageItem) next)) {
                break;
            }
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) next;
        if (templateImageItem == null) {
            templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
        }
        TemplateImageItem templateImageItem2 = templateImageItem;
        List<TextColorOption> listP = p(textPalette);
        List<TemplateTextState> listO = state.o();
        ArrayList arrayList2 = new ArrayList();
        for (TemplateTextState templateTextState : listO) {
            List<TemplateImageItem> list = listB;
            TemplateUiState templateUiState = state;
            TemplateTopOverlayData templateTopOverlayDataD = a.g(templateUiState, templateImageItem2, templateTextState, listP, list).D(textPalette != null ? textPalette.n(templateTextState.getFontId(), templateTextState.getSlotId()) : null);
            TemplateTopOverlayData templateTopOverlayDataA = templateTopOverlayDataD != null ? w4n.a(templateTopOverlayDataD, set) : null;
            if (templateTopOverlayDataA != null) {
                arrayList2.add(templateTopOverlayDataA);
            }
            state = templateUiState;
            listB = list;
        }
        TemplateUiState templateUiState2 = state;
        List<TemplateImageItem> list2 = listB;
        TemplateTimeState templateTimeStateI = i(templateUiState2, templateImageItem2, templateUiState2.getTimeRender().f());
        String strB = r1n.b(0);
        String strA = templateImageItem2 != null ? r1n.a(templateImageItem2, 0) : null;
        qnm template2 = templateUiState2.getTemplate();
        if (((template2 == null || (timePalette = template2.getTimePalette()) == null) ? null : timePalette.getForceTintColorHex()) == null) {
            TemplateScopedTimeColor templateScopedTimeColor2 = templateUiState2.t().get(strB);
            if (templateScopedTimeColor2 != null) {
                templateScopedTimeColor = templateScopedTimeColor2;
            } else if (strA != null) {
                templateScopedTimeColor = templateUiState2.t().get(strA);
            }
            templateTimeStateI = b(templateTimeStateI, templateScopedTimeColor);
        }
        qpp qppVar = qpp.a;
        List<TemplateWidgetSlotState> listB4 = templateUiState2.getWidget().b();
        boolean zE = nva.a.e(templateUiState2.getTemplate());
        String finalColorHex = templateTimeStateI.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = templateTimeStateI.getColorHex();
        }
        return new SlotOverlayBundle(templateTimeStateI, o(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList2, (Iterable) listEmptyList), (Iterable) qppVar.c(listB4, templateUiState2, list2, zE, templateImageItem2, 0, finalColorHex)), includeWidgetOverlaysInExport, includeWidgetBackgroundInExport), templateUiState2.getSticker());
    }

    @NotNull
    public final SlotOverlayBundle l(@NotNull TemplateUiState state, @NotNull TemplateImageItem item, int slotIndex, @Nullable n7n textPalette, int totalImageSlots, boolean includeWidgetOverlaysInExport, boolean includeWidgetBackgroundInExport) {
        List<TemplateTopOverlayData> listEmptyList;
        TemplateTimeState templateTimeStateG;
        hen timePalette;
        com assetLoader;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(item, "item");
        List<TemplateImageItem> listB = jzm.a.b(state);
        qnm template = state.getTemplate();
        if (template == null || (assetLoader = template.getAssetLoader()) == null) {
            listEmptyList = null;
        } else {
            epp eppVar = epp.a;
            List<TemplateWidgetSlotState> listB2 = state.getWidget().b();
            rpp widgetPalette = state.getTemplate().getWidgetPalette();
            listEmptyList = eppVar.a(listB2, widgetPalette != null ? widgetPalette.d() : null, assetLoader, nva.a.e(state.getTemplate()));
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TemplateTopOverlayData> list = listEmptyList;
        List<TemplateWidgetSlotState> listB3 = state.getWidget().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB3, 10));
        Iterator<T> it = listB3.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateWidgetSlotState) it.next()).getSlotId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        String strA = r1n.a(item, slotIndex);
        String strB = r1n.b(slotIndex);
        List<TemplateTextState> listN = n(state, item, slotIndex, totalImageSlots);
        List<TextColorOption> listP = p(textPalette);
        ArrayList arrayList2 = new ArrayList();
        for (TemplateTextState templateTextState : listN) {
            String str = strB;
            ArrayList arrayList3 = arrayList2;
            List<TemplateImageItem> list2 = listB;
            TemplateTopOverlayData templateTopOverlayDataD = h(a, state, item, templateTextState, listP, null, 16, null).D(textPalette != null ? textPalette.n(templateTextState.getFontId(), templateTextState.getSlotId()) : null);
            TemplateTopOverlayData templateTopOverlayDataA = templateTopOverlayDataD != null ? w4n.a(templateTopOverlayDataD, set) : null;
            if (templateTopOverlayDataA != null) {
                arrayList3.add(templateTopOverlayDataA);
            }
            arrayList2 = arrayList3;
            strB = str;
            listB = list2;
        }
        String str2 = strB;
        List<TemplateImageItem> list3 = listB;
        ArrayList arrayList4 = arrayList2;
        if (state.getTimeRender().getMode() == TimeRenderMode.SMART) {
            templateTimeStateG = state.getTimeRender().g(strA);
            if (templateTimeStateG == null) {
                templateTimeStateG = state.getTimeRender().f();
            }
        } else {
            templateTimeStateG = state.getTimeRender().g(strA);
            if (templateTimeStateG == null) {
                templateTimeStateG = state.getTimeRender().f();
            }
        }
        TemplateTimeState templateTimeStateI = i(state, item, templateTimeStateG);
        qnm template2 = state.getTemplate();
        if (((template2 == null || (timePalette = template2.getTimePalette()) == null) ? null : timePalette.getForceTintColorHex()) == null) {
            TemplateScopedTimeColor templateScopedTimeColor = state.t().get(str2);
            if (templateScopedTimeColor == null) {
                templateScopedTimeColor = state.t().get(strA);
            }
            templateTimeStateI = b(templateTimeStateI, templateScopedTimeColor);
        }
        TemplateTimeState templateTimeState = templateTimeStateI;
        qpp qppVar = qpp.a;
        List<TemplateWidgetSlotState> listD = qva.a.d(state, slotIndex);
        boolean zE = nva.a.e(state.getTemplate());
        Integer numValueOf = Integer.valueOf(slotIndex);
        String finalColorHex = templateTimeState.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = templateTimeState.getColorHex();
        }
        return new SlotOverlayBundle(templateTimeState, o(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList4, (Iterable) list), (Iterable) qppVar.c(listD, state, list3, zE, item, numValueOf, finalColorHex)), includeWidgetOverlaysInExport, includeWidgetBackgroundInExport), state.getSticker());
    }

    @NotNull
    public final List<TemplateTextState> n(@NotNull TemplateUiState state, @NotNull TemplateImageItem item, int slotIndex, int totalImageSlots) {
        List<TemplateTextState> listF;
        String dataSourceId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(item, "item");
        String strA = r1n.a(item, slotIndex);
        String strB = r1n.b(slotIndex);
        nva nvaVar = nva.a;
        if (nvaVar.e(state.getTemplate())) {
            TemplateTextState templateTextState = (TemplateTextState) CollectionsKt.getOrNull(state.o(), slotIndex);
            if (templateTextState == null) {
                return CollectionsKt.emptyList();
            }
            List<TemplateTextState> listA = a(state, strB, strA, CollectionsKt.listOf(TemplateTextState.b(templateTextState, null, null, null, 0, null, nvaVar.h(templateTextState, nvaVar.k(state.getTemplate(), state.getDataSourceCategoryId(), slotIndex), state.getTemplate()), null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554399, null)));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (d((TemplateTextState) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        List<TemplateTextState> listO = state.o();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listO.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String relatedId = ((TemplateTextState) next).getRelatedId();
            if (relatedId != null && !StringsKt.isBlank(relatedId)) {
                z = false;
            }
            if (!z) {
                arrayList2.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            String relatedId2 = ((TemplateTextState) obj2).getRelatedId();
            Intrinsics.checkNotNull(relatedId2);
            Object arrayList3 = linkedHashMap.get(relatedId2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(relatedId2, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        List<TemplateTextState> listO2 = state.o();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listO2) {
            String dataSourceId2 = ((TemplateTextState) obj3).getDataSourceId();
            if (!(dataSourceId2 == null || StringsKt.isBlank(dataSourceId2))) {
                arrayList4.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj4 : arrayList4) {
            String dataSourceId3 = ((TemplateTextState) obj4).getDataSourceId();
            Intrinsics.checkNotNull(dataSourceId3);
            Object arrayList5 = linkedHashMap2.get(dataSourceId3);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap2.put(dataSourceId3, arrayList5);
            }
            ((List) arrayList5).add(obj4);
        }
        List<TemplateTextState> listO3 = state.o();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : listO3) {
            TemplateTextState templateTextState2 = (TemplateTextState) obj5;
            String relatedId3 = templateTextState2.getRelatedId();
            if (relatedId3 == null || StringsKt.isBlank(relatedId3)) {
                String dataSourceId4 = templateTextState2.getDataSourceId();
                if (dataSourceId4 == null || StringsKt.isBlank(dataSourceId4)) {
                    arrayList6.add(obj5);
                }
            }
        }
        String relatedId4 = item.getRelatedId();
        if (relatedId4 == null) {
            relatedId4 = item.getDataSourceId();
        }
        if (relatedId4 != null && linkedHashMap.containsKey(relatedId4)) {
            listF = (List) linkedHashMap.get(relatedId4);
            if (listF == null) {
                listF = CollectionsKt.emptyList();
            }
        } else if (item.getDataSourceId() == null || !linkedHashMap2.containsKey(item.getDataSourceId())) {
            listF = f(arrayList6, slotIndex, totalImageSlots);
        } else {
            listF = (List) linkedHashMap2.get(item.getDataSourceId());
            if (listF == null) {
                listF = CollectionsKt.emptyList();
            }
        }
        List<TemplateTextState> listA2 = a(state, strB, strA, listF);
        List<TemplateTextState> list = listA2;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (d((TemplateTextState) it2.next())) {
                    return listA2;
                }
            }
        }
        String relatedId5 = item.getRelatedId();
        if ((relatedId5 != null && !StringsKt.isBlank(relatedId5)) || ((dataSourceId = item.getDataSourceId()) != null && !StringsKt.isBlank(dataSourceId))) {
            return listA2;
        }
        List<TemplateTextState> listO4 = state.o();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj6 : listO4) {
            if (d((TemplateTextState) obj6)) {
                arrayList7.add(obj6);
            }
        }
        return !arrayList7.isEmpty() ? a(state, strB, strA, arrayList7) : listA2;
    }

    public final List<TemplateTopOverlayData> o(List<TemplateTopOverlayData> overlays, boolean includeWidgetOverlaysInExport, boolean includeWidgetBackgroundInExport) {
        return includeWidgetOverlaysInExport ? overlays : c(overlays, includeWidgetBackgroundInExport);
    }

    public final List<TextColorOption> p(n7n textPalette) {
        ArrayList arrayList;
        w53<ColorChoice> w53VarD;
        if (textPalette == null || (w53VarD = textPalette.d()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice : w53VarD) {
                arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public final List<TextColorOption> q(TemplateUiState state) {
        ArrayList arrayList;
        hen timePalette;
        w53<ColorChoice> w53VarD;
        qnm template = state.getTemplate();
        if (template == null || (timePalette = template.getTimePalette()) == null || (w53VarD = timePalette.d()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice : w53VarD) {
                arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}

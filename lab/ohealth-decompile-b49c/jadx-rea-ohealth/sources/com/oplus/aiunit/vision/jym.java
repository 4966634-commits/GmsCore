package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.OverlayRole;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010$\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001LB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019JU\u0010#\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\"0!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b'\u0010&J\u001d\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-R\u0014\u00106\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-R\u0014\u00108\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010-R\u0014\u0010:\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010-R\u0014\u0010<\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010-R\u0014\u0010>\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010-R\u0014\u0010@\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010-R\u0014\u0010B\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010-R\u0014\u0010D\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010-R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/jym;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/lyd;", HttpHeaders.CTX, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "fallback", "D1", "(Lcom/oplus/aiunit/vision/lyd;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/heytap/health/video/api/DepthOverlayExportTrack;", Node.I_TAG, "(Lcom/oplus/aiunit/vision/lyd;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/oplus/aiunit/vision/jym$a;", "X0", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Lcom/oplus/aiunit/vision/jym$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "", "isMultiImage", "e1", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Z", "Lcom/oplus/aiunit/vision/n63;", "H0", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;Lcom/oplus/aiunit/vision/lyd;)Lcom/oplus/aiunit/vision/n63;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "hasSticker", "isMulti", "shadeSplitDepthOn", "frameSplitDepthOff", "hasShadePixels", "Lkotlin/Pair;", "", "G0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZZZ)Lkotlin/Pair;", "P0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "Q0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "I0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/oplus/aiunit/vision/lyd;)Lcom/oplus/aiunit/vision/n63;", "b", "Lcom/oplus/aiunit/vision/jym$a;", "blackPlate", "c", "shade", "d", OutlinedTextFieldKt.BorderId, "e", "timeBg", "f", "timeDigits", "g", "text", CmcdData.STREAMING_FORMAT_HLS, "sticker", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "widgetBottom", "j", "widgetBackground", "k", "widgetTop", CmcdData.STREAM_TYPE_LIVE, "frameSplit", CmcdData.OBJECT_TYPE_MANIFEST, "multiSlot", "n", "Ljava/util/List;", "rules", "", "o", "Ljava/util/Map;", "byId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateOverlayChromeConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateOverlayChromeConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TemplateOverlayChromeConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n1563#2:458\n1634#2,3:459\n1761#2,3:463\n1761#2,3:466\n1761#2,3:469\n295#2,2:472\n1761#2,3:474\n1208#2,2:477\n1236#2,4:479\n1#3:462\n*S KotlinDebug\n*F\n+ 1 TemplateOverlayChromeConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TemplateOverlayChromeConfig\n*L\n53#1:458\n53#1:459,3\n301#1:463,3\n328#1:466,3\n338#1:469,3\n352#1:472,2\n363#1:474,3\n452#1:477,2\n452#1:479,4\n*E\n"})
/* loaded from: classes2.dex */
public final class jym {

    @NotNull
    public static final jym a = new jym();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Rule blackPlate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Rule shade;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Rule border;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Rule timeBg;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Rule timeDigits;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Rule text;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Rule sticker;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Rule widgetBottom;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Rule widgetBackground;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Rule widgetTop;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Rule frameSplit;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Rule multiSlot;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<Rule> rules;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Map<PackLayerComponentId, Rule> byId;
    public static final int p;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0082\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/jym$a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/lyd;", "", "presentOf", "bindOf", "exportOf", "writesOf", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "packTrackOf", "", "layerZOf", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", HttpHeaders.CTX, "Lcom/oplus/aiunit/vision/n63;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/lyd;)Lcom/oplus/aiunit/vision/n63;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "Lkotlin/jvm/functions/Function1;", "getPresentOf", "()Lkotlin/jvm/functions/Function1;", "c", "getBindOf", "d", "getExportOf", "e", "getWritesOf", "f", "getPackTrackOf", "g", "getLayerZOf", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jym$a, reason: from toString */
    public static final /* data */ class Rule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackLayerComponentId id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, Boolean> presentOf;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, Boolean> bindOf;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, Boolean> exportOf;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, Boolean> writesOf;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, DepthOverlayExportTrack> packTrackOf;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<OverlayBuildContext, Integer> layerZOf;

        /* JADX WARN: Multi-variable type inference failed */
        public Rule(@NotNull PackLayerComponentId id, @NotNull Function1<? super OverlayBuildContext, Boolean> presentOf, @NotNull Function1<? super OverlayBuildContext, Boolean> bindOf, @NotNull Function1<? super OverlayBuildContext, Boolean> exportOf, @NotNull Function1<? super OverlayBuildContext, Boolean> writesOf, @NotNull Function1<? super OverlayBuildContext, ? extends DepthOverlayExportTrack> packTrackOf, @NotNull Function1<? super OverlayBuildContext, Integer> layerZOf) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(presentOf, "presentOf");
            Intrinsics.checkNotNullParameter(bindOf, "bindOf");
            Intrinsics.checkNotNullParameter(exportOf, "exportOf");
            Intrinsics.checkNotNullParameter(writesOf, "writesOf");
            Intrinsics.checkNotNullParameter(packTrackOf, "packTrackOf");
            Intrinsics.checkNotNullParameter(layerZOf, "layerZOf");
            this.id = id;
            this.presentOf = presentOf;
            this.bindOf = bindOf;
            this.exportOf = exportOf;
            this.writesOf = writesOf;
            this.packTrackOf = packTrackOf;
            this.layerZOf = layerZOf;
        }

        @NotNull
        public final ChromeDecision a(@NotNull OverlayBuildContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (!this.presentOf.invoke(ctx).booleanValue()) {
                return new ChromeDecision(this.id, false, false, false, DepthOverlayExportTrack.PREVIEW_ONLY, this.layerZOf.invoke(ctx).intValue());
            }
            boolean zBooleanValue = this.writesOf.invoke(ctx).booleanValue();
            DepthOverlayExportTrack depthOverlayExportTrackInvoke = this.packTrackOf.invoke(ctx);
            if (!zBooleanValue || depthOverlayExportTrackInvoke == null) {
                depthOverlayExportTrackInvoke = DepthOverlayExportTrack.PREVIEW_ONLY;
            }
            return new ChromeDecision(this.id, true, this.bindOf.invoke(ctx).booleanValue(), this.exportOf.invoke(ctx).booleanValue(), depthOverlayExportTrackInvoke, this.layerZOf.invoke(ctx).intValue());
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PackLayerComponentId getId() {
            return this.id;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) other;
            return this.id == rule.id && Intrinsics.areEqual(this.presentOf, rule.presentOf) && Intrinsics.areEqual(this.bindOf, rule.bindOf) && Intrinsics.areEqual(this.exportOf, rule.exportOf) && Intrinsics.areEqual(this.writesOf, rule.writesOf) && Intrinsics.areEqual(this.packTrackOf, rule.packTrackOf) && Intrinsics.areEqual(this.layerZOf, rule.layerZOf);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.presentOf.hashCode()) * 31) + this.bindOf.hashCode()) * 31) + this.exportOf.hashCode()) * 31) + this.writesOf.hashCode()) * 31) + this.packTrackOf.hashCode()) * 31) + this.layerZOf.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rule(id=" + this.id + ", presentOf=" + this.presentOf + ", bindOf=" + this.bindOf + ", exportOf=" + this.exportOf + ", writesOf=" + this.writesOf + ", packTrackOf=" + this.packTrackOf + ", layerZOf=" + this.layerZOf + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverlayScene.values().length];
            try {
                iArr[OverlayScene.EDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlayScene.VP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OverlayScene.EXPORT_PACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OverlayScene.PREVIEW_COVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Rule rule = new Rule(PackLayerComponentId.BIZ_BLACK_PLATE, new Function1() { // from class: com.oplus.aiunit.vision.pvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.u0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.v0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.w0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.x0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.bxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.y0((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.z0((OverlayBuildContext) obj));
            }
        });
        blackPlate = rule;
        Rule rule2 = new Rule(PackLayerComponentId.BIZ_SHADE_BG, new Function1() { // from class: com.oplus.aiunit.vision.zxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.c1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.d1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.eym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.Y0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.Z0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.awm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.a1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.lwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.b1((OverlayBuildContext) obj));
            }
        });
        shade = rule2;
        Rule rule3 = new Rule(PackLayerComponentId.BIZ_BORDER, new Function1() { // from class: com.oplus.aiunit.vision.wwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.A0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.B0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.sxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.C0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.D0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.gym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.E0((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.F0((OverlayBuildContext) obj));
            }
        });
        border = rule3;
        Rule rule4 = new Rule(PackLayerComponentId.TIME_BG, new Function1() { // from class: com.oplus.aiunit.vision.iym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.r1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.qvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.s1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.svm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.t1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.tvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.u1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.uvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.v1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.vvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.w1((OverlayBuildContext) obj));
            }
        });
        timeBg = rule4;
        Rule rule5 = new Rule(PackLayerComponentId.TIME_DIGITS, new Function1() { // from class: com.oplus.aiunit.vision.wvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.x1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.xvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.y1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.yvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.z1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.zvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.A1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.bwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.B1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.C1((OverlayBuildContext) obj));
            }
        });
        timeDigits = rule5;
        Rule rule6 = new Rule(PackLayerComponentId.TEXT, new Function1() { // from class: com.oplus.aiunit.vision.ewm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.l1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.m1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.gwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.n1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.o1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.iwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.p1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.jwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.q1((OverlayBuildContext) obj));
            }
        });
        text = rule6;
        Rule rule7 = new Rule(PackLayerComponentId.STICKER, new Function1() { // from class: com.oplus.aiunit.vision.kwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.f1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.mwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.g1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.h1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.owm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.i1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.qwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.j1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.k1((OverlayBuildContext) obj));
            }
        });
        sticker = rule7;
        Rule rule8 = new Rule(PackLayerComponentId.WIDGET_BOTTOM, new Function1() { // from class: com.oplus.aiunit.vision.swm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.L1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.twm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.M1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.uwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.N1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.vwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.O1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.xwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.P1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ywm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.Q1((OverlayBuildContext) obj));
            }
        });
        widgetBottom = rule8;
        Rule rule9 = new Rule(PackLayerComponentId.WIDGET_BG, new Function1() { // from class: com.oplus.aiunit.vision.zwm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.F1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.axm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.G1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.H1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.I1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.exm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.J1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.K1((OverlayBuildContext) obj));
            }
        });
        widgetBackground = rule9;
        Rule rule10 = new Rule(PackLayerComponentId.WIDGET_TOP, new Function1() { // from class: com.oplus.aiunit.vision.gxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.S1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ixm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.T1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.jxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.U1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.kxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.V1((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.lxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.W1((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.mxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.X1((OverlayBuildContext) obj));
            }
        });
        widgetTop = rule10;
        Rule rule11 = new Rule(PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP, new Function1() { // from class: com.oplus.aiunit.vision.oxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.J0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.K0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.qxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.L0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.M0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.txm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.N0((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.uxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.O0((OverlayBuildContext) obj));
            }
        });
        frameSplit = rule11;
        Rule rule12 = new Rule(PackLayerComponentId.MULTI_SLOT, new Function1() { // from class: com.oplus.aiunit.vision.vxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.R0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.wxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.S0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.xxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.T0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.yxm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jym.U0((OverlayBuildContext) obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.aym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jym.V0((OverlayBuildContext) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.bym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(jym.W0((OverlayBuildContext) obj));
            }
        });
        multiSlot = rule12;
        List<Rule> listListOf = CollectionsKt.listOf((Object[]) new Rule[]{rule, rule2, rule11, rule12, rule4, rule3, rule6, rule9, rule8, rule10, rule7, rule5});
        rules = listListOf;
        List<Rule> list = listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((Rule) obj).getId(), obj);
        }
        byId = linkedHashMap;
        p = 8;
    }

    public static final boolean A0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Bitmap borderBitmap = ctx.getBorderBitmap();
        if (borderBitmap == null || borderBitmap.isRecycled()) {
            borderBitmap = null;
        }
        return borderBitmap != null;
    }

    public static final boolean A1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final boolean B0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final DepthOverlayExportTrack B1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PackLayerAssignment assignment = ctx.getAssignment();
        if (assignment == null) {
            return DepthOverlayExportTrack.BACKGROUND;
        }
        r3e r3eVar = r3e.a;
        DepthOverlayExportTrack depthOverlayExportTrackC = r3eVar.c(assignment, PackLayerComponentId.TIME_BG);
        return depthOverlayExportTrackC == null ? r3eVar.e(assignment) : depthOverlayExportTrackC;
    }

    public static final boolean C0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport();
    }

    public static final int C1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getFrame().getIsMultiImage()) {
            return 13;
        }
        if (ctx.getDofEnabled()) {
            return 0;
        }
        TemplateStickerLayer sticker2 = ctx.getFrame().getSticker();
        return (sticker2 != null ? sticker2.getBitmap() : null) != null ? 12 : 2;
    }

    public static final boolean D0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = b.$EnumSwitchMapping$0[ctx.getScene().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final DepthOverlayExportTrack E0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return E1(a, ctx, PackLayerComponentId.BIZ_BORDER, null, 4, null);
    }

    public static /* synthetic */ DepthOverlayExportTrack E1(jym jymVar, OverlayBuildContext overlayBuildContext, PackLayerComponentId packLayerComponentId, DepthOverlayExportTrack depthOverlayExportTrack, int i, Object obj) {
        if ((i & 4) != 0) {
            depthOverlayExportTrack = DepthOverlayExportTrack.BACKGROUND;
        }
        return jymVar.D1(overlayBuildContext, packLayerComponentId, depthOverlayExportTrack);
    }

    public static final int F0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return -1;
    }

    public static final boolean F1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TemplateTopOverlayData> listM = ctx.getFrame().m();
        if ((listM instanceof Collection) && listM.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            if (ajn.a.e((TemplateTopOverlayData) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean G1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean H1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport() && ctx.getIncludeWidgetBackgroundInExport();
    }

    public static final boolean I1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getIncludeWidgetBackgroundInExport();
    }

    public static final boolean J0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PackLayerAssignment assignment = ctx.getAssignment();
        return assignment != null && assignment.a(PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP);
    }

    public static final DepthOverlayExportTrack J1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return a.D1(ctx, PackLayerComponentId.WIDGET_BG, DepthOverlayExportTrack.FOREGROUND);
    }

    public static final boolean K0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public static final int K1(OverlayBuildContext ctx) {
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TemplateTopOverlayData> listM = ctx.getFrame().m();
        ajn ajnVar = ajn.a;
        Iterator<T> it = listM.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (ajnVar.e((TemplateTopOverlayData) next)) {
                break;
            }
        }
        TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) next;
        return (templateTopOverlayData == null || !ajn.a.a(templateTopOverlayData)) ? 12 : -1;
    }

    public static final boolean L0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public static final boolean L1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TemplateTopOverlayData> listM = ctx.getFrame().m();
        if ((listM instanceof Collection) && listM.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            if (ajn.a.b((TemplateTopOverlayData) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean M0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public static final boolean M1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final DepthOverlayExportTrack N0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static final boolean N1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final int O0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 10;
    }

    public static final boolean O1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final DepthOverlayExportTrack P1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return a.R1(ctx, PackLayerComponentId.WIDGET_BOTTOM);
    }

    public static final int Q1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static final boolean R0(OverlayBuildContext ctx) {
        PackLayerAssignment assignment;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getFrame().getIsMultiImage() || ((assignment = ctx.getAssignment()) != null && assignment.a(PackLayerComponentId.MULTI_SLOT));
    }

    public static final boolean S0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public static final boolean S1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TemplateTopOverlayData> listM = ctx.getFrame().m();
        if ((listM instanceof Collection) && listM.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            if (ajn.a.d((TemplateTopOverlayData) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean T0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public static final boolean T1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean U0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PackLayerAssignment assignment = ctx.getAssignment();
        return (assignment != null ? r3e.a.c(assignment, PackLayerComponentId.MULTI_SLOT) : null) != null;
    }

    public static final boolean U1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final DepthOverlayExportTrack V0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PackLayerAssignment assignment = ctx.getAssignment();
        if (assignment != null) {
            return r3e.a.c(assignment, PackLayerComponentId.MULTI_SLOT);
        }
        return null;
    }

    public static final boolean V1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final int W0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getMultiSlotDofOnTop()) {
            return (ctx.getScene() == OverlayScene.EDIT && ctx.getSelectedSlotDof()) ? 10 : 11;
        }
        return 0;
    }

    public static final DepthOverlayExportTrack W1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return a.R1(ctx, PackLayerComponentId.WIDGET_TOP);
    }

    public static final int X1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 13;
    }

    public static final boolean Y0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport();
    }

    public static final boolean Z0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport();
    }

    public static final DepthOverlayExportTrack a1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return E1(a, ctx, PackLayerComponentId.BIZ_SHADE_BG, null, 4, null);
    }

    public static final int b1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getScene() == OverlayScene.EDIT && ctx.getFrame().getIsMultiImage()) ? -1 : -2;
    }

    public static final boolean c1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Bitmap shadeBackground = ctx.getShadeBackground();
        if (shadeBackground == null || shadeBackground.isRecycled() || shadeBackground.getWidth() <= 0 || shadeBackground.getHeight() <= 0) {
            shadeBackground = null;
        }
        return shadeBackground != null;
    }

    public static final boolean d1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return a.e1(ctx.getScene(), ctx.getFrame().getIsMultiImage());
    }

    public static final boolean f1(OverlayBuildContext ctx) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TemplateStickerLayer sticker2 = ctx.getFrame().getSticker();
        Bitmap bitmap2 = null;
        if (sticker2 != null && (bitmap = sticker2.getBitmap()) != null && !bitmap.isRecycled()) {
            bitmap2 = bitmap;
        }
        return bitmap2 != null;
    }

    public static final boolean g1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean h1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport();
    }

    public static final boolean i1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = b.$EnumSwitchMapping$0[ctx.getScene().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final DepthOverlayExportTrack j1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return E1(a, ctx, PackLayerComponentId.STICKER, null, 4, null);
    }

    public static final int k1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 11;
    }

    public static final boolean l1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TemplateTopOverlayData> listM = ctx.getFrame().m();
        if ((listM instanceof Collection) && listM.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            if (ajn.a.c((TemplateTopOverlayData) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean m1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean n1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene().isOfflineExport();
    }

    public static final boolean o1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final DepthOverlayExportTrack p1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return E1(a, ctx, PackLayerComponentId.TEXT, null, 4, null);
    }

    public static final int q1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static final boolean r1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getFrame().getTime() != null;
    }

    public static final boolean s1(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean t1(OverlayBuildContext ctx) {
        Bitmap timeBgBp;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!ctx.getScene().isOfflineExport()) {
            return false;
        }
        TemplateTimeState time = ctx.getFrame().getTime();
        Bitmap bitmap = null;
        if (time != null && (timeBgBp = time.getTimeBgBp()) != null && !timeBgBp.isRecycled()) {
            bitmap = timeBgBp;
        }
        return bitmap != null;
    }

    public static final boolean u0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static final boolean u1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = b.$EnumSwitchMapping$0[ctx.getScene().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean v0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.VP;
    }

    public static final DepthOverlayExportTrack v1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return E1(a, ctx, PackLayerComponentId.TIME_BG, null, 4, null);
    }

    public static final boolean w0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.EXPORT_PACK || ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final int w1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getFrame().getIsMultiImage()) {
            return 12;
        }
        if (ctx.getDofEnabled()) {
            return -1;
        }
        TemplateStickerLayer sticker2 = ctx.getFrame().getSticker();
        return (sticker2 != null ? sticker2.getBitmap() : null) != null ? 12 : 1;
    }

    public static final boolean x0(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.EXPORT_PACK || ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public static final boolean x1(OverlayBuildContext ctx) {
        Bitmap timeBp;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TemplateTimeState time = ctx.getFrame().getTime();
        Bitmap bitmap = null;
        if (time != null && (timeBp = time.getTimeBp()) != null && !timeBp.isRecycled()) {
            bitmap = timeBp;
        }
        return bitmap != null;
    }

    public static final DepthOverlayExportTrack y0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DepthOverlayExportTrack.BACKGROUND;
    }

    public static final boolean y1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = b.$EnumSwitchMapping$0[ctx.getScene().ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return false;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    public static final int z0(OverlayBuildContext it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return -3;
    }

    public static final boolean z1(OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getScene() == OverlayScene.PREVIEW_COVER;
    }

    public final DepthOverlayExportTrack D1(OverlayBuildContext ctx, PackLayerComponentId id, DepthOverlayExportTrack fallback) {
        PackLayerAssignment assignment = ctx.getAssignment();
        if (assignment == null) {
            return fallback;
        }
        DepthOverlayExportTrack depthOverlayExportTrackC = r3e.a.c(assignment, id);
        return depthOverlayExportTrackC == null ? DepthOverlayExportTrack.PREVIEW_ONLY : depthOverlayExportTrackC;
    }

    @NotNull
    public final Pair<List<PackLayerComponentId>, List<PackLayerComponentId>> G0(@NotNull TemplateImageItem item, boolean hasSticker, boolean isMulti, boolean shadeSplitDepthOn, boolean frameSplitDepthOff, boolean hasShadePixels) {
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean dofEnabled = item.getDofEnabled();
        if (isMulti || shadeSplitDepthOn || hasShadePixels) {
            arrayList.add(PackLayerComponentId.BIZ_SHADE_BG);
        }
        if (isMulti) {
            arrayList.add(PackLayerComponentId.MULTI_SLOT);
        }
        arrayList.add(PackLayerComponentId.BIZ_BLACK_PLATE);
        arrayList.add(PackLayerComponentId.BIZ_BORDER);
        arrayList.add(PackLayerComponentId.TIME_BG);
        arrayList.add(PackLayerComponentId.TEXT);
        if (frameSplitDepthOff) {
            arrayList2.add(PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP);
        } else if (isMulti) {
            if (!dofEnabled || hasSticker) {
                arrayList.add(PackLayerComponentId.STICKER);
            }
        } else if (shadeSplitDepthOn) {
            if (hasSticker) {
                arrayList.add(PackLayerComponentId.STICKER);
            }
        } else if (hasSticker) {
            PackLayerComponentId packLayerComponentId = PackLayerComponentId.STICKER;
            if (dofEnabled) {
                arrayList2.add(packLayerComponentId);
            } else {
                arrayList.add(packLayerComponentId);
            }
        }
        if (!dofEnabled || isMulti || shadeSplitDepthOn) {
            arrayList.add(PackLayerComponentId.WIDGET_BG);
        } else {
            arrayList2.add(PackLayerComponentId.WIDGET_BG);
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    @NotNull
    public final ChromeDecision H0(@NotNull PackLayerComponentId id, @NotNull OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return X0(id).a(ctx);
    }

    @NotNull
    public final ChromeDecision I0(@NotNull TemplateTopOverlayData overlay, @NotNull OverlayBuildContext ctx) {
        PackLayerComponentId packLayerComponentId;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (overlay.getOverlayRole() == OverlayRole.WIDGET_BG) {
            packLayerComponentId = PackLayerComponentId.WIDGET_BG;
        } else {
            ajn ajnVar = ajn.a;
            packLayerComponentId = ajnVar.b(overlay) ? PackLayerComponentId.WIDGET_BOTTOM : ajnVar.d(overlay) ? PackLayerComponentId.WIDGET_TOP : PackLayerComponentId.TEXT;
        }
        return H0(packLayerComponentId, ctx);
    }

    public final boolean P0(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap border2 = item.getBorder();
        if (border2 != null && !border2.isRecycled() && border2.getWidth() > 0 && border2.getHeight() > 0) {
            return true;
        }
        String borderPath = item.getBorderPath();
        return !(borderPath == null || StringsKt.isBlank(borderPath));
    }

    public final boolean Q0(@NotNull TemplateImageItem item) {
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isVideoSlot() && ((bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask))) {
            return false;
        }
        String bgPath = item.getBgPath();
        return !(bgPath == null || StringsKt.isBlank(bgPath));
    }

    public final DepthOverlayExportTrack R1(OverlayBuildContext ctx, PackLayerComponentId id) {
        PackLayerAssignment assignment = ctx.getAssignment();
        if (assignment == null) {
            return DepthOverlayExportTrack.BACKGROUND;
        }
        r3e r3eVar = r3e.a;
        DepthOverlayExportTrack depthOverlayExportTrackC = r3eVar.c(assignment, id);
        return depthOverlayExportTrackC != null ? depthOverlayExportTrackC : r3eVar.e(assignment);
    }

    public final Rule X0(PackLayerComponentId id) {
        Rule rule = byId.get(id);
        if (rule != null) {
            return rule;
        }
        throw new IllegalStateException(("no Chrome Rule for " + id).toString());
    }

    public final boolean e1(@NotNull OverlayScene scene, boolean isMultiImage) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return scene != OverlayScene.EDIT || isMultiImage;
    }
}

package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\b&\u0018\u0000 \t2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u0019\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\"\u0010 \u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b\u0013\u0010\u001d\"\u0004\b(\u0010\u001fR\"\u0010*\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\f\u0010\u000f\"\u0004\b)\u0010\u0011R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d\"\u0004\b+\u0010\u001fR\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b$\u0010\u000f\"\u0004\b-\u0010\u0011¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/ysh;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "b", "e", "setMatchId", "matchId", CmcdData.STREAMING_FORMAT_HLS, TtmlNode.TAG_P, "widgetType", "d", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "q", "(I)V", "x", "j", "r", "y", "f", "g", "o", "w", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, "color", "n", "layerIndex", "setName", "name", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenElement.kt\ncom/heytap/facekit/manifest/element/base/ScreenElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes8.dex */
public abstract class ysh {

    /* renamed from: d, reason: from kotlin metadata */
    public int x;

    /* renamed from: e, reason: from kotlin metadata */
    public int y;

    /* renamed from: f, reason: from kotlin metadata */
    public int w;

    /* renamed from: g, reason: from kotlin metadata */
    public int h;

    /* renamed from: i, reason: from kotlin metadata */
    public int layerIndex;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String id = "";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String matchId = "";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String widgetType = "";

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String color = "";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String name = "";

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: b, reason: from getter */
    public final int getH() {
        return this.h;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: d, reason: from getter */
    public final int getLayerIndex() {
        return this.layerIndex;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMatchId() {
        return this.matchId;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: g, reason: from getter */
    public final int getW() {
        return this.w;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getWidgetType() {
        return this.widgetType;
    }

    /* renamed from: i, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* renamed from: j, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.layerIndex = layer;
        this.id = eb1.i(json, "id", "");
        this.matchId = eb1.i(json, "matchID", "");
        this.widgetType = eb1.i(json, "widget", "");
        this.x = eb1.g(json, "x", 0, 2, null);
        this.y = eb1.g(json, "y", 0, 2, null);
        this.w = eb1.g(json, "w", 0, 2, null);
        this.h = eb1.g(json, CmcdData.STREAMING_FORMAT_HLS, 0, 2, null);
        this.color = eb1.i(json, "color", "");
        this.name = eb1.i(json, "name", "");
    }

    public final void l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }

    public final void m(int i) {
        this.h = i;
    }

    public final void n(int i) {
        this.layerIndex = i;
    }

    public final void o(int i) {
        this.w = i;
    }

    public final void p(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.widgetType = str;
    }

    public final void q(int i) {
        this.x = i;
    }

    public final void r(int i) {
        this.y = i;
    }
}

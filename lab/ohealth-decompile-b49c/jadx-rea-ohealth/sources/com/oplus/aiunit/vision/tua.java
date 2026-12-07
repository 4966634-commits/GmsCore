package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.AttributeTable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001c\u0018\u0000 \u000e2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R\"\u0010'\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\"\u0010+\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0013\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/tua;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "", "o", "Ljava/lang/String;", "y", "()Ljava/lang/String;", "setSrc", "(Ljava/lang/String;)V", "src", TtmlNode.TAG_P, "I", "x", "()I", "setLineWidth", "(I)V", "lineWidth", "q", "z", "setStartColor", "startColor", "r", "w", "setEndColor", "endColor", CmcdData.STREAMING_FORMAT_SS, "v", "setBgColor", "bgColor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tua extends xx4 {

    /* renamed from: p, reason: from kotlin metadata */
    public int lineWidth;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PROGRESS;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String src = "";

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String startColor = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String endColor = "";

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String bgColor = "";

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        this.src = eb1.i(json, "src", "");
        this.lineWidth = eb1.g(json, "lineWidth", 0, 2, null);
        this.startColor = eb1.i(json, "startColor", "");
        this.endColor = eb1.i(json, "endColor", "");
        this.bgColor = eb1.i(json, "bgColor", "");
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getEndColor() {
        return this.endColor;
    }

    /* renamed from: x, reason: from getter */
    public final int getLineWidth() {
        return this.lineWidth;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String getStartColor() {
        return this.startColor;
    }
}

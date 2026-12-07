package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.AttributeTable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 \u000e2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/ea3;", "Lcom/oplus/aiunit/vision/xx4;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "json", "", "layer", "", "k", "(Lkotlinx/serialization/json/JsonObject;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", "n", "Lcom/heytap/facekit/converter/type/AttributeTable;", "t", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "o", "I", "v", "()I", "setCenterX", "(I)V", "centerX", TtmlNode.TAG_P, "w", "setCenterY", "centerY", "", "q", "Ljava/lang/String;", "x", "()Ljava/lang/String;", "setHourSrc", "(Ljava/lang/String;)V", "hourSrc", "r", "y", "setMinuteSrc", "minuteSrc", CmcdData.STREAMING_FORMAT_SS, "z", "setSecondSrc", "secondSrc", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ea3 extends xx4 {

    /* renamed from: o, reason: from kotlin metadata */
    public int centerX;

    /* renamed from: p, reason: from kotlin metadata */
    public int centerY;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String hourSrc = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String minuteSrc = "";

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String secondSrc = "";

    @Override // com.oplus.aiunit.vision.xx4, com.oplus.aiunit.vision.ysh
    public void k(@NotNull JsonObject json, int layer) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.k(json, layer);
        this.centerX = eb1.g(json, "center_x", 0, 2, null);
        this.centerY = eb1.g(json, "center_y", 0, 2, null);
        this.hourSrc = eb1.i(json, "hourSrc", "");
        this.minuteSrc = eb1.i(json, "minuteSrc", "");
        this.secondSrc = eb1.i(json, "secondSrc", "");
    }

    @Override // com.oplus.aiunit.vision.xx4
    @NotNull
    /* renamed from: t, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }

    /* renamed from: v, reason: from getter */
    public final int getCenterX() {
        return this.centerX;
    }

    /* renamed from: w, reason: from getter */
    public final int getCenterY() {
        return this.centerY;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final String getHourSrc() {
        return this.hourSrc;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getMinuteSrc() {
        return this.minuteSrc;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String getSecondSrc() {
        return this.secondSrc;
    }
}

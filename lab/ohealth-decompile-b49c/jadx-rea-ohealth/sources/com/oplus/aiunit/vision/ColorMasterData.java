package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b3\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\u001e\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010\u001e\u001a\u0004\b\u001d\u0010\u0018¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/vf3;", "", "", "accent", "theme", "primary", "secondary", "secondaryVariant", "tertiary", "quaternary", TtmlNode.RUBY_CONTAINER, "hue", "hueSecondary", "background", "iconColorAccent", "iconColorPrimary", "iconColorSecondary", "iconColorBackground", "<init>", "(IIIIIIIIIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getAccent", "b", "getTheme", "c", "getPrimary", "d", "getSecondary", "e", "getSecondaryVariant", "f", "getTertiary", "g", "getQuaternary", CmcdData.STREAMING_FORMAT_HLS, "getContainer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getHue", "j", "getHueSecondary", "k", "getBackground", CmcdData.STREAM_TYPE_LIVE, "getIconColorAccent", CmcdData.OBJECT_TYPE_MANIFEST, "n", "getIconColorSecondary", "o", "app_release"}, k = 1, mv = {1, 4, 2})
/* renamed from: com.oplus.aiunit.vision.vf3, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class ColorMasterData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int accent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int primary;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int secondary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int secondaryVariant;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int tertiary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int quaternary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int container;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int hue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int hueSecondary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int background;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int iconColorAccent;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int iconColorPrimary;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final int iconColorSecondary;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final int iconColorBackground;

    public ColorMasterData(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.accent = i;
        this.theme = i2;
        this.primary = i3;
        this.secondary = i4;
        this.secondaryVariant = i5;
        this.tertiary = i6;
        this.quaternary = i7;
        this.container = i8;
        this.hue = i9;
        this.hueSecondary = i10;
        this.background = i11;
        this.iconColorAccent = i12;
        this.iconColorPrimary = i13;
        this.iconColorSecondary = i14;
        this.iconColorBackground = i15;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconColorBackground() {
        return this.iconColorBackground;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconColorPrimary() {
        return this.iconColorPrimary;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorMasterData)) {
            return false;
        }
        ColorMasterData colorMasterData = (ColorMasterData) other;
        return this.accent == colorMasterData.accent && this.theme == colorMasterData.theme && this.primary == colorMasterData.primary && this.secondary == colorMasterData.secondary && this.secondaryVariant == colorMasterData.secondaryVariant && this.tertiary == colorMasterData.tertiary && this.quaternary == colorMasterData.quaternary && this.container == colorMasterData.container && this.hue == colorMasterData.hue && this.hueSecondary == colorMasterData.hueSecondary && this.background == colorMasterData.background && this.iconColorAccent == colorMasterData.iconColorAccent && this.iconColorPrimary == colorMasterData.iconColorPrimary && this.iconColorSecondary == colorMasterData.iconColorSecondary && this.iconColorBackground == colorMasterData.iconColorBackground;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.accent * 31) + this.theme) * 31) + this.primary) * 31) + this.secondary) * 31) + this.secondaryVariant) * 31) + this.tertiary) * 31) + this.quaternary) * 31) + this.container) * 31) + this.hue) * 31) + this.hueSecondary) * 31) + this.background) * 31) + this.iconColorAccent) * 31) + this.iconColorPrimary) * 31) + this.iconColorSecondary) * 31) + this.iconColorBackground;
    }

    @NotNull
    public String toString() {
        return "ColorMasterData(accent=" + this.accent + ", theme=" + this.theme + ", primary=" + this.primary + ", secondary=" + this.secondary + ", secondaryVariant=" + this.secondaryVariant + ", tertiary=" + this.tertiary + ", quaternary=" + this.quaternary + ", container=" + this.container + ", hue=" + this.hue + ", hueSecondary=" + this.hueSecondary + ", background=" + this.background + ", iconColorAccent=" + this.iconColorAccent + ", iconColorPrimary=" + this.iconColorPrimary + ", iconColorSecondary=" + this.iconColorSecondary + ", iconColorBackground=" + this.iconColorBackground + ")";
    }
}

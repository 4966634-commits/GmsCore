package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;", "", "enabled", "", "color", "", "strokeWidth", "", "strokeOffset", "style", "capStyle", "<init>", "(ZIFFII)V", "getEnabled", "()Z", "getColor", "()I", "getStrokeWidth", "()F", "getStrokeOffset", "getStyle", "getCapStyle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageStrokeParamsPersist {
    public static final int $stable = 0;

    @SerializedName("capStyle")
    private final int capStyle;

    @SerializedName("color")
    private final int color;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("strokeOffset")
    private final float strokeOffset;

    @SerializedName("strokeWidth")
    private final float strokeWidth;

    @SerializedName("style")
    private final int style;

    public ImageStrokeParamsPersist() {
        this(false, 0, 0.0f, 0.0f, 0, 0, 63, null);
    }

    public static /* synthetic */ ImageStrokeParamsPersist copy$default(ImageStrokeParamsPersist imageStrokeParamsPersist, boolean z, int i, float f, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = imageStrokeParamsPersist.enabled;
        }
        if ((i4 & 2) != 0) {
            i = imageStrokeParamsPersist.color;
        }
        if ((i4 & 4) != 0) {
            f = imageStrokeParamsPersist.strokeWidth;
        }
        if ((i4 & 8) != 0) {
            f2 = imageStrokeParamsPersist.strokeOffset;
        }
        if ((i4 & 16) != 0) {
            i2 = imageStrokeParamsPersist.style;
        }
        if ((i4 & 32) != 0) {
            i3 = imageStrokeParamsPersist.capStyle;
        }
        int i5 = i2;
        int i6 = i3;
        return imageStrokeParamsPersist.copy(z, i, f, f2, i5, i6);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component2, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component3, reason: from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final float getStrokeOffset() {
        return this.strokeOffset;
    }

    /* renamed from: component5, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCapStyle() {
        return this.capStyle;
    }

    @NotNull
    public final ImageStrokeParamsPersist copy(boolean enabled, int color, float strokeWidth, float strokeOffset, int style, int capStyle) {
        return new ImageStrokeParamsPersist(enabled, color, strokeWidth, strokeOffset, style, capStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageStrokeParamsPersist)) {
            return false;
        }
        ImageStrokeParamsPersist imageStrokeParamsPersist = (ImageStrokeParamsPersist) other;
        return this.enabled == imageStrokeParamsPersist.enabled && this.color == imageStrokeParamsPersist.color && Float.compare(this.strokeWidth, imageStrokeParamsPersist.strokeWidth) == 0 && Float.compare(this.strokeOffset, imageStrokeParamsPersist.strokeOffset) == 0 && this.style == imageStrokeParamsPersist.style && this.capStyle == imageStrokeParamsPersist.capStyle;
    }

    public final int getCapStyle() {
        return this.capStyle;
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final float getStrokeOffset() {
        return this.strokeOffset;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getStyle() {
        return this.style;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.color)) * 31) + Float.hashCode(this.strokeWidth)) * 31) + Float.hashCode(this.strokeOffset)) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.capStyle);
    }

    @NotNull
    public String toString() {
        return "ImageStrokeParamsPersist(enabled=" + this.enabled + ", color=" + this.color + ", strokeWidth=" + this.strokeWidth + ", strokeOffset=" + this.strokeOffset + ", style=" + this.style + ", capStyle=" + this.capStyle + ")";
    }

    public ImageStrokeParamsPersist(boolean z, int i, float f, float f2, int i2, int i3) {
        this.enabled = z;
        this.color = i;
        this.strokeWidth = f;
        this.strokeOffset = f2;
        this.style = i2;
        this.capStyle = i3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ImageStrokeParamsPersist(boolean r2, int r3, float r4, float r5, int r6, int r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 2
            if (r9 == 0) goto La
            r3 = -1
        La:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = 1106247680(0x41f00000, float:30.0)
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = 0
        L15:
            r9 = r8 & 16
            r0 = 1
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageStrokeParamsPersist.<init>(boolean, int, float, float, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

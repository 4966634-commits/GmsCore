package com.heytap.health.watchface.business.creation.category.template.preview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u00011BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000eJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u000eJL\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u000eJ\u001a\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b-\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b.\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b/\u0010\u000e¨\u00062"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "Landroid/os/Parcelable;", "", "enabled", "", "color", "", "strokeWidth", "strokeOffset", "style", "capStyle", "<init>", "(ZIFFII)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "component3", "()F", "component4", "component5", "component6", "copy", "(ZIFFII)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "", "toString", "()Ljava/lang/String;", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "I", "getColor", UserInfo.SEX_FEMALE, "getStrokeWidth", "getStrokeOffset", "getStyle", "getCapStyle", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateStrokeParams implements Parcelable {
    public static final int $stable = 0;
    public static final int CAP_STYLE_BUTT = 0;
    public static final int CAP_STYLE_ROUND = 1;
    public static final int CAP_STYLE_SQUARE = 2;
    public static final int DEFAULT_COLOR = -1;
    public static final float DEFAULT_STROKE_WIDTH = 30.0f;
    public static final int DEFAULT_STYLE = 1;
    public static final float MAX_STROKE_WIDTH = 100.0f;
    public static final float MIN_STROKE_WIDTH = 0.0f;
    public static final int STYLE_DASHED = 2;
    public static final int STYLE_DASHED_VIDEO = 5;
    public static final int STYLE_JAGGED = 3;
    public static final int STYLE_JAGGED_VIDEO = 6;
    public static final int STYLE_SOLID = 1;
    public static final int STYLE_SOLID_VIDEO = 4;
    private final int capStyle;
    private final int color;
    private final boolean enabled;
    private final float strokeOffset;
    private final float strokeWidth;
    private final int style;

    @NotNull
    public static final Parcelable.Creator<TemplateStrokeParams> CREATOR = new b();

    @NotNull
    private static final List<Integer> STATIC_STROKE_STYLES = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3});

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<TemplateStrokeParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TemplateStrokeParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TemplateStrokeParams(parcel.readInt() != 0, parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TemplateStrokeParams[] newArray(int i) {
            return new TemplateStrokeParams[i];
        }
    }

    public TemplateStrokeParams() {
        this(false, 0, 0.0f, 0.0f, 0, 0, 63, null);
    }

    public static /* synthetic */ TemplateStrokeParams copy$default(TemplateStrokeParams templateStrokeParams, boolean z, int i, float f, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = templateStrokeParams.enabled;
        }
        if ((i4 & 2) != 0) {
            i = templateStrokeParams.color;
        }
        if ((i4 & 4) != 0) {
            f = templateStrokeParams.strokeWidth;
        }
        if ((i4 & 8) != 0) {
            f2 = templateStrokeParams.strokeOffset;
        }
        if ((i4 & 16) != 0) {
            i2 = templateStrokeParams.style;
        }
        if ((i4 & 32) != 0) {
            i3 = templateStrokeParams.capStyle;
        }
        int i5 = i2;
        int i6 = i3;
        return templateStrokeParams.copy(z, i, f, f2, i5, i6);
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
    public final TemplateStrokeParams copy(boolean enabled, int color, float strokeWidth, float strokeOffset, int style, int capStyle) {
        return new TemplateStrokeParams(enabled, color, strokeWidth, strokeOffset, style, capStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateStrokeParams)) {
            return false;
        }
        TemplateStrokeParams templateStrokeParams = (TemplateStrokeParams) other;
        return this.enabled == templateStrokeParams.enabled && this.color == templateStrokeParams.color && Float.compare(this.strokeWidth, templateStrokeParams.strokeWidth) == 0 && Float.compare(this.strokeOffset, templateStrokeParams.strokeOffset) == 0 && this.style == templateStrokeParams.style && this.capStyle == templateStrokeParams.capStyle;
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
        return "TemplateStrokeParams(enabled=" + this.enabled + ", color=" + this.color + ", strokeWidth=" + this.strokeWidth + ", strokeOffset=" + this.strokeOffset + ", style=" + this.style + ", capStyle=" + this.capStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enabled ? 1 : 0);
        dest.writeInt(this.color);
        dest.writeFloat(this.strokeWidth);
        dest.writeFloat(this.strokeOffset);
        dest.writeInt(this.style);
        dest.writeInt(this.capStyle);
    }

    public TemplateStrokeParams(boolean z, int i, float f, float f2, int i2, int i3) {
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
    public /* synthetic */ TemplateStrokeParams(boolean r2, int r3, float r4, float r5, int r6, int r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams.<init>(boolean, int, float, float, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

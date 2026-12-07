package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00014BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u000fJV\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010\u000fJ\u001a\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b0\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b1\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b2\u0010\u000f¨\u00065"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "Landroid/os/Parcelable;", "", "enabled", "dynamic", "", "color", "", "strokeWidth", "strokeOffset", "style", "capStyle", "<init>", "(ZZIFFII)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "component3", "component4", "()F", "component5", "component6", "component7", "copy", "(ZZIFFII)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "", "toString", "()Ljava/lang/String;", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "getDynamic", "I", "getColor", UserInfo.SEX_FEMALE, "getStrokeWidth", "getStrokeOffset", "getStyle", "getCapStyle", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StrokeParams implements Parcelable {
    public static final int $stable = 0;
    public static final int CAP_STYLE_BUTT = 0;
    public static final int CAP_STYLE_ROUND = 1;
    public static final int CAP_STYLE_SQUARE = 2;
    public static final int DEFAULT_COLOR = -1;
    public static final float DEFAULT_STROKE_WIDTH = 30.0f;
    public static final int DEFAULT_STYLE = 1;
    public static final int DEFAULT_VIDEO_COLOR = -1;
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
    private final boolean dynamic;
    private final boolean enabled;
    private final float strokeOffset;
    private final float strokeWidth;
    private final int style;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<StrokeParams> CREATOR = new b();

    @NotNull
    private static final List<Integer> STATIC_STROKE_STYLES = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3});

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0019R\u0014\u0010(\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010)\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u001c¨\u0006*"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams$a;", "", "<init>", "()V", "", "style", "", "b", "(I)Z", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "", "supportedStyles", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)Z", "current", Vo2MaxRecord.MeasurementMethod.OTHER, "c", "STATIC_STROKE_STYLES", "Ljava/util/List;", "()Ljava/util/List;", "DEFAULT_COLOR", "I", "", "DEFAULT_STROKE_WIDTH", UserInfo.SEX_FEMALE, "DEFAULT_VIDEO_COLOR", "STYLE_SOLID", "STYLE_DASHED", "STYLE_JAGGED", "STYLE_SOLID_VIDEO", "STYLE_DASHED_VIDEO", "STYLE_JAGGED_VIDEO", "DEFAULT_STYLE", "CAP_STYLE_BUTT", "CAP_STYLE_ROUND", "CAP_STYLE_SQUARE", "MIN_STROKE_WIDTH", "MAX_STROKE_WIDTH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Integer> a() {
            return StrokeParams.STATIC_STROKE_STYLES;
        }

        public final boolean b(int style) {
            return style == 3 || style == 6;
        }

        public final boolean c(@NotNull StrokeParams current, @NotNull StrokeParams other) {
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(other, "other");
            if (e(current, other)) {
                return (current.getColor() == other.getColor() && current.getStrokeWidth() == other.getStrokeWidth()) ? false : true;
            }
            return false;
        }

        @NotNull
        public final StrokeParams d(@NotNull StrokeParams params, @NotNull List<Integer> supportedStyles) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(supportedStyles, "supportedStyles");
            if (supportedStyles.isEmpty()) {
                return StrokeParams.copy$default(params, false, false, 0, 0.0f, 0.0f, 0, 0, 126, null);
            }
            return StrokeParams.copy$default(params, false, false, 0, RangesKt.coerceIn(params.getStrokeWidth(), 0.0f, 100.0f), 0.0f, supportedStyles.contains(Integer.valueOf(params.getStyle())) ? params.getStyle() : ((Number) CollectionsKt.first((List) supportedStyles)).intValue(), 0, 87, null);
        }

        public final boolean e(@NotNull StrokeParams a, @NotNull StrokeParams b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return a.getEnabled() == b.getEnabled() && a.getStyle() == b.getStyle() && a.getStrokeOffset() == b.getStrokeOffset() && a.getCapStyle() == b.getCapStyle() && a.getDynamic() == b.getDynamic();
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<StrokeParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StrokeParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
            return new StrokeParams(z2, parcel.readInt() == 0 ? z : true, parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final StrokeParams[] newArray(int i) {
            return new StrokeParams[i];
        }
    }

    public StrokeParams() {
        this(false, false, 0, 0.0f, 0.0f, 0, 0, 127, null);
    }

    public static /* synthetic */ StrokeParams copy$default(StrokeParams strokeParams, boolean z, boolean z2, int i, float f, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = strokeParams.enabled;
        }
        if ((i4 & 2) != 0) {
            z2 = strokeParams.dynamic;
        }
        if ((i4 & 4) != 0) {
            i = strokeParams.color;
        }
        if ((i4 & 8) != 0) {
            f = strokeParams.strokeWidth;
        }
        if ((i4 & 16) != 0) {
            f2 = strokeParams.strokeOffset;
        }
        if ((i4 & 32) != 0) {
            i2 = strokeParams.style;
        }
        if ((i4 & 64) != 0) {
            i3 = strokeParams.capStyle;
        }
        int i5 = i2;
        int i6 = i3;
        float f3 = f2;
        int i7 = i;
        return strokeParams.copy(z, z2, i7, f, f3, i5, i6);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDynamic() {
        return this.dynamic;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    /* renamed from: component5, reason: from getter */
    public final float getStrokeOffset() {
        return this.strokeOffset;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCapStyle() {
        return this.capStyle;
    }

    @NotNull
    public final StrokeParams copy(boolean enabled, boolean dynamic, int color, float strokeWidth, float strokeOffset, int style, int capStyle) {
        return new StrokeParams(enabled, dynamic, color, strokeWidth, strokeOffset, style, capStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeParams)) {
            return false;
        }
        StrokeParams strokeParams = (StrokeParams) other;
        return this.enabled == strokeParams.enabled && this.dynamic == strokeParams.dynamic && this.color == strokeParams.color && Float.compare(this.strokeWidth, strokeParams.strokeWidth) == 0 && Float.compare(this.strokeOffset, strokeParams.strokeOffset) == 0 && this.style == strokeParams.style && this.capStyle == strokeParams.capStyle;
    }

    public final int getCapStyle() {
        return this.capStyle;
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean getDynamic() {
        return this.dynamic;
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
        return (((((((((((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.dynamic)) * 31) + Integer.hashCode(this.color)) * 31) + Float.hashCode(this.strokeWidth)) * 31) + Float.hashCode(this.strokeOffset)) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.capStyle);
    }

    @NotNull
    public String toString() {
        return "StrokeParams(enabled=" + this.enabled + ", dynamic=" + this.dynamic + ", color=" + this.color + ", strokeWidth=" + this.strokeWidth + ", strokeOffset=" + this.strokeOffset + ", style=" + this.style + ", capStyle=" + this.capStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enabled ? 1 : 0);
        dest.writeInt(this.dynamic ? 1 : 0);
        dest.writeInt(this.color);
        dest.writeFloat(this.strokeWidth);
        dest.writeFloat(this.strokeOffset);
        dest.writeInt(this.style);
        dest.writeInt(this.capStyle);
    }

    public StrokeParams(boolean z, boolean z2, int i, float f, float f2, int i2, int i3) {
        this.enabled = z;
        this.dynamic = z2;
        this.color = i;
        this.strokeWidth = f;
        this.strokeOffset = f2;
        this.style = i2;
        this.capStyle = i3;
    }

    public /* synthetic */ StrokeParams(boolean z, boolean z2, int i, float f, float f2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? false : z2, (i4 & 4) != 0 ? -1 : i, (i4 & 8) != 0 ? 30.0f : f, (i4 & 16) != 0 ? 0.0f : f2, (i4 & 32) != 0 ? 1 : i2, (i4 & 64) != 0 ? 1 : i3);
    }
}

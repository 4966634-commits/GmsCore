package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_manager_base.ScreenType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0015\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/vc7;", "", "Lcom/heytap/health/device_manager_base/ScreenType;", "screenType", "", "widthPixel", "heightPixel", "screenRadius", "", "h5DeviceType", "<init>", "(Lcom/heytap/health/device_manager_base/ScreenType;SSSLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/device_manager_base/ScreenType;", "d", "()Lcom/heytap/health/device_manager_base/ScreenType;", "b", "S", "e", "()S", "c", "Ljava/lang/String;", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vc7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExtraInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ScreenType screenType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final short widthPixel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final short heightPixel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final short screenRadius;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String h5DeviceType;

    public ExtraInfo(@NotNull ScreenType screenType, short s, short s2, short s3, @NotNull String h5DeviceType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(h5DeviceType, "h5DeviceType");
        this.screenType = screenType;
        this.widthPixel = s;
        this.heightPixel = s2;
        this.screenRadius = s3;
        this.h5DeviceType = h5DeviceType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getH5DeviceType() {
        return this.h5DeviceType;
    }

    /* renamed from: b, reason: from getter */
    public final short getHeightPixel() {
        return this.heightPixel;
    }

    /* renamed from: c, reason: from getter */
    public final short getScreenRadius() {
        return this.screenRadius;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ScreenType getScreenType() {
        return this.screenType;
    }

    /* renamed from: e, reason: from getter */
    public final short getWidthPixel() {
        return this.widthPixel;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraInfo)) {
            return false;
        }
        ExtraInfo extraInfo = (ExtraInfo) other;
        return this.screenType == extraInfo.screenType && this.widthPixel == extraInfo.widthPixel && this.heightPixel == extraInfo.heightPixel && this.screenRadius == extraInfo.screenRadius && Intrinsics.areEqual(this.h5DeviceType, extraInfo.h5DeviceType);
    }

    public int hashCode() {
        return (((((((this.screenType.hashCode() * 31) + Short.hashCode(this.widthPixel)) * 31) + Short.hashCode(this.heightPixel)) * 31) + Short.hashCode(this.screenRadius)) * 31) + this.h5DeviceType.hashCode();
    }

    @NotNull
    public String toString() {
        ScreenType screenType = this.screenType;
        short s = this.widthPixel;
        short s2 = this.heightPixel;
        short s3 = this.screenRadius;
        return "ExtraInfo(screenType=" + screenType + ", widthPixel=" + ((int) s) + ", heightPixel=" + ((int) s2) + ", screenRadius=" + ((int) s3) + ", h5DeviceType=" + this.h5DeviceType + ")";
    }

    public /* synthetic */ ExtraInfo(ScreenType screenType, short s, short s2, short s3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenType, s, s2, s3, (i & 16) != 0 ? "" : str);
    }
}

package com.heytap.sports.cast.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.international.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0012B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/cast/data/a;", "", "", "deviceModel", "otaVersion", "", BuildConfig.FLAVOR_region, "", "hrZonesVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDeviceModel", "b", "getOtaVersion", "c", "Z", "getOverseas", "()Z", "d", "I", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.data.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class HrCopyContext {

    @NotNull
    public static final HrCopyContext f = new HrCopyContext(null, null, false, 0, 15, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceModel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String otaVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean overseas;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int hrZonesVersion;

    public HrCopyContext() {
        this(null, null, false, 0, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getHrZonesVersion() {
        return this.hrZonesVersion;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HrCopyContext)) {
            return false;
        }
        HrCopyContext hrCopyContext = (HrCopyContext) other;
        return Intrinsics.areEqual(this.deviceModel, hrCopyContext.deviceModel) && Intrinsics.areEqual(this.otaVersion, hrCopyContext.otaVersion) && this.overseas == hrCopyContext.overseas && this.hrZonesVersion == hrCopyContext.hrZonesVersion;
    }

    public int hashCode() {
        return (((((this.deviceModel.hashCode() * 31) + this.otaVersion.hashCode()) * 31) + Boolean.hashCode(this.overseas)) * 31) + Integer.hashCode(this.hrZonesVersion);
    }

    @NotNull
    public String toString() {
        return "HrCopyContext(deviceModel=" + this.deviceModel + ", otaVersion=" + this.otaVersion + ", overseas=" + this.overseas + ", hrZonesVersion=" + this.hrZonesVersion + ")";
    }

    public HrCopyContext(@NotNull String deviceModel, @NotNull String otaVersion, boolean z, int i) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        this.deviceModel = deviceModel;
        this.otaVersion = otaVersion;
        this.overseas = z;
        this.hrZonesVersion = i;
    }

    public /* synthetic */ HrCopyContext(String str, String str2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? 0 : i);
    }
}

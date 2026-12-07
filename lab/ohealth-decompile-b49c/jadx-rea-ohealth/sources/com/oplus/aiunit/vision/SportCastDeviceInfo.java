package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/p0k;", "", "", "name", "model", "sku", "softwareVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "getModel", "c", "getSku", "d", "getSoftwareVersion", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastDeviceInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String model;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sku;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String softwareVersion;

    public SportCastDeviceInfo(@NotNull String name, @NotNull String model, @NotNull String sku, @NotNull String softwareVersion) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
        this.name = name;
        this.model = model;
        this.sku = sku;
        this.softwareVersion = softwareVersion;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastDeviceInfo)) {
            return false;
        }
        SportCastDeviceInfo sportCastDeviceInfo = (SportCastDeviceInfo) other;
        return Intrinsics.areEqual(this.name, sportCastDeviceInfo.name) && Intrinsics.areEqual(this.model, sportCastDeviceInfo.model) && Intrinsics.areEqual(this.sku, sportCastDeviceInfo.sku) && Intrinsics.areEqual(this.softwareVersion, sportCastDeviceInfo.softwareVersion);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.model.hashCode()) * 31) + this.sku.hashCode()) * 31) + this.softwareVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastDeviceInfo(name=" + this.name + ", model=" + this.model + ", sku=" + this.sku + ", softwareVersion=" + this.softwareVersion + ")";
    }
}

package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/m0k;", "", "", "transportId", "nodeId", "Lcom/oplus/aiunit/vision/p0k;", "info", "", "", "capabilities", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/p0k;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTransportId", "b", "getNodeId", "c", "Lcom/oplus/aiunit/vision/p0k;", "()Lcom/oplus/aiunit/vision/p0k;", "d", "Ljava/util/Set;", "()Ljava/util/Set;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.m0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastDeviceCapabilitySnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String transportId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nodeId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastDeviceInfo info;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<Integer> capabilities;

    public SportCastDeviceCapabilitySnapshot(@NotNull String transportId, @NotNull String nodeId, @NotNull SportCastDeviceInfo info, @NotNull Set<Integer> capabilities) {
        Intrinsics.checkNotNullParameter(transportId, "transportId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.transportId = transportId;
        this.nodeId = nodeId;
        this.info = info;
        this.capabilities = capabilities;
    }

    @NotNull
    public final Set<Integer> a() {
        return this.capabilities;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SportCastDeviceInfo getInfo() {
        return this.info;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastDeviceCapabilitySnapshot)) {
            return false;
        }
        SportCastDeviceCapabilitySnapshot sportCastDeviceCapabilitySnapshot = (SportCastDeviceCapabilitySnapshot) other;
        return Intrinsics.areEqual(this.transportId, sportCastDeviceCapabilitySnapshot.transportId) && Intrinsics.areEqual(this.nodeId, sportCastDeviceCapabilitySnapshot.nodeId) && Intrinsics.areEqual(this.info, sportCastDeviceCapabilitySnapshot.info) && Intrinsics.areEqual(this.capabilities, sportCastDeviceCapabilitySnapshot.capabilities);
    }

    public int hashCode() {
        return (((((this.transportId.hashCode() * 31) + this.nodeId.hashCode()) * 31) + this.info.hashCode()) * 31) + this.capabilities.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastDeviceCapabilitySnapshot(transportId=" + this.transportId + ", nodeId=" + this.nodeId + ", info=" + this.info + ", capabilities=" + this.capabilities + ")";
    }
}

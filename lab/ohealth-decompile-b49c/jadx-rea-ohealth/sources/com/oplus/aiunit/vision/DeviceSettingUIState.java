package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/w36;", "PB", "", "", "connected", "data", "<init>", "(ZLjava/lang/Object;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/lang/Object;)Lcom/oplus/aiunit/vision/w36;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.w36, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class DeviceSettingUIState<PB> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean connected;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final PB data;

    public DeviceSettingUIState(boolean z, @Nullable PB pb) {
        this.connected = z;
        this.data = pb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceSettingUIState b(DeviceSettingUIState deviceSettingUIState, boolean z, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = deviceSettingUIState.connected;
        }
        if ((i & 2) != 0) {
            obj = deviceSettingUIState.data;
        }
        return deviceSettingUIState.a(z, obj);
    }

    @NotNull
    public final DeviceSettingUIState<PB> a(boolean connected, @Nullable PB data) {
        return new DeviceSettingUIState<>(connected, data);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    @Nullable
    public final PB d() {
        return this.data;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceSettingUIState)) {
            return false;
        }
        DeviceSettingUIState deviceSettingUIState = (DeviceSettingUIState) other;
        return this.connected == deviceSettingUIState.connected && Intrinsics.areEqual(this.data, deviceSettingUIState.data);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.connected) * 31;
        PB pb = this.data;
        return iHashCode + (pb == null ? 0 : pb.hashCode());
    }

    @NotNull
    public String toString() {
        return "DeviceSettingUIState(connected=" + this.connected + ", data=" + this.data + ")";
    }
}

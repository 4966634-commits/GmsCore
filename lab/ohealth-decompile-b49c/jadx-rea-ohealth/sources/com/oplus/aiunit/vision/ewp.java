package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ewp;", "", "Lcom/oplus/aiunit/vision/my5;", "deviceListChangeListener", "<init>", "(Lcom/oplus/aiunit/vision/my5;)V", "", "deviceListSize", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/oplus/aiunit/vision/my5;", "b", "()Lcom/oplus/aiunit/vision/my5;", "I", "currDeviceListSize", "", "c", "Ljava/lang/String;", "TAG", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ewp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final my5 deviceListChangeListener;

    /* renamed from: b, reason: from kotlin metadata */
    public int currDeviceListSize;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    public ewp(@NotNull my5 deviceListChangeListener) {
        Intrinsics.checkNotNullParameter(deviceListChangeListener, "deviceListChangeListener");
        this.deviceListChangeListener = deviceListChangeListener;
        this.currDeviceListSize = -1;
        this.TAG = "WrapperDeviceListChangeListener";
    }

    public final void a(int deviceListSize) {
        gp4.d(this.TAG, "deviceListChange currDeviceListSize:" + this.currDeviceListSize + " deviceListSize:" + deviceListSize + " listener:" + this.deviceListChangeListener);
        if (deviceListSize != this.currDeviceListSize) {
            this.currDeviceListSize = deviceListSize;
            this.deviceListChangeListener.b(deviceListSize);
        }
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final my5 getDeviceListChangeListener() {
        return this.deviceListChangeListener;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(ewp.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.listener.WrapperDeviceListChangeListener");
        return Intrinsics.areEqual(this.deviceListChangeListener, ((ewp) other).deviceListChangeListener);
    }

    public int hashCode() {
        return this.deviceListChangeListener.hashCode();
    }
}

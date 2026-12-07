package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/s4l;", "Lcom/oplus/aiunit/vision/yd1;", "", "deviceMac", "deviceModel", ServiceNodeBundleKeys.DEVICE_NAME, "", "isTransfer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "c", "()Ljava/lang/String;", "Ljava/lang/Class;", "Lcom/heytap/health/base/BaseOobeActivity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Class;", "Landroid/content/Intent;", "intent", "", "b", "(Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "n", "Z", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class s4l extends yd1 {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String deviceName;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean isTransfer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4l(@NotNull String deviceMac, @NotNull String deviceModel, @NotNull String deviceName, boolean z) {
        super(deviceMac, deviceModel);
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.deviceName = deviceName;
        this.isTransfer = z;
    }

    @Override // com.oplus.aiunit.vision.yd1
    @NotNull
    public Class<? extends BaseOobeActivity> a() {
        return DevicePairActivity.class;
    }

    @Override // com.oplus.aiunit.vision.yd1
    public void b(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.b(intent);
        intent.putExtra("device_address", getDeviceMac());
        intent.putExtra("device_model", getDeviceModel());
        intent.putExtra("device_pair_devicename", this.deviceName);
        intent.putExtra("device_pair_transfer", this.isTransfer);
    }

    @Override // com.oplus.aiunit.vision.yd1
    @NotNull
    public String c() {
        return "PairSetup";
    }
}

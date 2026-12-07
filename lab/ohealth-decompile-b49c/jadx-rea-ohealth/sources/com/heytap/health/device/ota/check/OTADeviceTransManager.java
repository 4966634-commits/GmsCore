package com.heytap.health.device.ota.check;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.device.ota.task.OTATask;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$DownloadProgress;
import heytap.health.device.protocol.ota.OTAProto$QueryResult;
import heytap.health.device.protocol.ota.OTAProto$RequestTransfer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/device/ota/check/OTADeviceTransManager;", "", "<init>", "()V", "", "f", "()Z", "", "nodeId", "Lheytap/health/device/protocol/ota/OTAProto$RequestTransfer;", Constants.EXTRA_PARAMS, "", "j", "(Ljava/lang/String;Lheytap/health/device/protocol/ota/OTAProto$RequestTransfer;)V", "", "code", "percent", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;II)V", "isSuccess", "e", "(Z)V", "g", "(Ljava/lang/String;I)V", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "mDtScope", "Lcom/heytap/health/device/ota/task/OTATask;", "c", "Lcom/heytap/health/device/ota/task/OTATask;", "mTask", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTADeviceTransManager {

    @NotNull
    public static final OTADeviceTransManager a = new OTADeviceTransManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope mDtScope = CoroutineScopeKt.CoroutineScope(fw8.a.b("OTA_DT"));

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static OTATask mTask;

    public static /* synthetic */ void i(OTADeviceTransManager oTADeviceTransManager, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        oTADeviceTransManager.h(str, i, i2);
    }

    public final void e(boolean isSuccess) {
        f2b.o("OTADeviceTransManager", "finish: " + isSuccess);
        mTask = null;
    }

    public final boolean f() {
        OTATask oTATask = mTask;
        if (oTATask == null) {
            return false;
        }
        return oTATask.isDownloading() || oTATask.isSending();
    }

    public final void g(String nodeId, int code) {
        lo4.devicePrimary.messageApi.a(nodeId, new MessageEvent(27, 18, OTAProto$QueryResult.newBuilder().setResultCode(code).build().toByteArray()));
    }

    public final void h(@NotNull String nodeId, int code, int percent) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        lo4.devicePrimary.messageApi.a(nodeId, new MessageEvent(27, 19, OTAProto$DownloadProgress.newBuilder().setStatusCode(code).setPercent(percent).build().toByteArray()));
    }

    public final void j(@NotNull String nodeId, @NotNull OTAProto$RequestTransfer params) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(params, "params");
        BuildersKt__Builders_commonKt.launch$default(mDtScope, null, null, new OTADeviceTransManager$start$1(params, nodeId, null), 3, null);
    }
}

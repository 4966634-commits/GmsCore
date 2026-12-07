package com.heytap.device.data.sporthealth.receive;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/AGPSTransferTask;", "", "", "fileType", "pbFileType", "", "deviceId", "Lkotlin/Function0;", "", "completeHandler", "<init>", "(IILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "e", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "Ljava/lang/String;", "d", "Lkotlin/jvm/functions/Function0;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AGPSTransferTask {

    /* renamed from: a, reason: from kotlin metadata */
    public final int fileType;

    /* renamed from: b, reason: from kotlin metadata */
    public final int pbFileType;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String deviceId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> completeHandler;

    public AGPSTransferTask(int i, int i2, @NotNull String deviceId, @NotNull Function0<Unit> completeHandler) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(completeHandler, "completeHandler");
        this.fileType = i;
        this.pbFileType = i2;
        this.deviceId = deviceId;
        this.completeHandler = completeHandler;
    }

    public final void e() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AGPSTransferTask$run$1(this, null), 3, null);
    }
}

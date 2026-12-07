package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/p5d;", "Lcom/oplus/aiunit/vision/s13;", "<init>", "()V", "", XmlReader.VALUE_ENABLE, "", "time", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZJ)V", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", "b", "()Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", "", "Ljava/lang/String;", "TAG", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", NotificationCompat.CATEGORY_SERVICE, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class p5d implements s13 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OS15CentralManager";

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ConnectionService service;

    @Override // com.oplus.aiunit.vision.s13
    public void a(boolean enable, long time) {
        ConnectionService connectionServiceB = b();
        if (connectionServiceB != null) {
            connectionServiceB.enableDiscoverability(DeviceType.SMART_WATCH, enable, time);
            connectionServiceB.enableDiscoverability(DeviceType.BRACELET, enable, time);
            connectionServiceB.enableDiscoverability(DeviceType.APPLE_WATCH, enable, time);
        }
    }

    public final ConnectionService b() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (this.service == null) {
                this.service = ConnectionService.INSTANCE.create();
            }
            objM4889constructorimpl = Result.m4889constructorimpl(this.service);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "getCentralManager error:" + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (ConnectionService) objM4889constructorimpl;
    }
}

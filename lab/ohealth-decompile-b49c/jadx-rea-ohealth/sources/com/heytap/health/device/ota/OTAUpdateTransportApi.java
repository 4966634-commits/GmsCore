package com.heytap.health.device.ota;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.IOTASyncTransport;
import com.heytap.health.device.ota.OTAUpdateTransportApi;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.vo9;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u001b\u0010\u0011\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/device/ota/OTAUpdateTransportApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/device/ota/IOTASyncTransport;", "<init>", "()V", "Lcom/heytap/health/device/ota/IOTASyncTransport$Stub;", "f", "()Lcom/heytap/health/device/ota/IOTASyncTransport$Stub;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "mBinder", "j", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTAUpdateTransportApi implements vo9<IOTASyncTransport> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j8d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OTAUpdateTransportApi.h();
        }
    });

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/heytap/health/device/ota/OTAUpdateTransportApi$a;", "", "<init>", "()V", "Lcom/heytap/health/device/ota/IOTASyncTransport;", "b", "()Lcom/heytap/health/device/ota/IOTASyncTransport;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "versionInfo", "Lcom/heytap/health/device/ota/IOTAUpdateCallback;", "callback", "", "isSilence", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/device/ota/bean/OTAVersion;Lcom/heytap/health/device/ota/IOTAUpdateCallback;Z)V", "", "otaVersion", "g", "(Ljava/lang/String;Lcom/heytap/health/device/ota/IOTAUpdateCallback;)Z", "btMac", "autoDownload", "Lcom/heytap/health/device/ota/IOTADownloadListener;", "listener", "j", "(Ljava/lang/String;Lcom/heytap/health/device/ota/bean/OTAVersion;ZLcom/heytap/health/device/ota/IOTADownloadListener;)V", CmcdData.STREAMING_FORMAT_HLS, "d", "()Z", "e", "message", "f", "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.ota.OTAUpdateTransportApi$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final IOTASyncTransport c(IBinder iBinder) {
            return IOTASyncTransport.Stub.asInterface(iBinder);
        }

        @JvmStatic
        @Nullable
        public final IOTASyncTransport b() {
            return (IOTASyncTransport) ClientManager.getInstance().getBuildService("api_provider_ota_transport", new ClientManager.a() { // from class: com.oplus.aiunit.vision.k8d
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return OTAUpdateTransportApi.Companion.c(iBinder);
                }
            });
        }

        @JvmStatic
        public final boolean d() {
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    return iOTASyncTransportB.isDownloadingOrTransferring();
                }
                return false;
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "isDownloadingOrTransferring " + e.getMessage());
                return false;
            }
        }

        @JvmStatic
        public final void e() {
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    iOTASyncTransportB.onClear();
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "onClear " + e.getMessage());
            }
        }

        @JvmStatic
        public final void f(@Nullable String message) {
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    if (message == null) {
                        message = "";
                    }
                    iOTASyncTransportB.onFail(message);
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "onFail " + e.getMessage());
            }
        }

        @JvmStatic
        public final boolean g(@Nullable String otaVersion, @Nullable IOTAUpdateCallback callback) {
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    return iOTASyncTransportB.registerCallback(otaVersion, callback);
                }
                return false;
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "registerCallback " + e.getMessage());
                return false;
            }
        }

        @JvmStatic
        public final void h(@NotNull String btMac, @NotNull OTAVersion versionInfo, boolean autoDownload, @NotNull IOTADownloadListener listener) {
            Intrinsics.checkNotNullParameter(btMac, "btMac");
            Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
            Intrinsics.checkNotNullParameter(listener, "listener");
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    iOTASyncTransportB.removeOTADownloadListener(btMac, versionInfo, autoDownload, listener);
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "removeOTADownloadListener " + e.getMessage());
            }
        }

        @JvmStatic
        public final void i(@Nullable OTAVersion versionInfo, @Nullable IOTAUpdateCallback callback, boolean isSilence) {
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    iOTASyncTransportB.requestOTAUpdate(versionInfo, callback, isSilence);
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "onActionTimeChanged " + e.getMessage());
            }
        }

        @JvmStatic
        public final void j(@NotNull String btMac, @NotNull OTAVersion versionInfo, boolean autoDownload, @Nullable IOTADownloadListener listener) {
            Intrinsics.checkNotNullParameter(btMac, "btMac");
            Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
            try {
                IOTASyncTransport iOTASyncTransportB = b();
                if (iOTASyncTransportB != null) {
                    iOTASyncTransportB.startOTADownload(btMac, versionInfo, autoDownload, listener);
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateTransportApi", "startOTADownload " + e.getMessage());
            }
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean g() {
        return INSTANCE.d();
    }

    public static final OTAUpdateTransportApi$mBinder$2$1 h() {
        return new OTAUpdateTransportApi$mBinder$2$1();
    }

    @JvmStatic
    public static final void i() {
        INSTANCE.e();
    }

    @JvmStatic
    public static final void j(@Nullable String str) {
        INSTANCE.f(str);
    }

    @JvmStatic
    public static final boolean k(@Nullable String str, @Nullable IOTAUpdateCallback iOTAUpdateCallback) {
        return INSTANCE.g(str, iOTAUpdateCallback);
    }

    @JvmStatic
    public static final void l(@NotNull String str, @NotNull OTAVersion oTAVersion, boolean z, @NotNull IOTADownloadListener iOTADownloadListener) {
        INSTANCE.h(str, oTAVersion, z, iOTADownloadListener);
    }

    @JvmStatic
    public static final void m(@Nullable OTAVersion oTAVersion, @Nullable IOTAUpdateCallback iOTAUpdateCallback, boolean z) {
        INSTANCE.i(oTAVersion, iOTAUpdateCallback, z);
    }

    @JvmStatic
    public static final void n(@NotNull String str, @NotNull OTAVersion oTAVersion, boolean z, @Nullable IOTADownloadListener iOTADownloadListener) {
        INSTANCE.j(str, oTAVersion, z, iOTADownloadListener);
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final IOTASyncTransport.Stub e() {
        return (IOTASyncTransport.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public IOTASyncTransport.Stub c() {
        return e();
    }
}

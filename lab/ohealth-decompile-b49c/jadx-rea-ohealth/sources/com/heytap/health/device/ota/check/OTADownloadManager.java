package com.heytap.health.device.ota.check;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device.ota.IOTADownloadListener;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTADownloadManager;
import com.heytap.health.device.ota.download.OTAFileDownloader;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.e7d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.v6d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 92\u00020\u0001:\u0001#B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0015J9\u0010 \u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010/\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/heytap/health/device/ota/check/OTADownloadManager;", "", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "mDeviceInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "mOtaVersion", "", "mAutoDownload", "<init>", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;Z)V", "Lcom/heytap/health/device/ota/IOTADownloadListener;", "listener", "", "v", "(Lcom/heytap/health/device/ota/IOTADownloadListener;)V", "t", "", "progress", "r", "(F)V", "n", "()V", "", "message", TtmlNode.TAG_P, "(Ljava/lang/String;)V", "u", "tag", "Landroid/os/RemoteCallbackList;", "listeners", "Lkotlin/Function1;", "callback", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Landroid/os/RemoteCallbackList;Lkotlin/jvm/functions/Function1;)V", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "b", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "c", "Z", "d", "Ljava/lang/String;", "mMac", "e", "mDownloadUrl", "f", "mDownloadFileName", "g", "mDownloading", CmcdData.STREAMING_FORMAT_HLS, "Landroid/os/RemoteCallbackList;", "mListeners", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "mCount", "j", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTADownloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTADownloadManager.kt\ncom/heytap/health/device/ota/check/OTADownloadManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1869#2,2:160\n*S KotlinDebug\n*F\n+ 1 OTADownloadManager.kt\ncom/heytap/health/device/ota/check/OTADownloadManager\n*L\n120#1:160,2\n*E\n"})
/* loaded from: classes10.dex */
public final class OTADownloadManager {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final HashMap<String, OTADownloadManager> k = new HashMap<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DMProto$ConnectDeviceInfo mDeviceInfo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OTAVersion mOtaVersion;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean mAutoDownload;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String mMac;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String mDownloadUrl;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String mDownloadFileName;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile boolean mDownloading;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<IOTADownloadListener> mListeners;

    /* renamed from: i, reason: from kotlin metadata */
    public int mCount;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR4\u0010\u0012\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n0\u0010j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/device/ota/check/OTADownloadManager$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "autoDownload", "Lcom/heytap/health/device/ota/check/OTADownloadManager;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;Z)Lcom/heytap/health/device/ota/check/OTADownloadManager;", "", "TAG", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sManagerPool", "Ljava/util/HashMap;", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.ota.check.OTADownloadManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final synchronized OTADownloadManager a(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersion otaVersion, boolean autoDownload) {
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
            String strValueOf = String.valueOf(Objects.hash(deviceInfo.getDeviceBtMac(), otaVersion.firmwareUrl));
            if (!OTADownloadManager.k.containsKey(strValueOf)) {
                OTADownloadManager oTADownloadManager = new OTADownloadManager(deviceInfo, otaVersion, autoDownload, null);
                OTADownloadManager.k.put(strValueOf, oTADownloadManager);
                return oTADownloadManager;
            }
            Object obj = OTADownloadManager.k.get(strValueOf);
            Intrinsics.checkNotNull(obj);
            return (OTADownloadManager) obj;
        }

        public Companion() {
        }
    }

    public /* synthetic */ OTADownloadManager(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, OTAVersion oTAVersion, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(dMProto$ConnectDeviceInfo, oTAVersion, z);
    }

    public static final Unit o(IOTADownloadListener listener) throws RemoteException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onComplete();
        return Unit.INSTANCE;
    }

    public static final Unit q(String str, IOTADownloadListener listener) throws RemoteException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onError(str);
        return Unit.INSTANCE;
    }

    public static final Unit s(float f, IOTADownloadListener listener) throws RemoteException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onProgress(f);
        return Unit.INSTANCE;
    }

    public final void l() {
        this.mListeners.kill();
        synchronized (OTADownloadManager.class) {
            k.remove(String.valueOf(Objects.hash(this.mMac, this.mDownloadUrl)));
        }
    }

    public final void m(String tag, RemoteCallbackList<IOTADownloadListener> listeners, Function1<? super IOTADownloadListener, Unit> callback) {
        try {
            try {
                int iBeginBroadcast = listeners.beginBroadcast();
                ArrayList arrayList = new ArrayList();
                f2b.c("OTADownloadManager", tag + " listener count " + iBeginBroadcast);
                for (int i = 0; i < iBeginBroadcast; i++) {
                    IOTADownloadListener iOTADownloadListener = (IOTADownloadListener) listeners.getBroadcastItem(i);
                    try {
                        Intrinsics.checkNotNull(iOTADownloadListener);
                        callback.invoke(iOTADownloadListener);
                        Unit unit = Unit.INSTANCE;
                    } catch (Exception e) {
                        f2b.g("OTADownloadManager", tag + " callback error: " + e.getMessage());
                        Intrinsics.checkNotNull(iOTADownloadListener);
                        arrayList.add(iOTADownloadListener);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    listeners.unregister((IOTADownloadListener) it.next());
                }
            } catch (Exception e2) {
                f2b.g("OTADownloadManager", tag + " beginBroadcast failed: " + e2.getMessage());
            }
        } finally {
            listeners.finishBroadcast();
        }
    }

    public final void n() {
        m("onComplete", this.mListeners, new Function1() { // from class: com.oplus.aiunit.vision.x6d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OTADownloadManager.o((IOTADownloadListener) obj);
            }
        });
    }

    public final void p(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        m("onError", this.mListeners, new Function1() { // from class: com.oplus.aiunit.vision.w6d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OTADownloadManager.q(message, (IOTADownloadListener) obj);
            }
        });
    }

    public final void r(final float progress) {
        m("onProgress", this.mListeners, new Function1() { // from class: com.oplus.aiunit.vision.y6d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OTADownloadManager.s(progress, (IOTADownloadListener) obj);
            }
        });
    }

    public final void t(@Nullable IOTADownloadListener listener) {
        if (listener != null) {
            this.mListeners.unregister(listener);
        }
    }

    public final void u() {
        if (this.mDownloading) {
            f2b.c("OTADownloadManager", "downloading, return");
            return;
        }
        this.mDownloading = true;
        String str = this.mDownloadUrl;
        String str2 = this.mDownloadFileName;
        String md5 = this.mOtaVersion.md5;
        Intrinsics.checkNotNullExpressionValue(md5, "md5");
        OTAFileDownloader.f(str, str2, md5, new IOTADownloadListener.Default() { // from class: com.heytap.health.device.ota.check.OTADownloadManager$startDownload$2
            @Override // com.heytap.health.device.ota.IOTADownloadListener.Default, com.heytap.health.device.ota.IOTADownloadListener
            public void onComplete() {
                f2b.c("OTADownloadManager", "download ota file success");
                if (v6d.a.a(this.this$0.mDownloadUrl)) {
                    this.this$0.n();
                    e7d.d(this.this$0.mDeviceInfo, this.this$0.mOtaVersion);
                } else {
                    this.this$0.p("action after download fail");
                }
                this.this$0.mDownloading = false;
                this.this$0.l();
            }

            @Override // com.heytap.health.device.ota.IOTADownloadListener.Default, com.heytap.health.device.ota.IOTADownloadListener
            public void onError(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                f2b.g("OTADownloadManager", "download ota file fail");
                this.this$0.p(message);
                this.this$0.mDownloading = false;
                this.this$0.l();
            }

            @Override // com.heytap.health.device.ota.IOTADownloadListener.Default, com.heytap.health.device.ota.IOTADownloadListener
            public void onProgress(float progress) {
                f2b.u("OTADownloadManager", "download ota file: " + progress);
                OTADownloadManager oTADownloadManager = this.this$0;
                oTADownloadManager.mCount = oTADownloadManager.mCount + 1;
                if (this.this$0.mCount % 10 == 0) {
                    this.this$0.r(progress);
                    this.this$0.mCount = 0;
                }
            }
        });
    }

    public final void v(@Nullable IOTADownloadListener listener) {
        if (listener != null) {
            this.mListeners.register(listener);
        }
        u();
    }

    public OTADownloadManager(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, OTAVersion oTAVersion, boolean z) {
        this.mDeviceInfo = dMProto$ConnectDeviceInfo;
        this.mOtaVersion = oTAVersion;
        this.mAutoDownload = z;
        this.mMac = dMProto$ConnectDeviceInfo.getDeviceBtMac();
        String firmwareUrl = oTAVersion.firmwareUrl;
        Intrinsics.checkNotNullExpressionValue(firmwareUrl, "firmwareUrl");
        this.mDownloadUrl = firmwareUrl;
        this.mDownloadFileName = v6d.a.e(firmwareUrl);
        this.mListeners = new RemoteCallbackList<>();
    }
}

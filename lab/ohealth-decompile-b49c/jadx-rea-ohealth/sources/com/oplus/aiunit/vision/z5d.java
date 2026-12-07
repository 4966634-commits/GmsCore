package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.task.OTATask;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001T\u0018\u0000 X2\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0004\b \u0010\u001fJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001d¢\u0006\u0004\b#\u0010\u001fJ\u0015\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001d¢\u0006\u0004\b%\u0010\u001fJ\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u0015J\u000f\u0010*\u001a\u00020\fH\u0007¢\u0006\u0004\b*\u0010\u0015J\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u0015J\u0015\u0010,\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b,\u0010\u001cJ\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u0015J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u0015J\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\n0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010<R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010<R\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010S\u001a\b\u0018\u00010OR\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/z5d;", "", "", "mBtMac", "bleMac", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "Lcom/heytap/health/device/ota/bean/OTAStatus;", "status", "", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/device/ota/bean/OTAStatus;)V", UserInfo.SEX_FEMALE, "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "K", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;)V", UserInfo.SEX_OTHER, "()V", "r", TtmlNode.TAG_P, "J", "G", "state", "D", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LiveData;", "w", "()Landroidx/lifecycle/LiveData;", "u", "z", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "y", "Lcom/oplus/aiunit/vision/o6d;", "x", CmcdData.STREAMING_FORMAT_SS, "t", "()Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "M", "L", "q", "B", "C", "H", "P", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "mBleMac", "", "c", "I", "sessionGeneration", "d", "activeGeneration", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "mLoadingStatusLD", "f", "mDownloadOTAStatusLD", "g", "mSendFileOTAStatusLD", CmcdData.STREAMING_FORMAT_HLS, "mOTAVersionLD", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mOTADescriptionLD", "j", "mConnectionStatusLD", "Lcom/heytap/health/device/ota/task/OTATask;", "k", "Lcom/heytap/health/device/ota/task/OTATask;", "mOTATask", CmcdData.STREAM_TYPE_LIVE, "Z", "mForeground", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/os/PowerManager$WakeLock;", "mWakeLock", "com/oplus/aiunit/vision/z5d$b", "n", "Lcom/oplus/aiunit/vision/z5d$b;", "mNodeListener", "o", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class z5d {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final HashMap<String, z5d> p = new HashMap<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String mBtMac;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String mBleMac;

    /* renamed from: c, reason: from kotlin metadata */
    public int sessionGeneration;

    /* renamed from: d, reason: from kotlin metadata */
    public int activeGeneration;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> mLoadingStatusLD;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<OTAStatus> mDownloadOTAStatusLD;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<OTAStatus> mSendFileOTAStatusLD;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<OTAVersion> mOTAVersionLD;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<o6d> mOTADescriptionLD;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> mConnectionStatusLD;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public OTATask mOTATask;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean mForeground;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public PowerManager.WakeLock mWakeLock;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final b mNodeListener;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/z5d$a;", "", "<init>", "()V", "", "btMac", "bleMac", "Lcom/oplus/aiunit/vision/z5d;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/z5d;", "", "b", "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sServicePool", "Ljava/util/HashMap;", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOTABackgroundService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTABackgroundService.kt\ncom/heytap/health/device/ota/service/OTABackgroundService$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,315:1\n1#2:316\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.z5d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized z5d a(@NotNull String btMac, @NotNull String bleMac) {
            z5d z5dVar;
            try {
                Intrinsics.checkNotNullParameter(btMac, "btMac");
                Intrinsics.checkNotNullParameter(bleMac, "bleMac");
                z5dVar = (z5d) z5d.p.get(btMac);
                if (z5dVar != null) {
                    z5dVar.B(bleMac);
                } else {
                    z5dVar = new z5d(btMac, bleMac);
                    z5d.p.put(btMac, z5dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
            return z5dVar;
        }

        public final synchronized void b(@NotNull String btMac) {
            Intrinsics.checkNotNullParameter(btMac, "btMac");
            z5d.p.remove(btMac);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/z5d$b", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements up4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            z5d.this.G();
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            if (node.isStubModule() ? TextUtils.equals(z5d.this.mBleMac, node.getNodeId()) : TextUtils.equals(z5d.this.mBtMac, node.getNodeId())) {
                z5d.this.q();
                z5d.this.D("status_disconnection_mode");
                z5d.this.O();
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/oplus/aiunit/vision/z5d$c", "Lcom/oplus/aiunit/vision/nt9;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "c", "(Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "Lcom/oplus/aiunit/vision/o6d;", "description", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o6d;)V", "Lcom/heytap/health/device/ota/bean/OTAStatus;", "status", "f", "(Lcom/heytap/health/device/ota/bean/OTAStatus;)V", "e", "d", "b", "()V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements nt9 {
        public final /* synthetic */ OTATask b;

        public c(OTATask oTATask) {
            this.b = oTATask;
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void a(o6d description) {
            if (!z5d.this.A()) {
                f2b.o("OTABackgroundService", "drop onFetchDescription, stale session");
                return;
            }
            z5d.this.mOTAVersionLD.postValue(null);
            z5d.this.mOTADescriptionLD.postValue(description);
            z5d.this.mLoadingStatusLD.postValue(Boolean.FALSE);
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void b() {
            if (z5d.this.A()) {
                z5d.this.mLoadingStatusLD.postValue(Boolean.FALSE);
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void c(OTAVersion otaVersion) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            if (!z5d.this.A()) {
                f2b.o("OTABackgroundService", "drop onFetchOTAVersion, stale session");
            } else if (otaVersion == null) {
                this.b.startFetchDescription();
            } else {
                z5d.this.mOTAVersionLD.postValue(otaVersion);
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void d(OTAStatus status) {
            z5d.this.F(status);
            if (z5d.this.A() && status != null) {
                z5d z5dVar = z5d.this;
                if (status.getStatus() == 1200 || status.getStatus() == 100) {
                    return;
                }
                f2b.o("OTABackgroundService", "send status: " + status.getStatus() + ", try finish");
                z5dVar.O();
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void e(OTAStatus status) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(status, "status");
            z5d.this.E(status);
            if (z5d.this.A()) {
                if (status.getStatus() == 400) {
                    this.b.startSend();
                    return;
                }
                f2b.o("OTABackgroundService", "download status: " + status.getStatus() + ", try finish");
                z5d.this.O();
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void f(OTAStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            z5d.this.E(status);
        }
    }

    public z5d(@NotNull String mBtMac, @NotNull String bleMac) {
        Intrinsics.checkNotNullParameter(mBtMac, "mBtMac");
        Intrinsics.checkNotNullParameter(bleMac, "bleMac");
        this.mBtMac = mBtMac;
        this.mBleMac = bleMac;
        this.mLoadingStatusLD = new MutableLiveData<>();
        this.mDownloadOTAStatusLD = new MutableLiveData<>();
        this.mSendFileOTAStatusLD = new MutableLiveData<>();
        this.mOTAVersionLD = new MutableLiveData<>();
        this.mOTADescriptionLD = new MutableLiveData<>();
        this.mConnectionStatusLD = new MutableLiveData<>();
        this.mForeground = true;
        this.mNodeListener = new b();
        H();
    }

    public static final void I(z5d z5dVar) {
        lo4.devicePrimary.nodeApi.h(z5dVar.mNodeListener);
        z5dVar.G();
    }

    public static final void N(z5d z5dVar, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (!z5dVar.A()) {
            f2b.o("OTABackgroundService", "drop startFetchDeviceInfo callback, stale session");
            return;
        }
        if (dMProto$ConnectDeviceInfo != null) {
            z5dVar.K(dMProto$ConnectDeviceInfo);
            return;
        }
        f2b.g("OTABackgroundService", "[startCheckVersion] --> cannot fetch device info");
        z5dVar.mOTAVersionLD.postValue(null);
        z5dVar.mOTADescriptionLD.postValue(null);
        z5dVar.mLoadingStatusLD.postValue(Boolean.FALSE);
    }

    public static final void Q(z5d z5dVar) {
        lo4.devicePrimary.nodeApi.e(z5dVar.mNodeListener);
    }

    @JvmStatic
    @NotNull
    public static final synchronized z5d v(@NotNull String str, @NotNull String str2) {
        return INSTANCE.a(str, str2);
    }

    public final boolean A() {
        return this.activeGeneration == this.sessionGeneration;
    }

    public final void B(@NotNull String bleMac) {
        Intrinsics.checkNotNullParameter(bleMac, "bleMac");
        this.mBleMac = bleMac;
        f2b.o("OTABackgroundService", "markEnter OTATask: " + this.mOTATask);
        this.mForeground = true;
    }

    public final void C() {
        this.mForeground = false;
        OTATask oTATask = this.mOTATask;
        if (oTATask != null) {
            f2b.o("OTABackgroundService", "markExit downloading: " + oTATask.isDownloading() + ", sending: " + oTATask.isSending());
            if (oTATask.isDownloading() || oTATask.isSending()) {
                return;
            }
            r();
        }
    }

    public final void D(String state) {
        if (TextUtils.equals(this.mConnectionStatusLD.getValue(), state)) {
            return;
        }
        this.mConnectionStatusLD.postValue(state);
    }

    public final void E(OTAStatus status) {
        if (A()) {
            this.mDownloadOTAStatusLD.postValue(status);
            return;
        }
        f2b.o("OTABackgroundService", "drop download status gen=" + this.activeGeneration + "/" + this.sessionGeneration + " status=" + status.getStatus());
    }

    public final void F(OTAStatus status) {
        if (status == null) {
            return;
        }
        if (A()) {
            this.mSendFileOTAStatusLD.postValue(status);
            return;
        }
        f2b.o("OTABackgroundService", "drop send status gen=" + this.activeGeneration + "/" + this.sessionGeneration + " status=" + status.getStatus());
    }

    public final void G() {
        String strT = mrd.a(this.mBtMac).T();
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        D(strT);
    }

    public final void H() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.w5d
            @Override // java.lang.Runnable
            public final void run() {
                z5d.I(this.i);
            }
        });
    }

    public final void J() {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                try {
                    PowerManager.WakeLock wakeLock2 = this.mWakeLock;
                    if (wakeLock2 != null) {
                        wakeLock2.release();
                    }
                    f2b.o("OTABackgroundService", "release wake lock success");
                } catch (Exception e) {
                    f2b.g("OTABackgroundService", "release wake lock with error: " + e.getMessage());
                }
            }
        }
    }

    public final void K(DMProto$ConnectDeviceInfo deviceInfo) {
        OTATask oTATask = this.mOTATask;
        if (oTATask == null) {
            OTATask oTATask2 = new OTATask(deviceInfo);
            oTATask2.setCallback(new c(oTATask2));
            this.mOTATask = oTATask2;
        } else {
            if (!Intrinsics.areEqual(oTATask != null ? oTATask.getDeviceInfo() : null, deviceInfo)) {
                f2b.o("OTABackgroundService", "different device info, update device info");
                OTATask oTATask3 = this.mOTATask;
                if (oTATask3 != null) {
                    oTATask3.updateDeviceInfo(deviceInfo);
                }
            }
        }
        OTATask oTATask4 = this.mOTATask;
        if (oTATask4 != null) {
            oTATask4.startCheck();
        }
    }

    @SuppressLint({"InvalidWakeLockTag", "WakelockTimeout"})
    public final void L() throws IllegalArgumentException {
        this.activeGeneration = this.sessionGeneration;
        p();
        OTATask oTATask = this.mOTATask;
        if (oTATask != null) {
            oTATask.startDownload();
        }
    }

    public final void M() {
        this.activeGeneration = this.sessionGeneration;
        this.mLoadingStatusLD.postValue(Boolean.TRUE);
        r6d.c().d(this.mBtMac, new yv5() { // from class: com.oplus.aiunit.vision.y5d
            @Override // com.oplus.aiunit.vision.yv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                z5d.N(this.a, dMProto$ConnectDeviceInfo);
            }
        });
    }

    public final void O() {
        J();
        if (this.mForeground) {
            return;
        }
        r();
    }

    public final void P() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.x5d
            @Override // java.lang.Runnable
            public final void run() {
                z5d.Q(this.i);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @SuppressLint({"InvalidWakeLockTag", "WakelockTimeout"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        boolean z;
        PowerManager powerManager;
        if (this.mWakeLock == null && (powerManager = (PowerManager) jf8.a().getSystemService("power")) != null) {
            this.mWakeLock = powerManager.newWakeLock(1, "OTABackgroundService");
        }
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            z = wakeLock.isHeld() ? false : true;
        }
        f2b.o("OTABackgroundService", "start to acquire wake lock with: " + z);
        PowerManager.WakeLock wakeLock2 = this.mWakeLock;
        if (wakeLock2 != null) {
            Intrinsics.checkNotNull(wakeLock2);
            if (wakeLock2.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock3 = this.mWakeLock;
            Intrinsics.checkNotNull(wakeLock3);
            wakeLock3.acquire();
            f2b.o("OTABackgroundService", "acquire wake lock");
        }
    }

    public final void q() {
        this.sessionGeneration++;
        OTATask oTATask = this.mOTATask;
        if (oTATask != null) {
            oTATask.cancel();
        }
        J();
    }

    public final void r() {
        f2b.o("OTABackgroundService", "finally finish self");
        J();
        P();
        INSTANCE.b(this.mBtMac);
    }

    @NotNull
    public final LiveData<String> s() {
        return this.mConnectionStatusLD;
    }

    @Nullable
    public final DMProto$ConnectDeviceInfo t() {
        OTATask oTATask = this.mOTATask;
        if (oTATask != null) {
            return oTATask.getDeviceInfo();
        }
        return null;
    }

    @NotNull
    public final LiveData<OTAStatus> u() {
        return this.mDownloadOTAStatusLD;
    }

    @NotNull
    public final LiveData<Boolean> w() {
        return this.mLoadingStatusLD;
    }

    @NotNull
    public final LiveData<o6d> x() {
        return this.mOTADescriptionLD;
    }

    @NotNull
    public final LiveData<OTAVersion> y() {
        return this.mOTAVersionLD;
    }

    @NotNull
    public final LiveData<OTAStatus> z() {
        return this.mSendFileOTAStatusLD;
    }
}

package com.heytap.health.adbproxy;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.ByteString;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.adbproxy.ADBProxyService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.protocol.debug.DebugProto$ADBCMDProto;
import com.heytap.health.protocol.debug.DebugProto$ADBStateProto;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010*\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010)R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R \u00101\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/heytap/health/adbproxy/ADBProxyService;", "Landroid/app/Service;", "Lcom/oplus/aiunit/vision/jp4$a;", "Lcom/oplus/aiunit/vision/up4$a;", "<init>", "()V", "", "onCreate", "onDestroy", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "log", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", "Ljava/net/ServerSocket;", "serverSocket", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/net/ServerSocket;)V", "", "port", "Ljava/io/InputStream;", "inputStream", "k", "(ILjava/io/InputStream;)V", "Ljava/lang/String;", "TAG", "j", "I", "DebugSid", "PORT", CmcdData.STREAM_TYPE_LIVE, "Ljava/net/ServerSocket;", "", "Ljava/io/OutputStream;", "Ljava/util/Map;", "outputStreams", "", "Ljava/net/Socket;", "n", "Ljava/util/List;", "acceptedSocket", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ADBProxyService extends Service implements jp4.a, up4.a {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    @NotNull
    public static final MutableLiveData<String> q;

    @NotNull
    public static final MutableLiveData<Boolean> r;

    @NotNull
    public static final LiveData<Boolean> s;

    @NotNull
    public static final LiveData<String> t;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ServerSocket serverSocket;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ADBProxy";

    /* renamed from: j, reason: from kotlin metadata */
    public final int DebugSid = 39;

    /* renamed from: k, reason: from kotlin metadata */
    public final int PORT = 8765;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, OutputStream> outputStreams = new LinkedHashMap();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<Socket> acceptedSocket = new ArrayList();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00050\u00050\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/adbproxy/ADBProxyService$a;", "", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "", XmlReader.VALUE_ENABLE, "Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/lifecycle/LiveData;", "", "logObserver", "b", "Landroidx/lifecycle/MutableLiveData;", "_logObserver", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "_enable", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.adbproxy.ADBProxyService$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LiveData<Boolean> a() {
            return ADBProxyService.s;
        }

        @NotNull
        public final LiveData<String> b() {
            return ADBProxyService.t;
        }

        public Companion() {
        }
    }

    static {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>("");
        q = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        r = mutableLiveData2;
        s = mutableLiveData2;
        t = mutableLiveData;
    }

    public static final boolean g(Socket it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        Util.closeQuietly(it);
        return true;
    }

    public static final boolean h(Socket it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        Util.closeQuietly(it);
        return true;
    }

    public static final void j(ServerSocket serverSocket, ADBProxyService aDBProxyService) throws IOException {
        Socket socketAccept;
        int port;
        while (!serverSocket.isClosed()) {
            try {
                socketAccept = serverSocket.accept();
                port = socketAccept.getPort();
            } catch (Exception e) {
                aDBProxyService.m("startListen error-> " + e.getMessage());
            }
            if (!lo4.managerApi.isCurrentConnected()) {
                aDBProxyService.m("startListen accept-> " + socketAccept.getInetAddress() + ":" + port + " but no connected device");
                Intrinsics.checkNotNull(socketAccept);
                Util.closeQuietly(socketAccept);
                return;
            }
            List<Socket> list = aDBProxyService.acceptedSocket;
            Intrinsics.checkNotNull(socketAccept);
            list.add(socketAccept);
            DebugProto$ADBStateProto debugProto$ADBStateProtoBuild = DebugProto$ADBStateProto.newBuilder().setState(true).setPort(port).build();
            aDBProxyService.m("accept: " + socketAccept.getInetAddress() + ":" + port + " -> " + debugProto$ADBStateProtoBuild);
            lo4.devicePrimary.messageApi.b(new MessageEvent(aDBProxyService.DebugSid, 2, debugProto$ADBStateProtoBuild.toByteArray()));
            InputStream inputStream = socketAccept.getInputStream();
            aDBProxyService.outputStreams.put(Integer.valueOf(port), socketAccept.getOutputStream());
            Intrinsics.checkNotNull(inputStream);
            aDBProxyService.k(port, inputStream);
        }
        aDBProxyService.m("startListen -> serverSocket.isClosed");
    }

    public static final void l(InputStream inputStream, ADBProxyService aDBProxyService, int i) throws IOException {
        int i2;
        while (true) {
            try {
                byte[] bArr = new byte[2024];
                i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    break;
                }
                ByteString byteStringCopyFrom = ByteString.copyFrom(ArraysKt.copyOfRange(bArr, 0, i2));
                DebugProto$ADBCMDProto debugProto$ADBCMDProtoBuild = DebugProto$ADBCMDProto.newBuilder().setPort(i).setPayload(byteStringCopyFrom).build();
                aDBProxyService.m(i + " read -> " + debugProto$ADBCMDProtoBuild);
                f2b.c(aDBProxyService.TAG, "read -> " + byteStringCopyFrom);
                lo4.devicePrimary.messageApi.b(new MessageEvent(aDBProxyService.DebugSid, 1, debugProto$ADBCMDProtoBuild.toByteArray()));
            } catch (Exception e) {
                iha.i(e);
                Util.closeQuietly(inputStream);
                OutputStream outputStreamRemove = aDBProxyService.outputStreams.remove(Integer.valueOf(i));
                if (outputStreamRemove != null) {
                    Util.closeQuietly(outputStreamRemove);
                }
                DebugProto$ADBStateProto debugProto$ADBStateProtoBuild = DebugProto$ADBStateProto.newBuilder().setState(false).setPort(i).build();
                aDBProxyService.m(i + " read error " + e.getMessage() + " -> " + debugProto$ADBStateProtoBuild);
                lo4.devicePrimary.messageApi.b(new MessageEvent(aDBProxyService.DebugSid, 2, debugProto$ADBStateProtoBuild.toByteArray()));
                return;
            }
        }
        aDBProxyService.m("read-> none -> inputStream.read(buffer) = " + i2);
        Util.closeQuietly(inputStream);
        OutputStream outputStreamRemove2 = aDBProxyService.outputStreams.remove(Integer.valueOf(i));
        if (outputStreamRemove2 != null) {
            Util.closeQuietly(outputStreamRemove2);
        }
    }

    public final void i(final ServerSocket serverSocket) {
        ThreadUtils.doInBackground("ADB_listen", new Runnable() { // from class: com.oplus.aiunit.vision.q
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ADBProxyService.j(serverSocket, this);
            }
        });
    }

    public final void k(final int port, final InputStream inputStream) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.r
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ADBProxyService.l(inputStream, this, port);
            }
        });
    }

    public final void m(String log) {
        f2b.c(this.TAG, log);
        String str = log + "\n" + ((Object) t.getValue());
        if (str.length() <= 6000) {
            q.postValue(str);
            return;
        }
        MutableLiveData<String> mutableLiveData = q;
        String strSubstring = str.substring(0, 6000);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        mutableLiveData.postValue(strSubstring);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        r.postValue(Boolean.TRUE);
        d26 d26Var = lo4.devicePrimary;
        d26Var.nodeApi.h(this);
        d26Var.messageApi.e(this.DebugSid, 1, this);
        m("ADBProxyService onCreate -> " + this.PORT);
        ServerSocket serverSocket = new ServerSocket(this.PORT);
        this.serverSocket = serverSocket;
        i(serverSocket);
    }

    @Override // android.app.Service
    public void onDestroy() throws IOException {
        super.onDestroy();
        ServerSocket serverSocket = this.serverSocket;
        if (serverSocket != null) {
            Util.closeQuietly(serverSocket);
        }
        CollectionsKt.removeAll((List) this.acceptedSocket, new Function1() { // from class: com.oplus.aiunit.vision.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ADBProxyService.g((Socket) obj));
            }
        });
        this.serverSocket = null;
        lo4.devicePrimary.messageApi.r(this.DebugSid, 1, this);
        m("onDestroy -> " + this.PORT);
        r.postValue(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) throws IOException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            DebugProto$ADBCMDProto from = DebugProto$ADBCMDProto.parseFrom(event.getData());
            f2b.c(this.TAG, "onMessageReceived -> " + from);
            OutputStream outputStream = this.outputStreams.get(Integer.valueOf(from.getPort()));
            if (outputStream != null) {
                ByteString payload = from.getPayload();
                m(from.getPort() + " write<-" + payload);
                outputStream.write(payload.toByteArray());
                outputStream.flush();
            }
        } catch (Exception e) {
            iha.i(e);
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        CollectionsKt.removeAll((List) this.acceptedSocket, new Function1() { // from class: com.oplus.aiunit.vision.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ADBProxyService.h((Socket) obj));
            }
        });
        m("onPeerDisconnected -> close all acceptedSocket");
    }
}

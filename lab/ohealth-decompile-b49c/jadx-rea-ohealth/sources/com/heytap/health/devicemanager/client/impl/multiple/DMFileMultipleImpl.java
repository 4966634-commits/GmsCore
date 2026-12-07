package com.heytap.health.devicemanager.client.impl.multiple;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.impl.multiple.DMFileMultipleImpl;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.do4;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml7;
import com.oplus.aiunit.vision.s26;
import com.oplus.aiunit.vision.t26;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.uq5;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.yn7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u001d\u001a\u0012\u0012\b\u0012\u00060\u001cR\u00020\u0000\u0012\u0004\u0012\u00020\n0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u001d\u001a\u0012\u0012\b\u0012\u00060\u001cR\u00020\u0000\u0012\u0004\u0012\u00020\n0\u001bH\u0002¢\u0006\u0004\b \u0010\u001fR\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\u001cR\u00020\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060(R\u00020\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&¨\u0006,"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMFileMultipleImpl;", "Lcom/oplus/aiunit/vision/do4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tq5;", "role", "", "type", "Lcom/oplus/aiunit/vision/do4$a;", "listener", "", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/aiunit/vision/do4$a;)V", "k", "", "serverId", "g", "(Lcom/oplus/aiunit/vision/tq5;ILcom/oplus/aiunit/vision/do4$a;)V", IDeviceEvent.FLAG_MAC, "serviceId", "filePath", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "fileUri", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "Lkotlin/Function1;", "Lcom/heytap/health/devicemanager/client/impl/multiple/DMFileMultipleImpl$FileTransferListenerWrapper;", "block", "j", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/do4$a;Lkotlin/jvm/functions/Function1;)V", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "b", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "fileListeners", "", "c", "fileArouterListeners", "FileTransferListenerWrapper", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DMFileMultipleImpl implements do4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DMFileMultipleImpl";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<do4.a, FileTransferListenerWrapper> fileListeners = new LockDMHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<String, Object> fileArouterListeners = new LockDMHashMap<>();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJG\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMFileMultipleImpl$FileTransferListenerWrapper;", "Lcom/oplus/aiunit/vision/s26;", "Lcom/oplus/aiunit/vision/ml7$a;", "", "role", "Lcom/oplus/aiunit/vision/do4$a;", "listener", "<init>", "(Lcom/heytap/health/devicemanager/client/impl/multiple/DMFileMultipleImpl;ILcom/oplus/aiunit/vision/do4$a;)V", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "reason", "Lkotlin/Function3;", "Lcom/oplus/aiunit/vision/tq5$c;", "block", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;Lkotlin/jvm/functions/Function3;)V", "Lcom/oplus/aiunit/vision/do4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FileTransferListenerWrapper extends s26 implements ml7.a {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final do4.a listener;
        public final /* synthetic */ DMFileMultipleImpl k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileTransferListenerWrapper(DMFileMultipleImpl dMFileMultipleImpl, @NotNull int i, do4.a listener) {
            super(i);
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.k = dMFileMultipleImpl;
            this.listener = listener;
        }

        public static final Unit k(FileTransferListenerWrapper fileTransferListenerWrapper, String str, yn7 yn7Var) {
            fileTransferListenerWrapper.j("onProgressChanged", str, yn7Var, new DMFileMultipleImpl$FileTransferListenerWrapper$onProgressChanged$1$1(fileTransferListenerWrapper.listener));
            return Unit.INSTANCE;
        }

        public static final Unit l(FileTransferListenerWrapper fileTransferListenerWrapper, String str, yn7 yn7Var) {
            fileTransferListenerWrapper.j("onTransferCompleted", str, yn7Var, new DMFileMultipleImpl$FileTransferListenerWrapper$onTransferCompleted$1$1(fileTransferListenerWrapper.listener));
            return Unit.INSTANCE;
        }

        public static final Unit m(FileTransferListenerWrapper fileTransferListenerWrapper, String str, yn7 yn7Var) {
            fileTransferListenerWrapper.j("onTransferRequested", str, yn7Var, new DMFileMultipleImpl$FileTransferListenerWrapper$onTransferRequested$1$1(fileTransferListenerWrapper.listener));
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.ml7.a
        public void a(@NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            kn4.a("onProgressChanged", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.ko4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMFileMultipleImpl.FileTransferListenerWrapper.k(this.i, macAddress, fileTaskInfo);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.ml7.a
        public void b(@NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            kn4.a("onTransferCompleted", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.jo4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMFileMultipleImpl.FileTransferListenerWrapper.l(this.i, macAddress, fileTaskInfo);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.ml7.a
        public void c(@NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            kn4.a("onTransferRequested", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.io4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMFileMultipleImpl.FileTransferListenerWrapper.m(this.i, macAddress, fileTaskInfo);
                }
            });
        }

        public final void j(String reason, String macAddress, yn7 fileTaskInfo, Function3<? super tq5.c, ? super String, ? super yn7, Unit> block) {
            tq5.c cVarC = lo4.managerApi.c(macAddress);
            gp4.a(this.k.TAG, "FileListener dispatch,reason:" + reason + ",mac:" + d7b.a(macAddress) + ",deviceRole:" + cVarC + ",role:" + getRole() + ",listener:" + this.listener);
            if (uq5.a(getRole(), cVarC)) {
                block.invoke(cVarC, macAddress, fileTaskInfo);
            }
        }
    }

    public static final FileTransferListenerWrapper l(DMFileMultipleImpl dMFileMultipleImpl, tq5 tq5Var, do4.a aVar) {
        return new FileTransferListenerWrapper(dMFileMultipleImpl, tq5Var.getValue(), aVar);
    }

    public static final Unit m(String str, FileTransferListenerWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        yc9.FileApi.d(str, it);
        return Unit.INSTANCE;
    }

    public static final Unit n(int i, FileTransferListenerWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        yc9.FileApi.c(i, it);
        return Unit.INSTANCE;
    }

    public static final Unit p(String str, FileTransferListenerWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        yc9.FileApi.e(str, it);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.do4
    @Nullable
    public String e(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        tq5.c cVarC = lo4.managerApi.c(mac);
        if (role.b(cVarC)) {
            return yc9.FileApi.a(mac, type, serviceId, filePath);
        }
        gp4.b(this.TAG, "sendFile fail,deviceRole:" + cVarC + ",sendRole:" + role + "(" + d7b.a(mac) + "),type:" + type);
        return null;
    }

    @Override // com.oplus.aiunit.vision.do4
    public void f(@NotNull tq5 role, @NotNull final String type, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        j(role, listener, new Function1() { // from class: com.oplus.aiunit.vision.eo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMFileMultipleImpl.m(type, (DMFileMultipleImpl.FileTransferListenerWrapper) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.do4
    public void g(@NotNull tq5 role, final int serverId, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        j(role, listener, new Function1() { // from class: com.oplus.aiunit.vision.go4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMFileMultipleImpl.n(serverId, (DMFileMultipleImpl.FileTransferListenerWrapper) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.do4
    @Nullable
    public String h(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        tq5.c cVarC = lo4.managerApi.c(mac);
        if (role.b(cVarC)) {
            return yc9.FileApi.b(mac, type, serviceId, filePath, fileUri);
        }
        gp4.b(this.TAG, "sendFileAndroidUri fail,deviceRole:" + cVarC + ",sendRole:" + role + "(" + d7b.a(mac) + "),type:" + type);
        return null;
    }

    public final void j(final tq5 role, final do4.a listener, Function1<? super FileTransferListenerWrapper, Unit> block) {
        block.invoke((FileTransferListenerWrapper) t26.a(this.fileListeners, role, listener, new Function0() { // from class: com.oplus.aiunit.vision.ho4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DMFileMultipleImpl.l(this.i, role, listener);
            }
        }));
    }

    @Override // com.oplus.aiunit.vision.do4
    public void k(@NotNull tq5 role, @NotNull final String type, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        o(role, listener, new Function1() { // from class: com.oplus.aiunit.vision.fo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMFileMultipleImpl.p(type, (DMFileMultipleImpl.FileTransferListenerWrapper) obj);
            }
        });
    }

    public final void o(tq5 role, do4.a listener, Function1<? super FileTransferListenerWrapper, Unit> block) {
        FileTransferListenerWrapper fileTransferListenerWrapper = (FileTransferListenerWrapper) t26.b(this.fileListeners, role, listener);
        if (fileTransferListenerWrapper != null) {
            block.invoke(fileTransferListenerWrapper);
        }
    }
}

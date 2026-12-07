package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.oplus.health.apiprovider.ClientManager;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001d\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!2\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!2\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010#H\u0015¢\u0006\u0004\b'\u0010&R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/x52;", "Lcom/oplus/health/apiprovider/ClientManager$d;", "Lcom/oplus/health/apiprovider/ClientManager$b;", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", HttpHeaders.METHOD, "defRtn", "Lkotlin/Function1;", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "cb", "g", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "autoCreate", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;ZLjava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "name", "Lcom/heytap/health/annotation/ProcessName;", "processName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/annotation/ProcessName;)V", "d", "", "diedService", "c", "(Ljava/util/List;Lcom/heytap/health/annotation/ProcessName;)V", "k", "()Z", "Ljava/io/PrintWriter;", "writer", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "f", "Ljava/lang/String;", "TAG", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class x52 implements ClientManager.d, ClientManager.b {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CDM0Heytap";

    public x52() {
        ClientManager.getInstance().addDumpables(this);
        ClientManager.getInstance().addServiceStatusListener(this);
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void a(@NotNull String name, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (TextUtils.equals(name, "DeviceManager")) {
            i();
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void c(@NotNull List<String> diedService, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(diedService, "diedService");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (diedService.contains("DeviceManager")) {
            j();
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void d(@NotNull String name, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (TextUtils.equals(name, "DeviceManager")) {
            j();
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@Nullable PrintWriter writer, @Nullable String[] param) {
        if (ml0.n()) {
            try {
                f(writer, param);
            } catch (Exception unused) {
            }
        }
    }

    @CallSuper
    public void f(@Nullable PrintWriter writer, @Nullable String[] param) {
    }

    public final <T> T g(@NotNull String method, T defRtn, @NotNull Function1<? super IDeviceManager, ? extends T> cb) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(cb, "cb");
        return (T) h(method, false, defRtn, cb);
    }

    public final <T> T h(@NotNull String method, boolean autoCreate, T defRtn, @NotNull Function1<? super IDeviceManager, ? extends T> cb) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(cb, "cb");
        IDeviceManager iDeviceManager = (IDeviceManager) ClientManager.getInstance().getBuildService("DeviceManager", autoCreate, new ClientManager.a() { // from class: com.oplus.aiunit.vision.w52
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IDeviceManager.Stub.asInterface(iBinder);
            }
        });
        if (iDeviceManager == null) {
            gp4.e(this.TAG, method + ": api is null");
            return defRtn;
        }
        try {
            return cb.invoke(iDeviceManager);
        } catch (Exception e) {
            gp4.b(this.TAG, "invokeIDM " + method + ": ex " + e);
            ml0.n();
            return defRtn;
        }
    }

    @CallSuper
    public void i() {
        gp4.d(this.TAG, "onServiceConnect");
    }

    @CallSuper
    public void j() {
        gp4.d(this.TAG, "onServiceDisconnect");
    }

    public final boolean k() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        return c0f.b(contextA) && CompanionSdk.INSTANCE.isInitialized();
    }
}

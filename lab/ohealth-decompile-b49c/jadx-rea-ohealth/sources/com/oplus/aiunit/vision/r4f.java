package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.connect.IDeviceRefreshListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/r4f;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/heytap/health/devicemanager/connect/IDeviceRefreshListener;", "listener", "", "C", "(Lcom/heytap/health/devicemanager/connect/IDeviceRefreshListener;)V", "H", "", "refreshCloud", "D", "(Z)V", "", IDeviceEvent.FLAG_MAC, "reason", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/RemoteCallbackList;", "n", "Landroid/os/RemoteCallbackList;", "mDeviceRefreshListeners", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class r4f extends s41 {

    @NotNull
    public static final r4f m = new r4f();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<IDeviceRefreshListener> mDeviceRefreshListeners = new RemoteCallbackList<>();

    public r4f() {
        super("Push");
    }

    public static final void E(final boolean z) {
        try {
            int iBeginBroadcast = mDeviceRefreshListeners.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                final IDeviceRefreshListener iDeviceRefreshListener = (IDeviceRefreshListener) mDeviceRefreshListeners.getBroadcastItem(i);
                kn4.a("notifyPushResult", iDeviceRefreshListener, new Function0() { // from class: com.oplus.aiunit.vision.q4f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return r4f.F(iDeviceRefreshListener, z);
                    }
                });
            }
        } catch (RemoteException e) {
            gp4.b(m.getTAG(), "notifyPushResult error " + e.getMessage());
        } finally {
            mDeviceRefreshListeners.finishBroadcast();
        }
    }

    public static final Unit F(IDeviceRefreshListener iDeviceRefreshListener, boolean z) throws RemoteException {
        iDeviceRefreshListener.onResult(z);
        return Unit.INSTANCE;
    }

    public final void C(@NotNull IDeviceRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mDeviceRefreshListeners.register(listener);
    }

    public final void D(final boolean refreshCloud) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.p4f
            @Override // java.lang.Runnable
            public final void run() {
                r4f.E(refreshCloud);
            }
        });
    }

    public final void G(@NotNull String mac, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.a(getTAG(), "notifyUnbindStart " + d7b.a(mac) + ",reason:" + reason);
    }

    public final void H(@NotNull IDeviceRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mDeviceRefreshListeners.unregister(listener);
    }
}

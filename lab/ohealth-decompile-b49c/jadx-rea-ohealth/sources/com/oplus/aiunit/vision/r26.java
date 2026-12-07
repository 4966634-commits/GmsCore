package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/r26;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/heytap/health/devicemanager/connect/IDevicesRemoveRefreshListener;", "listener", "", "C", "(Lcom/heytap/health/devicemanager/connect/IDevicesRemoveRefreshListener;)V", "H", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "removeList", "D", "(Ljava/util/List;)V", ExifInterface.LONGITUDE_EAST, "Landroid/os/RemoteCallbackList;", "n", "Landroid/os/RemoteCallbackList;", "mBtListRemoveRefreshListeners", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class r26 extends s41 {

    @NotNull
    public static final r26 m = new r26();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<IDevicesRemoveRefreshListener> mBtListRemoveRefreshListeners = new RemoteCallbackList<>();

    public r26() {
        super("Reset");
    }

    public static final void F(final List list) {
        try {
            int iBeginBroadcast = mBtListRemoveRefreshListeners.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                final IDevicesRemoveRefreshListener iDevicesRemoveRefreshListener = (IDevicesRemoveRefreshListener) mBtListRemoveRefreshListeners.getBroadcastItem(i);
                kn4.a("notifyRefresh", iDevicesRemoveRefreshListener, new Function0() { // from class: com.oplus.aiunit.vision.q26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return r26.G(iDevicesRemoveRefreshListener, list);
                    }
                });
            }
        } catch (RemoteException e) {
            gp4.b(m.getTAG(), "notifyRefresh error " + e.getMessage());
        } finally {
            mBtListRemoveRefreshListeners.finishBroadcast();
        }
    }

    public static final Unit G(IDevicesRemoveRefreshListener iDevicesRemoveRefreshListener, List list) throws RemoteException {
        iDevicesRemoveRefreshListener.onRefresh(list);
        return Unit.INSTANCE;
    }

    public final void C(@NotNull IDevicesRemoveRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mBtListRemoveRefreshListeners.register(listener);
    }

    public final void D(List<? extends UserDeviceInfo> removeList) {
        gp4.a(getTAG(), "notifyDevicePageRefresh " + removeList);
        if (c0f.c(l())) {
            E(removeList);
        } else {
            gp4.b(getTAG(), "notifyDevicePageRefresh MainProcess no exist");
        }
    }

    public final void E(final List<? extends UserDeviceInfo> removeList) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.p26
            @Override // java.lang.Runnable
            public final void run() {
                r26.F(removeList);
            }
        });
    }

    public final void H(@NotNull IDevicesRemoveRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mBtListRemoveRefreshListeners.unregister(listener);
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
        UserDeviceInfo boundDeviceInfoByMac;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (!f5c.e(event) || (boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(mac)) == null) {
            return;
        }
        r26 r26Var = m;
        gp4.d(r26Var.getTAG(), d7b.a(mac) + " execute reset");
        r26Var.D(CollectionsKt.listOf(boundDeviceInfoByMac));
    }
}

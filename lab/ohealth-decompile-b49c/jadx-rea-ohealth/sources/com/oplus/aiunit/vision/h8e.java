package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/h8e;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/heytap/health/devicemanager/deviceinfo/IParentalControlEnableListener;", "listener", "", "C", "(Lcom/heytap/health/devicemanager/deviceinfo/IParentalControlEnableListener;)V", "G", "", XmlReader.VALUE_ENABLE, "D", "(Z)V", "Landroid/os/RemoteCallbackList;", "n", "Landroid/os/RemoteCallbackList;", "mParentalControlEnableListener", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class h8e extends s41 {

    @NotNull
    public static final h8e m = new h8e();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<IParentalControlEnableListener> mParentalControlEnableListener = new RemoteCallbackList<>();

    public h8e() {
        super("Parental");
    }

    public static final void E(final boolean z) {
        try {
            gp4.d(m.getTAG(), "notifyParentalControlEnableChangeListener " + z);
            int iBeginBroadcast = mParentalControlEnableListener.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                final IParentalControlEnableListener iParentalControlEnableListener = (IParentalControlEnableListener) mParentalControlEnableListener.getBroadcastItem(i);
                kn4.a("notifyParentalControlEnableChangeListener", iParentalControlEnableListener, new Function0() { // from class: com.oplus.aiunit.vision.g8e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return h8e.F(iParentalControlEnableListener, z);
                    }
                });
            }
        } catch (RemoteException e) {
            gp4.b(m.getTAG(), "notifyRefresh error " + e.getMessage());
        } finally {
            mParentalControlEnableListener.finishBroadcast();
        }
    }

    public static final Unit F(IParentalControlEnableListener iParentalControlEnableListener, boolean z) throws RemoteException {
        iParentalControlEnableListener.onChange(z);
        return Unit.INSTANCE;
    }

    public final void C(@NotNull IParentalControlEnableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mParentalControlEnableListener.register(listener);
    }

    public final void D(final boolean enable) {
        m().execute(new Runnable() { // from class: com.oplus.aiunit.vision.f8e
            @Override // java.lang.Runnable
            public final void run() {
                h8e.E(enable);
            }
        });
    }

    public final void G(@NotNull IParentalControlEnableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mParentalControlEnableListener.unregister(listener);
    }
}

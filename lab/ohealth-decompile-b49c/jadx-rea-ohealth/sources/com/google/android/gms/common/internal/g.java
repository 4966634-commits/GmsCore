package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.vhq;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class g extends vhq {

    @Nullable
    public final IBinder g;
    public final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public g(a aVar, @Nullable int i, @Nullable IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        Objects.requireNonNull(aVar);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // com.oplus.aiunit.vision.vhq
    public final boolean e() throws RemoteException {
        try {
            IBinder iBinder = this.g;
            ise.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.h;
            if (!aVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = aVar.getServiceDescriptor();
                StringBuilder sb = new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(serviceDescriptor);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = aVar.createServiceInterface(this.g);
            if (iInterfaceCreateServiceInterface == null || !(aVar.zze(2, 4, iInterfaceCreateServiceInterface) || aVar.zze(3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            aVar.zzn(null);
            a.InterfaceC0201a interfaceC0201aZzk = aVar.zzk();
            Bundle connectionHint = aVar.getConnectionHint();
            if (interfaceC0201aZzk == null) {
                return true;
            }
            aVar.zzk().onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.vhq
    public final void f(ConnectionResult connectionResult) {
        a aVar = this.h;
        if (aVar.zzl() != null) {
            aVar.zzl().onConnectionFailed(connectionResult);
        }
        aVar.onConnectionFailed(connectionResult);
    }
}

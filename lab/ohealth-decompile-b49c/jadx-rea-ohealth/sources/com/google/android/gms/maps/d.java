package com.google.android.gms.maps;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public class d {
    public final IStreetViewPanoramaDelegate a;

    public interface a {
    }

    public interface b {
    }

    public interface c {
    }

    /* renamed from: com.google.android.gms.maps.d$d, reason: collision with other inner class name */
    public interface InterfaceC0204d {
    }

    public d(@NonNull IStreetViewPanoramaDelegate iStreetViewPanoramaDelegate) {
        this.a = (IStreetViewPanoramaDelegate) ise.m(iStreetViewPanoramaDelegate, "delegate");
    }

    public final void setOnStreetViewPanoramaCameraChangeListener(@Nullable a aVar) {
        try {
            if (aVar == null) {
                this.a.setOnStreetViewPanoramaCameraChangeListener(null);
            } else {
                this.a.setOnStreetViewPanoramaCameraChangeListener(new zzak(this, aVar));
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void setOnStreetViewPanoramaChangeListener(@Nullable b bVar) {
        try {
            if (bVar == null) {
                this.a.setOnStreetViewPanoramaChangeListener(null);
            } else {
                this.a.setOnStreetViewPanoramaChangeListener(new zzaj(this, bVar));
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void setOnStreetViewPanoramaClickListener(@Nullable c cVar) {
        try {
            if (cVar == null) {
                this.a.setOnStreetViewPanoramaClickListener(null);
            } else {
                this.a.setOnStreetViewPanoramaClickListener(new zzal(this, cVar));
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void setOnStreetViewPanoramaLongClickListener(@Nullable InterfaceC0204d interfaceC0204d) {
        try {
            if (interfaceC0204d == null) {
                this.a.setOnStreetViewPanoramaLongClickListener(null);
            } else {
                this.a.setOnStreetViewPanoramaLongClickListener(new zzam(this, interfaceC0204d));
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}

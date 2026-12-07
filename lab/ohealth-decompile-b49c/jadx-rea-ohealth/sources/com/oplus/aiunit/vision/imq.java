package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class imq extends ii5 {
    public final ViewGroup e;
    public final Context f;
    public ofd g;

    @Nullable
    public final GoogleMapOptions h;
    public final List i = new ArrayList();

    @VisibleForTesting
    public imq(ViewGroup viewGroup, Context context, @Nullable GoogleMapOptions googleMapOptions) {
        this.e = viewGroup;
        this.f = context;
        this.h = googleMapOptions;
    }

    @Override // com.oplus.aiunit.vision.ii5
    public final void createDelegate(ofd ofdVar) {
        this.g = ofdVar;
        v();
    }

    public final void u(yfd yfdVar) {
        if (a() != null) {
            ((com.google.android.gms.maps.f) a()).c(yfdVar);
        } else {
            this.i.add(yfdVar);
        }
    }

    public final void v() {
        if (this.g == null || a() != null) {
            return;
        }
        try {
            MapsInitializer.a(this.f);
            IMapViewDelegate iMapViewDelegateZzg = pzq.a(this.f, null).zzg(ObjectWrapper.wrap(this.f), this.h);
            if (iMapViewDelegateZzg == null) {
                return;
            }
            this.g.a(new com.google.android.gms.maps.f(this.e, iMapViewDelegateZzg));
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.f) a()).c((yfd) it.next());
            }
            this.i.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}

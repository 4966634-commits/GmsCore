package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class hpq extends ii5 {
    public final ViewGroup e;
    public final Context f;
    public ofd g;

    @Nullable
    public final StreetViewPanoramaOptions h;
    public final List i = new ArrayList();

    @VisibleForTesting
    public hpq(ViewGroup viewGroup, Context context, @Nullable StreetViewPanoramaOptions streetViewPanoramaOptions) {
        this.e = viewGroup;
        this.f = context;
        this.h = streetViewPanoramaOptions;
    }

    @Override // com.oplus.aiunit.vision.ii5
    public final void createDelegate(ofd ofdVar) {
        this.g = ofdVar;
        u();
    }

    public final void u() {
        if (this.g == null || a() != null) {
            return;
        }
        try {
            MapsInitializer.a(this.f);
            this.g.a(new com.google.android.gms.maps.h(this.e, pzq.a(this.f, null).zzi(ObjectWrapper.wrap(this.f), this.h)));
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.h) a()).c((ogd) it.next());
            }
            this.i.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}

package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Fragment;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.internal.IMapFragmentDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class ykq extends ii5 {
    public final Fragment e;
    public ofd f;
    public Activity g;
    public final List h = new ArrayList();

    @VisibleForTesting
    public ykq(Fragment fragment) {
        this.e = fragment;
    }

    public static /* synthetic */ void u(ykq ykqVar, Activity activity) {
        ykqVar.g = activity;
        ykqVar.v();
    }

    @Override // com.oplus.aiunit.vision.ii5
    public final void createDelegate(ofd ofdVar) {
        this.f = ofdVar;
        v();
    }

    public final void v() {
        if (this.g == null || this.f == null || a() != null) {
            return;
        }
        try {
            MapsInitializer.a(this.g);
            IMapFragmentDelegate iMapFragmentDelegateZzf = pzq.a(this.g, null).zzf(ObjectWrapper.wrap(this.g));
            if (iMapFragmentDelegateZzf == null) {
                return;
            }
            this.f.a(new com.google.android.gms.maps.e(this.e, iMapFragmentDelegateZzf));
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.e) a()).c((yfd) it.next());
            }
            this.h.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}

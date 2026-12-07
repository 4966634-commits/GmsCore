package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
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
public final class cqq extends ii5 {
    public final Fragment e;
    public ofd f;
    public Activity g;
    public final List h = new ArrayList();

    @VisibleForTesting
    public cqq(Fragment fragment) {
        this.e = fragment;
    }

    public static /* synthetic */ void u(cqq cqqVar, Activity activity) {
        cqqVar.g = activity;
        cqqVar.v();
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
            this.f.a(new com.google.android.gms.maps.i(this.e, iMapFragmentDelegateZzf));
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.i) a()).c((yfd) it.next());
            }
            this.h.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}

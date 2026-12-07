package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class zqq extends ii5 {
    public final Fragment e;
    public ofd f;
    public Activity g;
    public final List h = new ArrayList();

    @VisibleForTesting
    public zqq(Fragment fragment) {
        this.e = fragment;
    }

    public static /* synthetic */ void u(zqq zqqVar, Activity activity) {
        zqqVar.g = activity;
        zqqVar.v();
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
            this.f.a(new com.google.android.gms.maps.j(this.e, pzq.a(this.g, null).zzh(ObjectWrapper.wrap(this.g))));
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.j) a()).c((ogd) it.next());
            }
            this.h.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}

package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kzq;
import com.oplus.aiunit.vision.ogd;
import com.oplus.aiunit.vision.uta;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class h implements uta {
    public final ViewGroup a;
    public final IStreetViewPanoramaViewDelegate b;
    public View c;

    public h(ViewGroup viewGroup, IStreetViewPanoramaViewDelegate iStreetViewPanoramaViewDelegate) {
        this.b = (IStreetViewPanoramaViewDelegate) ise.l(iStreetViewPanoramaViewDelegate);
        this.a = (ViewGroup) ise.l(viewGroup);
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void a(Activity activity, Bundle bundle, @Nullable Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // com.oplus.aiunit.vision.uta
    public final View b(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on StreetViewPanoramaViewDelegate");
    }

    public final void c(ogd ogdVar) {
        try {
            this.b.getStreetViewPanoramaAsync(new zzar(this, ogdVar));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onCreate(@Nullable Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            kzq.b(bundle, bundle2);
            this.b.onCreate(bundle2);
            kzq.b(bundle2, bundle);
            this.c = (View) ObjectWrapper.unwrap(this.b.getView());
            this.a.removeAllViews();
            this.a.addView(this.c);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onDestroy() {
        try {
            this.b.onDestroy();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onDestroyView() {
        throw new UnsupportedOperationException("onDestroyView not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onLowMemory() {
        try {
            this.b.onLowMemory();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onPause() {
        try {
            this.b.onPause();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onResume() {
        try {
            this.b.onResume();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            kzq.b(bundle, bundle2);
            this.b.onSaveInstanceState(bundle2);
            kzq.b(bundle2, bundle);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onStart() {
        try {
            this.b.onStart();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.uta
    public final void onStop() {
        try {
            this.b.onStop();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}

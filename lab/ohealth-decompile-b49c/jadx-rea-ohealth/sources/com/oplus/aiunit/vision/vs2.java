package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class vs2 {
    public static ICameraUpdateFactoryDelegate a;

    @NonNull
    public static us2 a(@NonNull CameraPosition cameraPosition) {
        ise.m(cameraPosition, "cameraPosition must not be null");
        try {
            return new us2(g().newCameraPosition(cameraPosition));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @NonNull
    public static us2 b(@NonNull LatLngBounds latLngBounds, int i) {
        ise.m(latLngBounds, "bounds must not be null");
        try {
            return new us2(g().newLatLngBounds(latLngBounds, i));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @NonNull
    public static us2 c(@NonNull LatLngBounds latLngBounds, int i, int i2, int i3) {
        ise.m(latLngBounds, "bounds must not be null");
        try {
            return new us2(g().newLatLngBoundsWithSize(latLngBounds, i, i2, i3));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @NonNull
    public static us2 d(@NonNull LatLng latLng, float f) {
        ise.m(latLng, "latLng must not be null");
        try {
            return new us2(g().newLatLngZoom(latLng, f));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @NonNull
    public static us2 e(float f) {
        try {
            return new us2(g().zoomTo(f));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static void f(@NonNull ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegate) {
        a = (ICameraUpdateFactoryDelegate) ise.l(iCameraUpdateFactoryDelegate);
    }

    public static ICameraUpdateFactoryDelegate g() {
        return (ICameraUpdateFactoryDelegate) ise.m(a, "CameraUpdateFactory is not initialized");
    }
}

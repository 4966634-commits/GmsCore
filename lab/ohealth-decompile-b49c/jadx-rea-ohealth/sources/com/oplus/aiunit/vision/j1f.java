package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IProjectionDelegate;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class j1f {
    public final IProjectionDelegate a;

    public j1f(IProjectionDelegate iProjectionDelegate) {
        this.a = iProjectionDelegate;
    }

    @NonNull
    public Point a(@NonNull LatLng latLng) {
        ise.l(latLng);
        try {
            return (Point) ObjectWrapper.unwrap(this.a.toScreenLocation(latLng));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}

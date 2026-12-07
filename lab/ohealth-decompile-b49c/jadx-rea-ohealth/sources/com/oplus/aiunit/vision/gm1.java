package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class gm1 {
    public static com.google.android.gms.internal.maps.zzi a;

    @NonNull
    public static fm1 a(@NonNull Bitmap bitmap) {
        ise.m(bitmap, "image must not be null");
        try {
            return new fm1(d().zzg(bitmap));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @NonNull
    public static fm1 b(int i) {
        try {
            return new fm1(d().zzk(i));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static void c(com.google.android.gms.internal.maps.zzi zziVar) {
        if (a != null) {
            return;
        }
        a = (com.google.android.gms.internal.maps.zzi) ise.m(zziVar, "delegate must not be null");
    }

    public static com.google.android.gms.internal.maps.zzi d() {
        return (com.google.android.gms.internal.maps.zzi) ise.m(a, "IBitmapDescriptorFactory is not initialized");
    }
}

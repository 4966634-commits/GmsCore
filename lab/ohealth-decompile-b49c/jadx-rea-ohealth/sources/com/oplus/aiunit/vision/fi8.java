package com.oplus.aiunit.vision;

import android.location.Location;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes7.dex */
public class fi8 {
    public static float a(LatLng latLng, LatLng latLng2) {
        float[] fArr = new float[1];
        Location.distanceBetween(latLng.latitude, latLng.longitude, latLng2.latitude, latLng2.longitude, fArr);
        return fArr[0];
    }
}

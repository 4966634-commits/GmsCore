package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.sports.map.model.TrackPoint;
import java.util.List;

/* loaded from: classes7.dex */
public interface ys9 {
    void m();

    View n(Context context, Bundle bundle, LatLng latLng);

    void o(List<TrackPoint> list, int i, int i2, int i3, Location location);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStop();

    void p(List<TrackPoint> list, int i, int i2, int i3);
}

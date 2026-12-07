package com.oplus.aiunit.vision;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.heytap.health.sport.location.amap.LocationSource;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class vza {
    public static String b = "LocationManager";
    public final LocationSource a;

    public class a extends r6 {
        public a(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            hnp.a(vza.b, "[sendLocationInfo] --> success");
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            hnp.a(vza.b, "[sendLocationInfo] --> fail, reason = " + i);
        }
    }

    public class b implements rs9<Location> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.rs9
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Location location) throws IOException {
            hnp.a(vza.b, "[getLocation] -->  result = " + location.getProvider());
            vza.this.a.I3();
            vza.this.f(location);
        }
    }

    public static class c {
        public static final vza a = new vza();
    }

    public static vza e() {
        return c.a;
    }

    public void d(Proto.WatchFaceMessage watchFaceMessage) {
        LocationSource locationSource = this.a;
        if (locationSource == null) {
            hnp.b(b, "[execute] --> mAMapLocationClient==null");
        } else {
            locationSource.N2(new b());
            this.a.l();
        }
    }

    public final void f(Location location) throws IOException {
        if (location == null) {
            return;
        }
        try {
            List<Address> fromLocation = new Geocoder(jf8.a()).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (fromLocation == null || fromLocation.isEmpty()) {
                hnp.a(b, "sen location error");
                return;
            }
            Address address = fromLocation.get(0);
            Proto.LocationEvent locationEventBuild = Proto.LocationEvent.newBuilder().setCanLocation(true).setLatitude(address.getLatitude()).setLongitude(address.getLongitude()).setProvince(address.getAdminArea()).setCity(address.getLocality()).setDistrict(address.getSubLocality()).setAddress(address.getFeatureName()).build();
            hnp.a(b, "[sendLocationInfo] --> info=" + locationEventBuild.toString());
            Proto.WatchFaceMessage watchFaceMessageC = qvo.c(6, Proto.MessageBody.newBuilder().setLocationEvent(locationEventBuild).build());
            f6c.b().i(watchFaceMessageC, new a(watchFaceMessageC));
        } catch (IOException e) {
            hnp.a(b, "sen location error:" + e.getMessage());
        }
    }

    public vza() {
        LocationSource locationSource = new LocationSource(jf8.a());
        this.a = locationSource;
        locationSource.h(false);
    }
}

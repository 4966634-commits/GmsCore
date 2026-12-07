package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Address;
import android.location.Location;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.yh8;
import java.io.IOException;

/* loaded from: classes2.dex */
public class wza {
    public static String c = "LocationManager";
    public Context a;
    public yh8 b;

    public class a extends s6 {
        public a(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            f2b.c(wza.c, "location event send success");
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            f2b.c(wza.c, "location event send fail, reason=" + i);
        }
    }

    public wza(Context context) {
        this.a = context;
    }

    public final /* synthetic */ void c(boolean z, Location location) throws IOException {
        this.b.j();
        d(location);
    }

    public final void d(Location location) throws IOException {
        if (location == null) {
            return;
        }
        Proto.LocationEvent.Builder builderNewBuilder = Proto.LocationEvent.newBuilder();
        Address addressD = this.b.d(this.a, location);
        builderNewBuilder.setCanLocation(true);
        builderNewBuilder.setLatitude(location.getLatitude());
        builderNewBuilder.setLongitude(location.getLongitude());
        if (addressD != null) {
            builderNewBuilder.setProvince(addressD.getAdminArea());
            builderNewBuilder.setCity(this.b.e(addressD));
            builderNewBuilder.setDistrict(addressD.getSubLocality());
            builderNewBuilder.setAddress(addressD.getAddressLine(0));
        }
        Proto.LocationEvent locationEventBuild = builderNewBuilder.build();
        f2b.c(c, "send to wearable location info=" + locationEventBuild.toString());
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(6, Proto.MessageBody.newBuilder().setLocationEvent(locationEventBuild).build());
        e6c.b().i(watchFaceMessageC, new a(watchFaceMessageC));
    }

    public void e() {
        if (this.b == null) {
            this.b = new yh8(this.a, new yh8.a() { // from class: com.oplus.aiunit.vision.uza
                @Override // com.oplus.aiunit.vision.yh8.a
                public final void a(boolean z, Location location) throws IOException {
                    this.a.c(z, location);
                }
            });
        }
        this.b.i();
    }
}

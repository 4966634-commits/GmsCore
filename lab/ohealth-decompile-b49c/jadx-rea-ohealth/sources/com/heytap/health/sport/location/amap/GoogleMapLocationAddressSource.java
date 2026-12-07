package com.heytap.health.sport.location.amap;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import androidx.annotation.GuardedBy;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.qs9;
import com.oplus.aiunit.vision.sza;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

@Route(path = "/lib_core/GoogleLocation")
/* loaded from: classes11.dex */
public class GoogleMapLocationAddressSource extends LocationSource {
    public io.reactivex.rxjava3.disposables.a o;

    public GoogleMapLocationAddressSource() {
        super(null);
    }

    public static String g4(double d) {
        return new DecimalFormat("0.000000", i55.c).format(d);
    }

    @Override // com.heytap.health.sport.location.amap.LocationSource
    @GuardedBy("this")
    public void R(Location location) {
        super.R(location);
        j4(location);
    }

    public final sza e4(double d, double d2) {
        return new sza(hnh.l().u("home_rank_city", ""), hnh.l().u("home_rank_location", ""), hnh.l().u("home_rank_adcode", ""), hnh.l().u("home_rank_latitude", g4(d)), hnh.l().u("home_rank_longtitude", g4(d2)));
    }

    public final sza f4(double d, double d2) throws IOException {
        try {
            List<Address> fromLocation = new Geocoder(this.j, Locale.getDefault()).getFromLocation(d, d2, 1);
            if (fromLocation != null && fromLocation.size() > 0) {
                Address address = fromLocation.get(0);
                if (address != null) {
                    return new sza(address.getLocality(), address.getSubLocality(), address.getCountryCode() == null ? "" : address.getCountryCode(), g4(d), g4(d2));
                }
                f2b.v("GoogleMapLocationAddr", "GoogleMapLocationSource decodeLocation address is null!");
                return e4(d, d2);
            }
            f2b.v("GoogleMapLocationAddr", "GoogleMapLocationSource decodeLocation addressList is null or addressList is empty!");
            return e4(d, d2);
        } catch (Exception e) {
            f2b.h("GoogleMapLocationAddr", "GoogleMapLocationSource decodeLocation Exception", e);
            return e4(d, d2);
        }
    }

    public final /* synthetic */ void h4(Location location, add addVar) throws Throwable {
        addVar.onNext(f4(location.getLatitude(), location.getLongitude()));
    }

    public final /* synthetic */ void i4(sza szaVar) throws Throwable {
        Iterator<qs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().a(szaVar);
        }
    }

    public final void j4(final Location location) {
        this.o = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bi8
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.h4(location, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.ci8
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i4((sza) obj);
            }
        });
    }
}

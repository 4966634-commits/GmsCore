package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.LocationManager;
import com.heytap.sports.map.managers.LocatePermissionHelper;

/* loaded from: classes7.dex */
public abstract class ba1 {
    public Context a;
    public a b;
    public LocationManager c;

    public interface a {
        void a();

        void b(int i);

        void onStarted();

        void onStopped();
    }

    public ba1(Context context, a aVar) {
        this.a = context;
        this.b = aVar;
    }

    public static int f(int i) {
        if (i <= 4) {
            return 0;
        }
        return i <= 7 ? 1 : 4;
    }

    public void a() {
        f2b.o("BaseGpsStatusPresenter", "BaseGpsStatusPresenter notifyOnFirstFix");
        a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void b(int i) {
        f2b.o("BaseGpsStatusPresenter", "BaseGpsStatusPresenter onSatelliteStatusChanged");
        if (this.b == null) {
            return;
        }
        if (LocatePermissionHelper.f(this.a)) {
            this.b.b(i);
        } else {
            f2b.o("BaseGpsStatusPresenter", "BaseGpsStatusPresenter onSatelliteStatusChanged no permission!");
        }
    }

    public void c() {
        f2b.o("BaseGpsStatusPresenter", "BaseGpsStatusPresenter notifyOnStarted");
        a aVar = this.b;
        if (aVar != null) {
            aVar.onStarted();
        }
    }

    public void d() {
        f2b.o("BaseGpsStatusPresenter", "BaseGpsStatusPresenter notifyOnStopped");
        a aVar = this.b;
        if (aVar != null) {
            aVar.onStopped();
        }
    }

    public abstract void e();

    public abstract void g();
}

package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ii5;
import com.oplus.aiunit.vision.imq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.yfd;

/* loaded from: classes3.dex */
public class MapView extends FrameLayout {
    public final imq i;

    public MapView(@NonNull Context context) {
        super(context);
        this.i = new imq(this, context, null);
        setClickable(true);
    }

    public void a(@NonNull yfd yfdVar) {
        ise.e("getMapAsync() must be called on the main thread");
        ise.m(yfdVar, "callback must not be null.");
        this.i.u(yfdVar);
    }

    public void b(@Nullable Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.i.c(bundle);
            if (this.i.a() == null) {
                ii5.n(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void c() {
        this.i.e();
    }

    public void d() {
        this.i.i();
    }

    public void e() {
        this.i.j();
    }

    public void f(@NonNull Bundle bundle) {
        this.i.k(bundle);
    }

    public void g() {
        this.i.l();
    }

    public void h() {
        this.i.m();
    }

    public MapView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new imq(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        setClickable(true);
    }

    public MapView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new imq(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        setClickable(true);
    }

    public MapView(@NonNull Context context, @Nullable GoogleMapOptions googleMapOptions) {
        super(context);
        this.i = new imq(this, context, googleMapOptions);
        setClickable(true);
    }
}

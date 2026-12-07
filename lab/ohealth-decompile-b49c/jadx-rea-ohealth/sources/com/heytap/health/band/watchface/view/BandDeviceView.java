package com.heytap.health.band.watchface.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.v11;

/* loaded from: classes8.dex */
public class BandDeviceView extends FrameLayout implements LifecycleOwner, LifecycleObserver {
    public ImageView i;
    public WatchFaceView j;
    public LifecycleRegistry k;

    public class a implements v11.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.v11.f
        public void a(String str) {
            inp.a("BandDeviceView", "idImagePath  = " + str);
            v11.t(BandDeviceView.this.getContext(), str, BandDeviceView.this.i);
        }
    }

    public BandDeviceView(Context context) {
        this(context, null);
    }

    public void b(String str, cto ctoVar) {
        this.j.c(str, ctoVar);
        v11.f(this, str, new a());
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.k;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public BandDeviceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BandDeviceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.band_face_view_general_watch_face, this);
        this.i = (ImageView) findViewById(R$id.iv_band);
        this.j = (WatchFaceView) findViewById(R$id.watchface_view);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.k = lifecycleRegistry;
        lifecycleRegistry.addObserver(this);
    }
}

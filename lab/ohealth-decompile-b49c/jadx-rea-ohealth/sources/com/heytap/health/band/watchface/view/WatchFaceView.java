package com.heytap.health.band.watchface.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.heytap.health.band.R$drawable;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.watchface.worldclock.ClockDialView;
import com.heytap.health.bandface.data.BandFace$city;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.xyg;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class WatchFaceView extends RoundLayout {
    public ImageView m;
    public ImageView n;
    public ClockDialView o;

    public class a implements v11.g {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.v11.g
        public void a(int i, DialOnlineBean dialOnlineBean, String str) {
            if (i == 0) {
                v11.u(WatchFaceView.this.getContext(), dialOnlineBean.getPreviewImg(), WatchFaceView.this.n);
            } else {
                WatchFaceView.this.n.setImageResource(R$drawable.band_face_default_icon);
            }
        }
    }

    public WatchFaceView(Context context) {
        this(context, null);
    }

    public void c(String str, cto ctoVar) {
        if (ctoVar == null) {
            return;
        }
        inp.a(u11.m, "show face type=" + ctoVar.j().getType());
        int type = ctoVar.j().getType();
        if (type == 0) {
            d(str, ctoVar);
        } else if (type == 1) {
            setAblumView(ctoVar);
        } else {
            if (type != 2) {
                return;
            }
            setWorldView(ctoVar);
        }
    }

    public void d(String str, cto ctoVar) {
        this.m.setVisibility(8);
        this.o.setVisibility(8);
        this.n.setVisibility(0);
        e86.a().d(str, ctoVar.j().getWatchDialId(), getContext(), new a());
    }

    public void getDialList() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setAblumView(cto ctoVar) {
        this.m.setVisibility(0);
        this.o.setVisibility(8);
        this.n.setVisibility(0);
        String strH = v11.h(ctoVar.j().getWatchDialId());
        int styleId = ctoVar.j().getVisual().getStyleId();
        int i = R$drawable.band_album0;
        this.m.setImageResource(R$drawable.band_album_style0);
        if (styleId == 1) {
            i = R$drawable.band_album1;
            this.m.setImageResource(R$drawable.band_album_style1);
        } else if (styleId == 2) {
            i = R$drawable.band_album2;
            this.m.setImageResource(R$drawable.band_album_style2);
        }
        if (TextUtils.isEmpty(strH)) {
            this.n.setImageResource(i);
            return;
        }
        xyg xygVar = new xyg();
        xygVar.j(i);
        m3a.f(getContext(), strH, this.n, xygVar);
    }

    public void setOnlineView(String str) {
        this.m.setVisibility(8);
        this.o.setVisibility(8);
        this.n.setVisibility(0);
        v11.u(getContext(), str, this.n);
    }

    public void setWorldView(cto ctoVar) {
        this.m.setVisibility(8);
        this.o.setVisibility(0);
        this.n.setVisibility(8);
        BandFace$city city = ctoVar.j().getCity();
        this.o.m(TimeZone.getTimeZone(rdn.i(city.getTimezone())), city.getName());
    }

    public WatchFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.band_layout_watchface, this);
        this.m = (ImageView) findViewById(R$id.iv_album_style);
        this.n = (ImageView) findViewById(R$id.iv_album_background);
        this.o = (ClockDialView) findViewById(R$id.view_clock);
    }
}

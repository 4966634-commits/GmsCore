package com.heytap.health.band.watchface.worldclock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.band.R$color;
import com.heytap.health.band.R$drawable;
import com.heytap.health.base.R$font;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.rdn;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class ClockDialView extends View {
    public TextPaint i;
    public TextPaint j;
    public TimeZone k;
    public SimpleDateFormat l;
    public boolean m;
    public boolean n;
    public Calendar o;
    public String p;
    public String q;
    public ContentObserver r;
    public boolean s;
    public boolean t;
    public final BroadcastReceiver u;
    public final Runnable v;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ClockDialView.this.s) {
                return;
            }
            if (ClockDialView.this.p == null && "android.intent.action.TIMEZONE_CHANGED".equals(intent.getAction())) {
                ClockDialView.this.g(intent.getStringExtra("time-zone"));
            } else if (!ClockDialView.this.n && ("android.intent.action.TIME_TICK".equals(intent.getAction()) || "android.intent.action.TIME_SET".equals(intent.getAction()))) {
                return;
            }
            ClockDialView.this.i();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ClockDialView.this.s) {
                return;
            }
            ClockDialView.this.i();
            long jUptimeMillis = SystemClock.uptimeMillis();
            ClockDialView.this.getHandler().postAtTime(ClockDialView.this.v, jUptimeMillis + (1000 - (jUptimeMillis % 1000)));
        }
    }

    public class c extends ContentObserver {
        public c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            ClockDialView.this.i();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            ClockDialView.this.i();
        }
    }

    public ClockDialView(Context context) {
        this(context, null);
    }

    public final void g(String str) {
        if (str != null) {
            TimeZone timeZone = TimeZone.getTimeZone(str);
            this.k = timeZone;
            this.o = Calendar.getInstance(timeZone);
        } else {
            this.k = TimeZone.getDefault();
            this.o = Calendar.getInstance();
        }
        this.o.setFirstDayOfWeek(2);
    }

    public String getTimeZone() {
        return this.p;
    }

    public TimeZone getTimeZoneObj() {
        return this.k;
    }

    public final String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() <= 12) {
            return str;
        }
        return str.substring(0, 10) + "...";
    }

    public final void i() {
        this.o.setTimeInMillis(System.currentTimeMillis());
        invalidate();
    }

    public final void j() {
        if (this.m) {
            if (this.r == null) {
                this.r = new c(getHandler());
            }
            getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("time_12_24"), true, this.r);
        }
    }

    public final void k() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        orf.b(getContext(), this.u, intentFilter, null, getHandler(), 2);
    }

    public void l(String str, String str2) {
        this.q = str2;
        setTimeZone(str);
    }

    public void m(TimeZone timeZone, String str) {
        this.q = str;
        this.p = timeZone.getID();
        this.k = timeZone;
        Calendar calendar = Calendar.getInstance(timeZone);
        this.o = calendar;
        calendar.setFirstDayOfWeek(2);
        i();
    }

    public final void n() {
        if (this.r != null) {
            getContext().getContentResolver().unregisterContentObserver(this.r);
        }
    }

    public final void o() {
        getContext().unregisterReceiver(this.u);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.m) {
            return;
        }
        this.m = true;
        k();
        j();
        g(this.p);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.m) {
            o();
            n();
            this.m = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getWidth() / 2, 0.0f);
        String str = DateFormat.is24HourFormat(getContext()) ? "HH:mm" : "hh:mm";
        if (TextUtils.isEmpty(this.q)) {
            String string = DateFormat.format(str, Calendar.getInstance()).toString();
            this.i.setTextSize(getHeight() * 0.115f);
            this.i.setColor(getResources().getColor(R$color.band_face_clock_time));
            canvas.drawText(string, (-this.i.measureText(string)) / 2.0f, getHeight() * 0.28f, this.i);
            String strH = h(rdn.c());
            this.j.setTextSize(getHeight() * 0.068f);
            TextPaint textPaint = this.j;
            Resources resources = getResources();
            int i = R$color.band_face_clock_city;
            textPaint.setColor(resources.getColor(i));
            canvas.drawText(strH, (-this.j.measureText(strH)) / 2.0f, getHeight() * 0.3956f, this.j);
            if (!DateFormat.is24HourFormat(getContext())) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CmcdData.OBJECT_TYPE_AUDIO_ONLY, Locale.ENGLISH);
                this.l = simpleDateFormat;
                String str2 = simpleDateFormat.format(Calendar.getInstance().getTime());
                this.i.setTextSize(getHeight() * 0.061f);
                this.i.setColor(getResources().getColor(i));
                canvas.drawText(str2, (-this.i.measureText(str2)) / 2.0f, getHeight() * 0.464f, this.i);
            }
            this.l = new SimpleDateFormat(ExifInterface.LONGITUDE_EAST, Locale.ENGLISH);
            String str3 = this.l.format(this.o.getTime()).toUpperCase() + " " + String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(this.o.get(5)));
            this.i.setTextSize(getHeight() * 0.082f);
            this.i.setColor(-1);
            canvas.drawText(str3, (-this.i.measureText(str3)) / 2.0f, getHeight() * 0.737f, this.i);
            return;
        }
        String string2 = DateFormat.format(str, Calendar.getInstance()).toString();
        this.i.setTextSize(getHeight() * 0.115f);
        TextPaint textPaint2 = this.i;
        Resources resources2 = getResources();
        int i2 = R$color.band_face_clock_time;
        textPaint2.setColor(resources2.getColor(i2));
        canvas.drawText(string2, (-this.i.measureText(string2)) / 2.0f, getHeight() * 0.197f, this.i);
        String strH2 = h(rdn.c());
        this.j.setTextSize(getHeight() * 0.068f);
        TextPaint textPaint3 = this.j;
        Resources resources3 = getResources();
        int i3 = R$color.band_face_clock_city;
        textPaint3.setColor(resources3.getColor(i3));
        canvas.drawText(strH2, (-this.j.measureText(strH2)) / 2.0f, getHeight() * 0.279f, this.j);
        if (!DateFormat.is24HourFormat(getContext())) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(CmcdData.OBJECT_TYPE_AUDIO_ONLY, Locale.ENGLISH);
            this.l = simpleDateFormat2;
            String str4 = simpleDateFormat2.format(Calendar.getInstance().getTime());
            this.i.setTextSize(getHeight() * 0.061f);
            this.i.setColor(getResources().getColor(i3));
            canvas.drawText(str4, (-this.i.measureText(str4)) / 2.0f, getHeight() * 0.354f, this.i);
        }
        if (!TextUtils.isEmpty(this.q)) {
            String string3 = DateFormat.format(str, this.o).toString();
            this.i.setTextSize(getHeight() * 0.115f);
            this.i.setColor(getResources().getColor(i2));
            canvas.drawText(string3, (-this.i.measureText(string3)) / 2.0f, getHeight() * 0.588f, this.i);
            String str5 = this.q;
            if (str5 == null) {
                str5 = "";
            }
            this.j.setTextSize(getHeight() * 0.068f);
            this.j.setColor(getResources().getColor(i3));
            String strH3 = h(str5);
            canvas.drawText(strH3, (-this.j.measureText(strH3)) / 2.0f, getHeight() * 0.67f, this.j);
            if (!DateFormat.is24HourFormat(getContext())) {
                String str6 = this.o.get(9) == 0 ? "AM" : "PM";
                this.i.setTextSize(getHeight() * 0.061f);
                this.i.setColor(getResources().getColor(i3));
                canvas.drawText(str6, (-this.i.measureText(str6)) / 2.0f, getHeight() * 0.745f, this.i);
            }
        }
        this.l = new SimpleDateFormat(ExifInterface.LONGITUDE_EAST, Locale.ENGLISH);
        String str7 = this.l.format(Calendar.getInstance().getTime()).toUpperCase() + " " + String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Calendar.getInstance().get(5)));
        this.i.setTextSize(getHeight() * 0.082f);
        this.i.setColor(-1);
        canvas.drawText(str7, (-this.i.measureText(str7)) / 2.0f, getHeight() * 0.918f, this.i);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        boolean z2 = this.n;
        if (z2 || !z) {
            if (!z2 || z) {
                return;
            }
            this.n = false;
            getHandler().removeCallbacks(this.v);
            return;
        }
        this.n = true;
        if (this.t) {
            this.v.run();
        } else {
            i();
        }
    }

    public void setTimeZone(String str) {
        this.p = str;
        g(str);
        i();
    }

    public ClockDialView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setBackgroundResource(R$drawable.band_dial_clock_bg);
        this.i.setTypeface(ResourcesCompat.getFont(getContext(), R$font.opposans_en_os_medium));
        this.j.setTypeface(ResourcesCompat.getFont(getContext(), R$font.x_type301_bold));
    }

    public ClockDialView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new TextPaint(1);
        this.j = new TextPaint(1);
        this.t = false;
        this.u = new a();
        this.v = new b();
    }
}

package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0002\u0014\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0005R\"\u0010'\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0015R\"\u0010+\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010\u0015R\"\u00100\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u001cR\u0016\u00102\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104R\"\u00109\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010%\"\u0004\b8\u0010\u0015R$\u0010?\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010;\u001a\u0004\b<\u0010=\"\u0004\b6\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010A¨\u0006C"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/j;", "Lcom/oplus/aiunit/vision/o6;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "j", "()V", CmcdData.STREAM_TYPE_LIVE, "Landroid/location/Location;", "location", "onLocationChanged", "(Landroid/location/Location;)V", "", "useProvider", "k", "(Ljava/lang/String;)V", "", "timeout", "b", "(J)V", "Landroid/location/LocationManager;", "d", "()Landroid/location/LocationManager;", "", "errorCode", "e", "(I)V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "J", "getGpsTimeout", "()J", "setGpsTimeout", "gpsTimeout", "c", "getNetworkTimeout", CmcdData.STREAMING_FORMAT_HLS, "networkTimeout", "I", "getProvider", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "provider", "Ljava/lang/String;", "currentUseProvider", "", "Z", "isLocationStarted", "g", "getIntervalTimeMs", "setIntervalTimeMs", "intervalTimeMs", "Lcom/heytap/device/data/sporthealth/receive/j$b;", "Lcom/heytap/device/data/sporthealth/receive/j$b;", "getLocationCallback", "()Lcom/heytap/device/data/sporthealth/receive/j$b;", "(Lcom/heytap/device/data/sporthealth/receive/j$b;)V", "locationCallback", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
/* loaded from: classes8.dex */
public final class j implements o6 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public long gpsTimeout;

    /* renamed from: c, reason: from kotlin metadata */
    public long networkTimeout;

    /* renamed from: d, reason: from kotlin metadata */
    public int provider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String currentUseProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isLocationStarted;

    /* renamed from: g, reason: from kotlin metadata */
    public long intervalTimeMs;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public b locationCallback;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Handler mHandler;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/j$b;", "", "Landroid/location/Location;", "location", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/location/Location;)V", "", "errorCode", "onFail", "(I)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull Location location);

        void onFail(int errorCode);
    }

    public j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.gpsTimeout = 20000L;
        this.networkTimeout = 10000L;
        this.provider = 1;
        this.currentUseProvider = "gps";
        this.intervalTimeMs = 1000L;
    }

    public static final void c(long j, j jVar) {
        f2b.o("HeytapLocationClient", "On timeout， time=" + j);
        jVar.f();
    }

    public final void b(final long timeout) {
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        f2b.o("HeytapLocationClient", "Add timeoutCheck， timeout=" + timeout);
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.dd9
                @Override // java.lang.Runnable
                public final void run() {
                    com.heytap.device.data.sporthealth.receive.j.c(timeout, this);
                }
            }, timeout);
        }
    }

    public final LocationManager d() {
        Object systemService = this.context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return (LocationManager) systemService;
    }

    public final void e(int errorCode) {
        l();
        b bVar = this.locationCallback;
        if (bVar != null) {
            bVar.onFail(errorCode);
        }
    }

    public final void f() {
        Location lastKnownLocation;
        if (this.provider == 3 && Intrinsics.areEqual(this.currentUseProvider, "gps")) {
            this.currentUseProvider = "network";
            k("network");
            return;
        }
        if (!Intrinsics.areEqual(this.currentUseProvider, "network") || (lastKnownLocation = d().getLastKnownLocation(this.currentUseProvider)) == null || System.currentTimeMillis() - lastKnownLocation.getTime() >= 120000) {
            e(3);
            return;
        }
        f2b.o("HeytapLocationClient", "Use last known location, time=" + lastKnownLocation.getTime());
        onLocationChanged(lastKnownLocation);
    }

    public final void g(@Nullable b bVar) {
        this.locationCallback = bVar;
    }

    public final void h(long j) {
        this.networkTimeout = j;
    }

    public final void i(int i) {
        this.provider = i;
    }

    public final void j() {
        if (this.isLocationStarted) {
            return;
        }
        int i = this.provider;
        String str = "gps";
        if (i != 1 && i == 2) {
            str = "network";
        }
        this.currentUseProvider = str;
        k(str);
    }

    public final void k(String useProvider) {
        if (ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            e(1);
            return;
        }
        if (!d().isProviderEnabled(useProvider)) {
            if (this.provider != 3 || !Intrinsics.areEqual(this.currentUseProvider, "gps")) {
                e(2);
                return;
            } else {
                this.currentUseProvider = "network";
                k("network");
                return;
            }
        }
        l();
        this.isLocationStarted = true;
        d().requestLocationUpdates(useProvider, this.intervalTimeMs, 0.0f, this);
        f2b.o("HeytapLocationClient", "Start location currentUseProvider=" + this.currentUseProvider + " interval=" + this.intervalTimeMs + " provider=" + this.provider);
        if (Intrinsics.areEqual(useProvider, "gps")) {
            b(this.gpsTimeout);
        } else if (Intrinsics.areEqual(useProvider, "network")) {
            b(this.networkTimeout);
        } else {
            f2b.g("HeytapLocationClient", "Unknown location provider");
        }
    }

    public final void l() {
        if (this.isLocationStarted) {
            d().removeUpdates(this);
            this.isLocationStarted = false;
        }
    }

    @Override // com.oplus.aiunit.vision.o6, android.location.LocationListener
    public void onLocationChanged(@NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        f2b.o("HeytapLocationClient", "removeCallbacksAndMessages");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        b bVar = this.locationCallback;
        if (bVar != null) {
            bVar.a(location);
        }
    }
}

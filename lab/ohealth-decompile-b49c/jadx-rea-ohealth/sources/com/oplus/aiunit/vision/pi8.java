package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.media3.common.C;
import com.heytap.health.device_data_sync.IWsportService;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sportwatch.proto.GpsData;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class pi8 extends j7 implements LocationListener {
    public static final Object t = new Object();
    public int j;
    public boolean l;
    public int m;
    public boolean o;
    public int p;
    public String q;
    public Location r;
    public long s;
    public List<GpsData.Location> h = new ArrayList();
    public boolean i = false;
    public Handler n = new a(Looper.getMainLooper());
    public final LocationManager k = (LocationManager) jf8.a().getSystemService("location");

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                pi8.this.o = false;
                pi8.this.i = false;
                fjm.c(" 定位失败 --  定位超时  ---->>>> ");
                pi8.this.M();
                GpsData.GpsRsp.Builder code = GpsData.GpsRsp.newBuilder().setCode(124004);
                pi8 pi8Var = pi8.this;
                pi8Var.s(pi8Var.c(pi8Var.g()[0], code.build().toByteArray()));
                return;
            }
            if (i == 3) {
                fjm.c("DFJ.AbsCourier", " 已经两分钟没收到GPS数据更新了 >>> ");
                if (ml0.q()) {
                    fjm.c("请求 GPS 回传坐标列表 失败,原因 省电模式下 无法获取GPS数据  >>>");
                    GpsData.GpsRsp.Builder code2 = GpsData.GpsRsp.newBuilder().setCode(124004);
                    pi8 pi8Var2 = pi8.this;
                    pi8Var2.s(pi8Var2.c(pi8Var2.g()[0], code2.build().toByteArray()));
                    pi8.this.M();
                    return;
                }
                fjm.c("非省电模式下 可能进入室内 超过3分钟没收到GPS数据更新  >>>");
                GpsData.GpsRsp.Builder code3 = GpsData.GpsRsp.newBuilder().setCode(124004);
                pi8 pi8Var3 = pi8.this;
                pi8Var3.s(pi8Var3.c(pi8Var3.g()[0], code3.build().toByteArray()));
                pi8.this.M();
            }
        }
    }

    public class b implements up4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NotNull Node node) {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            pi8.this.n.removeCallbacksAndMessages(null);
            if (pi8.this.i) {
                fjm.a("连接断开 关闭定位");
                pi8.this.M();
            }
        }
    }

    public pi8() {
        lo4.devicePrimary.nodeApi.h(new b());
    }

    public final boolean C() {
        boolean zIsProviderEnabled = this.k.isProviderEnabled("gps");
        boolean zIsProviderEnabled2 = this.k.isProviderEnabled("network");
        fjm.a(" check canLocationEnable (gps,network) " + zIsProviderEnabled + Consistents.CONTACT_DOS + zIsProviderEnabled2);
        return zIsProviderEnabled || zIsProviderEnabled2;
    }

    public final boolean D() {
        return zde.j(13, "android.permission.ACCESS_FINE_LOCATION") && zde.j(13, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public final void E(Location location, boolean z) {
        if (location == null) {
            fjm.c("定位数据为空 -->>> " + location);
            return;
        }
        synchronized (t) {
            try {
                GpsData.Location.Builder longitude = GpsData.Location.newBuilder().setTimestamp((int) (location.getTime() / 1000)).setSpeed((int) location.getSpeed()).setAccuracy((int) location.getAccuracy()).setLatitude(G(location.getLatitude())).setLongitude(G(location.getLongitude()));
                if (z) {
                    longitude.setState(2);
                }
                this.h.add(longitude.build());
                if (this.h.size() > 180) {
                    fjm.c("GPS数据收集超过180 可能是手表忘记关闭定位了 自动结束定位 -->>> ");
                    M();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void F() {
        fjm.a("<doRequestLocation>  LocationManagerService ---> ", Thread.currentThread().getName(), this.k, this);
        I(new Runnable() { // from class: com.oplus.aiunit.vision.oi8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.H();
            }
        });
    }

    public final float G(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0f;
    }

    public final /* synthetic */ void H() {
        this.k.removeUpdates(this);
        this.k.requestLocationUpdates(this.q, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 0.0f, this);
        ((IWsportService) u1.c().g(IWsportService.class)).h2(true);
    }

    public final void I(Runnable runnable) {
        this.n.post(runnable);
    }

    public final void J() {
        synchronized (t) {
            fjm.a("请求 GPS 点 定位成功--> 发送数据 : " + this.h.size());
            GpsData.GpsRsp gpsRspBuild = GpsData.GpsRsp.newBuilder().setCode(200000).addAllLocations(this.h).build();
            this.c = gpsRspBuild;
            s(c(g()[0], gpsRspBuild.toByteArray()));
            this.h.clear();
        }
    }

    @SuppressLint({"MissingPermission"})
    public final boolean K() {
        this.n.removeCallbacksAndMessages(null);
        if (!this.i) {
            this.l = true;
            Criteria criteria = new Criteria();
            criteria.setSpeedRequired(true);
            criteria.setCostAllowed(false);
            criteria.setBearingRequired(false);
            criteria.setAltitudeRequired(false);
            if (this.j == 2) {
                fjm.a("开启 高精度 定位 ================");
                criteria.setAccuracy(1);
            }
            if (this.j == 1) {
                fjm.a("开启 低功耗 定位 ================");
                criteria.setPowerRequirement(1);
            }
            this.q = null;
            int i = this.p;
            if (i == 1 || i == 0) {
                this.q = "gps";
                if (!this.k.isProviderEnabled("gps")) {
                    fjm.c("开启定位失败 原因  GPS_PROVIDER disable  >>> " + this.p);
                    return false;
                }
            } else if (i == 2) {
                this.q = "network";
                if (!this.k.isProviderEnabled("network")) {
                    fjm.c("开启定位失败 原因  NETWORK_PROVIDER disable  >>> " + this.p);
                    return false;
                }
            }
            if (this.q != null) {
                fjm.a("startLocation --> 定位方式 ===============>> " + this.q);
                this.i = true;
                F();
                return true;
            }
            L();
        }
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public final void L() {
        boolean zIsProviderEnabled = this.k.isProviderEnabled("network");
        boolean zIsProviderEnabled2 = this.k.isProviderEnabled("gps");
        if (zIsProviderEnabled && zIsProviderEnabled2) {
            fjm.a(" startLocationAutoProvider --> 定位方式 ===============>> 网络+GPS ");
            this.i = true;
            this.q = "gps";
        } else if (zIsProviderEnabled) {
            fjm.a(" startLocationAutoProvider --> 定位方式 ===============>> 网络 ");
            this.i = true;
            this.q = "network";
        } else {
            fjm.a(" startLocationAutoProvider --> 定位方式 ===============>> GPS ");
            this.i = true;
            this.q = "gps";
        }
        F();
    }

    public final void M() {
        fjm.a("<stopLocation> LocationManagerService ---> ", Thread.currentThread().getName(), this.k, this);
        this.i = false;
        this.l = false;
        this.k.removeUpdates(this);
        this.n.removeCallbacksAndMessages(null);
        ((IWsportService) u1.c().g(IWsportService.class)).h2(false);
    }

    @Override // com.oplus.aiunit.vision.e6
    public int[] g() {
        return new int[]{1035};
    }

    @Override // com.oplus.aiunit.vision.e6
    public void n(MessageEvent messageEvent) {
        GpsData.GpsReq from;
        boolean zIsEmpty;
        try {
            from = GpsData.GpsReq.parseFrom(messageEvent.getData());
            n9o.e(from);
        } catch (Exception e) {
            fjm.c(n9o.a(e));
        }
        if (!D()) {
            fjm.c("请求 GPS 协议 失败,原因 没允许必要的权限 >>>");
            s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124003).build().toByteArray()));
            return;
        }
        int reqType = from.getReqType();
        this.j = reqType;
        if (reqType == 1 || reqType == 2) {
            this.p = from.getProvider();
            synchronized (t) {
                this.h.clear();
            }
            if (this.i) {
                fjm.a("请求 GPS 协议 具备开启定位的条件，定位之前已开启 >>>");
                s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(100000).build().toByteArray()));
                return;
            } else if (!C() || !K()) {
                fjm.c("请求 GPS 协议 失败,原因 网络GPS没打开 >>>");
                s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124003).build().toByteArray()));
                return;
            } else {
                this.o = true;
                this.n.removeMessages(1);
                this.n.sendEmptyMessageDelayed(1, 30000L);
                fjm.a("请求 GPS 协议 具备开启定位的条件，超时检测定位是否成功 >>>");
                return;
            }
        }
        if (reqType != 3) {
            if (reqType == 4) {
                fjm.a("请求 GPS 实时回传坐标");
                synchronized (t) {
                    this.h.clear();
                }
                if (this.i) {
                    s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(100000).build().toByteArray()));
                    return;
                } else {
                    fjm.c("请求 GPS 实时回传坐标 失败,原因 没开启过定位 >>>");
                    s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124003).build().toByteArray()));
                    return;
                }
            }
            fjm.a("请求 GPS 结束定位");
            if (!this.i) {
                fjm.c("请求 GPS 结束定位 失败,原因 没开启过定位 >>>");
                s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124003).build().toByteArray()));
                return;
            }
            this.i = false;
            synchronized (t) {
                this.h.clear();
            }
            M();
            s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(100000).build().toByteArray()));
            return;
        }
        fjm.a("请求 GPS 回传坐标列表 是否有开始定位 :" + this.i);
        if (!this.i) {
            fjm.c("请求 GPS 回传坐标列表 失败,原因 没开启过定位 >>>");
            s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124003).build().toByteArray()));
            return;
        }
        if (!this.l) {
            fjm.c("请求 GPS 回传坐标列表 失败,原因 定位权限被关了 >>>");
            s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124004).build().toByteArray()));
            return;
        }
        synchronized (t) {
            zIsEmpty = this.h.isEmpty();
        }
        if (!zIsEmpty) {
            J();
            return;
        }
        if (this.s != 0 && System.currentTimeMillis() - this.s >= 180000) {
            fjm.d("请求 GPS 回传坐标列表 , 没请求的时候发现 最新的GPS数据超过3分钟 关闭GPS >>>");
            s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124004).build().toByteArray()));
            M();
            return;
        }
        int i = this.m + 1;
        this.m = i;
        if (i > 4) {
            this.m = 0;
            boolean zQ = ml0.q();
            if (zQ) {
                fjm.c("请求 GPS 回传坐标列表 失败,原因 省电模式下 无法获取GPS数据  >>>");
                s(c(g()[0], GpsData.GpsRsp.newBuilder().setCode(124004).build().toByteArray()));
                M();
                return;
            }
            fjm.d("检查 是否开启省电模式，并未开启省电模式 >>>", Boolean.valueOf(zQ));
        }
        fjm.d("请求 GPS 回传坐标列表 , 没有收集到最新的定位信息 返回最近的一条定位数据 >>>", Integer.valueOf(this.m));
        E(this.r, true);
        J();
        return;
        fjm.c(n9o.a(e));
    }

    @Override // android.location.LocationListener
    @SuppressLint({"MissingPermission"})
    public void onLocationChanged(Location location) {
        this.m = 0;
        this.r = location;
        this.s = System.currentTimeMillis();
        if (this.o) {
            this.n.removeMessages(1);
            fjm.a("手表请求定位 成功收到系统定位回调 告诉手表定位成功 --->> " + location.getTime());
            this.o = false;
            s(c(g()[0], ((GpsData.GpsRsp) i(GpsData.GpsRsp.newBuilder().setCode(200000).build())).toByteArray()));
        }
        fjm.a("collectGps 收到定位回调 --->> " + location.getTime(), Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
        E(location, false);
        if (this.j == 4) {
            J();
        }
        if (this.i) {
            this.n.removeMessages(3);
            this.n.sendEmptyMessageDelayed(3, 180000L);
        } else {
            fjm.a("已经请求了关闭定位，主动关闭定位--> ");
            M();
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        fjm.c("onProviderDisabled--> " + str);
        if (C()) {
            return;
        }
        M();
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        fjm.c("onProviderEnabled--> " + str);
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.e6
    public void p(Node node) {
        super.p(node);
        if (this.i) {
            M();
            fjm.a("onPeerDisconnected 结束定位 -> " + this.i);
        }
    }
}

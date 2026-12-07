package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class xae {
    public double d;
    public double e;
    public double f;
    public double g;
    public double h;
    public double i;
    public double j;
    public double k;
    public double l;
    public double m;
    public double n;
    public double o;
    public double p;
    public double q;
    public int a = 3;
    public float b = 0.3f;
    public float c = 10.0f;
    public double r = AudioStats.AUDIO_AMPLITUDE_NONE;
    public double s = AudioStats.AUDIO_AMPLITUDE_NONE;

    public static double a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        double d = latLng.longitude;
        double d2 = latLng2.longitude;
        double d3 = latLng.latitude;
        double d4 = latLng2.latitude;
        double d5 = latLng3.longitude;
        double d6 = d5 - d2;
        double d7 = latLng3.latitude;
        double d8 = d7 - d4;
        double d9 = (((d - d2) * d6) + ((d3 - d4) * d8)) / ((d6 * d6) + (d8 * d8));
        if (d9 >= AudioStats.AUDIO_AMPLITUDE_NONE && (d2 != d5 || d4 != d7)) {
            if (d9 > 1.0d) {
                d4 = d7;
                d2 = d5;
            } else {
                d2 += d6 * d9;
                d4 += d9 * d8;
            }
        }
        return fi8.a(latLng, new LatLng(d4, d2));
    }

    public static LatLng b(List<LatLng> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public final void c() {
        this.j = 0.001d;
        this.k = 0.001d;
        this.l = 5.698402909980532E-4d;
        this.m = 5.698402909980532E-4d;
    }

    public final LatLng d(double d, double d2, double d3, double d4) {
        this.d = d;
        this.e = d2;
        double d5 = this.j;
        double d6 = this.l;
        double dSqrt = Math.sqrt((d5 * d5) + (d6 * d6)) + this.s;
        this.n = dSqrt;
        double d7 = this.j;
        double dSqrt2 = Math.sqrt((dSqrt * dSqrt) / ((dSqrt * dSqrt) + (d7 * d7))) + this.r;
        this.p = dSqrt2;
        double d8 = this.e;
        double d9 = this.d;
        this.h = ((d8 - d9) * dSqrt2) + d9;
        double d10 = this.n;
        this.l = Math.sqrt((1.0d - dSqrt2) * d10 * d10);
        this.f = d3;
        this.g = d4;
        double d11 = this.k;
        double d12 = this.m;
        double dSqrt3 = Math.sqrt((d11 * d11) + (d12 * d12)) + this.s;
        this.o = dSqrt3;
        double d13 = this.k;
        double dSqrt4 = Math.sqrt((dSqrt3 * dSqrt3) / ((dSqrt3 * dSqrt3) + (d13 * d13))) + this.r;
        this.q = dSqrt4;
        double d14 = this.g;
        double d15 = this.f;
        this.i = ((d14 - d15) * dSqrt4) + d15;
        double d16 = 1.0d - dSqrt4;
        double d17 = this.o;
        this.m = Math.sqrt(d16 * d17 * d17);
        return new LatLng(this.i, this.h);
    }

    public final List<LatLng> e(List<LatLng> list, int i) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 2) {
            c();
            LatLng latLng = list.get(0);
            arrayList.add(latLng);
            for (int i2 = 1; i2 < list.size(); i2++) {
                LatLng latLngF = f(latLng, list.get(i2), i);
                if (latLngF != null) {
                    arrayList.add(latLngF);
                    latLng = latLngF;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a A[PHI: r1
  0x001a: PHI (r1v5 int) = (r1v0 int), (r1v1 int) binds: [B:12:0x0018, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0023 A[LOOP:0: B:18:0x0021->B:19:0x0023, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LatLng f(LatLng latLng, LatLng latLng2, int i) {
        int i2;
        if (this.j == AudioStats.AUDIO_AMPLITUDE_NONE || this.k == AudioStats.AUDIO_AMPLITUDE_NONE) {
            c();
        }
        LatLng latLngD = null;
        if (latLng != null && latLng2 != null) {
            int i3 = 1;
            if (i < 1) {
                i = i3;
                i2 = 0;
                while (i2 < i) {
                    latLngD = d(latLng.longitude, latLng2.longitude, latLng.latitude, latLng2.latitude);
                    i2++;
                    latLng2 = latLngD;
                }
            } else {
                i3 = 5;
                if (i > 5) {
                }
                i2 = 0;
                while (i2 < i) {
                }
            }
        }
        return latLngD;
    }

    public List<LatLng> g(List<LatLng> list) {
        f2b.c("PathSmoothTool", "originlist: " + list.size());
        List<LatLng> listJ = j(list);
        f2b.c("PathSmoothTool", "list: " + listJ.size());
        List<LatLng> listE = e(listJ, this.a);
        f2b.c("PathSmoothTool", "afterList: " + listE.size());
        List<LatLng> listI = i(listE, this.b);
        f2b.c("PathSmoothTool", "pathoptimizeList: " + listI.size());
        if (listI.size() != 0) {
            return listI;
        }
        f2b.c("PathSmoothTool", "pathoptimizeList zero");
        return list;
    }

    public final List<LatLng> h(List<LatLng> list, float f) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            LatLng latLngB = b(arrayList);
            LatLng latLng = list.get(i);
            if (latLngB == null || i == list.size() - 1) {
                arrayList.add(latLng);
            } else if (a(latLng, latLngB, list.get(i + 1)) < f) {
                arrayList.add(latLng);
            }
        }
        return arrayList;
    }

    public final List<LatLng> i(List<LatLng> list, float f) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            LatLng latLngB = b(arrayList);
            LatLng latLng = list.get(i);
            if (latLngB == null || i == list.size() - 1) {
                arrayList.add(latLng);
            } else if (a(latLng, latLngB, list.get(i + 1)) > f) {
                arrayList.add(latLng);
            }
        }
        return arrayList;
    }

    public List<LatLng> j(List<LatLng> list) {
        return h(list, this.c);
    }

    public void k(int i) {
        this.a = i;
    }
}

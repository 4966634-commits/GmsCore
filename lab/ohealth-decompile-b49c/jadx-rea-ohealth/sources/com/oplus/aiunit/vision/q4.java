package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSUserGender;
import com.lifesense.plugin.ble.data.tracker.setting.ATDistanceFormat;
import com.lifesense.plugin.ble.data.tracker.setting.ATEncourageType;
import com.lifesense.plugin.ble.data.tracker.setting.ATTimeFormat;

/* loaded from: classes7.dex */
public class q4 {
    public String A;
    public String B;
    public String a;
    public String b;

    @Deprecated
    public String c;
    public byte d = 1;
    public float e;
    public float f;
    public float g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public String m;

    @Deprecated
    public byte n;
    public ATDistanceFormat o;
    public ATTimeFormat p;
    public int q;
    public LSUserGender r;
    public int s;
    public boolean t;
    public String u;
    public ATEncourageType v;

    @Deprecated
    public int w;

    @Deprecated
    public boolean x;
    public boolean y;
    public String z;

    public String a() {
        return "{ height=" + this.f + "; weight=" + this.g + "; gender=" + this.r + "}";
    }

    public synchronized String b() {
        return this.A;
    }

    public synchronized String c() {
        return this.z;
    }

    public float d() {
        return this.f;
    }

    public ATEncourageType e() {
        return this.v;
    }

    public float f() {
        return this.j;
    }

    public float g() {
        return this.k;
    }

    public float h() {
        return this.l;
    }

    public int i() {
        return this.i;
    }

    public float j() {
        return this.g;
    }

    public boolean k() {
        return this.x;
    }

    public boolean l() {
        return this.y;
    }

    public void m(boolean z) {
        this.x = z;
    }

    public synchronized void n(String str) {
        this.A = str;
    }

    public synchronized void o(String str) {
        this.z = str;
    }

    public void p(boolean z) {
        this.y = z;
    }

    public void q(float f) {
        this.f = f;
    }

    public void r(int i) {
        this.w = i;
    }

    public void s(ATEncourageType aTEncourageType) {
        this.v = aTEncourageType;
    }

    public void t(int i) {
        this.i = i;
    }

    public String toString() {
        return "ATUserInfo [deviceId=" + this.a + ", broadcastId=" + this.b + ", memberId=" + this.c + ", productUserNumber=" + ((int) this.d) + ", stride=" + this.e + ", height=" + this.f + ", weight=" + this.g + ", weekStart=" + this.h + ", weekTargetSteps=" + this.i + ", weekTargetCalories=" + this.j + ", weekTargetDistance=" + this.k + ", weekTargetExerciseAmount=" + this.l + ", weightUnit=" + this.m + ", unit=" + ((int) this.n) + ", lengthUnit=" + this.o + ", hourSystem=" + this.p + ", age=" + this.q + ", userGender=" + this.r + ", athleteActivityLevel=" + this.s + ", isAthlete=" + this.t + ", macAddress=" + this.u + ", targetState=" + this.v + ", previousDeviceSteps=" + this.w + ", isClearData=" + this.x + ", enableHeartRateDetect=" + this.y + ", disableDetectStartTime=" + this.z + ", disableDetectEndTime=" + this.A + ", productModel=" + this.B + "]";
    }

    public void u(float f) {
        this.g = f;
    }
}

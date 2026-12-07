package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;

/* loaded from: classes11.dex */
public class c36 {

    @SerializedName("sportsDoubleVoiceBroadcast")
    private o A;

    @SerializedName("tumble")
    private r B;

    @SerializedName("regularEarlyBedtime")
    private y C;

    @SerializedName("sunshineDuration")
    private h0 D;

    @SerializedName("newGoalSettingSelected")
    private v E;

    @SerializedName(RecordCombinedLineChart.KEY_HEART_RATE)
    private u a;

    @SerializedName("AFib")
    private a b;

    @SerializedName(DBAssessmentRecord.SPO2)
    private b0 c;

    @SerializedName("sportsAutoRecognize")
    private iyk d;

    @SerializedName("osa")
    private w e;

    @SerializedName("sleepRem")
    private z f;

    @SerializedName("breatheRate")
    private k g;

    @SerializedName("spo2AllDayMonitor")
    private a0 h;

    @SerializedName("spo2LowWarning")
    private c0 i;

    @SerializedName("sportsVoiceBroadcast")
    private f0 j;

    @SerializedName("buttonToPauseOrResume")
    private l k;

    @SerializedName("sedentary")
    private dvh l;

    @SerializedName("stress")
    private xhl m;

    @SerializedName("activityGoalComplete")
    private i n;

    @SerializedName("activityPraise")
    private j o;

    @SerializedName("healthDailyReport")
    private s p;

    @SerializedName("healthWeekReport")
    private t q;

    @SerializedName("sportsHeartRate")
    private e0 r;

    @SerializedName("quietHeartRate")
    private x s;

    @SerializedName("sportsAutoPause")
    private d0 t;

    @SerializedName("continueSportReminder")
    private n u;

    @SerializedName("endSportReminder")
    private p v;

    @SerializedName("step")
    private g0 w;

    @SerializedName("calorie")
    private m x;

    @SerializedName("exerciseTimeGoal")
    private q y;

    @SerializedName("activityGoal")
    private h z;

    public static class a extends c {
    }

    public static class a0 extends c {
    }

    public static class b {

        @SerializedName("time")
        private int a;

        public int a() {
            return this.a;
        }
    }

    public static class b0 extends e {
    }

    public static class c extends b {

        @SerializedName(XmlReader.VALUE_ENABLE)
        private int b;

        public int b() {
            return this.b;
        }

        public boolean c() {
            return this.b == 1;
        }
    }

    public static class c0 extends f {
    }

    public static class d extends c {

        @SerializedName("recordType")
        private int c;

        public int d() {
            return this.c;
        }
    }

    public static class d0 extends c {
    }

    public static class e extends c {

        @SerializedName("type")
        private int c;

        public int d() {
            return this.c;
        }
    }

    public static class e0 extends f {
    }

    public static class f extends c {

        @SerializedName("value")
        private int c;

        public int d() {
            return this.c;
        }
    }

    public static class f0 extends c {
    }

    public static class g extends b {

        @SerializedName("value")
        private int b;

        public int b() {
            return this.b;
        }
    }

    public static class g0 extends g {
    }

    public static class h extends g {
    }

    public static class h0 extends g {
    }

    public static class i extends c {
    }

    public static class j extends c {
    }

    public static class k extends c {
    }

    public static class l extends c {
    }

    public static class m extends g {
    }

    public static class n extends c {
    }

    public static class o extends c {
    }

    public static class p extends c {
    }

    public static class q extends g {
    }

    public static class r extends c {
    }

    public static class s extends c {
    }

    public static class t extends c {
    }

    public static class u extends e {
    }

    public static class v extends b {

        @SerializedName("value")
        private String b;
    }

    public static class w extends c {
    }

    public static class x extends c {

        @SerializedName("lowValue")
        private int c;

        @SerializedName("highValue")
        private int d;

        public int d() {
            return this.d;
        }

        public int e() {
            return this.c;
        }
    }

    public static class y extends g {
    }

    public static class z extends c {
    }

    public g0 A() {
        return this.w;
    }

    public xhl B() {
        return this.m;
    }

    public h0 C() {
        return this.D;
    }

    public r D() {
        return this.B;
    }

    public a a() {
        return this.b;
    }

    public h b() {
        return this.z;
    }

    public i c() {
        return this.n;
    }

    public j d() {
        return this.o;
    }

    public k e() {
        return this.g;
    }

    public l f() {
        return this.k;
    }

    public m g() {
        return this.x;
    }

    public n h() {
        return this.u;
    }

    public p i() {
        return this.v;
    }

    public q j() {
        return this.y;
    }

    public s k() {
        return this.p;
    }

    public t l() {
        return this.q;
    }

    public u m() {
        return this.a;
    }

    public w n() {
        return this.e;
    }

    public x o() {
        return this.s;
    }

    public y p() {
        return this.C;
    }

    public dvh q() {
        return this.l;
    }

    public z r() {
        return this.f;
    }

    public b0 s() {
        return this.c;
    }

    public a0 t() {
        return this.h;
    }

    public c0 u() {
        return this.i;
    }

    public d0 v() {
        return this.t;
    }

    public iyk w() {
        return this.d;
    }

    public o x() {
        return this.A;
    }

    public e0 y() {
        return this.r;
    }

    public f0 z() {
        return this.j;
    }
}

package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.HeartRateWarning;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class q49 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public long g;
    public int h;
    public int i;
    public int j;
    public int k;
    public List<HeartRateWarning> l = new ArrayList();
    public List<HeartRateWarning> m = new ArrayList();
    public List<HeartRateWarning> n = new ArrayList();
    public int o;
    public int p;

    public q49() {
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.h;
    }

    public List<HeartRateWarning> c() {
        return this.n;
    }

    public List<HeartRateWarning> d() {
        return this.l;
    }

    public List<HeartRateWarning> e() {
        return this.m;
    }

    public int f() {
        return this.k;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return this.a;
    }

    public int i() {
        return this.b;
    }

    public int j() {
        return this.e;
    }

    public int k() {
        return this.f;
    }

    public int l() {
        return this.p;
    }

    public int m() {
        return this.o;
    }

    public int n() {
        return this.d;
    }

    public long o() {
        return this.g;
    }

    public void p(int i) {
        this.i = i;
    }

    public void q(int i) {
        this.k = i;
    }

    public void r(int i) {
        this.j = i;
    }

    public void s(int i) {
        this.e = i;
    }

    public void t(int i) {
        this.f = i;
    }

    public String toString() {
        return "HeartRateDataStatusBean{maxHeartRate=" + this.a + ", minHeartRate=" + this.b + ", averageWalkHeartRate=" + this.h + ", averageSleepHeartRate=" + this.i + ", timestamp=" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.g)) + ", averageHeartRate=" + this.c + ", restHeartRate=" + this.d + ", quietHRMin=" + this.o + ", quietHRMax=" + this.p + AbstractJsonLexerKt.END_OBJ;
    }

    public q49(@NonNull HeartRateDataStat heartRateDataStat) {
        this.a = heartRateDataStat.getMaxHeartRate();
        this.b = heartRateDataStat.getMinHeartRate();
        this.c = heartRateDataStat.getAverageHeartRate();
        this.d = heartRateDataStat.getRestHeartRate();
        this.g = h55.a(heartRateDataStat.getDate());
        this.h = heartRateDataStat.getWalkAvgHeartRate();
        this.i = heartRateDataStat.getSleepBaseHeartRate();
        String metadata = heartRateDataStat.getMetadata();
        if (TextUtils.isEmpty(metadata)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(metadata);
            if (jSONObject.has(HeartRateDataStat.QUIET_HR_MIN)) {
                this.o = jSONObject.getInt(HeartRateDataStat.QUIET_HR_MIN);
            }
            if (jSONObject.has(HeartRateDataStat.QUIET_HR_MAX)) {
                this.p = jSONObject.getInt(HeartRateDataStat.QUIET_HR_MAX);
            }
        } catch (Exception e) {
            f2b.g("HeartRateDataStatusBean", e.toString());
        }
    }
}

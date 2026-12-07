package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class ykj {
    public int a;
    public float c;
    public float d;
    public int e;
    public SnoreDbFileInfo g;
    public ir0 h;
    public int j;
    public long k;
    public long l;
    public List<TimeStampedData> b = new ArrayList();
    public List<TimeStampedData> f = new ArrayList();
    public int i = -10000;

    public void A(long j) {
        this.k = j;
    }

    public ir0 a() {
        return this.h;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.i;
    }

    public long d() {
        return this.l - this.k;
    }

    public long e() {
        return this.l;
    }

    public String f() {
        SnoreDbFileInfo snoreDbFileInfo = this.g;
        return snoreDbFileInfo != null ? snoreDbFileInfo.getFileName() : AbstractJsonLexerKt.NULL;
    }

    public String g() {
        ir0 ir0Var = this.h;
        return ir0Var != null ? ir0Var.j() : AbstractJsonLexerKt.NULL;
    }

    public float h() {
        return this.c;
    }

    public float i() {
        return this.d;
    }

    public int j() {
        return this.j;
    }

    public List<TimeStampedData> k() {
        return this.f;
    }

    public SnoreDbFileInfo l() {
        return this.g;
    }

    public int m() {
        return this.e;
    }

    public List<TimeStampedData> n() {
        return this.b;
    }

    public long o() {
        return this.k;
    }

    public boolean p() {
        return this.g != null && this.h == null;
    }

    public void q(ir0 ir0Var) {
        this.h = ir0Var;
    }

    public void r(int i) {
        this.a = i;
    }

    public void s(long j) {
        this.l = j;
    }

    public void t(float f) {
        this.c = f;
    }

    @NonNull
    public String toString() {
        return "SnoreExcerptBean{averageSpo2=" + this.a + ", spo2List=" + this.b.size() + ", maxSnoreDB=" + this.c + ", minSnoreDB=" + this.d + ", startTime=" + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", this.k)) + ", endTime=" + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", this.l)) + ", snoreDbBuffs=" + this.f.size() + ", snoreDbFileInfo=" + f() + ", audio=" + g() + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(float f) {
        this.d = f;
    }

    public void v(int i) {
        this.j = i;
    }

    public void w(List<TimeStampedData> list) {
        this.f = list;
    }

    public void x(SnoreDbFileInfo snoreDbFileInfo) {
        this.g = snoreDbFileInfo;
    }

    public void y(int i) {
        this.e = i;
    }

    public void z(List<TimeStampedData> list) {
        this.b = list;
    }
}

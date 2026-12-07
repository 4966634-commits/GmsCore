package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATVibrationMode;
import com.lifesense.plugin.ble.data.tracker.setting.ATWeekDay;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class b4 extends k2 {
    public int b;
    public boolean c;
    public String d;
    public String e;
    public int f;
    public int g;
    public List h;
    public ATVibrationMode i;
    public int j;
    public int k;

    public b4() {
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 0;
    }

    public String c() {
        return this.e;
    }

    public List d() {
        return this.h;
    }

    public int e() {
        return this.f;
    }

    public String f() {
        return this.d;
    }

    public ATVibrationMode g() {
        return this.i;
    }

    public int h() {
        return this.j;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.g;
    }

    public boolean k() {
        return this.c;
    }

    public void l(boolean z) {
        this.c = z;
    }

    public void m(String str) {
        this.e = str;
    }

    public void n(int i) {
        this.b = i;
    }

    public void o(List list) {
        this.h = list;
    }

    public void p(int i) {
        this.f = i;
    }

    public void q(String str) {
        this.d = str;
    }

    public void r(ATVibrationMode aTVibrationMode) {
        this.i = aTVibrationMode;
    }

    public void s(int i) {
        this.j = i;
    }

    public void t(int i) {
        this.k = i;
    }

    public String toString() {
        return "ATSedentaryItem{index=" + this.b + ", enable=" + this.c + ", startTime='" + this.d + "', endTime='" + this.e + "', sedentaryTime=" + this.f + ", vibrationTime=" + this.g + ", repeatDay=" + this.h + ", vibrationMode=" + this.i + ", vibrationStrength1=" + this.j + ", vibrationStrength2=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(int i) {
        this.g = i;
    }

    public b4(byte[] bArr) {
        this.a = 22;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            boolean z = true;
            if (o3q.c(byteBufferOrder.get()) != 1) {
                z = false;
            }
            this.c = z;
            this.d = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
            this.e = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
            this.f = o3q.c(byteBufferOrder.get());
            this.h = ATWeekDay.toWeekDay(o3q.c(byteBufferOrder.get()));
        } catch (Exception unused) {
        }
    }
}

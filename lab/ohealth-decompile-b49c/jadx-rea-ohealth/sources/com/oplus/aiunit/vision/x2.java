package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATEventClockState;
import com.lifesense.plugin.ble.data.tracker.setting.ATEventReminderType;
import com.lifesense.plugin.ble.data.tracker.setting.ATVibrationMode;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class x2 {
    public int a;
    public String b;
    public ATEventClockState c;
    public String d;
    public List e;
    public ATVibrationMode f;
    public int g;
    public int h;
    public int i;
    public ATEventReminderType j = ATEventReminderType.AlarmClock;
    public x3 k;
    public i4 l;

    public final int a(int i) {
        x3 x3Var = this.k;
        if (x3Var != null && x3Var.b()) {
            i++;
        }
        i4 i4Var = this.l;
        return (i4Var == null || !i4Var.d()) ? i : i + 1;
    }

    public final int b(int i) {
        x3 x3Var = this.k;
        if (x3Var != null && x3Var.b()) {
            i |= 2;
        }
        i4 i4Var = this.l;
        return (i4Var == null || !i4Var.d()) ? i : i | 4;
    }

    public int c() {
        return this.a;
    }

    public ATEventReminderType d() {
        return this.j;
    }

    public List e() {
        return this.e;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.b;
    }

    public ATVibrationMode h() {
        return this.f;
    }

    public int i() {
        return this.g;
    }

    public int j() {
        return this.h;
    }

    public int k() {
        return this.i;
    }

    public void l(int i) {
        this.a = i;
    }

    public void m(x3 x3Var) {
        this.k = x3Var;
    }

    public void n(List list) {
        this.e = list;
    }

    public void o(ATEventClockState aTEventClockState) {
        this.c = aTEventClockState;
    }

    public void p(String str) {
        this.d = str;
    }

    public void q(String str) {
        this.b = str;
    }

    public void r(ATVibrationMode aTVibrationMode) {
        this.f = aTVibrationMode;
    }

    public void s(int i) {
        this.g = i;
    }

    public void t(int i) {
        this.h = i;
    }

    public String toString() {
        return "ATEventClockItem{index=" + this.a + ", title='" + this.b + "', state=" + this.c + ", time='" + this.d + "', repeatDay=" + this.e + ", vibrationMode=" + this.f + ", vibrationStrength1=" + this.g + ", vibrationStrength2=" + this.h + ", vibrationTime=" + this.i + ", reminderType=" + this.j + ", napRemind=" + this.k + ", wakeupRemind=" + this.l + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(int i) {
        this.i = i;
    }

    public void v(i4 i4Var) {
        this.l = i4Var;
    }

    public byte[] w(int i) {
        byte[] bArr;
        int i2;
        int i3;
        if (this.c == null) {
            return null;
        }
        byte[] bArrL = o3q.l(o3q.q(g(), 24) + "\u0000");
        int length = bArrL.length;
        byte[] bArr2 = new byte[bArrL.length + 10];
        int iC = c();
        if (i == 184) {
            bArr = new byte[bArrL.length + 11];
            bArr[0] = (byte) iC;
            bArr[1] = (byte) d().getValue();
            i2 = 2;
        } else {
            bArr = new byte[a(bArrL.length + 10)];
            bArr[0] = (byte) iC;
            i2 = 1;
        }
        bArr[i2] = (byte) length;
        int i4 = i2 + 1;
        System.arraycopy(bArrL, 0, bArr, i4, bArrL.length);
        int length2 = i4 + bArrL.length;
        int state = this.c.getState();
        ATEventClockState aTEventClockState = this.c;
        if (aTEventClockState == ATEventClockState.Disable || aTEventClockState == ATEventClockState.Remove) {
            bArr[length2] = (byte) state;
            i3 = length2 + 1;
        } else {
            bArr[length2] = (byte) b(state);
            i3 = length2 + 1;
            x3 x3Var = this.k;
            if (x3Var != null && x3Var.b()) {
                bArr[i3] = (byte) this.k.a();
                i3 = length2 + 2;
            }
            i4 i4Var = this.l;
            if (i4Var != null && i4Var.d()) {
                bArr[i3] = (byte) this.l.c();
                i3++;
            }
        }
        bArr[i3] = (byte) x6q.b(f());
        bArr[i3 + 1] = (byte) x6q.g(f());
        bArr[i3 + 2] = x6q.a(e());
        bArr[i3 + 3] = (byte) h().getValue();
        bArr[i3 + 4] = (byte) (k() <= 60 ? k() : 60);
        bArr[i3 + 5] = (byte) i();
        bArr[i3 + 6] = (byte) j();
        return bArr;
    }
}

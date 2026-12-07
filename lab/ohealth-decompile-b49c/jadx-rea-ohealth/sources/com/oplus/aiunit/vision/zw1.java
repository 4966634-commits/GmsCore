package com.oplus.aiunit.vision;

import android.bluetooth.le.ScanRecord;
import androidx.annotation.Nullable;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class zw1 {
    public String a;
    public String b;
    public ScanRecord c;
    public int d = -1;
    public int e;
    public int f;
    public boolean g;

    public zw1(String str, String str2, int i, ScanRecord scanRecord) {
        this.a = str;
        this.b = str2;
        this.e = i;
        this.c = scanRecord;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    @Nullable
    public ScanRecord d() {
        return this.c;
    }

    public boolean e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zw1 zw1Var = (zw1) obj;
            if (Objects.equals(this.a, zw1Var.a) && Objects.equals(this.b, zw1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(int i) {
        this.d = i;
    }

    public void h(boolean z) {
        this.g = z;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public String toString() {
        return "BluetoothDeviceWrapper{mDeviceMac='" + d7b.a(this.a) + "', mDeviceName='" + this.b + "', isTransfer='" + this.g + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public zw1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}

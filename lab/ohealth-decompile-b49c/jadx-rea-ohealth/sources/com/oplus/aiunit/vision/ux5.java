package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;

/* loaded from: classes12.dex */
public class ux5 {
    public static sx5 a(sx5 sx5Var) {
        if (sx5Var == null) {
            return null;
        }
        sx5Var.i(v.a(sx5Var.a()));
        String strA = v.a(sx5Var.e());
        if (strA == null) {
            strA = sx5Var.e();
        }
        sx5Var.m(strA);
        String strA2 = v.a(sx5Var.c());
        if (strA2 == null) {
            strA2 = sx5Var.c();
        }
        sx5Var.k(strA2);
        String strA3 = v.a(sx5Var.g());
        if (strA3 == null) {
            strA3 = sx5Var.g();
        }
        sx5Var.o(strA3);
        return sx5Var;
    }

    @Deprecated
    public static sx5 b(sx5 sx5Var) throws IllegalAccessException {
        if (sx5Var == null) {
            return null;
        }
        sx5Var.e();
        sx5Var.i(v.a(sx5Var.a()));
        String strC = sx5Var.c();
        if (strC == null || BluetoothAdapter.checkBluetoothAddress(strC)) {
            return sx5Var;
        }
        throw new IllegalAccessException();
    }

    public static sx5 c(sx5 sx5Var) {
        if (sx5Var == null) {
            return null;
        }
        sx5Var.i(v.b(sx5Var.a()));
        sx5Var.m(v.b(sx5Var.e()));
        sx5Var.k(v.b(sx5Var.c()));
        sx5Var.o(v.b(sx5Var.g()));
        return sx5Var;
    }
}

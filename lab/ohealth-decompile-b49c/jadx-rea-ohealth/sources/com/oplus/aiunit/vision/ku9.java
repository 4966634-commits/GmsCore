package com.oplus.aiunit.vision;

import com.heytap.msp.ipc.annotation.IPCType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class ku9 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IPCType.values().length];
            a = iArr;
            try {
                iArr[IPCType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[IPCType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[IPCType.PROVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static List<jkm> a(ju9 ju9Var) {
        ArrayList arrayList = new ArrayList();
        if (ju9Var != null) {
            int i = a.a[ju9Var.ipcType().ordinal()];
            int i2 = 0;
            if (i == 1 || i == 2) {
                String[] strArrAuthsOrActions = ju9Var.authsOrActions();
                int length = strArrAuthsOrActions.length;
                while (i2 < length) {
                    jkm jkmVarB = jkm.b(ju9Var.targetPackage(), null, strArrAuthsOrActions[i2], ju9Var.targetComponentClass());
                    if (jkmVarB != null) {
                        arrayList.add(jkmVarB);
                    }
                    i2++;
                }
            } else if (i == 3) {
                String[] strArrAuthsOrActions2 = ju9Var.authsOrActions();
                int length2 = strArrAuthsOrActions2.length;
                while (i2 < length2) {
                    jkm jkmVarD = jkm.d(ju9Var.targetPackage(), null, strArrAuthsOrActions2[i2], ju9Var.targetComponentClass());
                    if (jkmVarD != null) {
                        arrayList.add(jkmVarD);
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }
}

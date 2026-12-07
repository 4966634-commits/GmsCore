package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.db.AcUserCenterDataBase;
import com.oplus.accountsdk.open.core.storage.table.AcOpenSQLKeyValue;

/* loaded from: classes11.dex */
public class of {
    public static volatile of b = null;
    public static String c = "AcOpenKeyValueHelper";
    public final ng a;

    public of(Context context) {
        this.a = AcUserCenterDataBase.g(context.getApplicationContext()).f();
    }

    public static of b(Context context) {
        if (b == null) {
            synchronized (of.class) {
                try {
                    if (b == null) {
                        b = new of(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(String str) {
        ng ngVar = this.a;
        if (ngVar != null) {
            ngVar.delete(str);
        }
    }

    public int c(String str, int i) {
        AcOpenSQLKeyValue acOpenSQLKeyValueE = e(str);
        if (acOpenSQLKeyValueE != null) {
            try {
                return Integer.parseInt(acOpenSQLKeyValueE.getSqlValue());
            } catch (Exception unused) {
                AcLogUtil.e(c, "parseInt error");
            }
        }
        return i;
    }

    public String d(String str, String str2) {
        AcOpenSQLKeyValue acOpenSQLKeyValueE = e(str);
        return acOpenSQLKeyValueE != null ? acOpenSQLKeyValueE.getSqlValue() : str2;
    }

    public final AcOpenSQLKeyValue e(String str) {
        ng ngVar = this.a;
        if (ngVar != null) {
            return ngVar.b(str);
        }
        return null;
    }

    public void f(String str, String str2) {
        AcOpenSQLKeyValue acOpenSQLKeyValue = new AcOpenSQLKeyValue();
        acOpenSQLKeyValue.setSqlKey(str);
        acOpenSQLKeyValue.setSqlValue(str2);
        g(acOpenSQLKeyValue);
    }

    public final void g(AcOpenSQLKeyValue acOpenSQLKeyValue) {
        ng ngVar = this.a;
        if (ngVar == null || acOpenSQLKeyValue == null) {
            return;
        }
        ngVar.a(acOpenSQLKeyValue);
    }
}

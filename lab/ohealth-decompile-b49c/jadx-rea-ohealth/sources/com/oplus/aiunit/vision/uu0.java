package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.UserManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.shield.authcode.dao.AuthenticationDb;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* loaded from: classes8.dex */
public class uu0 {
    public static nu0 b(Context context, String str, String str2) {
        if (!e(context)) {
            v1e.b("Not get data from db cause user is locked.");
            return null;
        }
        xu0 xu0VarA = AuthenticationDb.g(context).f().a(g00.e.d(context, str), str, "APP_PLATFORM_CLIENT", str2);
        if (xu0VarA != null) {
            return new nu0(str, 1001, xu0VarA.h());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    @NonNull
    public static nu0 c(Context context, String str) {
        String strHasNext;
        byte[][] bArrD;
        int iD = g00.e.d(context, str);
        if (TextUtils.isEmpty(str)) {
            v1e.c("Get target packageName is empty");
            return new nu0("", 1004, new byte[0]);
        }
        String strB = g00.e.b(context, str);
        if (TextUtils.isEmpty(strB)) {
            v1e.c("Get target application authCode is empty");
            return new nu0("", 1004, new byte[0]);
        }
        try {
            Iterator<String> it = vim.c(strB, ";").iterator();
            do {
                strHasNext = it.hasNext();
                try {
                    if (strHasNext == 0) {
                        v1e.c("Signature verify failed, package : " + str);
                        return new nu0(str, 1002, new byte[0]);
                    }
                    bArrD = d(str, it.next(), context);
                } catch (Exception e) {
                    e = e;
                    v1e.c("Check key get exception " + e.getMessage());
                    return new nu0(strHasNext, 1002, new byte[0]);
                }
            } while (bArrD[0][0] != 1);
            byte[] bArr = bArrD[1];
            f(context, strB, str, iD, zfn.a(bArrD[2]), bArr);
            v1e.d("Auth code check ok");
            return new nu0(str, 1001, bArr);
        } catch (Exception e2) {
            e = e2;
            strHasNext = str;
        }
    }

    public static byte[][] d(String str, String str2, Context context) {
        byte[][] bArr = {new byte[]{0}};
        try {
            byte[] bArrA = m31.a(str2);
            byte[] bArrE = v8e.e(bArrA);
            byte[] bArr2 = {8};
            int iB = vim.b(v8e.d(bArrA));
            byte[] bArrC = v8e.c(bArrA, iB);
            byte[] bArrB = v8e.b(bArrA, iB);
            if (ggi.c(context, str, bArrE, iB, bArr2, bArrB, bArrC, v8e.a(bArrA, iB))) {
                return new byte[][]{new byte[]{1}, bArrC, bArrB};
            }
            v1e.d("Signature verify failed.");
            return bArr;
        } catch (Exception e) {
            v1e.c("Check key get exception " + e.getMessage());
            return bArr;
        }
    }

    public static boolean e(Context context) {
        if (context != null) {
            return ((UserManager) context.getSystemService("user")).isUserUnlocked();
        }
        return false;
    }

    public static void f(final Context context, final String str, final String str2, final int i, final Calendar calendar, final byte[] bArr) {
        if (!e(context)) {
            v1e.b("Not save to db cause user is locked.");
        } else {
            if (str2 == null) {
                return;
            }
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.oplus.aiunit.vision.su0
                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = str;
                    int i2 = i;
                    String str4 = str2;
                    Calendar calendar2 = calendar;
                    AuthenticationDb.g(context).f().b(new xu0(str3, true, i2, str4, "APP_PLATFORM_CLIENT", calendar2.getTimeInMillis(), bArr, System.currentTimeMillis(), 0L));
                }
            });
        }
    }
}

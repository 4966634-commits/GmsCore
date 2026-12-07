package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.system.Os;
import com.tencent.mmkv.MMKV;

/* loaded from: classes8.dex */
public class jac {
    public static volatile MMKV a;

    @SuppressLint({"ApplySharedPref"})
    public static MMKV a(String str, int i) {
        return b(str);
    }

    public static MMKV b(String str) {
        MMKV mmkvT;
        String strA = uy6.a(jf8.a(), tg0.i);
        if (jf8.a().getSharedPreferences("mmkvReKey", 4).getBoolean(str, false)) {
            return MMKV.t(str, 2, strA);
        }
        try {
            a.lock();
            SharedPreferences sharedPreferences = jf8.a().getSharedPreferences("mmkvReKey", 4);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            boolean z = sharedPreferences.getBoolean(str, false);
            if (z) {
                mmkvT = MMKV.t(str, 2, strA);
            } else {
                mmkvT = MMKV.s(str, 2);
                mmkvT.reKey(strA);
                editorEdit.putBoolean(str, true);
                f2b.c("SPUtils", "create | commit is " + editorEdit.commit() + ", spName is " + str);
            }
            f2b.c("SPUtils", "create | hasReKey is " + z + ", spName is " + str + ", pid is " + Os.getpid() + ", process is " + c0f.a());
            return mmkvT;
        } finally {
            a.unlock();
        }
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        MMKV.n(context);
        a = MMKV.s("mmkvReKey", 2);
    }
}

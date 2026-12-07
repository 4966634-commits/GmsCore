package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.heytap.health.base.encrypt.AesGcmAndroidKeyStore;
import java.util.UUID;

/* loaded from: classes8.dex */
public class oka {
    public static final String b = "KEY_ERROR_SP_NAME" + c0f.a();
    public volatile String a;

    public static class a {
        public static final oka a = new oka();
    }

    public static oka b() {
        return a.a;
    }

    public final void a() {
        SharedPreferences sharedPreferences = jf8.a().getSharedPreferences(b, 0);
        if (sharedPreferences.getLong("KEY_FIRST_FAILURE_TIME", 0L) != 0) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("KEY_FIRST_FAILURE_TIME");
            editorEdit.apply();
            f2b.o("KeyCryptUtil", "cleared failure record");
        }
    }

    public String c() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        d();
                    }
                } finally {
                }
            }
        }
        return this.a;
    }

    public final void d() {
        AesGcmAndroidKeyStore aesGcmAndroidKeyStoreI = AesGcmAndroidKeyStore.i();
        aesGcmAndroidKeyStoreI.o();
        try {
            boolean zM = aesGcmAndroidKeyStoreI.m("unique_key", null);
            if (zM) {
                this.a = aesGcmAndroidKeyStoreI.b("unique_key", null);
                if (this.a != null) {
                    a();
                } else if (i()) {
                    f2b.v("KeyCryptUtil", "decrypt failed over 1 min, resetting key");
                    g(aesGcmAndroidKeyStoreI);
                } else {
                    f2b.v("KeyCryptUtil", "decrypt failed, waiting for retry");
                    e();
                }
            } else {
                this.a = UUID.randomUUID().toString().replace("-", "");
                h(aesGcmAndroidKeyStoreI.c("unique_key", this.a, null));
                a();
            }
            aesGcmAndroidKeyStoreI.t();
            f2b.c("KeyCryptUtil", "[KeyUtil] key " + this.a + ", hasKey is " + zM);
        } catch (Throwable th) {
            aesGcmAndroidKeyStoreI.t();
            throw th;
        }
    }

    public final void e() {
        SharedPreferences sharedPreferences = jf8.a().getSharedPreferences(b, 0);
        if (sharedPreferences.getLong("KEY_FIRST_FAILURE_TIME", 0L) == 0) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong("KEY_FIRST_FAILURE_TIME", System.currentTimeMillis());
            editorEdit.commit();
            f2b.v("KeyCryptUtil", "recorded first failure time");
        }
    }

    public final void f() {
        try {
            pqc.c().a("type", "KEY_STORE_RESET").a("reason", "decrypt_failed_over_1min").a("ProcessName", c0f.a()).b();
        } catch (Exception e) {
            f2b.g("KeyCryptUtil", "reportKeyReset error: " + e.getMessage());
        }
    }

    public final void g(AesGcmAndroidKeyStore aesGcmAndroidKeyStore) {
        try {
            aesGcmAndroidKeyStore.q("unique_key");
            f2b.v("KeyCryptUtil", "removed old KeyStore key");
        } catch (Exception e) {
            f2b.g("KeyCryptUtil", "remove old key error: " + e.getMessage());
        }
        this.a = UUID.randomUUID().toString().replace("-", "");
        h(aesGcmAndroidKeyStore.c("unique_key", this.a, null));
        a();
        f();
    }

    public final void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f2b.o("KeyCryptUtil", "encrypt:" + str);
        SharedPreferences.Editor editorEdit = jf8.a().getSharedPreferences("KS_EN_SP_NAME", 0).edit();
        editorEdit.putString("KS_EnK", str);
        editorEdit.commit();
    }

    public final boolean i() {
        long j = jf8.a().getSharedPreferences(b, 0).getLong("KEY_FIRST_FAILURE_TIME", 0L);
        if (j == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        f2b.v("KeyCryptUtil", "shouldResetKey elapsed: " + jCurrentTimeMillis + "ms");
        return jCurrentTimeMillis >= 60000;
    }

    public oka() {
    }
}

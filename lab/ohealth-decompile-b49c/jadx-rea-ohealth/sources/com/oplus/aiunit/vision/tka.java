package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.network.overseas.exchangeKey.ExchangeKeyProvider;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class tka {
    public static final Map<String, tyl> a = new ConcurrentHashMap();

    public static String a() {
        f2b.c("KeyManager", "getAcrossProcessSymmetricKeyAwait process=" + c0f.a() + " thread=" + Thread.currentThread().getName());
        return ExchangeKeyProvider.b();
    }

    public static Context b() throws InterruptedException {
        Context contextA = jf8.a();
        f2b.o("KeyManager", "getContext context=" + contextA + " process=" + c0f.a());
        if (contextA != null) {
            return contextA;
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
        }
        return b();
    }

    public static String c() {
        String strT = hnh.l().t("key_public_key");
        if (TextUtils.isEmpty(strT)) {
            strT = uy6.a(b(), tg0.y);
        } else {
            f2b.c("KeyManager", "getPublicKey | sp publicKey=" + strT);
        }
        f2b.c("KeyManager", "getPublicKey | publicKey=" + strT);
        return strT;
    }

    public static String d() {
        String strT = hnh.l().t("key_public_key_version");
        String str = ml0.s() ? "1699237863576" : "1698824792469";
        f2b.c("KeyManager", "getPublicKeyVersion | version=" + strT + " Constants.APP_KEY_VERSION=" + str);
        return TextUtils.isEmpty(strT) ? str : strT;
    }

    public static String e() {
        f2b.c("KeyManager", "getSymmetricKeyAwait process=" + c0f.a() + " thread=" + Thread.currentThread().getName());
        return c0f.h(b()) ? f() : a();
    }

    public static String f() {
        tyl tylVar;
        f2b.c("KeyManager", "getTransportSymmetricKeyAwait  process=" + c0f.a() + " thread=" + Thread.currentThread().getName());
        if (!c0f.h(b())) {
            throw new RuntimeException("not transport process");
        }
        synchronized (tka.class) {
            try {
                String strG = g();
                Map<String, tyl> map = a;
                if (map.containsKey(strG)) {
                    tylVar = map.get(strG);
                } else {
                    tyl tylVar2 = new tyl(strG);
                    map.put(strG, tylVar2);
                    tylVar = tylVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        String strF = tylVar.f();
        f2b.c("KeyManager", "getTransportSymmetricKeyAwait key=" + strF + " requester" + tylVar);
        return strF;
    }

    public static String g() throws InterruptedException {
        if (zoh.INSTANCE.b(b())) {
            return "TOKEN_SALES_MODE";
        }
        String strB = lin.a(b()).b();
        for (int i = 0; i < 5 && TextUtils.isEmpty(strB); i++) {
            ThreadUtils.sleep(300L);
            strB = lin.a(b()).b();
        }
        if (TextUtils.isEmpty(strB)) {
            strB = "TOKEN_BLANK";
        }
        f2b.c("KeyManager", "requesterMapKey | token=" + strB);
        return strB;
    }

    public static void h() {
        f2b.c("KeyManager", "resetTransportKey sSymmetricKey= process=" + c0f.a() + " thread=" + Thread.currentThread().getName());
        if (!c0f.h(b())) {
            throw new RuntimeException("not transport process");
        }
        synchronized (tka.class) {
            a.clear();
        }
    }
}

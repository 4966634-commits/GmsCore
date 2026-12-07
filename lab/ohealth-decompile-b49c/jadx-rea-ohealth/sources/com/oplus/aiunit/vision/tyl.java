package com.oplus.aiunit.vision;

import android.os.Process;
import android.text.TextUtils;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.network.overseas.exchangeKey.bean.AsymmetricEncryptionBean;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes10.dex */
public class tyl {
    public final ReentrantLock a = new ReentrantLock();
    public volatile String b = "";
    public String c;

    public class a extends yb1<AsymmetricEncryptionBean> {
        @Override // com.oplus.aiunit.vision.yb1
        public void a(BaseResponse baseResponse) {
            f2b.c("SymmetricKeyRequester", "onErrorResponse response=" + baseResponse);
            if (baseResponse.getErrorCode() == 22702) {
                Object body = baseResponse.getBody();
                if (body instanceof AsymmetricEncryptionBean) {
                    tyl.g((AsymmetricEncryptionBean) body);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.h("SymmetricKeyRequester", th.getMessage(), th);
            synchronized (tyl.this.a) {
                tyl.this.a.notifyAll();
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(AsymmetricEncryptionBean asymmetricEncryptionBean) {
            f2b.c("SymmetricKeyRequester", "onNext result=" + asymmetricEncryptionBean);
            synchronized (tyl.this.a) {
                tyl.this.b = asymmetricEncryptionBean.getSymmetricKey();
                tyl.this.a.notifyAll();
            }
        }

        public a() {
        }
    }

    public tyl(String str) {
        this.c = str;
        f2b.c("SymmetricKeyRequester", "SymmetricKeyRequester key=" + str);
    }

    public static void g(AsymmetricEncryptionBean asymmetricEncryptionBean) {
        f2b.c("SymmetricKeyRequester", "handlePublicKeyExpired | bean=" + asymmetricEncryptionBean);
        hnh.l().B("key_public_key_version", asymmetricEncryptionBean.getPublicKeyVersion());
        hnh.l().B("key_public_key", asymmetricEncryptionBean.getPublicKey());
    }

    public final String d() {
        if (!zoh.INSTANCE.b(jf8.a())) {
            return UUID.randomUUID().toString().replace("-", "");
        }
        f2b.o("SymmetricKeyRequester", "sales feature");
        return e("1357900");
    }

    public final String e(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            f2b.v("SymmetricKeyRequester", "get32BitString NoSuchAlgorithmException e:" + e.getMessage());
            return "3de21bb50e4f6ab734f4c55a809f5b86";
        }
    }

    public String f() {
        f2b.o("SymmetricKeyRequester", "getSymmetricKeyAwait mSymmetricKey=" + this.b + " mKey=" + this.c);
        if (TextUtils.isEmpty(this.b)) {
            synchronized (tyl.class) {
                try {
                    f2b.o("SymmetricKeyRequester", "getSymmetricKeyAwait LOCK mSymmetricKey=" + this.b + " mKey=" + this.c + " process=" + c0f.a() + " thread=" + Thread.currentThread().getName());
                    if (TextUtils.isEmpty(this.b)) {
                        h();
                    }
                } finally {
                }
            }
        }
        return this.b;
    }

    public final void h() {
        synchronized (this.a) {
            try {
                String strD = d();
                f2b.c("SymmetricKeyRequester", "requestKeyAwait | symmetriKey=" + strD + " process=" + c0f.a() + " thread=" + Thread.currentThread().getName() + " pid=" + Process.myPid() + " mKey=" + this.c);
                if (TextUtils.isEmpty(this.b)) {
                    gp0 gp0Var = (gp0) b27.a(gp0.class);
                    HashMap map = new HashMap();
                    map.put("encryptionAlgorithm", 4);
                    map.put("symmetricKey", strD);
                    map.put("firstExchangeKey", 1);
                    gp0Var.a(map).D0(mqh.d()).h0(mqh.d()).subscribe(new a());
                    try {
                        this.a.wait(20000L);
                    } catch (InterruptedException e) {
                        f2b.g("SymmetricKeyRequester", e.getMessage());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

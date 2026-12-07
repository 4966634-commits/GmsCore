package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.network.core.h5api.H5ApiQueryKeyReqBody;
import com.heytap.health.network.core.h5api.H5ApiQueryKeyRspBody;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/* loaded from: classes10.dex */
public class gl8 {
    public static ArrayMap<String, Long> a = new ArrayMap<>();

    public class a implements bed<BaseResponse<H5ApiQueryKeyRspBody>> {
        public a(b bVar) {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(BaseResponse<H5ApiQueryKeyRspBody> baseResponse) {
            if (baseResponse == null || baseResponse.getBody() == null) {
                return;
            }
            f2b.o("H5ApiEncryptUtil", "getQueryKey() save key version");
            f2b.c("H5ApiEncryptUtil", "getQueryKey() h5Key = " + gl8.a.toString());
            gl8.a.clear();
            gl8.a.put(baseResponse.getBody().getKey(), Long.valueOf(baseResponse.getBody().getVersion()));
            hnh.l().B("health_encrypt_key_gcm", baseResponse.getBody().getKey());
            hnh.l().A("health_encrypt_key_version_gcm", baseResponse.getBody().getVersion());
            hnh.l().B("query_key_date", LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            f2b.o("H5ApiEncryptUtil", "getQueryKey() onError e = " + th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public interface b {
    }

    static {
        String strT = hnh.l().t("health_encrypt_key_gcm");
        long jR = hnh.l().r("health_encrypt_key_version_gcm", -1L);
        if (strT != null) {
            a.put(strT, Long.valueOf(jR));
        }
    }

    public static /* synthetic */ void b(add addVar) {
        addVar.onNext(new H5ApiQueryKeyReqBody(uy6.a(jf8.a(), tg0.o), (a.isEmpty() || a.valueAt(0).longValue() == -1) ? null : a.valueAt(0)));
        addVar.onComplete();
    }

    public static boolean d() {
        a.put(hnh.l().t("health_encrypt_key_gcm"), Long.valueOf(hnh.l().r("health_encrypt_key_version_gcm", -1L)));
        return (a.isEmpty() || a.keyAt(0).isEmpty()) ? false : true;
    }

    public static String e(String str) throws Exception {
        if (!a.isEmpty() && !a.keyAt(0).isEmpty()) {
            return tv.b(a.keyAt(0), str);
        }
        if (d()) {
            return e(str);
        }
        f2b.g("H5ApiEncryptUtil", "encrypt() have not get key");
        f();
        return null;
    }

    public static void f() {
        f2b.o("H5ApiEncryptUtil", "getQueryKey() enter");
        g(null);
    }

    public static void g(b bVar) {
        if (!LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")).equals(hnh.l().t("query_key_date")) || TextUtils.isEmpty(hnh.l().t("health_encrypt_key_gcm"))) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.el8
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    gl8.b(addVar);
                }
            }).D0(mqh.d()).N(new g98() { // from class: com.oplus.aiunit.vision.fl8
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return ((hl8) k3h.b(hl8.class)).a((H5ApiQueryKeyReqBody) obj);
                }
            }).subscribe(new a(bVar));
        }
    }
}

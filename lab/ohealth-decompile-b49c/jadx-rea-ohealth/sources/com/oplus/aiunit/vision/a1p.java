package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.o06;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class a1p {

    public class a extends yv0<String> {
        public final /* synthetic */ d i;

        public a(d dVar) {
            this.i = dVar;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(String str) {
            f2b.o("WatchImageUrlHelper", "getDeviceImageUrl | onNext");
            if (TextUtils.isEmpty(str)) {
                this.i.a();
            } else {
                this.i.onSuccess(str);
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.o("WatchImageUrlHelper", "getDeviceImageUrl | onError, e = " + th.toString());
            this.i.a();
        }
    }

    public class b implements g98<z2h<List<UserDeviceInfo>>, udd<o06>> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public udd<o06> apply(z2h<List<UserDeviceInfo>> z2hVar) throws Throwable {
            List<UserDeviceInfo> listB = z2hVar.b();
            if (df3.a(listB)) {
                return ocd.K(new IllegalArgumentException(d7b.a(this.i) + " query model is null"));
            }
            for (UserDeviceInfo userDeviceInfo : listB) {
                if (UserDeviceInfo.isSameDevice(userDeviceInfo, this.i)) {
                    return a1p.this.d(userDeviceInfo.getModel(), userDeviceInfo.getDeviceType());
                }
            }
            return ocd.K(new IllegalArgumentException(d7b.a(this.i) + " query model is null"));
        }
    }

    public class c implements odd<o06> {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public class a extends mr5<o06> {
            public final /* synthetic */ add a;

            public a(add addVar) {
                this.a = addVar;
            }

            @Override // com.oplus.aiunit.vision.mr5
            public void b(Throwable th, String str) {
                f2b.o("WatchImageUrlHelper", "queryDeviceModelDetail | onFailure | exception = " + th.toString());
                this.a.onError(th);
            }

            @Override // com.oplus.aiunit.vision.mr5
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void c(o06 o06Var) {
                f2b.o("WatchImageUrlHelper", "queryDeviceModelDetail | onSuccess");
                this.a.onNext(o06Var);
                this.a.onComplete();
            }
        }

        public c(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<o06> addVar) throws Exception {
            f2b.o("WatchImageUrlHelper", "queryDeviceModelDetail | subscribe");
            tp5.a().c(jf8.a(), this.a, this.b, new a(addVar));
        }
    }

    public interface d {
        void a();

        void onSuccess(String str);
    }

    public static /* synthetic */ String a(o06 o06Var) throws Exception {
        o06.b next;
        List<o06.b> listB = o06Var.b();
        if (listB == null || listB.isEmpty()) {
            throw new Exception("skuList == null or skuList.size() == 0");
        }
        Iterator<o06.b> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.e()) {
                break;
            }
        }
        if (next == null) {
            throw new Exception("modelSku == null");
        }
        List<o06.a> listB2 = next.b();
        if (listB2 == null || listB2.isEmpty()) {
            throw new Exception("imageList == null or imageList.size() == 0");
        }
        for (int i = 0; i < listB2.size(); i++) {
            o06.a aVar = listB2.get(i);
            if (TextUtils.equals(aVar.a(), "picture_id")) {
                return aVar.b();
            }
        }
        throw new Exception("TextUtils.equals(imageTypeCode, PairConstant.PICTURE_ID) return false");
    }

    public void c(String str, d dVar) {
        lo4.managerApi.g().n().N(new b(str)).e0(new g98() { // from class: com.oplus.aiunit.vision.z0p
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return a1p.a((o06) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).subscribe(new a(dVar));
    }

    public final ocd<o06> d(String str, int i) {
        return ocd.q(new c(str, i));
    }
}

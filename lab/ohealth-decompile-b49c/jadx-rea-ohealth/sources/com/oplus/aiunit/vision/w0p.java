package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch0.watchface.business.main.bean.WatchDetailInfo;
import com.heytap.health.watch0.watchface.business.main.bean.WatchIdInfo;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class w0p {
    public final WatchIdInfo a;
    public final String b;

    public class a extends vji<Bitmap> {
        public final /* synthetic */ add l;
        public final /* synthetic */ WatchIdInfo m;

        public a(add addVar, WatchIdInfo watchIdInfo) {
            this.l = addVar;
            this.m = watchIdInfo;
        }

        @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
        public void h(@Nullable Drawable drawable) {
            super.h(drawable);
            hnp.a("WatchIdHelper", "[downloadIdFileObservable] onLoadFailed ");
            this.l.onNext(this.m);
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) throws Throwable {
            jn1.s(bitmap, w0p.this.f().getAbsolutePath());
            this.l.onNext(this.m);
        }
    }

    public w0p(t51 t51Var) {
        WatchIdInfo watchIdInfo = new WatchIdInfo();
        this.a = watchIdInfo;
        String strW = t51Var.i().w();
        this.b = strW;
        watchIdInfo.setIdFilePath(strW + "/id.png");
    }

    public final File f() throws IOException {
        File file = new File(this.b + "/id.png");
        if (!file.exists()) {
            File file2 = new File(this.b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            jp7.f(this.b);
        }
        return file;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final ocd m(final WatchIdInfo watchIdInfo) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.v0p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.j(watchIdInfo, addVar);
            }
        });
    }

    public WatchIdInfo h() {
        return this.a;
    }

    @NotNull
    public final WatchIdInfo i(String str, List<WatchDetailInfo.Sku> list) {
        WatchIdInfo watchIdInfo = new WatchIdInfo();
        Iterator<WatchDetailInfo.Sku> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WatchDetailInfo.Sku next = it.next();
            hnp.a("WatchIdHelper", " [getWatchIdInfo] sku --> " + next);
            if (next != null && TextUtils.equals(str, next.getSkuCode())) {
                watchIdInfo.setRoundRadius(next.getRangle());
                for (WatchDetailInfo.ImageList imageList : next.getImageList()) {
                    if (imageList != null && TextUtils.equals(imageList.getImageTypeCode(), "device_manage_id")) {
                        watchIdInfo.setBgUrl(imageList.getImageUrl());
                    }
                }
            }
        }
        return watchIdInfo;
    }

    public final /* synthetic */ void j(WatchIdInfo watchIdInfo, add addVar) throws Throwable {
        n(jf8.a(), watchIdInfo, addVar);
    }

    public final /* synthetic */ void k(add addVar) throws Throwable {
        addVar.onNext(this.a);
    }

    public final /* synthetic */ udd l(String str, BaseResponse baseResponse) throws Throwable {
        WatchIdInfo watchIdInfoI = i(str, ((WatchDetailInfo) baseResponse.getBody()).getSkuList());
        this.a.setBgUrl(watchIdInfoI.getBgUrl());
        this.a.setRoundRadius(watchIdInfoI.getRoundRadius());
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.u0p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.k(addVar);
            }
        });
    }

    public final void n(Context context, WatchIdInfo watchIdInfo, add<WatchIdInfo> addVar) {
        hf8.e(context, watchIdInfo.getBgUrl(), new a(addVar, watchIdInfo));
    }

    public ocd<WatchIdInfo> o(String str, final String str2) {
        hnp.a("WatchIdHelper", "[syncWatchID] model = " + str + " skuCode = " + str2);
        HashMap map = new HashMap();
        map.put("type", "1");
        map.put("model", str);
        return ((eod) k3h.c(eod.class)).a(map).N(new g98() { // from class: com.oplus.aiunit.vision.s0p
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.l(str2, (BaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.t0p
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m((WatchIdInfo) obj);
            }
        }).D0(mqh.d()).h0(mqh.d());
    }
}

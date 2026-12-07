package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.DownloadProgressActivity;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.network.core.BaseResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class gk6 {
    public final Map<String, bk6> a;
    public final Map<String, Boolean> b;

    @Nullable
    public Pair<String, ik6> c;

    public class a implements bed<List<ResourceBean>> {
        public final /* synthetic */ int i;
        public final /* synthetic */ ak6[] j;
        public final /* synthetic */ bk6 k;
        public final /* synthetic */ DownloadConfig l;
        public final /* synthetic */ String m;

        public a(int i, ak6[] ak6VarArr, bk6 bk6Var, DownloadConfig downloadConfig, String str) {
            this.i = i;
            this.j = ak6VarArr;
            this.k = bk6Var;
            this.l = downloadConfig;
            this.m = str;
        }

        private void f(List<ResourceBean> list) {
            Boolean bool = (Boolean) gk6.this.b.get(this.m);
            f2b.g("DownloadResourceManager", "downloadResource onSuccess isActionValid " + bool);
            bk6 bk6Var = (bk6) gk6.this.a.remove(this.m);
            boolean z = false;
            if (bk6Var != null) {
                bk6Var.f5(list, bool != null && bool.booleanValue());
            }
            gk6.this.h(this.m);
            if (gk6.this.c == null || !TextUtils.equals((CharSequence) gk6.this.c.first, this.m)) {
                return;
            }
            ik6 ik6Var = (ik6) gk6.this.c.second;
            if (bool != null && bool.booleanValue()) {
                z = true;
            }
            ik6Var.f5(list, z);
        }

        public final /* synthetic */ Float c(int i, List list, Object[] objArr) throws Throwable {
            f2b.c("DownloadResourceManager", "zip progress " + Arrays.toString(objArr));
            float fFloatValue = 0.0f;
            for (Object obj : objArr) {
                fFloatValue += ((Float) obj).floatValue();
            }
            float f = i;
            if (fFloatValue == 100.0f * f) {
                f(list);
            }
            return Float.valueOf(fFloatValue / f);
        }

        public final /* synthetic */ void d(String str, Float f) throws Throwable {
            bk6 bk6Var = (bk6) gk6.this.a.get(str);
            if (bk6Var != null) {
                bk6Var.k4(f.floatValue());
            }
            if (gk6.this.c == null || !TextUtils.equals((CharSequence) gk6.this.c.first, str)) {
                return;
            }
            ((ik6) gk6.this.c.second).k4(f.floatValue());
        }

        @Override // com.oplus.aiunit.vision.bed
        @SuppressLint({"CheckResult"})
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onNext(@NonNull final List<ResourceBean> list) {
            if (list.size() != this.i) {
                onError(new Throwable("resourceBeanList.size() != resourceSize"));
                return;
            }
            ArrayList arrayList = new ArrayList(this.i);
            for (int i = 0; i < this.i; i++) {
                ak6 ak6Var = this.j[i];
                ResourceBean resourceBean = list.get(i);
                if (this.k.T4(resourceBean)) {
                    arrayList.add(ui6.g().e(resourceBean.getResPackageUrl(), ak6Var.a(), ak6Var.b(), ak6Var.d()).D0(mqh.d()));
                    f2b.c("DownloadResourceManager", "downloadResource url " + resourceBean.getResPackageUrl());
                }
            }
            if (arrayList.isEmpty()) {
                f2b.o("DownloadResourceManager", "downloadResource no update");
                f(list);
                return;
            }
            gk6.this.j(this.l);
            final int size = arrayList.size();
            ocd ocdVarH0 = ocd.j(arrayList, new g98() { // from class: com.oplus.aiunit.vision.dk6
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.c(size, list, (Object[]) obj);
                }
            }).h0(oc0.b());
            final String str = this.m;
            ocdVarH0.b(new a04() { // from class: com.oplus.aiunit.vision.ek6
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.d(str, (Float) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.fk6
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    this.i.onError((Throwable) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NonNull Throwable th) {
            String message = th.getMessage();
            f2b.g("DownloadResourceManager", "downloadResource error " + message);
            bk6 bk6Var = (bk6) gk6.this.a.remove(this.m);
            if (bk6Var != null) {
                bk6Var.onFail(message);
            }
            gk6.this.h(this.m);
            if (gk6.this.c == null || !TextUtils.equals((CharSequence) gk6.this.c.first, this.m)) {
                return;
            }
            ((ik6) gk6.this.c.second).onFail(message);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static class b {
        public static final gk6 a = new gk6();
    }

    public static /* synthetic */ List a(int i, Object[] objArr) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            ResourceBean resourceBean = (ResourceBean) ((BaseResponse) objArr[i2]).getBody();
            if (resourceBean != null) {
                arrayList.add(resourceBean);
            }
        }
        return arrayList;
    }

    public static gk6 g() {
        return b.a;
    }

    public void f(@NonNull bk6 bk6Var, @NonNull ak6... ak6VarArr) {
        final int length = ak6VarArr.length;
        ArrayList arrayList = new ArrayList(length);
        for (ak6 ak6Var : ak6VarArr) {
            arrayList.add(((f0h) k3h.c(f0h.class)).a(ak6Var.c()).D0(mqh.d()));
        }
        DownloadConfig downloadConfigK7 = bk6Var.K7();
        String uniqueKey = downloadConfigK7.getUniqueKey();
        this.b.put(uniqueKey, Boolean.TRUE);
        bk6 bk6Var2 = this.a.get(uniqueKey);
        if (bk6Var2 == null) {
            f2b.o("DownloadResourceManager", "downloadResource start");
            this.a.put(uniqueKey, bk6Var);
            ocd.c1(arrayList, new g98() { // from class: com.oplus.aiunit.vision.ck6
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return gk6.a(length, (Object[]) obj);
                }
            }).h0(oc0.b()).subscribe(new a(length, ak6VarArr, bk6Var, downloadConfigK7, uniqueKey));
        } else {
            f2b.o("DownloadResourceManager", "downloadResource duplicate");
            bk6Var2.A7();
            this.a.put(uniqueKey, bk6Var);
            j(downloadConfigK7);
        }
    }

    public void h(String str) {
        this.b.remove(str);
    }

    public void i(@Nullable Pair<String, ik6> pair) {
        this.c = pair;
    }

    public final void j(@NonNull DownloadConfig downloadConfig) {
        Activity activityL = bt.j().l();
        if (activityL == null || !downloadConfig.isShowProgressActivity()) {
            return;
        }
        Intent intent = new Intent(activityL, (Class<?>) DownloadProgressActivity.class);
        intent.putExtra("extra_download_config", downloadConfig);
        activityL.startActivity(intent);
    }

    public gk6() {
        this.a = new HashMap();
        this.b = new HashMap();
    }
}

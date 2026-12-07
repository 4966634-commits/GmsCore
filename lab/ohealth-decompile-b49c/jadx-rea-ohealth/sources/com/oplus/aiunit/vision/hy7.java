package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.business.flexible.service.Params;
import com.heytap.health.watch.watchface.business.flexible.service.Task;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class hy7 extends xx7 {
    public int u;
    public String v;
    public int w = 1;

    public class a implements eli<List<dc4>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<dc4> list) {
            yx7 yx7Var = (yx7) hy7.this.j();
            if (yx7Var == null) {
                hnp.b("FlexibleManagerPresenter", "[prepareRecords] --> error,view is null");
                return;
            }
            if (list != null && list.size() > 0) {
                yx7Var.a6(ec4.b(list), list.size() < hy7.this.w);
            } else {
                yx7Var.a6(new ArrayList(), true);
                hnp.b("FlexibleManagerPresenter", "[prepareRecords] --> error,view or records is null");
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("FlexibleManagerPresenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements eli<Boolean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            yx7 yx7Var = (yx7) hy7.this.j();
            if (yx7Var == null || !bool.booleanValue()) {
                hnp.b("FlexibleManagerPresenter", "[prepareRecords] --> error,view or records is null");
            } else {
                yx7Var.A();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("FlexibleManagerPresenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static /* synthetic */ void X(List list, dc4 dc4Var) {
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setWfUnique(dc4Var.b);
        list.add(baseWatchFaceBean);
    }

    public static /* synthetic */ Unit Y(final Map map, final List list, vki vkiVar, List list2) {
        list2.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.cy7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                hy7.a0(map, list, (Task) obj);
            }
        });
        hnp.a("FlexibleManagerPresenter", "[prepareRecords] --> records " + list);
        vkiVar.onSuccess(list);
        return null;
    }

    public static /* synthetic */ void a0(Map map, List list, Task task) {
        dc4 dc4Var = (dc4) map.get(task.getUniqueId());
        Params flexibleRecordParams = task.getFlexibleRecordParams();
        if (dc4Var != null) {
            list.remove(dc4Var);
            dc4Var.d = task.getFlexibleRecordParams().getPreviewPath();
            list.add(0, dc4Var);
        } else if (flexibleRecordParams.getType() == 9) {
            dc4 dc4Var2 = new dc4();
            dc4Var2.a = task.getDeviceMac();
            dc4Var2.d = flexibleRecordParams.getPreviewPath();
            dc4Var2.h = 9;
            dc4Var2.k = flexibleRecordParams.getPackageName();
            dc4Var2.b = task.getUniqueId();
            dc4Var2.i = flexibleRecordParams.getConfigData();
            list.add(0, dc4Var2);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        yx7 yx7Var = (yx7) j();
        if (yx7Var != null) {
            String str = this.v;
            if (str == null) {
                str = "";
            }
            yx7Var.P(str);
            yx7Var.E9(this.w, this.v);
        }
        S(this.u);
    }

    @Override // com.oplus.aiunit.vision.xx7
    public void P(final List<ec4> list) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.dy7
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.f0(list, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new b());
    }

    @Override // com.oplus.aiunit.vision.xx7
    public int Q() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.xx7
    public void R() {
        yx7 yx7Var = (yx7) j();
        if (yx7Var == null || !yx7Var.j1()) {
            return;
        }
        S(this.u);
    }

    @Override // com.oplus.aiunit.vision.xx7
    public void S(final int i) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.zx7
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.g0(i, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new a());
    }

    public final /* synthetic */ void e0(dc4 dc4Var) {
        sz3.a.t(this.l.getDeviceMac(), dc4Var);
    }

    public final /* synthetic */ void f0(List list, vki vkiVar) throws Throwable {
        List<dc4> listA = ec4.a(list);
        hnp.a("FlexibleManagerPresenter", "[delete] -->records " + listA);
        h0(listA);
        listA.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.ey7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.i.e0((dc4) obj);
            }
        });
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void g0(int i, final vki vkiVar) throws Throwable {
        final List<dc4> listW = eb4.a().w(i, this.p);
        final HashMap map = new HashMap();
        listW.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.ay7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                dc4 dc4Var = (dc4) obj;
                map.put(dc4Var.b, dc4Var);
            }
        });
        com.heytap.health.watch.watchface.business.flexible.service.a.a.q(new Function1() { // from class: com.oplus.aiunit.vision.by7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hy7.Y(map, listW, vkiVar, (List) obj);
            }
        });
    }

    public void h0(List<dc4> list) {
        final ArrayList arrayList = new ArrayList();
        list.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.fy7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                hy7.X(arrayList, (dc4) obj);
            }
        });
        iop.v(arrayList).m(jfh.c()).d(new a04() { // from class: com.oplus.aiunit.vision.gy7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.a("FlexibleManagerPresenter", "sendDeleteMessage success");
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        if (intent != null) {
            this.u = oea.e(intent, "tag_type", 0);
            this.v = oea.h(intent, "tag_name");
            this.w = oea.e(intent, "tag_max_count", 1);
            hnp.d("FlexibleManagerPresenter", "[confirmCreationType] --> mCreateType " + this.u + " mTitle " + this.v + " mMaxCount " + this.w);
        }
    }
}

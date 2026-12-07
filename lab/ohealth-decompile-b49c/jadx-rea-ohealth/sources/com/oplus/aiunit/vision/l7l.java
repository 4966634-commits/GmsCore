package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operation.medal.activity.MedalDetailsActivity;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class l7l {
    public static final String d = "l7l";
    public ArrayList<MedalUploadBean> a = new ArrayList<>();
    public ArrayList<MedalListBean> b = new ArrayList<>();
    public List<nb1> c = new ArrayList();

    public void b(nb1 nb1Var) {
        if (nb1Var == null) {
            f2b.g(d, "BaseLogic can not be null!");
        } else {
            this.c.add(nb1Var);
        }
    }

    public final void c() {
        if (this.c.isEmpty()) {
            f2b.g(d, "mInterceptors can not be empty!");
            return;
        }
        Iterator<nb1> it = this.c.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(this.a, this.b);
            } catch (Exception e) {
                f2b.g(d, e.toString());
            }
        }
    }

    public final /* synthetic */ void d(Context context, Integer num) throws Throwable {
        c();
        e(context);
    }

    public final void e(Context context) {
        h();
        Iterator<MedalListBean> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().setAckStatus(1);
        }
        g(this.b);
        f2b.o(d, "pop medals num:" + this.b.size());
        if (this.b.size() > 0) {
            rmb.a(context);
            Intent intent = new Intent(context, (Class<?>) MedalDetailsActivity.class);
            Collections.reverse(this.b);
            intent.putExtra("MedalDetailList", this.b);
            intent.setFlags(268435456);
            context.startActivity(intent);
            smb.a().c(this.b);
        }
    }

    public void f(final Context context) {
        ocd.d0(1).h0(mqh.d()).E(new a04() { // from class: com.oplus.aiunit.vision.k7l
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.d(context, (Integer) obj);
            }
        }).c();
    }

    public final void g(List<MedalListBean> list) {
        int size = list.size() - 5;
        if (size > 0) {
            list.subList(0, size).clear();
        }
    }

    public final void h() {
        List<MedalAllListBean> listG = MedalUploadSaveManager.e().g();
        if (this.a.size() > 0) {
            MedalUploadSaveManager.e().t(this.a, listG);
        }
    }
}

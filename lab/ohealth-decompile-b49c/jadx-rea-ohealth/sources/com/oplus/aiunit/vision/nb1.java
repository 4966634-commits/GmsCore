package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class nb1 implements yea {
    public final String a = super.getClass().getSimpleName();
    public int b = 0;
    public List<String> c = new ArrayList();

    public nb1() {
        m();
    }

    public void b(String str) {
        this.c.add(str);
    }

    public void c(String str) {
        if (i(str)) {
            return;
        }
        b(str);
    }

    public void d(String str) {
        Iterator<MedalAllListBean> it = MedalUploadSaveManager.e().g().iterator();
        while (it.hasNext()) {
            for (MedalListBean medalListBean : it.next().getMedalList()) {
                if (medalListBean.getCode().startsWith(str)) {
                    this.c.add(medalListBean.getCode());
                }
            }
        }
    }

    public void e() {
        if (j()) {
            return;
        }
        f2b.o(this.a, "medal:" + this.c.get(this.b) + " break record ");
    }

    public void f(List<MedalUploadBean> list, List<MedalListBean> list2) {
        this.b++;
        if (j()) {
            l(list, list2);
        } else {
            a(list, list2);
        }
    }

    public MedalListBean g() {
        MedalListBean medalListBeanH;
        return (j() || (medalListBeanH = MedalUploadSaveManager.e().h(this.c.get(this.b))) == null) ? new MedalListBean() : medalListBeanH;
    }

    public boolean h() {
        return this.c.size() > 0;
    }

    public final boolean i(String str) {
        MedalListBean medalListBeanH = MedalUploadSaveManager.e().h(str);
        return medalListBeanH != null && medalListBeanH.getGetResult() == 1;
    }

    public final boolean j() {
        return this.c.size() <= this.b;
    }

    public void k() {
        if (j()) {
            return;
        }
        f2b.o(this.a, "get new medal:" + this.c.get(this.b));
    }

    public void l(List<MedalUploadBean> list, List<MedalListBean> list2) {
    }

    public abstract void m();
}

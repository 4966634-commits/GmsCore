package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import java.util.List;

/* loaded from: classes2.dex */
public class eb4 implements db4 {
    public db4 a;

    public static class a {
        public static final eb4 a = new eb4();
    }

    public static eb4 a() {
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.db4
    public void delete(String str) {
        this.a.delete(upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public int j(List<dc4> list) {
        if (list == null || list.size() == 0) {
            hnp.g("CreationDaoImpl", "[delete] failed and records == null.");
            return -1;
        }
        for (dc4 dc4Var : list) {
            dc4Var.a = upl.a(dc4Var.a);
        }
        return this.a.j(list);
    }

    @Override // com.oplus.aiunit.vision.db4
    public int k() {
        return this.a.k();
    }

    @Override // com.oplus.aiunit.vision.db4
    public dc4 l(int i, String str, String str2) {
        return this.a.l(i, upl.a(str), str2);
    }

    @Override // com.oplus.aiunit.vision.db4
    public int m(dc4 dc4Var) {
        dc4Var.a = upl.a(dc4Var.a);
        return this.a.m(dc4Var);
    }

    @Override // com.oplus.aiunit.vision.db4
    public List<dc4> n(String str) {
        return this.a.n(upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public void o(dc4 dc4Var) {
        dc4Var.a = upl.a(dc4Var.a);
        this.a.o(dc4Var);
    }

    @Override // com.oplus.aiunit.vision.db4
    public int p(dc4 dc4Var) {
        hnp.a("CreationDaoImpl", "delete " + dc4Var);
        dc4Var.a = upl.a(dc4Var.a);
        return this.a.p(dc4Var);
    }

    @Override // com.oplus.aiunit.vision.db4
    public List<dc4> q(int i, String str) {
        return this.a.q(i, upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public void r(dc4 dc4Var) {
        dc4Var.a = upl.a(dc4Var.a);
        this.a.r(dc4Var);
    }

    @Override // com.oplus.aiunit.vision.db4
    public dc4 s(String str, String str2) {
        return this.a.s(upl.a(str), str2);
    }

    @Override // com.oplus.aiunit.vision.db4
    public int t(int i, String str) {
        return this.a.t(i, upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public int u(String str) {
        return this.a.u(upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public dc4 v(int i, String str, String str2) {
        return this.a.v(i, upl.a(str), str2);
    }

    @Override // com.oplus.aiunit.vision.db4
    public List<dc4> w(int i, String str) {
        return this.a.w(i, upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public int x(int i, String str) {
        return this.a.x(i, upl.a(str));
    }

    @Override // com.oplus.aiunit.vision.db4
    public int y(String str) {
        return this.a.y(upl.a(str));
    }

    public eb4() {
        this.a = CreationDatabase.g().f();
    }

    @Override // com.oplus.aiunit.vision.db4
    public void delete(String str, String str2) {
        hnp.d("CreationDaoImpl", "delete packageName " + str2);
        this.a.delete(upl.a(str), str2);
    }
}

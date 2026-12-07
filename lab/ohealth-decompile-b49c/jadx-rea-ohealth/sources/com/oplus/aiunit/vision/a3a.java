package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class a3a {
    public final List<ImageItem> a;
    public List<ImageItem> b;
    public List<ImageFolder> c;
    public int d;
    public int e;
    public int f;

    public static class a {
        public static final a3a a = new a3a();
    }

    public static a3a g() {
        return a.a;
    }

    public void a(int i, ImageItem imageItem, boolean z) {
        if (z) {
            this.b.add(imageItem);
        } else {
            this.b.remove(imageItem);
        }
    }

    public void b() {
        List<ImageFolder> list = this.c;
        if (list != null) {
            list.clear();
            this.c = null;
        }
        List<ImageItem> list2 = this.b;
        if (list2 != null) {
            list2.clear();
        }
        this.d = 0;
    }

    public void c() {
        this.a.clear();
    }

    public void d() {
        List<ImageItem> list = this.b;
        if (list != null) {
            list.clear();
        }
    }

    public List<ImageItem> e() {
        return this.a;
    }

    public ArrayList<ImageItem> f() {
        List<ImageFolder> list = this.c;
        if (list == null) {
            return null;
        }
        int size = list.size();
        int i = this.d;
        if (size <= i) {
            return null;
        }
        return this.c.get(i).mImages;
    }

    public int h() {
        return this.e;
    }

    public int i() {
        List<ImageItem> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<ImageItem> j() {
        return this.b;
    }

    public int k() {
        return this.f;
    }

    public void l(List<ImageItem> list) {
        if (list != null) {
            this.a.clear();
            this.a.addAll(list);
        }
    }

    public void m(int i) {
        this.d = i;
    }

    public void n(List<ImageFolder> list) {
        this.c = list;
    }

    public void o(int i) {
        this.e = i;
    }

    public void p(List<ImageItem> list) {
        if (list != null) {
            this.b.clear();
            this.b.addAll(list);
        }
    }

    public void q(int i) {
        this.f = i;
    }

    public a3a() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = 0;
        this.e = 10;
        this.f = 10;
    }
}

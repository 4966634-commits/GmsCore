package com.oplus.aiunit.vision;

import com.heytap.health.watch0.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class d3a {
    public List<ImageItem> a;
    public List<ImageFolder> b;
    public int c;
    public int d;
    public int e;

    public static class a {
        public static final d3a a = new d3a();
    }

    public static d3a e() {
        return a.a;
    }

    public void a(int i, ImageItem imageItem, boolean z) {
        if (z) {
            this.a.add(imageItem);
        } else {
            this.a.remove(imageItem);
        }
    }

    public void b() {
        List<ImageFolder> list = this.b;
        if (list != null) {
            list.clear();
        }
        List<ImageItem> list2 = this.a;
        if (list2 != null) {
            list2.clear();
        }
        this.c = 0;
    }

    public void c() {
        List<ImageItem> list = this.a;
        if (list != null) {
            list.clear();
        }
    }

    public ArrayList<ImageItem> d() {
        int size = this.b.size();
        int i = this.c;
        if (size <= i) {
            return null;
        }
        return this.b.get(i).mImages;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        List<ImageItem> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<ImageItem> h() {
        return this.a;
    }

    public int i() {
        return this.e;
    }

    public void j(int i) {
        this.c = i;
    }

    public void k(List<ImageFolder> list) {
        this.b.clear();
        this.b.addAll(list);
    }

    public void l(int i) {
        this.d = i;
    }

    public void m(List<ImageItem> list) {
        if (list != null) {
            this.a.clear();
            this.a.addAll(list);
        }
    }

    public d3a() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = 0;
        this.d = 10;
        this.e = 10;
    }
}

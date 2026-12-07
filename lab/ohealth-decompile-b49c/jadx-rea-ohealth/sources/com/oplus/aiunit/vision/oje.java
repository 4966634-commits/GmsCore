package com.oplus.aiunit.vision;

import com.heytap.health.photo.bean.ImageFolder;
import com.heytap.health.photo.bean.ImageItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class oje {
    public List<ImageItem> a;
    public List<ImageFolder> b;
    public int c;
    public int d;
    public int e;

    public static class a {
        public static final oje a = new oje();
    }

    public static oje d() {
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
        List<ImageItem> list = this.a;
        if (list != null) {
            list.clear();
        }
    }

    public ArrayList<ImageItem> c() {
        List<ImageFolder> list = this.b;
        if (list == null) {
            return null;
        }
        int size = list.size();
        int i = this.c;
        if (size <= i) {
            return null;
        }
        return this.b.get(i).mImages;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        List<ImageItem> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<ImageItem> g() {
        return this.a;
    }

    public int h() {
        return this.e;
    }

    public void i(int i) {
        this.c = i;
    }

    public void j(List<ImageFolder> list) {
        this.b = list;
    }

    public void k(int i) {
        this.d = i;
    }

    public void l(int i) {
        this.e = i;
    }

    public oje() {
        this.a = new ArrayList();
        this.c = 0;
    }
}

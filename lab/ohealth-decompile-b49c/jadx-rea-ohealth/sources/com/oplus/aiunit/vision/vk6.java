package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes9.dex */
public class vk6 implements vtn<Drawable> {
    public final int a;
    public final boolean b;
    public wk6 c;

    public static class a {
        public final int a;
        public boolean b;

        public a(int i) {
            this.a = i;
        }

        public vk6 a() {
            return new vk6(this.a, this.b);
        }
    }

    public vk6(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.vtn
    public utn<Drawable> a(DataSource dataSource, boolean z) {
        return dataSource == DataSource.MEMORY_CACHE ? auc.b() : b();
    }

    public final utn<Drawable> b() {
        if (this.c == null) {
            this.c = new wk6(this.a, this.b);
        }
        return this.c;
    }
}

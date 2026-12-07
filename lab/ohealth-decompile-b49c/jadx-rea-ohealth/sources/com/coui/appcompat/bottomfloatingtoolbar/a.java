package com.coui.appcompat.bottomfloatingtoolbar;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class a {
    public Drawable c;
    public CharSequence d;
    public View h;
    public int a = -1;
    public int b = 0;
    public CharSequence e = "";
    public boolean f = false;
    public boolean g = false;

    /* renamed from: com.coui.appcompat.bottomfloatingtoolbar.a$a, reason: collision with other inner class name */
    public static class C0167a {
        public Drawable c;
        public CharSequence d;
        public CharSequence e;
        public View h;
        public int a = -1;
        public int b = 0;
        public boolean f = false;
        public boolean g = true;

        public a i() {
            a aVar = new a();
            aVar.b(this);
            return aVar;
        }

        public C0167a j() {
            this.a = -1;
            this.b = 0;
            this.c = null;
            this.d = "";
            this.e = "";
            this.f = false;
            this.g = true;
            this.h = null;
            return this;
        }

        public C0167a k(CharSequence charSequence) {
            this.e = charSequence;
            return this;
        }

        public C0167a l(boolean z) {
            this.g = z;
            return this;
        }

        public C0167a m(int i) {
            this.b = i;
            return this;
        }

        public C0167a n(Drawable drawable) {
            this.c = drawable;
            return this;
        }

        public C0167a o(int i) {
            this.a = i;
            return this;
        }

        public C0167a p(String str) {
            this.d = str;
            return this;
        }
    }

    public final void b(C0167a c0167a) {
        this.a = c0167a.a;
        this.b = c0167a.b;
        this.c = c0167a.c;
        this.d = c0167a.d;
        this.e = c0167a.e;
        this.f = c0167a.f;
        this.g = c0167a.g;
        View view = c0167a.h;
        this.h = view;
        if (view != null) {
            view.setId(c0167a.a);
        }
    }

    public CharSequence c() {
        return this.e;
    }

    public int d() {
        return this.b;
    }

    public Drawable e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    public CharSequence g() {
        return this.d;
    }

    public View h() {
        View view = this.h;
        if (view != null) {
            view.setId(this.a);
        }
        return this.h;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.f;
    }

    public String toString() {
        return "COUIBottomFloatingToolbarItem{mDescription=" + ((Object) this.e) + ", mId=" + this.a + ", mGroupId=" + this.b + ", mIcon=" + this.c + ", mTitle='" + ((Object) this.d) + "', mShowRedDot=" + this.f + ", mEnabled=" + this.g + ", mView=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}

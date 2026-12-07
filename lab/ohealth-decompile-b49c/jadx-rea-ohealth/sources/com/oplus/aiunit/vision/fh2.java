package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabView;

/* loaded from: classes9.dex */
public class fh2 {
    public COUITabLayout a;
    public COUITabView b;
    public Object c;
    public Drawable d;
    public CharSequence e;
    public CharSequence f;
    public View h;
    public int g = -1;
    public boolean i = true;

    @Nullable
    public CharSequence a() {
        return this.f;
    }

    @Nullable
    public View b() {
        return this.h;
    }

    @Nullable
    public Drawable c() {
        return this.d;
    }

    public int d() {
        return this.g;
    }

    @Nullable
    public COUIHintRedDot e() {
        COUITabView cOUITabView = this.b;
        if (cOUITabView != null) {
            return cOUITabView.getHintRedDot();
        }
        return null;
    }

    @Nullable
    public CharSequence f() {
        return this.e;
    }

    public COUITabView g() {
        return this.b;
    }

    public boolean h() {
        COUITabLayout cOUITabLayout = this.a;
        if (cOUITabLayout != null) {
            return cOUITabLayout.getSelectedTabPosition() == this.g;
        }
        throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
    }

    public void i() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = -1;
        this.h = null;
    }

    public void j() {
        COUITabLayout cOUITabLayout = this.a;
        if (cOUITabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
        }
        cOUITabLayout.b0(this);
    }

    public void k(boolean z) {
        this.i = z;
    }

    @NonNull
    public fh2 l(@Nullable CharSequence charSequence) {
        this.f = charSequence;
        s();
        return this;
    }

    @NonNull
    public fh2 m(@LayoutRes int i) {
        COUITabLayout cOUITabLayout = this.a;
        if (cOUITabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
        }
        this.h = LayoutInflater.from(cOUITabLayout.getContext()).inflate(i, (ViewGroup) this.a, false);
        return this;
    }

    @NonNull
    public fh2 n(@DrawableRes int i) {
        COUITabLayout cOUITabLayout = this.a;
        if (cOUITabLayout != null) {
            return o(ResourcesCompat.getDrawable(cOUITabLayout.getResources(), i, null));
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    @NonNull
    public fh2 o(@Nullable Drawable drawable) {
        this.d = drawable;
        s();
        return this;
    }

    public void p(int i) {
        this.g = i;
    }

    @NonNull
    public fh2 q(@Nullable CharSequence charSequence) {
        this.e = charSequence;
        s();
        return this;
    }

    public fh2 r() {
        s();
        return this;
    }

    public void s() {
        COUITabView cOUITabView = this.b;
        if (cOUITabView != null) {
            cOUITabView.f();
        }
    }
}

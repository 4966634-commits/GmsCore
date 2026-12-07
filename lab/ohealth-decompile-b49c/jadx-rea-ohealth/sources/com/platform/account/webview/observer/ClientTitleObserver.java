package com.platform.account.webview.observer;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.ac6;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.xpc;
import com.oplus.aiunit.vision.xtn;
import com.platform.account.webview.R$color;
import com.platform.account.webview.R$dimen;
import com.platform.account.webview.R$drawable;
import com.platform.account.webview.R$id;
import com.platform.account.webview.event.JSSetClientTitleEvent;
import com.platform.account.webview.observer.ClientTitleObserver;
import com.platform.account.webview.webview.AccountWebView;
import java.lang.ref.SoftReference;

/* loaded from: classes12.dex */
public class ClientTitleObserver extends BaseObserver {
    public Fragment i;
    public int j;
    public Drawable k;
    public JSSetClientTitleEvent l;
    public int m;
    public final Activity n;
    public final Toolbar o;
    public final ViewGroup p;
    public ViewGroup q;
    public final View r;
    public final AccountWebView s;
    public final boolean t;
    public String u;
    public boolean v;
    public c w;

    public static class b {
        public Fragment a;
        public int b = 2;
        public Toolbar c;
        public ViewGroup d;
        public ViewGroup e;
        public View f;
        public AccountWebView g;
        public boolean h;
        public String i;
        public boolean j;
        public c k;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public ClientTitleObserver l() {
            return new ClientTitleObserver(this);
        }

        public b m(boolean z) {
            this.h = z;
            return this;
        }

        public b n(c cVar) {
            this.k = cVar;
            return this;
        }

        public b o(ViewGroup viewGroup) {
            this.e = viewGroup;
            return this;
        }

        public b p(boolean z) {
            this.j = z;
            return this;
        }

        public b q(Toolbar toolbar) {
            this.c = toolbar;
            return this;
        }

        public b r(View view) {
            this.f = view;
            return this;
        }

        public b s(int i) {
            this.b = i;
            return this;
        }

        public b t(ViewGroup viewGroup) {
            this.d = viewGroup;
            return this;
        }

        public b u(String str) {
            this.i = str;
            return this;
        }

        public b v(AccountWebView accountWebView) {
            this.g = accountWebView;
            return this;
        }
    }

    public interface c {
        void a(float f);

        void b(boolean z);

        void c();

        void onClose();
    }

    public static class d implements ViewTreeObserver.OnGlobalLayoutListener {
        public SoftReference<ClientTitleObserver> i;

        public d(ClientTitleObserver clientTitleObserver) {
            this.i = new SoftReference<>(clientTitleObserver);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            SoftReference<ClientTitleObserver> softReference = this.i;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            this.i.get().p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (TextUtils.isEmpty(this.i.get().u)) {
                return;
            }
            this.i.get().o.setTitle(this.i.get().u);
        }
    }

    public static /* synthetic */ void a(ClientTitleObserver clientTitleObserver, View view) {
        c cVar = clientTitleObserver.w;
        if (cVar != null) {
            cVar.c();
        }
    }

    public static /* synthetic */ void b(ClientTitleObserver clientTitleObserver, int i, int i2, int i3, int i4) {
        clientTitleObserver.g(i2);
        clientTitleObserver.h(clientTitleObserver.j, i2);
    }

    public static /* synthetic */ void c(ClientTitleObserver clientTitleObserver, View view) {
        c cVar = clientTitleObserver.w;
        if (cVar != null) {
            cVar.onClose();
        }
    }

    public final void g(int i) {
        int i2 = (int) (i * 0.2d);
        if (i2 < 0 || i2 > 100) {
            return;
        }
        this.r.setAlpha(i2 / 100.0f);
    }

    public final void h(int i, int i2) {
        if (i != 3) {
            return;
        }
        this.m = (int) ((Math.min(Math.max(i2, 0), r3) / this.p.getMeasuredHeight()) * 255.0f);
        int color = ((ColorDrawable) this.p.getBackground()).getColor();
        this.p.setBackgroundColor(Color.argb(this.m, Color.red(color), Color.green(color), Color.blue(color)));
    }

    public final void i() {
        xtn.d(this.n.getWindow(), ac6.a(this.n));
        Toolbar toolbar = this.o;
        if (toolbar != null) {
            this.k = toolbar.getNavigationIcon();
            if (this.n instanceof AppCompatActivity) {
                if (!this.t) {
                    this.o.setNavigationIcon((Drawable) null);
                }
                this.s.setOnScrollListener(new AccountWebView.a() { // from class: com.oplus.aiunit.vision.q93
                    @Override // com.platform.account.webview.webview.AccountWebView.a
                    public final void a(int i, int i2, int i3, int i4) {
                        ClientTitleObserver.b(this.a, i, i2, i3, i4);
                    }
                });
                this.p.getViewTreeObserver().addOnGlobalLayoutListener(new d(this));
            } else {
                lm.c("ClientTitleObserver", "UcWebExtFragment's container mActivity must be AppCompatActivity");
            }
            v();
            xpc.f(this.n, new View[0]);
        }
    }

    public final void j(JSSetClientTitleEvent jSSetClientTitleEvent) {
        if (jSSetClientTitleEvent.isCloseIcon) {
            this.o.setNavigationIcon(R$drawable.ac_back_close);
            this.o.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r93
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ClientTitleObserver.c(this.i, view);
                }
            });
        } else {
            Drawable drawable = this.k;
            if (drawable != null) {
                this.o.setNavigationIcon(drawable);
                this.o.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s93
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ClientTitleObserver.a(this.i, view);
                    }
                });
            }
        }
        if (!TextUtils.isEmpty(jSSetClientTitleEvent.backColor)) {
            if (!jSSetClientTitleEvent.backColor.startsWith("#")) {
                jSSetClientTitleEvent.backColor = "#" + jSSetClientTitleEvent.backColor;
            }
            fin.a(this.o.getNavigationIcon(), Color.parseColor(jSSetClientTitleEvent.backColor));
        }
        if (TextUtils.isEmpty(jSSetClientTitleEvent.toolBarBackColor)) {
            return;
        }
        if (!jSSetClientTitleEvent.toolBarBackColor.startsWith("#")) {
            jSSetClientTitleEvent.toolBarBackColor = "#" + jSSetClientTitleEvent.toolBarBackColor;
        }
        try {
            this.p.setBackgroundColor(Color.parseColor(jSSetClientTitleEvent.toolBarBackColor));
        } catch (Exception e) {
            lm.c("ClientTitleObserver", "setBack error! " + e.getMessage());
        }
    }

    public final void k(JSSetClientTitleEvent jSSetClientTitleEvent, AppCompatActivity appCompatActivity) {
        if (TextUtils.isEmpty(jSSetClientTitleEvent.navigationBarColor)) {
            return;
        }
        if (!jSSetClientTitleEvent.navigationBarColor.startsWith("#")) {
            jSSetClientTitleEvent.navigationBarColor = "#" + jSSetClientTitleEvent.navigationBarColor;
        }
        try {
            appCompatActivity.getWindow().setNavigationBarColor(Color.parseColor(jSSetClientTitleEvent.navigationBarColor));
        } catch (Exception e) {
            lm.c("ClientTitleObserver", "setBottomNavigateBarColor failed! " + e.getMessage());
        }
    }

    public void l(JSSetClientTitleEvent jSSetClientTitleEvent, Menu menu, MenuItem menuItem, MenuItem menuItem2, boolean z) {
        Fragment fragment;
        if (jSSetClientTitleEvent == null || (fragment = this.i) == null) {
            return;
        }
        if (!(fragment.getActivity() instanceof AppCompatActivity)) {
            lm.c("ClientTitleObserver", "activity of web must be AppCompatActivity");
            return;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.i.getActivity();
        if (this.o == null) {
            return;
        }
        w(appCompatActivity, jSSetClientTitleEvent, menuItem, menuItem2, menu, z);
    }

    public final void m(boolean z) {
        if (!z) {
            this.q.setPadding(0, 0, 0, 0);
            return;
        }
        this.p.measure(0, 0);
        this.q.setPadding(0, this.p.getMeasuredHeight(), 0, 0);
    }

    public void n(Toolbar toolbar) {
        Fragment fragment = this.i;
        if (fragment == null || fragment.getActivity() == null || toolbar == null || this.l == null) {
            return;
        }
        s((AppCompatActivity) this.i.getActivity(), this.l);
        this.l = null;
    }

    public final void o(JSSetClientTitleEvent jSSetClientTitleEvent, MenuItem menuItem, MenuItem menuItem2, Menu menu) {
        boolean z = (jSSetClientTitleEvent.isNeedBackIcon && this.t) ? false : true;
        if (z) {
            this.o.setNavigationIcon((Drawable) null);
        }
        this.w.b(z);
        if (menuItem != null) {
            menuItem.setVisible(!jSSetClientTitleEvent.isNeedBackIcon);
            menuItem.setTitle(jSSetClientTitleEvent.backText);
        }
        p(jSSetClientTitleEvent, menuItem2, menu);
    }

    @Override // com.platform.account.webview.observer.BaseObserver, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        this.s.setOnScrollListener(null);
        super.onDestroy(lifecycleOwner);
        this.i = null;
    }

    public final void p(JSSetClientTitleEvent jSSetClientTitleEvent, MenuItem menuItem, Menu menu) {
        if (menuItem == null) {
            lm.c("ClientTitleObserver", "mMenuItemNext is null");
            return;
        }
        menuItem.setVisible(true);
        menuItem.setEnabled(true);
        if (TextUtils.isEmpty(jSSetClientTitleEvent.rightIconID)) {
            lm.c("ClientTitleObserver", "event.rightIconID is null");
            q(jSSetClientTitleEvent, menuItem, menu);
            return;
        }
        menuItem.setIcon(JSSetClientTitleEvent.getRigitIconResId(jSSetClientTitleEvent.rightIconID));
        if (TextUtils.isEmpty(jSSetClientTitleEvent.rightIconColor)) {
            return;
        }
        if (!jSSetClientTitleEvent.rightIconColor.startsWith("#")) {
            jSSetClientTitleEvent.rightIconColor = "#" + jSSetClientTitleEvent.rightIconColor;
        }
        fin.a(menuItem.getIcon(), Color.parseColor(jSSetClientTitleEvent.rightIconColor));
    }

    public final void q(JSSetClientTitleEvent jSSetClientTitleEvent, MenuItem menuItem, Menu menu) {
        if (!jSSetClientTitleEvent.isNeedRightIcon) {
            r(jSSetClientTitleEvent, menuItem, menu);
            return;
        }
        lm.c("ClientTitleObserver", "isNeedRightIcon  =  true");
        menuItem.setIcon(JSSetClientTitleEvent.getRigitIconResId(jSSetClientTitleEvent.nextText));
        if (TextUtils.isEmpty(jSSetClientTitleEvent.rightIconColor)) {
            return;
        }
        if (!jSSetClientTitleEvent.rightIconColor.startsWith("#")) {
            jSSetClientTitleEvent.rightIconColor = "#" + jSSetClientTitleEvent.rightIconColor;
        }
        fin.a(menuItem.getIcon(), Color.parseColor(jSSetClientTitleEvent.rightIconColor));
    }

    public final void r(JSSetClientTitleEvent jSSetClientTitleEvent, MenuItem menuItem, Menu menu) {
        if (!TextUtils.isEmpty(jSSetClientTitleEvent.menuTextColor)) {
            MenuItem menuItemFindItem = menu.findItem(R$id.menu_next);
            SpannableString spannableString = new SpannableString(jSSetClientTitleEvent.nextText);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#" + jSSetClientTitleEvent.menuTextColor)), 0, spannableString.length(), 0);
            menuItemFindItem.setTitle(spannableString);
        } else if (!TextUtils.isEmpty(jSSetClientTitleEvent.nextTextColor)) {
            if (!jSSetClientTitleEvent.nextTextColor.startsWith("#")) {
                jSSetClientTitleEvent.nextTextColor = "#" + jSSetClientTitleEvent.nextTextColor;
            }
            try {
                int color = Color.parseColor(jSSetClientTitleEvent.nextTextColor);
                SpannableString spannableString2 = new SpannableString(jSSetClientTitleEvent.nextText);
                spannableString2.setSpan(new ForegroundColorSpan(color), 0, spannableString2.length(), 0);
                menuItem.setTitle(spannableString2);
            } catch (Exception e) {
                lm.c("ClientTitleObserver", "setMenuTextColor error! " + e.getMessage());
            }
        } else if (TextUtils.isEmpty(jSSetClientTitleEvent.nextText)) {
            menuItem.setEnabled(false);
        } else {
            menuItem.setTitle(jSSetClientTitleEvent.nextText);
        }
        menuItem.setIcon((Drawable) null);
    }

    public final void s(AppCompatActivity appCompatActivity, JSSetClientTitleEvent jSSetClientTitleEvent) {
        if (TextUtils.isEmpty(jSSetClientTitleEvent.titleColor)) {
            this.o.setTitleTextColor(appCompatActivity.getResources().getColor(R$color.web_sdk_toolbar_title_color));
        } else {
            if (!jSSetClientTitleEvent.titleColor.startsWith("#")) {
                jSSetClientTitleEvent.titleColor = "#" + jSSetClientTitleEvent.titleColor;
            }
            this.o.setTitleTextColor(Color.parseColor(jSSetClientTitleEvent.titleColor));
        }
        if (JSSetClientTitleEvent.statusbarToDark(jSSetClientTitleEvent.statusbarTint)) {
            xtn.d(appCompatActivity.getWindow(), false);
        } else if (JSSetClientTitleEvent.statusbarToLight(jSSetClientTitleEvent.statusbarTint)) {
            xtn.d(appCompatActivity.getWindow(), true);
        }
        if (TextUtils.equals(CervicalMucusRecord.Sensation.LIGHT, jSSetClientTitleEvent.statusBarModel)) {
            t(appCompatActivity, true);
        } else {
            t(appCompatActivity, false);
        }
        if (TextUtils.isEmpty(jSSetClientTitleEvent.statusBarBackColor)) {
            return;
        }
        if (!jSSetClientTitleEvent.statusBarBackColor.startsWith("#")) {
            jSSetClientTitleEvent.statusBarBackColor = "#" + jSSetClientTitleEvent.statusBarBackColor;
        }
        try {
            appCompatActivity.getWindow().setStatusBarColor(Color.parseColor(jSSetClientTitleEvent.statusBarBackColor));
        } catch (Exception e) {
            lm.c("ClientTitleObserver", "setStatusBarColor failed! " + e.getMessage());
        }
    }

    public final void t(AppCompatActivity appCompatActivity, boolean z) {
        boolean zA = ac6.a(appCompatActivity);
        Window window = appCompatActivity.getWindow();
        if (!zA) {
            xtn.g(window);
        } else if (z) {
            xtn.g(window);
        } else {
            xtn.f(window);
        }
    }

    public final void u(JSSetClientTitleEvent jSSetClientTitleEvent) {
        String string = this.o.getTitle() != null ? this.o.getTitle().toString() : "";
        if (TextUtils.isEmpty(this.u) && !TextUtils.isEmpty(jSSetClientTitleEvent.title)) {
            string = jSSetClientTitleEvent.title;
        }
        this.o.setTitle(jSSetClientTitleEvent.hideToolbarTitle ? "" : string);
        if (TextUtils.isEmpty(jSSetClientTitleEvent.titleSize)) {
            return;
        }
        try {
            this.w.a(Float.parseFloat(jSSetClientTitleEvent.titleSize));
        } catch (Exception e) {
            lm.c("ClientTitleObserver", "setTitleText failed! " + e.getMessage());
        }
    }

    public void v() {
        int i;
        ViewGroup viewGroup = this.p;
        if (viewGroup == null || (i = this.j) == 0) {
            return;
        }
        if (i == 1) {
            viewGroup.setVisibility(8);
            m(false);
            boolean zC = xtn.c(this.n.getWindow());
            xtn.a(this.n);
            if (zC) {
                xtn.d(this.n.getWindow(), true);
                return;
            }
            return;
        }
        if (i == 2) {
            xtn.a(this.n);
            xtn.d(this.n.getWindow(), ac6.a(this.n));
            int iB = xtn.b(this.n);
            if (this.v) {
                this.p.setPadding((int) this.n.getResources().getDimension(R$dimen.web_sdk_4_dp), (int) this.n.getResources().getDimension(R$dimen.web_sdk_10_dp), 0, 0);
            } else {
                this.p.setPadding(0, iB, 0, 0);
            }
            this.p.setVisibility(0);
            m(true);
            return;
        }
        if (i == 3) {
            xtn.a(this.n);
            this.p.setVisibility(0);
            this.p.setPadding(0, xtn.b(this.n), 0, 0);
            int color = ((ColorDrawable) this.p.getBackground()).getColor();
            this.p.setBackgroundColor(Color.argb(this.m, Color.red(color), Color.green(color), Color.blue(color)));
            m(false);
            return;
        }
        if (i == 4) {
            xtn.a(this.n);
            this.p.setVisibility(0);
            this.p.setPadding(0, xtn.b(this.n), 0, 0);
            this.p.setBackgroundColor(this.n.getResources().getColor(R.color.transparent));
            m(false);
        }
    }

    public final void w(AppCompatActivity appCompatActivity, JSSetClientTitleEvent jSSetClientTitleEvent, MenuItem menuItem, MenuItem menuItem2, Menu menu, boolean z) {
        int i = jSSetClientTitleEvent.toolbarType;
        if (i != 0) {
            this.j = i;
        }
        u(jSSetClientTitleEvent);
        j(jSSetClientTitleEvent);
        o(jSSetClientTitleEvent, menuItem, menuItem2, menu);
        v();
        this.r.setBackgroundColor(ContextCompat.getColor(appCompatActivity, R$color.web_sdk_toolbar_divide_color));
        if (jSSetClientTitleEvent.isImmerseNavigation) {
            xpc.f(appCompatActivity, new View[0]);
        }
        if (this.i == null || z) {
            this.l = jSSetClientTitleEvent;
        } else {
            s(appCompatActivity, jSSetClientTitleEvent);
        }
        k(jSSetClientTitleEvent, appCompatActivity);
    }

    public ClientTitleObserver(b bVar) {
        this.j = 2;
        Fragment fragment = bVar.a;
        this.i = fragment;
        fragment.getLifecycle().addObserver(this);
        this.n = this.i.getActivity();
        this.o = bVar.c;
        this.p = bVar.d;
        this.s = bVar.g;
        this.t = bVar.h;
        this.u = bVar.i;
        this.r = bVar.f;
        this.v = bVar.j;
        this.j = bVar.b;
        this.q = bVar.e;
        this.w = bVar.k;
        i();
    }
}

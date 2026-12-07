package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.gse;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class tb2 {
    public final com.coui.appcompat.poplist.b a;
    public gse b;
    public gse.c c;
    public boolean d = true;
    public InputMethodManager e;

    public class a implements gse.c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.gse.c
        public void a(final View view, final int i, final int i2) throws Resources.NotFoundException {
            if (tb2.this.c != null) {
                tb2.this.c.a(view, i, i2);
            }
            if (tb2.this.e == null || !tb2.this.e.hideSoftInputFromWindow(view.getWindowToken(), 0)) {
                tb2.this.j(view, i, i2);
            } else {
                view.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.sb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        tb2.this.j(view, i, i2);
                    }
                }, view.getContext().getResources().getInteger(com.support.poplist.R$integer.support_menu_click_select_time));
            }
        }
    }

    public tb2(Context context, View view) {
        com.coui.appcompat.poplist.b bVar = new com.coui.appcompat.poplist.b(context);
        this.a = bVar;
        if (view != null) {
            bVar.f0(view);
        }
        this.e = (InputMethodManager) context.getSystemService("input_method");
    }

    public void c() {
        this.a.dismiss();
    }

    public com.coui.appcompat.poplist.b d() {
        return this.a;
    }

    public void e(@NonNull View view, ArrayList<jre> arrayList) {
        if (arrayList.size() <= 0) {
            return;
        }
        this.a.j0(arrayList);
        view.setClickable(true);
        view.setLongClickable(true);
        this.a.f0(view);
        gse gseVar = this.b;
        if (gseVar == null || gseVar.c() != view) {
            this.b = new gse(view, new a());
        } else {
            Log.w("COUIClickSelectMenu", "ItemView is same, no need to create PreciseClickHelper");
        }
    }

    @Deprecated
    public void f(@NonNull View view, ArrayList<jre> arrayList, int i) {
        e(view, arrayList);
        this.a.n0(i);
    }

    @Deprecated
    public void g(boolean z) {
        com.coui.appcompat.poplist.b bVar;
        if (!this.d || (bVar = this.a) == null) {
            return;
        }
        bVar.h0(z);
    }

    public void h(boolean z) {
        gse gseVar = this.b;
        if (gseVar != null) {
            this.d = z;
            if (z) {
                gseVar.d();
            } else {
                gseVar.e();
            }
        }
    }

    @Deprecated
    public void i(int i) {
        com.coui.appcompat.poplist.b bVar = this.a;
        if (bVar != null) {
            bVar.m0(i);
        }
    }

    public void j(View view, int i, int i2) {
        if (this.d) {
            this.a.r0(view, i, i2);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.a.setOnItemClickListener(onItemClickListener);
    }

    public void setOnPreciseClickListener(gse.c cVar) {
        this.c = cVar;
    }

    public void setSubMenuItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.a.setSubMenuClickListener(onItemClickListener);
    }
}

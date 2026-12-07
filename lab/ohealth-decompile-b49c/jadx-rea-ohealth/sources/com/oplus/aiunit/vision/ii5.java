package com.oplus.aiunit.vision;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.uta;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public abstract class ii5<T extends uta> {
    public uta a;

    @Nullable
    public Bundle b;
    public LinkedList c;
    public final ofd d = new vbq(this);

    public static void n(@NonNull FrameLayout frameLayout) {
        com.google.android.gms.common.a aVarM = com.google.android.gms.common.a.m();
        Context context = frameLayout.getContext();
        int iG = aVarM.g(context);
        String strC = hdq.c(context, iG);
        String strE = hdq.e(context, iG);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentB = aVarM.b(context, iG, null);
        if (intentB != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strE);
            linearLayout.addView(button);
            button.setOnClickListener(new req(context, intentB));
        }
    }

    @NonNull
    public T a() {
        return (T) this.a;
    }

    public void b(@NonNull FrameLayout frameLayout) {
        n(frameLayout);
    }

    public void c(@Nullable Bundle bundle) {
        t(bundle, new kdq(this, bundle));
    }

    public abstract void createDelegate(@NonNull ofd<T> ofdVar);

    @NonNull
    public View d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        t(bundle, new meq(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.a == null) {
            b(frameLayout);
        }
        return frameLayout;
    }

    public void e() {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onDestroy();
        } else {
            s(1);
        }
    }

    public void f() {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onDestroyView();
        } else {
            s(2);
        }
    }

    public void g(@NonNull Activity activity, @NonNull Bundle bundle, @Nullable Bundle bundle2) {
        t(bundle2, new jcq(this, activity, bundle, bundle2));
    }

    public void h() {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onLowMemory();
        }
    }

    public void i() {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onPause();
        } else {
            s(5);
        }
    }

    public void j() {
        t(null, new zeq(this));
    }

    public void k(@NonNull Bundle bundle) {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void l() {
        t(null, new veq(this));
    }

    public void m() {
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.onStop();
        } else {
            s(4);
        }
    }

    public final /* synthetic */ uta o() {
        return this.a;
    }

    public final /* synthetic */ void p(uta utaVar) {
        this.a = utaVar;
    }

    public final /* synthetic */ void q(Bundle bundle) {
        this.b = null;
    }

    public final /* synthetic */ LinkedList r() {
        return this.c;
    }

    public final void s(int i) {
        while (!this.c.isEmpty() && ((cfq) this.c.getLast()).zaa() >= i) {
            this.c.removeLast();
        }
    }

    public final void t(@Nullable Bundle bundle, cfq cfqVar) {
        uta utaVar = this.a;
        if (utaVar != null) {
            cfqVar.a(utaVar);
            return;
        }
        if (this.c == null) {
            this.c = new LinkedList();
        }
        this.c.add(cfqVar);
        if (bundle != null) {
            Bundle bundle2 = this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        createDelegate(this.d);
    }
}

package com.heytap.health.stress.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.R$string;

/* loaded from: classes11.dex */
public class StressDetailView extends FrameLayout {
    public TextView i;
    public View j;
    public TextView k;
    public TextView l;
    public TextView m;
    public View n;
    public TextView o;
    public TextView p;
    public View q;
    public TextView r;
    public TextView s;

    public interface a {
        void d(String str);
    }

    public StressDetailView(@NonNull Context context) {
        super(context);
        d();
    }

    public final void d() {
        View.inflate(getContext(), R$layout.health_stress_view_detail, this);
        this.i = (TextView) findViewById(R$id.tv_stress_detail_text);
        View viewFindViewById = findViewById(R$id.first_stress_evaluate);
        this.j = viewFindViewById;
        int i = R$id.item_evaluate_text;
        this.k = (TextView) viewFindViewById.findViewById(i);
        this.l = (TextView) this.j.findViewById(R$id.item_evaluate_time);
        View view = this.j;
        int i2 = R$id.item_evaluate_value;
        this.m = (TextView) view.findViewById(i2);
        View viewFindViewById2 = findViewById(R$id.second_stress_evaluate);
        this.n = viewFindViewById2;
        this.o = (TextView) viewFindViewById2.findViewById(i);
        this.p = (TextView) this.n.findViewById(i2);
        View viewFindViewById3 = findViewById(R$id.third_stress_evaluate);
        this.q = viewFindViewById3;
        this.r = (TextView) viewFindViewById3.findViewById(i);
        this.s = (TextView) this.q.findViewById(i2);
        this.i.setText(R$string.health_stress_detail);
    }

    public final /* synthetic */ void e(a aVar, View view) {
        aVar.d(this.m.getText().toString());
    }

    public final /* synthetic */ void f(a aVar, View view) {
        aVar.d(this.p.getText().toString());
    }

    public final /* synthetic */ void g(a aVar, View view) {
        aVar.d(this.s.getText().toString());
    }

    public void h(@StringRes int i, String str) {
        this.k.setText(i);
        this.l.setText("");
        this.m.setText(str);
    }

    public void i(@StringRes int i, String str, String str2) {
        this.k.setText(i);
        this.l.setText(str);
        this.m.setText(str2);
    }

    public void j(@StringRes int i, String str) {
        this.o.setText(i);
        this.p.setText(str);
    }

    public void k(@StringRes int i, String str) {
        this.r.setText(i);
        this.s.setText(str);
    }

    public void l() {
        this.m.setText("- -");
        this.p.setText("- -");
        this.s.setText("- -");
    }

    public void setFirstLayoutOnClickListener(final a aVar) {
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.e(aVar, view);
            }
        });
    }

    public void setSecondLayoutOnClickListener(final a aVar) {
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.f(aVar, view);
            }
        });
    }

    public void setThirdLayoutOnClickListener(final a aVar) {
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.g(aVar, view);
            }
        });
    }

    public StressDetailView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        d();
    }

    public StressDetailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d();
    }
}

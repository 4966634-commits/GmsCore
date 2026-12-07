package com.facebook.rebound.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.f9o;
import com.oplus.aiunit.vision.p3l;
import com.oplus.aiunit.vision.r3l;
import com.oplus.aiunit.vision.s3l;
import com.oplus.aiunit.vision.tpd;
import com.oplus.aiunit.vision.u3l;
import com.oplus.aiunit.vision.x3l;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class SpringConfiguratorView extends FrameLayout {
    public static final DecimalFormat v = new DecimalFormat("#.#");
    public final e i;
    public final List<r3l> j;
    public final p3l k;
    public final float l;
    public final float m;
    public final s3l n;
    public final int o;
    public SeekBar p;
    public SeekBar q;
    public Spinner r;
    public TextView s;
    public TextView t;
    public r3l u;

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            SpringConfiguratorView.this.p();
            return true;
        }
    }

    public class c implements u3l {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringActivate(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringAtRest(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringEndStateChange(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringUpdate(p3l p3lVar) {
            float fC = (float) p3lVar.c();
            float f = SpringConfiguratorView.this.m;
            SpringConfiguratorView.this.setTranslationY((fC * (SpringConfiguratorView.this.l - f)) + f);
        }
    }

    public class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (seekBar == SpringConfiguratorView.this.p) {
                double d = ((i * 200.0f) / 100000.0f) + 0.0f;
                SpringConfiguratorView.this.u.b = tpd.d(d);
                String str = SpringConfiguratorView.v.format(d);
                SpringConfiguratorView.this.t.setText("T:" + str);
            }
            if (seekBar == SpringConfiguratorView.this.q) {
                double d2 = ((i * 50.0f) / 100000.0f) + 0.0f;
                SpringConfiguratorView.this.u.a = tpd.a(d2);
                String str2 = SpringConfiguratorView.v.format(d2);
                SpringConfiguratorView.this.s.setText("F:" + str2);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class e extends BaseAdapter {
        public final Context i;
        public final List<String> j = new ArrayList();

        public e(Context context) {
            this.i = context;
        }

        public void b(String str) {
            this.j.add(str);
            notifyDataSetChanged();
        }

        public void c() {
            this.j.clear();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.j.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.j.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView;
            if (view == null) {
                textView = new TextView(this.i);
                textView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
                int iD = f9o.d(12.0f, SpringConfiguratorView.this.getResources());
                textView.setPadding(iD, iD, iD, iD);
                textView.setTextColor(SpringConfiguratorView.this.o);
            } else {
                textView = (TextView) view;
            }
            textView.setText(this.j.get(i));
            return textView;
        }
    }

    public class f implements AdapterView.OnItemSelectedListener {
        public f() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
            springConfiguratorView.u = (r3l) springConfiguratorView.j.get(i);
            SpringConfiguratorView springConfiguratorView2 = SpringConfiguratorView.this;
            springConfiguratorView2.q(springConfiguratorView2.u);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public SpringConfiguratorView(Context context) {
        this(context, null);
    }

    public final View n(Context context) {
        Resources resources = getResources();
        int iD = f9o.d(5.0f, resources);
        int iD2 = f9o.d(10.0f, resources);
        int iD3 = f9o.d(20.0f, resources);
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(0, 0, iD, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(f9o.a(-1, f9o.d(300.0f, resources)));
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParamsB = f9o.b();
        layoutParamsB.setMargins(0, iD3, 0, 0);
        frameLayout2.setLayoutParams(layoutParamsB);
        frameLayout2.setBackgroundColor(Color.argb(100, 0, 0, 0));
        frameLayout.addView(frameLayout2);
        this.r = new Spinner(context, 0);
        FrameLayout.LayoutParams layoutParamsC = f9o.c();
        layoutParamsC.gravity = 48;
        layoutParamsC.setMargins(iD2, iD2, iD2, 0);
        this.r.setLayoutParams(layoutParamsC);
        frameLayout2.addView(this.r);
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParamsC2 = f9o.c();
        layoutParamsC2.setMargins(0, 0, 0, f9o.d(80.0f, resources));
        layoutParamsC2.gravity = 80;
        linearLayout.setLayoutParams(layoutParamsC2);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParamsC3 = f9o.c();
        layoutParamsC3.setMargins(iD2, iD2, iD2, iD3);
        linearLayout2.setPadding(iD2, iD2, iD2, iD2);
        linearLayout2.setLayoutParams(layoutParamsC3);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2);
        SeekBar seekBar = new SeekBar(context);
        this.p = seekBar;
        seekBar.setLayoutParams(layoutParams);
        linearLayout2.addView(this.p);
        TextView textView = new TextView(getContext());
        this.t = textView;
        textView.setTextColor(this.o);
        FrameLayout.LayoutParams layoutParamsA = f9o.a(f9o.d(50.0f, resources), -1);
        this.t.setGravity(19);
        this.t.setLayoutParams(layoutParamsA);
        this.t.setMaxLines(1);
        linearLayout2.addView(this.t);
        LinearLayout linearLayout3 = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParamsC4 = f9o.c();
        layoutParamsC4.setMargins(iD2, iD2, iD2, iD3);
        linearLayout3.setPadding(iD2, iD2, iD2, iD2);
        linearLayout3.setLayoutParams(layoutParamsC4);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3);
        SeekBar seekBar2 = new SeekBar(context);
        this.q = seekBar2;
        seekBar2.setLayoutParams(layoutParams);
        linearLayout3.addView(this.q);
        TextView textView2 = new TextView(getContext());
        this.s = textView2;
        textView2.setTextColor(this.o);
        FrameLayout.LayoutParams layoutParamsA2 = f9o.a(f9o.d(50.0f, resources), -1);
        this.s.setGravity(19);
        this.s.setLayoutParams(layoutParamsA2);
        this.s.setMaxLines(1);
        linearLayout3.addView(this.s);
        View view = new View(context);
        FrameLayout.LayoutParams layoutParamsA3 = f9o.a(f9o.d(60.0f, resources), f9o.d(40.0f, resources));
        layoutParamsA3.gravity = 49;
        view.setLayoutParams(layoutParamsA3);
        view.setOnTouchListener(new b());
        view.setBackgroundColor(Color.argb(255, 0, FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE, 209));
        frameLayout.addView(view);
        return frameLayout;
    }

    public void o() {
        Map<r3l, String> mapB = this.n.b();
        this.i.c();
        this.j.clear();
        for (Map.Entry<r3l, String> entry : mapB.entrySet()) {
            if (entry.getKey() != r3l.c) {
                this.j.add(entry.getKey());
                this.i.b(entry.getValue());
            }
        }
        this.j.add(r3l.c);
        this.i.b(mapB.get(r3l.c));
        this.i.notifyDataSetChanged();
        if (this.j.size() > 0) {
            this.r.setSelection(0);
        }
    }

    public final void p() {
        this.k.n(this.k.e() == 1.0d ? AudioStats.AUDIO_AMPLITUDE_NONE : 1.0d);
    }

    public final void q(r3l r3lVar) {
        int iRound = Math.round(((((float) tpd.c(r3lVar.b)) - 0.0f) * 100000.0f) / 200.0f);
        int iRound2 = Math.round(((((float) tpd.b(r3lVar.a)) - 0.0f) * 100000.0f) / 50.0f);
        this.p.setProgress(iRound);
        this.q.setProgress(iRound2);
    }

    public SpringConfiguratorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SpringConfiguratorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new ArrayList();
        this.o = Color.argb(255, 225, 225, 225);
        x3l x3lVarG = x3l.g();
        this.n = s3l.c();
        e eVar = new e(context);
        this.i = eVar;
        Resources resources = getResources();
        this.m = f9o.d(40.0f, resources);
        float fD = f9o.d(280.0f, resources);
        this.l = fD;
        p3l p3lVarC = x3lVarG.c();
        this.k = p3lVarC;
        p3lVarC.l(1.0d).n(1.0d).a(new c());
        addView(n(context));
        d dVar = new d();
        this.p.setMax(100000);
        this.p.setOnSeekBarChangeListener(dVar);
        this.q.setMax(100000);
        this.q.setOnSeekBarChangeListener(dVar);
        this.r.setAdapter((SpinnerAdapter) eVar);
        this.r.setOnItemSelectedListener(new f());
        o();
        setTranslationY(fD);
    }
}

package com.heytap.health.band.cities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.cities.CitiesAdapter;
import com.heytap.health.band.widget.ClearEditTextView;
import com.heytap.health.band.widget.SideIndexBar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f73;
import com.oplus.aiunit.vision.fla;
import com.oplus.aiunit.vision.h73;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class CitiesActivity extends BaseActivity implements f73, SideIndexBar.a, View.OnClickListener {
    public h73 i;
    public CitiesAdapter j;
    public RecyclerView k;
    public SideIndexBar l;
    public TextView m;
    public RelativeLayout n;
    public TextView o;
    public View p;
    public ClearEditTextView q;
    public TextView r;
    public LinearLayout s;
    public TextView t;
    public ImageView u;
    public RecyclerView v;
    public TextView w;
    public SideIndexBar x;
    public RecyclerView y;
    public CitiesAdapter z;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (CitiesActivity.this.z.getItemCount() == 0 && i == 0) {
                CitiesActivity.this.Aa();
            }
            fla.a(CitiesActivity.this.q);
        }
    }

    public class b implements CitiesAdapter.c {
        public b() {
        }

        @Override // com.heytap.health.band.cities.CitiesAdapter.c
        public void a(CityBean cityBean) {
            fla.a(CitiesActivity.this.q);
            CitiesActivity.this.za(cityBean);
        }
    }

    public class c implements CitiesAdapter.c {
        public c() {
        }

        @Override // com.heytap.health.band.cities.CitiesAdapter.c
        public void a(CityBean cityBean) {
            CitiesActivity.this.za(cityBean);
        }
    }

    public class d implements ClearEditTextView.a {
        public d() {
        }

        @Override // com.heytap.health.band.widget.ClearEditTextView.a
        public void afterTextChanged(Editable editable) {
            CitiesActivity.this.ya(editable);
        }

        @Override // com.heytap.health.band.widget.ClearEditTextView.a
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // com.heytap.health.band.widget.ClearEditTextView.a
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            fla.a(CitiesActivity.this.q);
            CitiesActivity.this.p.setTranslationY(CitiesActivity.this.p.getHeight());
            CitiesActivity.this.p.setVisibility(8);
            CitiesActivity.this.s.setVisibility(0);
            CitiesActivity.this.u.setVisibility(0);
            CitiesActivity.this.y.setVisibility(8);
        }
    }

    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CitiesActivity.this.n.setVisibility(8);
            CitiesActivity.this.s.setVisibility(8);
            CitiesActivity.this.u.setVisibility(8);
            CitiesActivity.this.y.setVisibility(0);
            fla.b(CitiesActivity.this.q);
        }
    }

    private void initView() {
        this.m = (TextView) findViewById(R$id.tv_overlay);
        this.s = (LinearLayout) findViewById(R$id.lay_search);
        this.y = (RecyclerView) findViewById(R$id.rv_search);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.y.setLayoutManager(linearLayoutManager);
        this.y.addOnScrollListener(new a());
        CitiesAdapter citiesAdapter = new CitiesAdapter(linearLayoutManager);
        this.z = citiesAdapter;
        this.y.setAdapter(citiesAdapter);
        this.z.setOnItemClickListener(new b());
        int i = R$id.right_side;
        SideIndexBar sideIndexBar = (SideIndexBar) findViewById(i);
        this.l = sideIndexBar;
        sideIndexBar.c(this.m).b(this);
        int i2 = R$id.rv_cities;
        this.k = (RecyclerView) findViewById(i2);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this);
        this.k.setLayoutManager(linearLayoutManager2);
        CitiesAdapter citiesAdapter2 = new CitiesAdapter(linearLayoutManager2);
        this.j = citiesAdapter2;
        this.k.setAdapter(citiesAdapter2);
        this.j.setOnItemClickListener(new c());
        this.n = (RelativeLayout) findViewById(R$id.lay_title);
        this.o = (TextView) findViewById(R$id.tv_cancel);
        this.p = findViewById(R$id.lay_search_edit);
        this.q = (ClearEditTextView) findViewById(R$id.edit_search);
        this.r = (TextView) findViewById(R$id.tv_cancel1);
        this.t = (TextView) findViewById(R$id.tv_search);
        this.u = (ImageView) findViewById(R$id.img_searchBg);
        this.v = (RecyclerView) findViewById(i2);
        this.w = (TextView) findViewById(R$id.tv_empty);
        this.x = (SideIndexBar) findViewById(i);
        this.t.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.q.setTextWatcher(new d());
    }

    public final void Aa() {
        this.n.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.u, "translationY", -r0.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new e());
        objectAnimatorOfFloat.start();
    }

    public final void Ba() {
        this.p.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.u, "translationY", 0.0f, -r0.getHeight());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.p, "translationY", r5.getHeight(), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new f());
        animatorSet.start();
    }

    @Override // com.heytap.health.band.widget.SideIndexBar.a
    public void S(String str, int i) {
        f2b.o("cities", "onIndexChanged:" + str + ";" + i);
        this.j.v(str);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_search) {
            Ba();
            return;
        }
        if (id == R$id.tv_cancel1) {
            this.i.O(null);
            Aa();
        } else if (id == R$id.tv_cancel) {
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_watchface_cities);
        initView();
        h73 h73Var = new h73(this);
        this.i = h73Var;
        h73Var.O("");
    }

    @Override // com.oplus.aiunit.vision.f73
    public void p(ArrayList<CityBean> arrayList) {
        if (arrayList.size() == 0) {
            this.w.setVisibility(0);
            this.v.setVisibility(8);
        } else {
            this.w.setVisibility(8);
            this.v.setVisibility(0);
            this.j.u(arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.f73
    public void u8(String str, ArrayList<CityBean> arrayList) {
        if (TextUtils.isEmpty(str)) {
            this.y.setBackgroundResource(com.heytap.health.band.R$color.band_black_ccalpha);
            this.y.setVisibility(0);
            this.w.setVisibility(8);
            this.z.u(null);
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.y.setVisibility(8);
            this.w.setVisibility(0);
        } else {
            this.y.setBackgroundResource(com.heytap.health.band.R$color.band_white);
            this.w.setVisibility(8);
            this.y.setVisibility(0);
            this.z.u(arrayList);
        }
    }

    public final void ya(Editable editable) {
        this.i.Z(editable.toString());
    }

    public final void za(CityBean cityBean) {
        Intent intent = new Intent();
        intent.putExtra("cities", cityBean);
        setResult(-1, intent);
        finish();
    }
}

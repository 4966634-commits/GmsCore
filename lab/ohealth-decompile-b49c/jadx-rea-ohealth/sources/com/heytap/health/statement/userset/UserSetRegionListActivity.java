package com.heytap.health.statement.userset;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.searchview.COUISearchView;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.touchsearchview.COUITouchSearchView;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;
import com.heytap.health.statement.UserAgreementActivity;
import com.heytap.health.statement.userset.PinnedSectionListView;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.e8o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j63;
import com.oplus.aiunit.vision.rlo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public class UserSetRegionListActivity extends BaseActivity implements View.OnClickListener, COUITouchSearchView.k, COUISearchViewAnimate.x {
    public int A;
    public COUITouchSearchView i;
    public PinnedSectionListView j;
    public c k;
    public COUISearchViewAnimate l;
    public SearchView m;
    public TextView n;
    public COUIButton o;
    public List<e8o> p;
    public Interpolator q;
    public Interpolator r;
    public e8o u;
    public int v;
    public ValueAnimator w;
    public ValueAnimator x;
    public int z;
    public int s = 150;
    public int t = 250;
    public final ViewTopMarginSetter y = new ViewTopMarginSetter();
    public final SearchView.OnQueryTextListener B = new a();

    public class a implements SearchView.OnQueryTextListener {
        public a() {
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            f2b.o("UserSetRegionListActivity", "onQueryTextChange newText=" + str);
            if (TextUtils.isEmpty(str)) {
                UserSetRegionListActivity.this.k.d(UserSetRegionListActivity.this.p, true);
            } else {
                UserSetRegionListActivity.this.k.d(UserSetRegionListActivity.this.Wa(str), false);
            }
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            f2b.o("UserSetRegionListActivity", "onQueryTextSubmit query=" + str);
            UserSetRegionListActivity.this.m.setQuery(str, false);
            return false;
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (UserSetRegionListActivity.this.l.getSearchState() == 1) {
                ((BaseActivity) UserSetRegionListActivity.this).mToolbar.setVisibility(4);
            } else {
                ((BaseActivity) UserSetRegionListActivity.this).mToolbar.setVisibility(0);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class c extends BaseAdapter implements PinnedSectionListView.e {
        public List<e8o> i;

        public class a {
            public TextView a;
            public RadioButton b;

            public a(View view) {
                this.a = (TextView) view.findViewById(R.id.country_name_tv);
                this.b = (RadioButton) view.findViewById(R.id.radio_btn);
            }

            @SuppressLint({"WrongConstant"})
            public void a(int i, e8o e8oVar) {
                if (e8oVar != null) {
                    String strB = e8oVar.b();
                    if (!TextUtils.isEmpty(e8oVar.c())) {
                        strB = String.format("%s (%s)", e8oVar.b(), e8oVar.c());
                    }
                    this.a.setText(strB);
                    this.b.setChecked(e8oVar.d());
                }
            }
        }

        public class b {
            public TextView a;

            public b(View view) {
                this.a = (TextView) view.findViewById(R.id.country_header);
            }
        }

        @Override // com.heytap.health.statement.userset.PinnedSectionListView.e
        public boolean a(int i) {
            return i == 0;
        }

        @Override // android.widget.Adapter
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public e8o getItem(int i) {
            List<e8o> list = this.i;
            if (list == null || list.isEmpty()) {
                return null;
            }
            return this.i.get(i);
        }

        public void d(List<e8o> list, boolean z) {
            this.i = list;
            UserSetRegionListActivity.this.j.setPinnedSectionEnable(z);
            notifyDataSetChanged();
            List<e8o> list2 = this.i;
            f2b.c("UserSetRegionListActivity", "showList " + ((list2 == null || list2.isEmpty()) ? 0 : this.i.size()));
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<e8o> list = this.i;
            if (list == null || list.isEmpty()) {
                return 0;
            }
            return this.i.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            e8o item = getItem(i);
            return (item == null || item.e()) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            a aVar;
            b bVar;
            if (getItemViewType(i) != 0) {
                if (getItemViewType(i) != 1) {
                    return null;
                }
                if (view == null) {
                    view = LayoutInflater.from(UserSetRegionListActivity.this).inflate(R.layout.app_user_set_region_list_item_view, viewGroup, false);
                    aVar = new a(view);
                    view.setTag(aVar);
                } else {
                    aVar = (a) view.getTag();
                }
                aVar.a(i, getItem(i));
                return view;
            }
            if (view == null) {
                view = LayoutInflater.from(UserSetRegionListActivity.this).inflate(R.layout.app_item_country_header, viewGroup, false);
                bVar = new b(view);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            e8o item = getItem(i);
            if (item != null && !TextUtils.isEmpty(item.b())) {
                bVar.a.setText(item.b());
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        public c() {
        }
    }

    private void La() {
        e8o e8oVar = this.u;
        f2b.c("UserSetRegionListActivity", "UserSetRegionListActivity finishWithResult item = " + e8oVar);
        if (e8oVar == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("extra_country_name", e8oVar.b());
        intent.putExtra("extra_country_code", e8oVar.a());
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oa(View view) {
        Ha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ra(View view) {
        this.l.K(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sa(View view) {
        this.l.K(1);
    }

    private void Ya(String str) {
        f2b.o("UserSetRegionListActivity", "UserSetRegionActivity startUserAgreementActivity");
        Intent intent = new Intent(this, (Class<?>) UserAgreementActivity.class);
        intent.putExtra("country_code", str);
        intent.putExtra("type", this.v);
        intent.putExtra("back_type", 1);
        startActivity(intent);
    }

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R.string.app_select_country_and_region));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initView() {
        TextView textView = (TextView) findViewById(R.id.tv_tip);
        this.n = textView;
        this.y.addView(textView);
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.continue_button);
        this.o = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j8o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
        this.r = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        this.q = new PathInterpolator(0.3f, 0.0f, 0.9f, 1.0f);
        this.i = (COUITouchSearchView) findViewById(R.id.ht_spell_bar);
        if (!Va()) {
            this.i.setVisibility(8);
        }
        PinnedSectionListView pinnedSectionListView = (PinnedSectionListView) findViewById(R.id.list);
        this.j = pinnedSectionListView;
        pinnedSectionListView.setShadowVisible(false);
        this.j.setChoiceMode(1);
        c cVar = new c();
        this.k = cVar;
        this.j.setAdapter((ListAdapter) cVar);
        this.i.setTouchSearchActionListener(this);
        this.j.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.k8o
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.i.Pa(view, motionEvent);
            }
        });
        this.j.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.l8o
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.i.Qa(adapterView, view, i, j);
            }
        });
        COUISearchViewAnimate cOUISearchViewAnimate = (COUISearchViewAnimate) findViewById(R.id.search_header);
        this.l = cOUISearchViewAnimate;
        cOUISearchViewAnimate.addOnStateChangeListener(this);
        COUISearchView searchView = this.l.getSearchView();
        this.m = searchView;
        searchView.setOnQueryTextListener(this.B);
        this.l.getFunctionalButton().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m8o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ra(view);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n8o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Sa(view);
            }
        });
        rlo.d(this, this.j);
        rlo.d(this, this.l);
    }

    public final void Fa() {
        f2b.o("UserSetRegionListActivity", "animToSearch");
        this.w.cancel();
        this.x.cancel();
        this.x.start();
        this.mToolbar.setAlpha(0.0f);
        this.mToolbar.setVisibility(0);
        this.mToolbar.animate().alpha(1.0f).setDuration(this.t).start();
    }

    public final void Ga() {
        f2b.o("UserSetRegionListActivity", "animToSearch");
        if (this.z == 0) {
            this.z = ViewTopMarginSetter.getViewTopMargin(this.n);
        }
        if (this.A == 0) {
            this.A = this.n.getHeight();
            this.w = Ja();
            this.x = Ia();
        }
        this.w.cancel();
        this.x.cancel();
        this.w.start();
        ViewPropertyAnimator duration = this.mToolbar.animate().alpha(0.0f).setDuration(this.s);
        duration.setListener(new b());
        duration.start();
    }

    public final void Ha() {
        f2b.c("UserSetRegionListActivity", "continueClick " + this.u);
        if (this.u == null) {
            return;
        }
        if (getIntent().getBooleanExtra("finish_with_result", false)) {
            La();
            return;
        }
        j63.k(this.u.a());
        Ya(this.u.a());
        f2b.q(getApplicationContext());
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p8o
            @Override // java.lang.Runnable
            public final void run() {
                this.i.finish();
            }
        }, 500L);
    }

    public final ValueAnimator Ia() {
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-this.A, this.z);
        valueAnimatorOfInt.setInterpolator(this.r);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.g8o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.Ma(valueAnimatorOfInt, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public final ValueAnimator Ja() {
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.z, -this.A);
        valueAnimatorOfInt.setInterpolator(this.r);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.h8o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.Na(valueAnimatorOfInt, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public final int Ka(CharSequence charSequence) {
        for (int i = 0; i < this.k.i.size(); i++) {
            e8o item = this.k.getItem(i);
            if (item != null && item.b().equals(String.valueOf(charSequence))) {
                return i;
            }
        }
        return -1;
    }

    public final /* synthetic */ void Ma(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        this.y.setTopMargin(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public final /* synthetic */ void Na(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        this.y.setTopMargin(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public final /* synthetic */ boolean Pa(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.i.A();
            if (TextUtils.isEmpty(this.m.getQuery())) {
                this.l.K(0);
            } else {
                this.m.clearFocus();
            }
        }
        return false;
    }

    public final /* synthetic */ void Qa(AdapterView adapterView, View view, int i, long j) {
        e8o item = this.k.getItem(i);
        if (item == null || item.e()) {
            return;
        }
        e8o e8oVar = this.u;
        if (e8oVar != null) {
            e8oVar.f(false);
        }
        this.u = item;
        item.f(true);
        this.k.notifyDataSetChanged();
        this.m.clearFocus();
        this.o.setEnabled(true);
        f2b.c("UserSetRegionListActivity", "UserSetRegionListActivity onClick countryCode = " + item.a());
    }

    public final /* synthetic */ void Ta(List list) {
        f2b.c("UserSetRegionListActivity", "userSetRegionItems size = " + list.size());
        this.p = list;
        this.k.d(list, Va());
        Xa();
    }

    public final /* synthetic */ void Ua(int i, e8o e8oVar) {
        if (i > 0) {
            this.j.setSelection(i - 1);
        }
        e8o e8oVar2 = this.u;
        if (e8oVar2 != null) {
            e8oVar2.f(false);
        }
        this.u = e8oVar;
        e8oVar.f(true);
        this.o.setEnabled(true);
        this.k.notifyDataSetChanged();
    }

    public final boolean Va() {
        String strM = bra.m();
        return strM.startsWith("zh-") || strM.startsWith("en-");
    }

    public final List<e8o> Wa(String str) {
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (e8o e8oVar : this.p) {
            if (!e8oVar.e()) {
                String lowerCase2 = e8oVar.b().toLowerCase();
                String strC = e8oVar.c();
                boolean z = lowerCase2.contains(lowerCase) || lowerCase.contains(lowerCase2);
                boolean z2 = (!TextUtils.isEmpty(strC)) & (strC.contains(lowerCase) || lowerCase.contains(strC));
                if (z || z2) {
                    arrayList.add(e8oVar);
                }
            }
        }
        return arrayList;
    }

    public final void Xa() {
        String stringExtra = getIntent().getStringExtra("selected_country_code");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = Locale.getDefault().getCountry();
        }
        f2b.c("UserSetRegionListActivity", "setItemByCountry() called country = " + stringExtra);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        for (final int i = 0; i < this.p.size(); i++) {
            final e8o e8oVar = this.p.get(i);
            if (stringExtra.equalsIgnoreCase(e8oVar.a())) {
                f2b.c("UserSetRegionListActivity", "setItemByCountry smoothScrollToPosition");
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o8o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.Ua(i, e8oVar);
                    }
                });
                return;
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.coui.appcompat.touchsearchview.COUITouchSearchView.k
    public void m8(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence) || !this.j.j()) {
            return;
        }
        int iKa = Ka(charSequence);
        f2b.o("UserSetRegionListActivity", "onKey | index=" + iKa + " key=" + ((Object) charSequence));
        if (iKa >= 0) {
            this.j.setSelection(iKa);
        }
    }

    @Override // com.coui.appcompat.touchsearchview.COUITouchSearchView.k
    public void o1(CharSequence charSequence) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        La();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        changeStatusBarStyle(this, getColor(R.color.lib_base_window_common_background_color));
        setContentView(R.layout.app_activity_user_set_list_region);
        this.v = getIntent().getIntExtra("type", -1);
        initToolbar();
        initView();
        UserSetRegionViewModel userSetRegionViewModel = (UserSetRegionViewModel) ViewModelProviders.of(this).get(UserSetRegionViewModel.class);
        userSetRegionViewModel.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.i8o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ta((List) obj);
            }
        });
        userSetRegionViewModel.s(this);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.app_user_set_region_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        bt.j().i();
        return true;
    }

    @Override // com.coui.appcompat.searchview.COUISearchViewAnimate.x
    public void u0(int i, int i2) {
        f2b.o("UserSetRegionListActivity", "onStateChange from=" + i + " to=" + i2);
        if (i2 == 1) {
            this.i.setVisibility(8);
            Ga();
        } else if (i2 == 0) {
            this.m.clearFocus();
            this.k.d(this.p, true);
            if (Va()) {
                this.i.A();
                this.i.setVisibility(0);
            }
            Fa();
        }
    }
}

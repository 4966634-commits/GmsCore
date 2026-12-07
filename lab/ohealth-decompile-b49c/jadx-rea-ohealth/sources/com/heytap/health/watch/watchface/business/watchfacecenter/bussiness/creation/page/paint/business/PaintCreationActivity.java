package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter.HandPaintTabAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business.PaintCreationActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.HandPaintColorFragment;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.HandPaintLineFragment;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.HandPaintShapeFragment;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.GridLayoutManagerNoScroll;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bo8;
import com.oplus.aiunit.vision.c5e;
import com.oplus.aiunit.vision.do8;
import com.oplus.aiunit.vision.enh;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip9;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.wn8;
import com.oplus.aiunit.vision.xn8;
import com.oplus.aiunit.vision.ye0;
import com.oplus.aiunit.vision.yn8;
import com.vfx.Silk.KaleidoscopeEngine;
import com.vfx.component.VFXPaintingView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class PaintCreationActivity extends BaseWatchFaceActivity<Object, c5e> implements ip9, KaleidoscopeEngine.a, xn8, HandPaintTabAdapter.a, View.OnClickListener {
    public boolean C;
    public KaleidoscopeEngine E;
    public HandPaintTabAdapter F;
    public FrameLayout l;
    public VFXPaintingView m;
    public LinearLayout o;
    public LinearLayout p;
    public COUIRecyclerView q;
    public FrameLayout r;
    public LinearLayout s;
    public LinearLayout t;
    public ImageView u;
    public ImageView v;
    public MenuItem w;
    public boolean x;
    public int n = -1;
    public int y = 0;
    public int z = 0;
    public int A = 0;
    public int B = 0;
    public boolean D = false;
    public Fragment G = new Fragment();
    public List<Fragment> H = new ArrayList();

    private void initToolbar() {
        this.mToolbar.setTitle(R$string.watch_face_item_hand_paint);
        this.mToolbar.setIsTitleCenterStyle(true);
        this.mToolbar.setTitleTextColor(getColor(R$color.watch_face_second_white));
        initToolbar(this.mToolbar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mToolbar.getLayoutParams();
        marginLayoutParams.topMargin += oth.g();
        this.mToolbar.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void wa(String str, Bitmap bitmap, add addVar) throws Throwable {
        HandPaintBean handPaintBean = new HandPaintBean();
        handPaintBean.setAnimationPath(str);
        handPaintBean.setBitmapFinished(bitmap);
        yn8.d(handPaintBean);
        addVar.onNext(handPaintBean);
        addVar.onComplete();
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void B0() {
        this.y++;
        this.B++;
        Va();
        hnp.a(this.i, "handleMessage: onSilkCompleted");
    }

    public final void Da() throws Resources.NotFoundException {
        boolean z = oth.i(this) && a.m(this).p().getValue() == NearUIConfig.Status.FOLD;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_canvas_width);
        if (z) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_canvas_width_small);
        }
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        this.l.setLayoutParams(layoutParams);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_fragment_container_margin_top);
        if (z) {
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_fragment_container_margin_top_small);
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
        layoutParams2.topMargin = dimensionPixelSize2;
        this.o.setLayoutParams(layoutParams2);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_fragment_margin_top);
        if (z) {
            dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_fragment_margin_top_small);
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams3.topMargin = dimensionPixelSize3;
        this.r.setLayoutParams(layoutParams3);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_select_margin_top);
        if (z) {
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_select_margin_top_small);
        }
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_select_margin_bottom);
        if (z) {
            dimensionPixelSize5 = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_select_margin_bottom_small);
        }
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams4.topMargin = dimensionPixelSize4;
        layoutParams4.bottomMargin = dimensionPixelSize5;
        this.q.setLayoutParams(layoutParams4);
    }

    public final boolean Ea() {
        return La() && Ka() && !this.C;
    }

    public final void Fa() {
        this.p = (LinearLayout) findViewById(R$id.hand_paint_switch_parent);
        this.s = (LinearLayout) findViewById(R$id.ly_random);
        this.u = (ImageView) findViewById(R$id.iv_undo);
        this.v = (ImageView) findViewById(R$id.iv_redo);
        this.t = (LinearLayout) findViewById(R$id.ly_clear);
        this.s.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.t.setOnClickListener(this);
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void G0(do8 do8Var, int i, int i2) {
        VFXPaintingView vFXPaintingView = this.m;
        if (vFXPaintingView != null) {
            vFXPaintingView.setMirror(do8Var.c());
            this.m.setRotations(do8Var.a());
            this.m.setSprials(do8Var.b());
        }
    }

    public final void Ga() {
        this.H.add(new HandPaintColorFragment());
        this.H.add(new HandPaintLineFragment());
        this.H.add(new HandPaintShapeFragment());
        Ta(0);
    }

    public final void Ha() {
        this.x = enh.k(this);
        this.m = new VFXPaintingView((Context) this, 0, false, this.x);
        this.m.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        this.l.addView(this.m);
        this.E = new KaleidoscopeEngine();
        this.m.seVFXCreatedAsyncListener(new VFXPaintingView.z() { // from class: com.oplus.aiunit.vision.w4e
            @Override // com.vfx.component.VFXPaintingView.z
            public final void a(int i) {
                this.a.Ma(i);
            }
        });
        this.m.setSaveAsyncListener(new VFXPaintingView.y() { // from class: com.oplus.aiunit.vision.x4e
            @Override // com.vfx.component.VFXPaintingView.y
            public final void a(boolean z, Bitmap bitmap, Bitmap bitmap2, String str) {
                this.a.Pa(z, bitmap, bitmap2, str);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ia, reason: merged with bridge method [inline-methods] */
    public c5e sa() {
        return new c5e();
    }

    public final void Ja() {
        HandPaintTabAdapter handPaintTabAdapter = new HandPaintTabAdapter(this, 0);
        this.F = handPaintTabAdapter;
        handPaintTabAdapter.v(this);
        this.q.setLayoutManager(new GridLayoutManagerNoScroll(this, 3));
        this.q.setAdapter(this.F);
    }

    public final boolean Ka() {
        return this.A == this.B;
    }

    public final boolean La() {
        return this.D || this.y != 0;
    }

    public final /* synthetic */ void Ma(int i) {
        this.n = i;
        f2b.c(this.i, "initPaintView mVFXID: " + this.n);
        this.E.addEngineControlListener(this.n, this);
    }

    public final /* synthetic */ void Na(HandPaintBean handPaintBean) throws Throwable {
        Ua();
    }

    public final /* synthetic */ void Oa(Throwable th) throws Throwable {
        hnp.b(this.i, th.getMessage());
        this.C = false;
    }

    public final /* synthetic */ void Pa(boolean z, Bitmap bitmap, final Bitmap bitmap2, final String str) {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.y4e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                PaintCreationActivity.wa(str, bitmap2, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).b(new a04() { // from class: com.oplus.aiunit.vision.z4e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Na((HandPaintBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.a5e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Oa((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ void Qa(NearUIConfig nearUIConfig) throws Resources.NotFoundException {
        Sa();
    }

    public final /* synthetic */ void Ra() {
        boolean z = this.y > 0 && this.z < 3 && Ka();
        boolean z2 = this.z > 0 && Ka();
        boolean z3 = La() && Ka();
        boolean zKa = Ka();
        hnp.a(this.i, "updateBtnState->undoEnabled:" + z + ",redoEnabled:" + z2 + ",mPaintCount:" + this.y + ",mUnDoCount:" + this.z + ",isNotEmpty():" + La() + ",mBeginCount:" + this.A + ",mCompleteCount:" + this.B);
        float alpha = this.u.getAlpha();
        float alpha2 = this.v.getAlpha();
        float f = 0.0f;
        float f2 = z ? 1.0f : (!Ka() || z2) ? 0.5f : 0.0f;
        if (z2) {
            f = 1.0f;
        } else if (!Ka() || z) {
            f = 0.5f;
        }
        ye0.a(this.u, alpha, f2);
        ye0.a(this.v, alpha2, f);
        this.u.setEnabled(z);
        this.v.setEnabled(z2);
        this.t.setEnabled(z3);
        this.s.setEnabled(zKa);
        float f3 = z3 ? 1.0f : 0.5f;
        LinearLayout linearLayout = this.t;
        ye0.a(linearLayout, linearLayout.getAlpha(), f3);
        if (this.w != null) {
            Wa(Ea());
        }
        if (La() && this.x) {
            enh.u(this);
            this.x = false;
        }
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void S1(boolean z, String[] strArr) {
        VFXPaintingView vFXPaintingView;
        if (strArr == null || (vFXPaintingView = this.m) == null) {
            return;
        }
        vFXPaintingView.setBrushColor(Color.parseColor(strArr[0]));
        this.m.setBrushHighLightColor(Color.parseColor(strArr[1]));
        hnp.a(this.i, "onColorChanged: colors:" + Arrays.toString(strArr));
    }

    public final void Sa() throws Resources.NotFoundException {
        Da();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_fragment_height);
        this.r.setLayoutParams(layoutParams);
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_layout_handpaint_operation, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        Resources resources = getResources();
        int i = R$dimen.watch_face_handpaint_operation_margin;
        layoutParams2.setMarginStart(resources.getDimensionPixelSize(i));
        layoutParams2.setMarginEnd(getResources().getDimensionPixelSize(i));
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.watch_face_hand_paint_bottom);
        linearLayout.removeView(this.p);
        linearLayout.addView(viewInflate, 0, layoutParams2);
        Fa();
        Va();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.q.getLayoutParams();
        Resources resources2 = getResources();
        int i2 = R$dimen.watch_face_handpaint_select_margin_horizontal;
        layoutParams3.setMarginStart(resources2.getDimensionPixelSize(i2));
        layoutParams3.setMarginEnd(getResources().getDimensionPixelSize(i2));
        this.q.setLayoutParams(layoutParams3);
        HandPaintTabAdapter handPaintTabAdapter = this.F;
        if (handPaintTabAdapter != null) {
            handPaintTabAdapter.notifyDataSetChanged();
        }
    }

    public final void Ta(int i) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (this.H.get(i).isAdded()) {
            fragmentTransactionBeginTransaction.hide(this.G).show(this.H.get(i));
        } else {
            fragmentTransactionBeginTransaction.hide(this.G).add(R$id.hand_paint_fragment, this.H.get(i), "" + i);
        }
        this.G = this.H.get(i);
        fragmentTransactionBeginTransaction.commit();
        u1o.b(4, i + 1);
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void U6(int i, int i2) {
        this.D = true;
        Va();
    }

    public final void Ua() {
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            Intent intent = new Intent(this, (Class<?>) PaintCustomActivity.class);
            intent.putExtra("bundle_device_info", u51VarG.h().toByteArray());
            this.j.startActivity(intent);
        }
    }

    public final void Va() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v4e
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ra();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void W0(int i) {
        VFXPaintingView vFXPaintingView = this.m;
        if (vFXPaintingView != null) {
            vFXPaintingView.setStyle(i);
            hnp.a(this.i, "onLineChanged: position: " + i);
        }
    }

    public final void Wa(boolean z) {
        if (z) {
            this.w.setTitle(Html.fromHtml("<span><font color='#F5F5F5'>" + getString(R$string.watch_face_album_memory_finish) + "</font></span>"));
            return;
        }
        this.w.setTitle(Html.fromHtml("<span><font color='#808080'>" + getString(R$string.watch_face_album_memory_finish) + "</font></span>"));
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void Y5() {
        this.A++;
        if (this.z > 0) {
            this.z = 0;
        }
        Va();
        hnp.a(this.i, "handleMessage: onSilkBegin");
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void i6(float f, float f2) {
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void i9() {
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void m3() {
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_activity_paint_creation, (ViewGroup) null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.ly_random) {
            if (enh.s(this) && this.y != 0) {
                enh.t(this);
                iin.d(getString(R$string.watch_face_paint_click_again));
                return;
            }
            this.m.refreshAutoDraw();
            this.D = false;
            this.y = 0;
            this.z = 0;
            this.A = 0;
            this.B = 0;
            u1o.b(2, 1);
        } else if (id == R$id.iv_undo) {
            this.m.undo();
            this.y--;
            this.z++;
            u1o.b(2, 3);
        } else if (id == R$id.iv_redo) {
            this.m.redo();
            this.y++;
            this.z--;
            u1o.b(2, 4);
        } else if (id == R$id.ly_clear) {
            this.m.clearCanvas();
            this.y = 0;
            this.z = 0;
            this.A = 0;
            this.B = 0;
            this.D = false;
            u1o.b(2, 2);
        }
        Va();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_hand_paint, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_cancel);
        this.w = menu.findItem(R$id.menu_save);
        menuItemFindItem.setTitle(Html.fromHtml("<span><font color='#F5F5F5'>" + getString(R$string.watch_face_cancel) + "</font></span>"));
        Wa(Ea());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int i;
        super.onDestroy();
        wn8.a().c(this);
        HandPaintTabAdapter handPaintTabAdapter = this.F;
        if (handPaintTabAdapter != null) {
            handPaintTabAdapter.t();
        }
        KaleidoscopeEngine kaleidoscopeEngine = this.E;
        if (kaleidoscopeEngine != null && (i = this.n) != -1) {
            kaleidoscopeEngine.removeEngineControlListener(i);
            this.n = -1;
        }
        if (this.m != null) {
            this.m = null;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_cancel) {
            finish();
            u1o.b(1, 1);
            return true;
        }
        if (menuItem.getItemId() != R$id.menu_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (rlp.l().s("WF://handPainted")) {
            iin.e(getResources().getString(R$string.watch_face_transferring_tip));
            return true;
        }
        if (Ea()) {
            try {
                this.C = true;
                this.m.requestSave();
            } catch (Exception e) {
                hnp.b(this.i, e.getMessage());
            }
        }
        u1o.b(1, 2);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        VFXPaintingView vFXPaintingView = this.m;
        if (vFXPaintingView != null) {
            vFXPaintingView.pause();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        VFXPaintingView vFXPaintingView = this.m;
        if (vFXPaintingView != null) {
            vFXPaintingView.resume();
        }
        this.C = false;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter.HandPaintTabAdapter.a
    public void r9(int i) {
        Ta(i);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) throws Resources.NotFoundException {
        fitStatusBar(false, isFullScreen());
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.l = (FrameLayout) findViewById(R$id.fl_painting_layout);
        this.o = (LinearLayout) findViewById(R$id.fragment_container);
        this.r = (FrameLayout) findViewById(R$id.hand_paint_fragment);
        this.q = (COUIRecyclerView) findViewById(R$id.rv_style_select);
        initToolbar();
        Da();
        Ha();
        Fa();
        Va();
        Ja();
        if (bundle != null) {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            if (!fragments.isEmpty()) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Iterator<Fragment> it = fragments.iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove(it.next());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        Ga();
        wn8.a().b(this);
        a.m(this).n().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.u4e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.i.Qa((NearUIConfig) obj);
            }
        });
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void x8() {
        if (this.m != null) {
            do8 do8VarB = bo8.j().b();
            String[] strArrD = bo8.j().d();
            String[] strArrC = bo8.j().c();
            this.m.setMirror(do8VarB.c());
            this.m.setRotations(do8VarB.a());
            this.m.setSprials(do8VarB.b());
            this.m.setBrushColor(Color.parseColor(strArrD[1]));
            this.m.setBrushHighLightColor(Color.parseColor(strArrC[1]));
        }
    }

    @Override // com.vfx.Silk.KaleidoscopeEngine.a
    public void z2(float f) {
    }
}

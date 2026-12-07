package com.heytap.health.band.watchface.online;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.R$dimen;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DialTypeBean;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.SmoothViewPager;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.gro;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.s86;
import com.oplus.aiunit.vision.t86;
import com.oplus.aiunit.vision.u11;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class DialOnlineActivity extends BaseActivity implements s86 {
    public SmoothViewPager i;
    public COUITabLayout j;
    public t86 k;
    public AlertDialog l;
    public LinearLayout m;
    public LinearLayout n;
    public Animatable o;
    public ImageView p;
    public String q;
    public PagerAdapter r;
    public List<DialTypeBean> s = new ArrayList();
    public r11 t = new b();

    public class a extends FragmentStatePagerAdapter {
        public a(FragmentManager fragmentManager, int i) {
            super(fragmentManager, i);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return DialOnlineActivity.this.s.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            inp.d("DialOnlineActivity", "getItem | position=" + i);
            dxg.h("1001308", String.valueOf(i));
            return DialListFragment.x0(((DialTypeBean) DialOnlineActivity.this.s.get(i)).dialType, DialOnlineActivity.this.q);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            inp.a("DialOnlineActivity", "getPageTitle() called with: position = [" + i + "]");
            return ((DialTypeBean) DialOnlineActivity.this.s.get(i)).getDialTypeName();
        }
    }

    public class b extends n11 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void c(String str, List<cto> list) {
            DialOnlineActivity.this.za();
        }
    }

    private void Q0(int i, List<DialTypeBean> list) throws Resources.NotFoundException {
        inp.a("DialOnlineActivity", "onChangeTab() called with: mode = [" + i + "], dialTypeBeans = [" + list + "]");
        this.j.setTabMode(i);
        this.j.requestLayout();
        this.j.invalidate();
        this.j.setEnabled(true);
        this.s.clear();
        this.s.addAll(list);
        this.i.setAdapter(this.r);
    }

    private void initView() {
        this.i = (SmoothViewPager) findViewById(R$id.fragment_container);
        this.j = (COUITabLayout) findViewById(R$id.tab_layout);
        if (ml0.o(this.mContext)) {
            this.j.i0(-1, Color.parseColor("#FF2AD181"));
        } else {
            this.j.i0(Color.parseColor("#80000000"), ViewCompat.MEASURED_STATE_MASK);
        }
        this.j.setupWithViewPager(this.i);
        this.j.setSelectedTabIndicatorHeight(ed7.b(R$dimen.band_dp2));
        this.m = (LinearLayout) findViewById(R$id.network_error_layout);
        this.n = (LinearLayout) findViewById(R$id.ble_error_layout);
        ((COUIButton) findViewById(R$id.nb_retry)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o86
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        ImageView imageView = (ImageView) findViewById(R$id.network_error_ic);
        this.p = imageView;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            this.o = (Animatable) drawable;
        }
        this.r = new a(getSupportFragmentManager(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        va();
    }

    public static Intent ua(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DialOnlineActivity.class);
        intent.putExtra(IDeviceEvent.FLAG_MAC, str);
        return intent;
    }

    private void va() {
        String stringExtra = getIntent().getStringExtra(IDeviceEvent.FLAG_MAC);
        this.q = stringExtra;
        this.k.O(stringExtra);
    }

    @Override // com.oplus.aiunit.vision.s86
    public void W1(final int i) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p86
            @Override // java.lang.Runnable
            public final void run() {
                this.i.ya(i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.s86
    public void i3(List<DialTypeBean> list) throws Resources.NotFoundException {
        inp.d("DialOnlineActivity", "updateView dialTypeBean size=" + list.size() + " thread=" + Thread.currentThread().getName());
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        Q0(1, list);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_face_online);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_face_find));
        this.l = gro.a(this);
        initToolbar(this.mToolbar, true);
        initView();
        this.k = new t86(this);
        va();
        u11.v(this.q).i(this.t);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u11.v(this.q).H(this.t);
    }

    public final /* synthetic */ void wa() {
        Animatable animatable = this.o;
        if (animatable != null) {
            animatable.start();
        }
    }

    public final /* synthetic */ void xa() {
        AlertDialog alertDialog = this.l;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final /* synthetic */ void ya(int i) {
        if (i == 0) {
            this.m.setVisibility(0);
            this.n.setVisibility(8);
            this.l.dismiss();
            this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.q86
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.wa();
                }
            });
            iin.e(getString(R$string.band_device_network_disconnect));
            return;
        }
        if (i == 1) {
            this.m.setVisibility(8);
            this.n.setVisibility(0);
            this.n.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.r86
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.xa();
                }
            }, 100L);
        }
    }

    public final void za() {
        try {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment != null && (fragment instanceof DialListFragment)) {
                    ((DialListFragment) fragment).A0();
                }
            }
        } catch (Exception e) {
            inp.e("DialOnlineActivity", "updateFragmentView Exception " + e);
        }
    }
}

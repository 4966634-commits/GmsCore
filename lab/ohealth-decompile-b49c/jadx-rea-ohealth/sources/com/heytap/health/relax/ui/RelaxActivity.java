package com.heytap.health.relax.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health_base.R$array;
import com.heytap.health.relax.R$layout;
import com.heytap.health.relax.R$string;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = "/relax/RelaxActivity")
/* loaded from: classes11.dex */
public class RelaxActivity extends BaseActivity {

    public static class a extends FragmentStateAdapter {
        public final List<String> i;

        public a(@NonNull FragmentActivity fragmentActivity, List<String> list) {
            super(fragmentActivity);
            this.i = list;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return i != 0 ? i != 1 ? i != 2 ? new RelaxYearFragment() : new RelaxMonthFragment() : new RelaxWeekFragment() : new RelaxDayFragment();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.i.size();
        }
    }

    private void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_relax);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(com.heytap.health.relax.R$id.vp_health_relax_history);
        String[] stringArray = getResources().getStringArray(R$array.health_base_tab_list);
        a aVar = new a(this, new ArrayList(Arrays.asList(stringArray)));
        viewPager2.setOffscreenPageLimit(3);
        viewPager2.setAdapter(aVar);
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.relax.R$id.tab_health_relax_history);
        viewPagerTabLayout.setTabsText(stringArray);
        com.heytap.health.base.resposiveui.config.a.m(viewPagerTabLayout.getContext()).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.urg
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                viewPagerTabLayout.setSliderWidth(oth.a(r0.getContext(), ((NearUIConfig.Status) obj) == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
            }
        });
    }

    private void pa() {
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.health_relax_activity);
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        initView();
        pa();
    }
}

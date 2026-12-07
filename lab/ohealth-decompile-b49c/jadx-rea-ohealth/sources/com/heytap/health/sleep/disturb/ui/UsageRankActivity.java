package com.heytap.health.sleep.disturb.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.a;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class UsageRankActivity extends BaseActivity {

    public static class a extends COUIFragmentStateAdapter {
        public final List<BaseFragment> q;

        public a(@NonNull FragmentActivity fragmentActivity, List<BaseFragment> list) {
            super(fragmentActivity);
            this.q = list;
        }

        @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return this.q.get(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.q.size();
        }
    }

    private void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_sleep_usage_situation);
        initToolbar(this, cOUIToolbar, true);
        COUITabLayout cOUITabLayout = (COUITabLayout) findViewById(com.heytap.health.sleep.R$id.tab_disturb_usage_rank);
        cOUITabLayout.setIndicatorBackgroundHeight(0);
        cOUITabLayout.setTabMode(1);
        cOUITabLayout.requestLayout();
        cOUITabLayout.invalidate();
        cOUITabLayout.setEnabled(true);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) findViewById(com.heytap.health.sleep.R$id.vp_disturb_usage_rank);
        cOUIViewPager2.setOffscreenPageLimit(1);
        cOUIViewPager2.setAdapter(new a(this, pa()));
        final String[] stringArray = getResources().getStringArray(R$array.health_sleep_array_disturb_rank_tab);
        new com.coui.appcompat.tablayout.a(cOUITabLayout, cOUIViewPager2, new a.InterfaceC0183a() { // from class: com.oplus.aiunit.vision.y4o
            @Override // com.coui.appcompat.tablayout.a.InterfaceC0183a
            public final void a(fh2 fh2Var, int i) {
                fh2Var.q(stringArray[i]);
            }
        }).a();
    }

    public static void qa(Context context, long j, long j2, int i) {
        Intent intent = new Intent(context, (Class<?>) UsageRankActivity.class);
        intent.putExtra("start_time", j);
        intent.putExtra("end_time", j2);
        intent.putExtra("view_source", i);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_activity_usage_rank);
        View decorView = getWindow().getDecorView();
        int i = R$color.lib_base_common_background_color;
        decorView.setBackground(new ColorDrawable(getColor(i)));
        getWindow().setNavigationBarColor(getColor(i));
        initView();
    }

    public final List<BaseFragment> pa() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(UsageRankPagerFragment.m0(0));
        arrayList.add(UsageRankPagerFragment.m0(1));
        return arrayList;
    }
}

package com.heytap.health.sleep.disturb.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.healthbase.view.ErrorView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.util.UsageRankAdapter;
import com.heytap.health.sleep.disturb.viewmodel.UsageRankViewModel;
import com.oplus.aiunit.vision.jd6;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class UsageRankPagerFragment extends BaseFragment {
    public UsageRankViewModel n;
    public UsageRankAdapter o;
    public RecyclerView p;
    public ErrorView q;
    public int r;
    public int s;

    @SuppressLint({"NotifyDataSetChanged"})
    public final Observer<List<RankItem>> t = new Observer() { // from class: com.oplus.aiunit.vision.z4o
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.o0((List) obj);
        }
    };

    public static BaseFragment m0(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_key", i);
        UsageRankPagerFragment usageRankPagerFragment = new UsageRankPagerFragment();
        usageRankPagerFragment.setArguments(bundle);
        return usageRankPagerFragment;
    }

    private void n0() {
        UsageRankViewModel usageRankViewModel = (UsageRankViewModel) new ViewModelProvider(this).get(UsageRankViewModel.class);
        this.n = usageRankViewModel;
        usageRankViewModel.t().observe(this, this.t);
    }

    private void p0() {
        this.p.setVisibility(8);
        this.q.c();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_fragment_usage_rank;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        try {
            Intent intent = requireActivity().getIntent();
            long longExtra = intent.getLongExtra("start_time", 0L);
            long longExtra2 = intent.getLongExtra("end_time", 0L);
            this.s = intent.getIntExtra("view_source", 0);
            if (getArguments() != null) {
                this.r = getArguments().getInt("page_key");
            }
            if (longExtra <= 0 || longExtra2 <= 0) {
                p0();
            } else {
                this.n.s(longExtra, longExtra2, this.r, this.s);
            }
        } catch (Exception e) {
            jd6.b("UsageRankPagerFragment", e.toString());
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.q = (ErrorView) g0(R$id.view_disturb_error);
        RecyclerView recyclerView = (RecyclerView) g0(R$id.rv_disturb_rank);
        this.p = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity()));
        UsageRankAdapter usageRankAdapter = new UsageRankAdapter(Collections.EMPTY_LIST);
        this.o = usageRankAdapter;
        this.p.setAdapter(usageRankAdapter);
        n0();
    }

    public final /* synthetic */ void o0(List list) {
        this.o.u(list);
        if (list.isEmpty()) {
            return;
        }
        this.q.a();
        this.p.setVisibility(0);
    }
}

package com.heytap.health.operation.medal.activity;

import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$menu;
import com.heytap.health.operation.R$string;
import com.heytap.health.operation.medal.adapter.MedalRecycleAdapter;
import com.heytap.health.operation.medal.viewmodel.MedalWallViewModel;
import com.heytap.health.operations.bean.MedalListBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/operation/MedalWallActivity")
/* loaded from: classes10.dex */
public class MedalWallActivity extends BaseActivity {
    public static int q = 3;
    public static int r = 1;
    public static int s = -1;
    public RecyclerView i;
    public MedalRecycleAdapter j;
    public int k;
    public int l;
    public RelativeLayout m;
    public ImageView n;
    public RecyclerTopLineView o;
    public MedalWallViewModel p;

    public class a implements Observer<ArrayList<Object>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<Object> arrayList) {
            MedalWallActivity.this.ua(arrayList);
        }
    }

    public class b extends GridLayoutManager.SpanSizeLookup {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            int itemViewType = MedalWallActivity.this.j.getItemViewType(i);
            return itemViewType != 0 ? itemViewType != 1 ? itemViewType != 2 ? MedalWallActivity.s : MedalWallActivity.q : MedalWallActivity.r : MedalWallActivity.q;
        }
    }

    public class c extends RecyclerView.OnScrollListener {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            LinearLayoutManager linearLayoutManager;
            View childAt;
            super.onScrollStateChanged(recyclerView, i);
            if (recyclerView.getLayoutManager() == null || (childAt = (linearLayoutManager = (LinearLayoutManager) MedalWallActivity.this.i.getLayoutManager()).getChildAt(0)) == null) {
                return;
            }
            MedalWallActivity.this.k = childAt.getTop();
            MedalWallActivity.this.l = linearLayoutManager.getPosition(childAt);
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.operation_medal_my_achievement));
        initToolbar(this.mToolbar, true);
        this.i = (RecyclerView) findViewById(R$id.recycle_view);
        this.m = (RelativeLayout) findViewById(R$id.rl_no_internet);
        this.n = (ImageView) findViewById(com.heytap.health.base.R$id.iv_no_internet);
        this.o = (RecyclerTopLineView) findViewById(R$id.divider_line);
    }

    private void sa() {
        this.p.r();
        this.p.p().observe(this, new a());
    }

    private void ta() {
        this.p = (MedalWallViewModel) ViewModelProviders.of(this).get(MedalWallViewModel.class);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_medal);
        ta();
        initView();
        sa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.operation_medal_share_tab_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_share) {
            va(this.p.o());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void ua(ArrayList<Object> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            this.i.setVisibility(8);
            this.m.setVisibility(0);
            Object drawable = this.n.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
                return;
            }
            return;
        }
        this.i.setVisibility(0);
        this.m.setVisibility(8);
        MedalRecycleAdapter medalRecycleAdapter = this.j;
        if (medalRecycleAdapter != null) {
            medalRecycleAdapter.s(arrayList);
        } else {
            this.j = new MedalRecycleAdapter(this, arrayList);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, q);
        gridLayoutManager.setSpanSizeLookup(new b());
        this.i.setLayoutManager(gridLayoutManager);
        this.i.setAdapter(this.j);
        this.i.addOnScrollListener(new c());
        if (this.i.getLayoutManager() != null && this.l >= 0) {
            ((LinearLayoutManager) this.i.getLayoutManager()).scrollToPositionWithOffset(this.l, this.k);
        }
        this.o.c(this, this.i);
    }

    public void va(List<MedalListBean> list) {
        Intent intent = new Intent(this, (Class<?>) MedalWallShareActivity.class);
        intent.putExtra("medalWallShareList", (Serializable) list);
        startActivity(intent);
    }
}

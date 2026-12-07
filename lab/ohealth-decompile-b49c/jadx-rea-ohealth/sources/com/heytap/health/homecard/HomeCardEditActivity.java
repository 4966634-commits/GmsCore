package com.heytap.health.homecard;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.homecard.HomeCardEditActivity;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.recycle.CardMsg;
import com.heytap.health.homecard.recycle.CardSerializeHelper;
import com.heytap.health.homecard.recycle.HomeCardAdapter;
import com.heytap.health.homecard.recycle.ItemTouchCallBack;
import com.heytap.health.homecard.viewmodel.HomeCardEditViewModel;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rx2;
import com.oplus.aiunit.vision.sx2;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/health/HomeCardEditActivity")
/* loaded from: classes10.dex */
public class HomeCardEditActivity extends BaseActivity {
    public HomeCardEditViewModel i;
    public HomeCardAdapter j;
    public ItemTouchHelper k;
    public RecyclerView l;

    public static class ItemDecoration extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            rect.right = oth.a(view.getContext(), 12.0f);
        }
    }

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ GridLayoutManager a;

        public a(GridLayoutManager gridLayoutManager) {
            this.a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (i >= HomeCardEditActivity.this.j.s().size()) {
                return HomeCardDataEnum$CardUiMode.NOT_VALID_DATA.getSpan();
            }
            HealthBaseCard healthBaseCard = HomeCardEditActivity.this.j.s().get(i);
            return healthBaseCard.i() == HomeCardDataEnum$DataType.NOT_VALID_DATA ? this.a.getSpanCount() : healthBaseCard.f().getSpan();
        }
    }

    public static /* synthetic */ void oa(GridLayoutManager gridLayoutManager, NearUIConfig.Status status) {
        f2b.o("HomeCardEditActivity", "ui status change:" + status);
        gridLayoutManager.setSpanCount(status == NearUIConfig.Status.UNFOLD ? 4 : 2);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        sa();
        super.onBackPressed();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_activity_home_card_edit);
        ra();
        this.i = (HomeCardEditViewModel) new ViewModelProvider(this).get(HomeCardEditViewModel.class);
        qa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HomeCardAdapter homeCardAdapter = this.j;
        if (homeCardAdapter == null || homeCardAdapter.s() == null) {
            return;
        }
        for (HealthBaseCard healthBaseCard : this.j.s()) {
            if (healthBaseCard != null) {
                healthBaseCard.t();
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        sa();
        finish();
        return true;
    }

    public final void qa() {
        this.l = (RecyclerView) findViewById(R$id.home_card_list);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.jf9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeCardEditActivity.oa(gridLayoutManager, (NearUIConfig.Status) obj);
            }
        });
        this.l.setLayoutManager(gridLayoutManager);
        this.l.addItemDecoration(new ItemDecoration());
        this.j = new HomeCardAdapter(this, this.i.n(this));
        gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
        this.l.setAdapter(this.j);
        ItemTouchCallBack itemTouchCallBack = new ItemTouchCallBack();
        itemTouchCallBack.a(new rx2(this.j));
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(itemTouchCallBack);
        this.k = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.l);
        this.j.A(this.k);
        List<CardMsg> listF = CardSerializeHelper.f("all_home_card_key");
        if (listF == null || listF.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.j.s());
            arrayList.removeAll(CardSerializeHelper.c(arrayList));
            this.i.r(arrayList);
        }
    }

    public final void ra() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.include_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.health_home_card_edit_toolbar_title));
        initToolbar(this.mToolbar, true);
    }

    public final void sa() {
        ArrayList arrayList = new ArrayList(this.j.s());
        arrayList.removeAll(CardSerializeHelper.c(arrayList));
        List<CardMsg> listD = sx2.d(arrayList);
        f2b.o("HomeCardEditActivity", "final card sort:" + new kw2().a(listD));
        if (!CardSerializeHelper.a(listD)) {
            f2b.o("HomeCardEditActivity", "card sort not change");
            return;
        }
        f2b.o("HomeCardEditActivity", "cardData after edit has difference with sp,save and upload");
        this.i.p(arrayList);
        this.i.r(arrayList);
        f2b.o("HomeCardEditActivity", "setResult Ok");
        setResult(-1);
        Toast.makeText(bt.j().l(), getString(R$string.health_home_card_edit_sort_has_refreshed_1), 0).show();
    }
}

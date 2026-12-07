package com.heytap.sports.tabEdit;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.tabEdit.SportsTabEditActivity;
import com.heytap.sports.tabEdit.SportsTabEditAdapter;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/SportsTabEditActivity")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0015¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "ua", "ra", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;", "j", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;", "mAdapter", "", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "k", "Ljava/util/List;", "cards", "Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "qa", "()Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", "mViewModel", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportsTabEditActivity extends BaseActivity {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: j, reason: from kotlin metadata */
    public SportsTabEditAdapter mAdapter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<SportsTabEditAdapter.b> cards = new ArrayList();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.x2l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsTabEditActivity.sa(this.i);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final void initToolbar() {
        View viewFindViewById = findViewById(R$id.sport_edit_toolbar);
        COUIToolbar cOUIToolbar = viewFindViewById instanceof COUIToolbar ? (COUIToolbar) viewFindViewById : null;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(getString(R$string.sports_tab_customize));
        }
        initToolbar(this, cOUIToolbar, true);
    }

    public static final SportsTabEditViewModel sa(SportsTabEditActivity sportsTabEditActivity) {
        return (SportsTabEditViewModel) new ViewModelProvider(sportsTabEditActivity).get(SportsTabEditViewModel.class);
    }

    public static final Unit ta(SportsTabEditActivity sportsTabEditActivity, List list) {
        sportsTabEditActivity.cards.clear();
        List<SportsTabEditAdapter.b> list2 = sportsTabEditActivity.cards;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        SportsTabEditAdapter sportsTabEditAdapter = sportsTabEditActivity.mAdapter;
        if (sportsTabEditAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            sportsTabEditAdapter = null;
        }
        sportsTabEditAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (qa().N()) {
            return;
        }
        f2b.c("SportsTabEditActivity", "onBackPressed: tab config has been changed, upload it and save it to the cache");
        qa().I();
        SportsTabEditViewModel.L(qa(), null, 1, null);
        if (!iln.d()) {
            SportsTabEditViewModel.S(qa(), null, 1, null);
        }
        Toast.makeText(bt.j().l(), getString(R$string.sports_tab_edit_sort_has_refreshed), 0).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"NotifyDataSetChanged"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_activity_entrance);
        changeStatusBarStyle(this, zb2.a(this, R$attr.couiColorBackgroundWithCard));
        initToolbar();
        ra();
        ua();
        SportsTabEditViewModel.G(qa(), false, 1, null);
        qa().C().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.y2l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsTabEditActivity.ta(this.i, (List) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public final SportsTabEditViewModel qa() {
        return (SportsTabEditViewModel) this.mViewModel.getValue();
    }

    public final void ra() {
        View viewFindViewById = findViewById(R$id.sports_entrance_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        List<SportsTabEditAdapter.b> list = this.cards;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.mAdapter = new SportsTabEditAdapter(list, applicationContext, qa());
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        SportsTabEditAdapter sportsTabEditAdapter = this.mAdapter;
        if (sportsTabEditAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            sportsTabEditAdapter = null;
        }
        recyclerView3.setAdapter(sportsTabEditAdapter);
        SportsTabEditAdapter sportsTabEditAdapter2 = this.mAdapter;
        if (sportsTabEditAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            sportsTabEditAdapter2 = null;
        }
        ItemTouchHelper itemTouchHelperX = sportsTabEditAdapter2.x();
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        itemTouchHelperX.attachToRecyclerView(recyclerView2);
    }

    public final void ua() {
        pqc.d().a("moduleid", -1).b();
    }
}

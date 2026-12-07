package com.heytap.health.sleep.snore;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health_base.R$menu;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepSnoreDescriptionActivity;
import com.heytap.health.sleep.snore.day.SnoreHistoryDayFragment;
import com.heytap.health.sleep.snore.week.SnoreHistoryWeekFragment;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.wv8;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/SnoreHistoryActivity")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/heytap/health/sleep/snore/SnoreHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "oa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", Constants.JS_ACTION_ON_RESUME, "Landroidx/viewpager2/widget/ViewPager2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/viewpager2/widget/ViewPager2;", "viewPage", "Lcom/heytap/health/base/view/ViewPagerTabLayout;", "j", "Lcom/heytap/health/base/view/ViewPagerTabLayout;", "viewPagerTabLayout", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SnoreHistoryPageAdapter", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreHistoryActivity extends BaseActivity {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public ViewPager2 viewPage;

    /* renamed from: j, reason: from kotlin metadata */
    public ViewPagerTabLayout viewPagerTabLayout;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/sleep/snore/SnoreHistoryActivity$SnoreHistoryPageAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Lcom/heytap/health/base/base/BaseActivity;", "fragmentActivity", "", "", "list", "<init>", "(Lcom/heytap/health/base/base/BaseActivity;Ljava/util/List;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "getList", "()Ljava/util/List;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SnoreHistoryPageAdapter extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<String> list;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SnoreHistoryPageAdapter(@NotNull BaseActivity fragmentActivity, @NotNull List<String> list) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            return position == 0 ? new SnoreHistoryDayFragment() : new SnoreHistoryWeekFragment();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.list.size();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sleep/snore/SnoreHistoryActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "borderStartTime", "borderEndTime", "curDayStartTime", "curDayEndTime", "", "b", "(Landroid/content/Context;JJJJ)V", "", "currentItem", "c", "(Landroid/content/Context;JJJJI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)V", "", "BORDER_START_TIME", "Ljava/lang/String;", "BORDER_END_TIME", "CUR_DAY_START_TIME", "CUR_DAY_END_TIME", "CURRENT_ITEM", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.snore.SnoreHistoryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            wv8 wv8Var = wv8.a;
            long jN = wv8Var.n(System.currentTimeMillis());
            b(context, SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, jN, wv8Var.o(System.currentTimeMillis()), jN);
        }

        public final void b(@NotNull Context context, long borderStartTime, long borderEndTime, long curDayStartTime, long curDayEndTime) {
            Intrinsics.checkNotNullParameter(context, "context");
            c(context, borderStartTime, borderEndTime, curDayStartTime, curDayEndTime, 0);
        }

        public final void c(@NotNull Context context, long borderStartTime, long borderEndTime, long curDayStartTime, long curDayEndTime, int currentItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SnoreHistoryActivity.class);
            intent.putExtra("borderStartTime", borderStartTime);
            intent.putExtra("borderEndTime", borderEndTime);
            intent.putExtra("curDayStartTime", curDayStartTime);
            intent.putExtra("curDayEndTime", curDayEndTime);
            intent.putExtra("currentItem", currentItem);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_snore_risk));
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById = findViewById(R$id.viewPagerTabLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPagerTabLayout = (ViewPagerTabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ViewPager2 viewPager2 = (ViewPager2) viewFindViewById2;
        this.viewPage = viewPager2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPage");
            viewPager2 = null;
        }
        viewPager2.setOffscreenPageLimit(2);
    }

    private final void oa() {
        String[] strArr = {getString(com.heytap.health.health_base.R$string.health_base_tab_day), getString(com.heytap.health.health_base.R$string.health_base_tab_week)};
        ViewPagerTabLayout viewPagerTabLayout = this.viewPagerTabLayout;
        ViewPager2 viewPager2 = null;
        if (viewPagerTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerTabLayout");
            viewPagerTabLayout = null;
        }
        viewPagerTabLayout.setTabsText(strArr);
        ViewPager2 viewPager22 = this.viewPage;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPage");
            viewPager22 = null;
        }
        viewPager22.setAdapter(new SnoreHistoryPageAdapter(this, ArraysKt.toList(strArr)));
        int intExtra = getIntent().getIntExtra("currentItem", 0);
        if (intExtra > 0) {
            ViewPager2 viewPager23 = this.viewPage;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPage");
                viewPager23 = null;
            }
            viewPager23.setCurrentItem(intExtra, false);
        }
        ViewPager2 viewPager24 = this.viewPage;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPage");
        } else {
            viewPager2 = viewPager24;
        }
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.sleep.snore.SnoreHistoryActivity$initData$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (position == 0) {
                    pqc.a().a("moduleid", 2).a("position1", 1).b();
                } else {
                    pqc.a().a("moduleid", 2).a("position1", 2).b();
                }
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_act_snore_history);
        initView();
        oa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_base_menu_icon_description, menu);
        bc6.b(menu.findItem(com.heytap.health.health_base.R$id.description), R$drawable.lib_base_menu_information_xiaomi);
        menu.findItem(R$id.description).setVisible(true);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.description) {
            pqc.a().a("moduleid", 1).a("position1", 1).b();
            startActivity(new Intent(this, (Class<?>) SleepSnoreDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pqc.d().a("moduleid", 2).b();
        hrh hrhVar = hrh.a;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ViewPager2 viewPager2 = this.viewPage;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPage");
            viewPager2 = null;
        }
        hrhVar.c(intent, viewPager2);
    }
}

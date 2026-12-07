package com.heytap.health.sleep.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$plurals;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.heytap.health.sleep.ui.SleepHeartRateWarnActivity;
import com.heytap.health.sleep.week.adapter.SleepHeartRateWarnListAdapter;
import com.oplus.aiunit.vision.HeartRateWarnDayBean;
import com.oplus.aiunit.vision.ea9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/heytap/health/sleep/ui/SleepHeartRateWarnActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "qa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "loadingView", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvWarnCount", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/sleep/week/adapter/SleepHeartRateWarnListAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/sleep/week/adapter/SleepHeartRateWarnListAdapter;", "adapter", "", "Lcom/oplus/aiunit/vision/da9;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "dataList", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "n", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "sameViewModel", "", "o", "J", "startTime", TtmlNode.TAG_P, "endTime", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "q", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "type", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/ea9;", "r", "Landroidx/lifecycle/Observer;", "heartRateWarnObserver", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHeartRateWarnActivity extends BaseActivity {
    public static final int t = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public View loadingView;

    /* renamed from: j, reason: from kotlin metadata */
    public TextView tvWarnCount;

    /* renamed from: k, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: l, reason: from kotlin metadata */
    public SleepHeartRateWarnListAdapter adapter;

    /* renamed from: n, reason: from kotlin metadata */
    public SleepSameViewModel sameViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: p, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<HeartRateWarnDayBean> dataList = new ArrayList();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public HealthFrgType type = HealthFrgType.YEAR;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Observer<ea9> heartRateWarnObserver = new Observer() { // from class: com.oplus.aiunit.vision.j4j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws Resources.NotFoundException {
            SleepHeartRateWarnActivity.pa(this.i, (ea9) obj);
        }
    };

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_sleep_heart_rate_warning_tip));
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById = findViewById(R$id.rank_loading_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.loadingView = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tvWarnCount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvWarnCount = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
        this.adapter = new SleepHeartRateWarnListAdapter(this, this.dataList);
        RecyclerView recyclerView = this.recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this) { // from class: com.heytap.health.sleep.ui.SleepHeartRateWarnActivity.initView.1
            {
                super(this, 1, false);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        SleepHeartRateWarnListAdapter sleepHeartRateWarnListAdapter = this.adapter;
        if (sleepHeartRateWarnListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            sleepHeartRateWarnListAdapter = null;
        }
        recyclerView2.setAdapter(sleepHeartRateWarnListAdapter);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setNestedScrollingEnabled(false);
        String quantityString = getResources().getQuantityString(R$plurals.health_sleep_heart_rate_warning_tip_count, 0);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        TextView textView2 = this.tvWarnCount;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarnCount");
        } else {
            textView = textView2;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(quantityString, Arrays.copyOf(new Object[]{0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    public static final void pa(SleepHeartRateWarnActivity sleepHeartRateWarnActivity, ea9 it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = sleepHeartRateWarnActivity.loadingView;
        SleepHeartRateWarnListAdapter sleepHeartRateWarnListAdapter = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        view.setVisibility(8);
        int warningCount = it.getWarningCount();
        String quantityString = sleepHeartRateWarnActivity.getResources().getQuantityString(R$plurals.health_sleep_heart_rate_warning_tip_count, warningCount);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        TextView textView = sleepHeartRateWarnActivity.tvWarnCount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarnCount");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(warningCount)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        sleepHeartRateWarnActivity.dataList.clear();
        if (sleepHeartRateWarnActivity.type == HealthFrgType.YEAR) {
            sleepHeartRateWarnActivity.dataList.addAll(it.c());
        } else {
            sleepHeartRateWarnActivity.dataList.addAll(it.a());
        }
        SleepHeartRateWarnListAdapter sleepHeartRateWarnListAdapter2 = sleepHeartRateWarnActivity.adapter;
        if (sleepHeartRateWarnListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            sleepHeartRateWarnListAdapter = sleepHeartRateWarnListAdapter2;
        }
        sleepHeartRateWarnListAdapter.notifyItemRangeChanged(0, sleepHeartRateWarnActivity.dataList.size());
    }

    private final void qa() {
        SleepSameViewModel sleepSameViewModel;
        this.startTime = getIntent().getLongExtra("startTime", 0L);
        this.endTime = getIntent().getLongExtra("endTime", 0L);
        if (!getIntent().getBooleanExtra("isYear", false)) {
            this.type = HealthFrgType.MONTH;
        }
        SleepHeartRateWarnListAdapter sleepHeartRateWarnListAdapter = this.adapter;
        View view = null;
        if (sleepHeartRateWarnListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            sleepHeartRateWarnListAdapter = null;
        }
        sleepHeartRateWarnListAdapter.y(this.type);
        SleepSameViewModel sleepSameViewModel2 = (SleepSameViewModel) new ViewModelProvider(this).get(SleepSameViewModel.class);
        this.sameViewModel = sleepSameViewModel2;
        if (sleepSameViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sameViewModel");
            sleepSameViewModel2 = null;
        }
        sleepSameViewModel2.s().observe(this, this.heartRateWarnObserver);
        SleepSameViewModel sleepSameViewModel3 = this.sameViewModel;
        if (sleepSameViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sameViewModel");
            sleepSameViewModel = null;
        } else {
            sleepSameViewModel = sleepSameViewModel3;
        }
        sleepSameViewModel.r(this.startTime, this.endTime, this.type);
        View view2 = this.loadingView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            view = view2;
        }
        view.setVisibility(0);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_act_warn_list);
        initView();
        qa();
    }
}

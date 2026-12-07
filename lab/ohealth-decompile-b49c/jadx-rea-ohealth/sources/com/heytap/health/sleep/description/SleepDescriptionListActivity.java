package com.heytap.health.sleep.description;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.adapter.SleepDescriptionAdapter;
import com.oplus.aiunit.vision.a3j;
import com.oplus.aiunit.vision.p76;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/sleep/description/SleepDescriptionListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "initView", "oa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/sleep/adapter/SleepDescriptionAdapter;", "j", "Lcom/heytap/health/sleep/adapter/SleepDescriptionAdapter;", "adapter", "", "Lcom/oplus/aiunit/vision/a3j;", "k", "Ljava/util/List;", "dataList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDescriptionListActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public SleepDescriptionAdapter adapter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<a3j> dataList = new ArrayList();

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_sleep_description));
        initToolbar(this, cOUIToolbar, true);
        this.recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.adapter = new SleepDescriptionAdapter(this, this.dataList);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this) { // from class: com.heytap.health.sleep.description.SleepDescriptionListActivity.initView.1
            {
                super(this, 1, false);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setAdapter(this.adapter);
        RecyclerView recyclerView3 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView3);
        recyclerView3.setNestedScrollingEnabled(false);
    }

    private final void oa() {
        boolean zO = new p76().o(DevicesAbilityEnum.SNORE);
        List<a3j> list = this.dataList;
        String string = getString(R$string.health_sleep_monitor_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        list.add(new a3j(string, SleepMonitorDescriptionActivity.class));
        List<a3j> list2 = this.dataList;
        String string2 = getString(R$string.health_sleep_score_tip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        list2.add(new a3j(string2, SleepScoreDescriptionActivity.class));
        List<a3j> list3 = this.dataList;
        String string3 = getString(R$string.health_sleep_stage);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        list3.add(new a3j(string3, SleepStageDescriptionActivity.class));
        if (zO) {
            List<a3j> list4 = this.dataList;
            String string4 = getString(R$string.health_sleep_description_title1);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            list4.add(new a3j(string4, SleepSnoreDescriptionActivity.class));
        }
        List<a3j> list5 = this.dataList;
        String string5 = getString(R$string.health_sleep_breath_rate);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        list5.add(new a3j(string5, SleepBreathRateDescriptionActivity.class));
        List<a3j> list6 = this.dataList;
        String string6 = getString(R$string.health_sleep_description_title2);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        list6.add(new a3j(string6, SleepHeartRateDescriptionActivity.class));
        List<a3j> list7 = this.dataList;
        String string7 = getString(R$string.health_sleep_description_title3);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        list7.add(new a3j(string7, SleepCountDescriptionActivity.class));
        List<a3j> list8 = this.dataList;
        String string8 = getString(R$string.health_sleep_environ_noise);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        list8.add(new a3j(string8, SleepEnvironNoiseDescriptionActivity.class));
        SleepDescriptionAdapter sleepDescriptionAdapter = this.adapter;
        if (sleepDescriptionAdapter != null) {
            sleepDescriptionAdapter.notifyItemRangeChanged(0, this.dataList.size());
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_act_description_list);
        initView();
        oa();
    }
}

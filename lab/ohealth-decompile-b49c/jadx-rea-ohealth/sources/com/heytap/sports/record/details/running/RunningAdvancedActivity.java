package com.heytap.sports.record.details.running;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.RunningAdvancedPage;
import com.heytap.sports.record.details.running.RunningAdvancedActivity;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.pqc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/RunningAdvancedActivity")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/record/details/running/RunningAdvancedActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "isFullScreen", "()Z", "allowViewSizeControl", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/google/android/material/tabs/TabLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "Landroidx/viewpager2/widget/ViewPager2;", "j", "Landroidx/viewpager2/widget/ViewPager2;", "viewpager", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RunningAdvancedActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TabLayout tabLayout;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ViewPager2 viewpager;

    public static final void pa(int[] iArr, RunningAdvancedActivity runningAdvancedActivity, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        int i2 = iArr[i];
        tab.setText(i2 == RunningAdvancedPage.FIVE_KM_EVALUATION.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_five_km_evaluation_title) : i2 == RunningAdvancedPage.BURN_FAT_RATIO.getIndex() ? runningAdvancedActivity.getString(R$string.sports_advanced_burn_fat_consumption_consume_analysis) : i2 == RunningAdvancedPage.BURN_FAT_EFFICIENCY.getIndex() ? runningAdvancedActivity.getString(R$string.sports_record_burn_fat_efficiency) : i2 == RunningAdvancedPage.FAT_REDUCE.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_fat_reduce_efficiency2) : i2 == RunningAdvancedPage.NEW_FAT_REDUCE.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_fat_reduce_efficiency) : i2 == RunningAdvancedPage.AEROBIC.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_exercise_evaluation_1) : i2 == RunningAdvancedPage.CARDIO_CAPACITY.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_cardio_capacity) : i2 == RunningAdvancedPage.RECOVERY_TIME.getIndex() ? runningAdvancedActivity.getString(R$string.sprots_record_recovery_time_title) : i2 == RunningAdvancedPage.PHYSICAL_FITNESS.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_physical_fitness) : i2 == RunningAdvancedPage.PHYSICAL_POWER.getIndex() ? runningAdvancedActivity.getString(R$string.sports_health_record_physical_strength) : i2 == RunningAdvancedPage.PACE_ANALYSIS.getIndex() ? runningAdvancedActivity.getString(R$string.sports_pace) : i2 == RunningAdvancedPage.MARATHON.getIndex() ? runningAdvancedActivity.getString(R$string.sports_record_marathon_grade_assessment_card) : i2 == RunningAdvancedPage.LACTATE_THRESHOLDS.getIndex() ? runningAdvancedActivity.getString(R$string.sports_record_advanced_tab_run_lactate_thresholds) : "");
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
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
        final int[] intArrayExtra;
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_layout_running_advanced_activity);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.include_toolbar);
        if (cOUIToolbar != null) {
            initToolbar(this, cOUIToolbar, true);
        }
        setTitle(R$string.sports_running_advanced_card_title);
        this.tabLayout = (TabLayout) findViewById(R$id.tab_layout);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(R$id.viewpager);
        this.viewpager = viewPager2;
        if (viewPager2 != null && (intArrayExtra = getIntent().getIntArrayExtra("intent_key_page_index_list")) != null) {
            viewPager2.setAdapter(new FragmentStateAdapter() { // from class: com.heytap.sports.record.details.running.RunningAdvancedActivity$onCreate$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this.i);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getJ() {
                    return intArrayExtra.length;
                }

                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                /* renamed from: s, reason: merged with bridge method [inline-methods] */
                public RunningAdvancedFragment createFragment(int position) {
                    RunningAdvancedFragment runningAdvancedFragment = new RunningAdvancedFragment();
                    RunningAdvancedActivity runningAdvancedActivity = this.i;
                    int[] iArr = intArrayExtra;
                    Bundle extras = runningAdvancedActivity.getIntent().getExtras();
                    runningAdvancedFragment.setArguments(extras != null ? extras.deepCopy() : null);
                    Bundle arguments = runningAdvancedFragment.getArguments();
                    if (arguments != null) {
                        arguments.putInt("intent_key_page_index", iArr[position]);
                    }
                    return runningAdvancedFragment;
                }
            });
            TabLayout tabLayout = this.tabLayout;
            Intrinsics.checkNotNull(tabLayout);
            new TabLayoutMediator(tabLayout, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.oplus.aiunit.vision.c9h
                @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                public final void onConfigureTab(TabLayout.Tab tab, int i) {
                    RunningAdvancedActivity.pa(intArrayExtra, this, tab, i);
                }
            }).attach();
            int intExtra = getIntent().getIntExtra("intent_key_page_index", -1);
            if (intExtra >= 0 && intExtra < intArrayExtra.length) {
                viewPager2.setCurrentItem(intExtra, false);
            }
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sports.record.details.running.RunningAdvancedActivity$onCreate$2$4
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    int i = intArrayExtra[position];
                    Integer num = i == RunningAdvancedPage.FAT_REDUCE.getIndex() ? 1 : i == RunningAdvancedPage.AEROBIC.getIndex() ? 2 : i == RunningAdvancedPage.CARDIO_CAPACITY.getIndex() ? 3 : i == RunningAdvancedPage.PHYSICAL_FITNESS.getIndex() ? 4 : i == RunningAdvancedPage.PHYSICAL_POWER.getIndex() ? 5 : null;
                    if (num != null) {
                        pqc.a().c("moduleid", Integer.valueOf(num.intValue()));
                    }
                }
            });
        }
        SportRecordViewModel sportRecordViewModel = (SportRecordViewModel) new ViewModelProvider(this).get(SportRecordViewModel.class);
        sportRecordViewModel.Y();
        SportRecordViewModel.W(sportRecordViewModel, false, getIntent().getStringExtra("EXTRA_KEY_RECORD_SPORT"), null, 5, null);
    }
}

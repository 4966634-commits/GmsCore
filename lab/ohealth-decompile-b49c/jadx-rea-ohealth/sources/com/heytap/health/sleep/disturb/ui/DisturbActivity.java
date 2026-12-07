package com.heytap.health.sleep.disturb.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$menu;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.databinding.HealthSleepActivityDisturbBinding;
import com.heytap.health.sleep.disturb.ui.DisturbActivity;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.pqc;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/DisturbActivity")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", Constants.JS_ACTION_ON_RESUME, "Lcom/heytap/health/sleep/databinding/HealthSleepActivityDisturbBinding;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/sleep/databinding/HealthSleepActivityDisturbBinding;", "binding", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisturbActivity extends BaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public HealthSleepActivityDisturbBinding binding;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "currentDayTime", "borderStartTime", "borderEndTime", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;JJJ)V", "", "currentItem", "", "fromWeek", "b", "(Landroid/content/Context;JJJIZ)V", "", "CURRENT_DAY_TIME", "Ljava/lang/String;", "BORDER_START_TIME", "BORDER_END_TIME", "FROM_WEEK", "CURRENT_ITEM", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.disturb.ui.DisturbActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, long currentDayTime, long borderStartTime, long borderEndTime) {
            Intrinsics.checkNotNullParameter(context, "context");
            b(context, currentDayTime, borderStartTime, borderEndTime, 0, false);
        }

        public final void b(@NotNull Context context, long currentDayTime, long borderStartTime, long borderEndTime, int currentItem, boolean fromWeek) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DisturbActivity.class);
            intent.putExtra("current_day_time", currentDayTime);
            intent.putExtra("border_start_time", borderStartTime);
            intent.putExtra("border_end_time", borderEndTime);
            intent.putExtra("fromWeek", fromWeek);
            intent.putExtra("currentItem", currentItem);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbActivity$b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Lcom/heytap/health/sleep/disturb/ui/DisturbActivity;Landroidx/fragment/app/FragmentActivity;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends FragmentStateAdapter {
        public final /* synthetic */ DisturbActivity i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull DisturbActivity disturbActivity, FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            this.i = disturbActivity;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            return position == 0 ? new DisturbDayFragment() : new DisturbWeekFragment();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return 2;
        }
    }

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_sleep_usage_duration);
        initToolbar(this, cOUIToolbar, true);
        String[] stringArray = getResources().getStringArray(R$array.health_sleep_array_disturb_tab);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding = this.binding;
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding2 = null;
        if (healthSleepActivityDisturbBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding = null;
        }
        healthSleepActivityDisturbBinding.j.setTabsText(stringArray);
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding3 = this.binding;
        if (healthSleepActivityDisturbBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding3 = null;
        }
        healthSleepActivityDisturbBinding3.k.setOffscreenPageLimit(1);
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding4 = this.binding;
        if (healthSleepActivityDisturbBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding4 = null;
        }
        healthSleepActivityDisturbBinding4.k.setAdapter(new b(this, this));
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding5 = this.binding;
        if (healthSleepActivityDisturbBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding5 = null;
        }
        healthSleepActivityDisturbBinding5.k.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.sleep.disturb.ui.DisturbActivity.initView.1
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
        final int intExtra = getIntent().getIntExtra("currentItem", 0);
        if (intExtra > 0) {
            HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding6 = this.binding;
            if (healthSleepActivityDisturbBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActivityDisturbBinding2 = healthSleepActivityDisturbBinding6;
            }
            healthSleepActivityDisturbBinding2.j.post(new Runnable() { // from class: com.oplus.aiunit.vision.lc6
                @Override // java.lang.Runnable
                public final void run() {
                    DisturbActivity.pa(this.i, intExtra);
                }
            });
        }
    }

    public static final void pa(DisturbActivity disturbActivity, int i) {
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding = disturbActivity.binding;
        if (healthSleepActivityDisturbBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding = null;
        }
        healthSleepActivityDisturbBinding.j.n(i, false);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBindingC = HealthSleepActivityDisturbBinding.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(healthSleepActivityDisturbBindingC, "inflate(...)");
        this.binding = healthSleepActivityDisturbBindingC;
        if (healthSleepActivityDisturbBindingC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBindingC = null;
        }
        setContentView(healthSleepActivityDisturbBindingC.getRoot());
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_base_menu_icon_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.health_base.R$id.description) {
            pqc.a().a("moduleid", 1).a("position1", 1).b();
            DisturbDescriptionActivity.oa(this);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pqc.d().a("moduleid", -1).b();
        hrh hrhVar = hrh.a;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        HealthSleepActivityDisturbBinding healthSleepActivityDisturbBinding = this.binding;
        if (healthSleepActivityDisturbBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActivityDisturbBinding = null;
        }
        hrhVar.c(intent, healthSleepActivityDisturbBinding.k);
    }
}

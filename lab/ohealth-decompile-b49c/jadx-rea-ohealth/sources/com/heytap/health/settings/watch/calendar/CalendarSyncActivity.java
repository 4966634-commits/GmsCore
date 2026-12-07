package com.heytap.health.settings.watch.calendar;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/device/CalendarSyncActivity")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/settings/watch/calendar/CalendarSyncActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CalendarSyncActivity extends BaseActivity {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("CalendarSyncActivity").plus(Dispatchers.getIO()));

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_calendar_sync);
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            f2b.g("CalendarSyncActivity", "mac is null");
            finish();
            return;
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_calendar));
        initToolbar(cOUIToolbar, true);
        Watch watchQ = WearOsHelper.a.q(stringExtra);
        if (watchQ != null) {
            CalendarSyncAdapter calendarSyncAdapter = new CalendarSyncAdapter(this, watchQ.getCalendarSyncModel(), watchQ.getSettingsModel().getWatchSettingsModel());
            COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(R$id.recycler_view);
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            cOUIRecyclerView.setAdapter(calendarSyncAdapter);
            if (BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new CalendarSyncActivity$onCreate$1$2(watchQ, calendarSyncAdapter, null), 3, null) != null) {
                return;
            }
        }
        f2b.g("CalendarSyncActivity", "watch is null");
    }
}

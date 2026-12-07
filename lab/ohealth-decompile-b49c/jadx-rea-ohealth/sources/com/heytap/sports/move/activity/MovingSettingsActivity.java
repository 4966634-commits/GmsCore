package com.heytap.sports.move.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.frag.MovingSettingsFragment;
import com.heytap.sports.move.activity.MovingSettingsActivity;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/move/activity/MovingSettingsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "ra", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "pa", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "sportMode", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MovingSettingsActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public int sportMode = 2;

    public static final void qa(MovingSettingsActivity movingSettingsActivity, View view) {
        movingSettingsActivity.finish();
    }

    private final void ra() {
        Intent intent = getIntent();
        if (intent != null) {
            this.sportMode = intent.getIntExtra("EXTRA_KEY_MOVEMENT_TYPE", 2);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_activity_moving_settings);
        ra();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(pa());
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dhc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovingSettingsActivity.qa(this.i, view);
            }
        });
        initToolbar(this, cOUIToolbar, true);
        getSupportFragmentManager().beginTransaction().add(R$id.moving_setting, new MovingSettingsFragment()).commit();
        f2b.c("MovingSettingsActivity", "onCreate sportMode = " + this.sportMode);
    }

    public final String pa() {
        int i = this.sportMode;
        if (i == 2 || i == 10) {
            String string = getString(R$string.sports_running_setting);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getString(R$string.sports_walk_setting);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}

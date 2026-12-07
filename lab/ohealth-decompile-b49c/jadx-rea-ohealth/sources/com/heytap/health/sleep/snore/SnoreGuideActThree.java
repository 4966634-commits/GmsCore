package com.heytap.health.sleep.snore;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.snore.SnoreGuideActThree;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.wrc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/sleep/snore/SnoreGuideActThree;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "checked", "xa", "(Z)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "j", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "autoCheck", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreGuideActThree extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreGuideActThree";

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public COUISwitch autoCheck;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/sleep/snore/SnoreGuideActThree$a", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements COUISwitch.d {
        public a() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            String str = SnoreGuideActThree.this.TAG;
            COUISwitch cOUISwitch = SnoreGuideActThree.this.autoCheck;
            f2b.c(str, "onStartLoading:" + (cOUISwitch != null ? Boolean.valueOf(cOUISwitch.isChecked()) : null));
            SnoreGuideActThree.this.xa(!(SnoreGuideActThree.this.autoCheck != null ? r0.isChecked() : false));
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        ((COUIButton) findViewById(com.heytap.health.sleep.R$id.btn_finish)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ymj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnoreGuideActThree.va(this.i, view);
            }
        });
        COUISwitch cOUISwitch = (COUISwitch) findViewById(com.heytap.health.sleep.R$id.auto_stop_checked_text);
        this.autoCheck = cOUISwitch;
        if (cOUISwitch != null) {
            cOUISwitch.setLoadingStyle(true);
        }
        ly8.m(new ci3() { // from class: com.oplus.aiunit.vision.zmj
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                SnoreGuideActThree.wa(this.a, ((Boolean) obj).booleanValue());
            }
        });
        COUISwitch cOUISwitch2 = this.autoCheck;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setOnLoadingStateChangedListener(new a());
        }
    }

    public static final void va(SnoreGuideActThree snoreGuideActThree, View view) {
        hnh.m("health_sleep_share_preference").D("snore_guide_status", true);
        hnh.m("health_sleep_share_preference").z("in_sleep_details_count", -1);
        snoreGuideActThree.finish();
    }

    public static final void wa(SnoreGuideActThree snoreGuideActThree, boolean z) {
        f2b.o(snoreGuideActThree.TAG, "isAutoStopSnoringRiskEnable:" + z);
        COUISwitch cOUISwitch = snoreGuideActThree.autoCheck;
        if (cOUISwitch != null) {
            cOUISwitch.setChecked(z);
        }
    }

    public static final void ya(final SnoreGuideActThree snoreGuideActThree, final boolean z, final boolean z2) {
        f2b.c(snoreGuideActThree.TAG, "setAutoStop callback:" + z2 + "/checked:" + z);
        COUISwitch cOUISwitch = snoreGuideActThree.autoCheck;
        if (cOUISwitch != null) {
            cOUISwitch.post(new Runnable() { // from class: com.oplus.aiunit.vision.bnj
                @Override // java.lang.Runnable
                public final void run() {
                    SnoreGuideActThree.za(this.i, z2, z);
                }
            });
        }
    }

    public static final void za(SnoreGuideActThree snoreGuideActThree, boolean z, boolean z2) {
        COUISwitch cOUISwitch = snoreGuideActThree.autoCheck;
        if (cOUISwitch != null) {
            cOUISwitch.H();
        }
        COUISwitch cOUISwitch2 = snoreGuideActThree.autoCheck;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setClickable(true);
        }
        if (z) {
            COUISwitch cOUISwitch3 = snoreGuideActThree.autoCheck;
            if (cOUISwitch3 != null) {
                cOUISwitch3.setChecked(z2);
                return;
            }
            return;
        }
        iin.e(snoreGuideActThree.getString(R$string.lib_base_disconnect_error_tips));
        COUISwitch cOUISwitch4 = snoreGuideActThree.autoCheck;
        if (cOUISwitch4 != null) {
            cOUISwitch4.setChecked(!z2);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_snore_guide_three);
        initView();
    }

    public final void xa(final boolean checked) {
        f2b.c(this.TAG, "setAutoStop:" + checked);
        if (wrc.e()) {
            ly8.e(checked, new ci3() { // from class: com.oplus.aiunit.vision.anj
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    SnoreGuideActThree.ya(this.a, checked, ((Boolean) obj).booleanValue());
                }
            });
            return;
        }
        iin.e(getString(R$string.lib_base_network_error_and_tips));
        COUISwitch cOUISwitch = this.autoCheck;
        if (cOUISwitch != null) {
            cOUISwitch.H();
        }
        COUISwitch cOUISwitch2 = this.autoCheck;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setClickable(true);
        }
        COUISwitch cOUISwitch3 = this.autoCheck;
        if (cOUISwitch3 != null) {
            cOUISwitch3.setChecked(!checked);
        }
    }
}

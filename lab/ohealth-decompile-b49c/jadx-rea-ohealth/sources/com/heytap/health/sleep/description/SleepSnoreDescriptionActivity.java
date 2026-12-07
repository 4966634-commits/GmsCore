package com.heytap.health.sleep.description;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.f09;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/SleepSnoreDescriptionActivity")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/sleep/description/SleepSnoreDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "initView", "oa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvSnoreNormal", "j", "tvSnoreLow", "k", "tvSnoreMedium", CmcdData.STREAM_TYPE_LIVE, "tvSnoreHigh", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepSnoreDescriptionActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public TextView tvSnoreNormal;

    /* renamed from: j, reason: from kotlin metadata */
    public TextView tvSnoreLow;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView tvSnoreMedium;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView tvSnoreHigh;

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_sleep_description_title1));
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById = findViewById(R$id.tv_snore_normal);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvSnoreNormal = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_snore_low);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvSnoreLow = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_snore_medium);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSnoreMedium = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_snore_high);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvSnoreHigh = (TextView) viewFindViewById4;
    }

    private final void oa() {
        TextView textView = this.tvSnoreNormal;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSnoreNormal");
            textView = null;
        }
        String string = getString(R$string.health_sleep_snore_description_desc8);
        int i = R$color.health_base_black;
        int color = getColor(i);
        int i2 = R$color.health_base_black_55alpha;
        textView.setText(f09.c(string, "：", color, getColor(i2)));
        TextView textView3 = this.tvSnoreLow;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSnoreLow");
            textView3 = null;
        }
        textView3.setText(f09.c(getString(R$string.health_sleep_snore_description_desc10), "：", getColor(i), getColor(i2)));
        TextView textView4 = this.tvSnoreMedium;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSnoreMedium");
            textView4 = null;
        }
        textView4.setText(f09.c(getString(R$string.health_sleep_snore_description_desc12), "：", getColor(i), getColor(i2)));
        TextView textView5 = this.tvSnoreHigh;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSnoreHigh");
        } else {
            textView2 = textView5;
        }
        textView2.setText(f09.c(getString(R$string.health_sleep_snore_description_desc14), "：", getColor(i), getColor(i2)));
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
        setContentView(R$layout.health_sleep_act_snore_description);
        initView();
        oa();
    }
}

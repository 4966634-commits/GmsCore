package com.heytap.health.devicelog.history;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/devicelog/history/HistoryDetailActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/devicelog/history/HistoryDetailViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/devicelog/history/HistoryDetailFragment;", "Da", "()Lcom/heytap/health/devicelog/history/HistoryDetailFragment;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HistoryDetailActivity extends BasicStateActivity<HistoryDetailViewModel> {
    public static final int l = BasicStateActivity.k;

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return R$string.device_settings_title_logs_detail;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public HistoryDetailFragment Aa() {
        return new HistoryDetailFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}

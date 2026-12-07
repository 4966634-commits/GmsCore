package com.heytap.health.sunshine.ui.detail;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.sunshine.R$id;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.ui.detail.SunshineStatFragment;
import com.heytap.health.sunshine.util.ChartType;
import com.oplus.aiunit.vision.fxl;
import com.oplus.aiunit.vision.ms9;
import com.oplus.aiunit.vision.svl;
import com.oplus.aiunit.vision.vwl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/SunshineStatFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/oplus/aiunit/vision/ms9;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/sunshine/util/ChartType;", "n", "Lcom/heytap/health/sunshine/util/ChartType;", "chartType", "", "o", "Lkotlin/Lazy;", "m0", "()J", "locationTime", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public class SunshineStatFragment extends BaseFragment implements ms9 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public ChartType chartType = ChartType.WEEK;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hwl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(SunshineStatFragment.n0(this.i));
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChartType.values().length];
            try {
                iArr[ChartType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChartType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChartType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final long n0(SunshineStatFragment sunshineStatFragment) {
        Bundle arguments = sunshineStatFragment.getArguments();
        if (arguments != null) {
            return sunshineStatFragment.L(arguments);
        }
        return 0L;
    }

    @Override // com.oplus.aiunit.vision.ms9
    public long L(@Nullable Bundle bundle) {
        return super.L(bundle);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sunshine_base_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("FRAG_POSITION", 1);
            if (i == 1) {
                this.chartType = ChartType.WEEK;
            } else if (i == 2) {
                this.chartType = ChartType.MONTH;
            } else if (i == 3) {
                this.chartType = ChartType.YEAR;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) g0(R$id.sunshine_base_fragment_view);
            if (constraintLayout != null) {
                int i2 = a.$EnumSwitchMapping$0[this.chartType.ordinal()];
                constraintLayout.addView(i2 != 1 ? i2 != 2 ? i2 != 3 ? new vwl(this, null, m0()).T() : new fxl(this, null, m0()).U() : new svl(this, null, m0()).T() : new vwl(this, null, m0()).T());
            }
        }
    }

    public long m0() {
        return ((Number) this.locationTime.getValue()).longValue();
    }
}

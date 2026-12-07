package com.heytap.health.stress.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.R$string;
import com.oplus.aiunit.vision.c3d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ3\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/stress/view/StressRecentView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewId", "levelId", "min", "max", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIII)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressRecentView extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressRecentView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R$layout.health_stress_recent_view, this);
        a(R$id.tv_health_stress_description_relax, R$string.health_stress_relax, 1, 29);
        a(R$id.tv_health_stress_description_normal, R$string.health_stress_normal_tv, 30, 59);
        a(R$id.tv_health_stress_description_medium, R$string.health_stress_medium, 60, 79);
        a(R$id.tv_health_stress_description_high, R$string.health_stress_high, 80, 100);
    }

    public final void a(@IdRes int viewId, @StringRes int levelId, int min, int max) {
        ((TextView) findViewById(viewId)).setText(getContext().getString(R$string.health_stress_description_level_range, getContext().getString(levelId), c3d.c(min, max)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressRecentView(@NotNull Context context, @NotNull AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        View.inflate(getContext(), R$layout.health_stress_recent_view, this);
        a(R$id.tv_health_stress_description_relax, R$string.health_stress_relax, 1, 29);
        a(R$id.tv_health_stress_description_normal, R$string.health_stress_normal_tv, 30, 59);
        a(R$id.tv_health_stress_description_medium, R$string.health_stress_medium, 60, 79);
        a(R$id.tv_health_stress_description_high, R$string.health_stress_high, 80, 100);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressRecentView(@NotNull Context context, @NotNull AttributeSet attr, int i) {
        super(context, attr, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        View.inflate(getContext(), R$layout.health_stress_recent_view, this);
        a(R$id.tv_health_stress_description_relax, R$string.health_stress_relax, 1, 29);
        a(R$id.tv_health_stress_description_normal, R$string.health_stress_normal_tv, 30, 59);
        a(R$id.tv_health_stress_description_medium, R$string.health_stress_medium, 60, 79);
        a(R$id.tv_health_stress_description_high, R$string.health_stress_high, 80, 100);
    }
}

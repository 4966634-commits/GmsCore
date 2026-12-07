package com.heytap.health.heartrate.ui.card;

import android.content.Context;
import android.util.AttributeSet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.health_base.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.u79;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/heartrate/ui/card/RestingChartCard;", "Lcom/heytap/health/heartrate/ui/card/BaseChartCard;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/u79;", "dataBean", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/u79;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/q49;", "statusBean", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/q49;)Ljava/lang/String;", "", "k", "()[F", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RestingChartCard extends BaseChartCard {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RestingChartCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public List<TimeStampedData> i(@Nullable u79 dataBean) {
        List<TimeStampedData> listD;
        return (dataBean == null || (listD = dataBean.d()) == null) ? CollectionsKt.emptyList() : listD;
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public float[] k() {
        return new float[]{50.0f, 60.0f};
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public String m(@Nullable q49 statusBean) {
        if (statusBean == null || statusBean.m() <= 0 || statusBean.l() <= 0) {
            String string = getContext().getString(R$string.health_base_no_data);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getContext().getString(com.heytap.health.heartrate.R$string.health_heart_rate_frequency, c3d.c(statusBean.m(), statusBean.l()));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RestingChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RestingChartCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RestingChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getMTitleTv().setText(context.getString(com.heytap.health.heartrate.R$string.health_heart_rate_rest_v2));
    }
}

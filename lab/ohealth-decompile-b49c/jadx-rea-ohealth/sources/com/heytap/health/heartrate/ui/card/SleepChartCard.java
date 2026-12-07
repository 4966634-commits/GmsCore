package com.heytap.health.heartrate.ui.card;

import android.content.Context;
import android.util.AttributeSet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.health_base.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.u79;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/heartrate/ui/card/SleepChartCard;", "Lcom/heytap/health/heartrate/ui/card/BaseChartCard;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getTitleStr", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/u79;", "dataBean", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/u79;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/q49;", "statusBean", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/q49;)Ljava/lang/String;", "", "k", "()[F", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepChartCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepChartCard.kt\ncom/heytap/health/heartrate/ui/card/SleepChartCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n774#2:66\n865#2,2:67\n1869#2,2:69\n*S KotlinDebug\n*F\n+ 1 SleepChartCard.kt\ncom/heytap/health/heartrate/ui/card/SleepChartCard\n*L\n39#1:66\n39#1:67,2\n45#1:69,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SleepChartCard extends BaseChartCard {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepChartCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getTitleStr() {
        List<TimeStampedData> listEmptyList;
        u79 mBean = getMBean();
        if (mBean == null || (listEmptyList = mBean.e()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            ArrayList<TimeStampedData> arrayList = new ArrayList();
            for (Object obj : listEmptyList) {
                TimeStampedData timeStampedData = (TimeStampedData) obj;
                long mAfterStartTimestamp = getMAfterStartTimestamp();
                long mAfterEndTimestamp = getMAfterEndTimestamp();
                long timestamp = timeStampedData.getTimestamp();
                if (mAfterStartTimestamp <= timestamp && timestamp <= mAfterEndTimestamp && timeStampedData.getY() > 0.0f) {
                    arrayList.add(obj);
                }
            }
            int i = 0;
            float y = 0.0f;
            for (TimeStampedData timeStampedData2 : arrayList) {
                y += timeStampedData2.getY();
                if (timeStampedData2.getY() > 0.0f) {
                    i++;
                }
            }
            if (y <= 0.0f || i <= 0) {
                String string = getContext().getString(R$string.health_base_no_data);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            int i2 = (int) (y / i);
            if (i2 > 0) {
                String string2 = getContext().getString(com.heytap.health.heartrate.R$string.health_heart_rate_frequency, c3d.h(i2));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        }
        String string3 = getContext().getString(R$string.health_base_no_data);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public List<TimeStampedData> i(@Nullable u79 dataBean) {
        List<TimeStampedData> listE;
        getMStatusTv().setText(getTitleStr());
        return (dataBean == null || (listE = dataBean.e()) == null) ? CollectionsKt.emptyList() : listE;
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public float[] k() {
        return new float[]{50.0f, 60.0f};
    }

    @Override // com.heytap.health.heartrate.ui.card.BaseChartCard
    @NotNull
    public String m(@Nullable q49 statusBean) {
        return getTitleStr();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SleepChartCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepChartCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getMTitleTv().setText(context.getString(com.heytap.health.heartrate.R$string.health_heart_rate_desc_5));
    }
}

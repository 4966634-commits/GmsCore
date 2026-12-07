package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.record.details.RecordDetailsChartActivity;
import com.heytap.sports.record.details.cards.HeartRateCard;
import com.heytap.sports.record.details.cards.PaceCard;
import com.heytap.sports.record.details.cards.PaceSwimCard;
import com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/i2l;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class i2l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00042\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/i2l$a;", "", "<init>", "()V", "", "deviceCategory", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/Integer;", "clientId", "chartType", "", "Lcom/heytap/health/base/view/recyclercard/a;", "cardList", "", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsRecordUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsRecordUtils.kt\ncom/heytap/sports/record/util/SportsRecordUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1869#2,2:119\n1#3:121\n*S KotlinDebug\n*F\n+ 1 SportsRecordUtils.kt\ncom/heytap/sports/record/util/SportsRecordUtils$Companion\n*L\n72#1:119,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.i2l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Integer a(@Nullable String deviceCategory, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (deviceCategory == null) {
                return null;
            }
            if (o56.a(deviceCategory)) {
                return Integer.valueOf(ml0.o(context) ? com.heytap.sports.R$drawable.sports_record_icon_watch_rx_night : com.heytap.sports.R$drawable.sports_record_icon_watch_rx);
            }
            if (o56.c(deviceCategory)) {
                return Integer.valueOf(ml0.o(context) ? com.heytap.sports.R$drawable.sports_record_icon_watch_night : com.heytap.sports.R$drawable.sports_record_icon_watch);
            }
            if (o56.b(deviceCategory)) {
                return Integer.valueOf(ml0.o(context) ? com.heytap.sports.R$drawable.sports_record_icon_band_night : com.heytap.sports.R$drawable.sports_record_icon_band);
            }
            return null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(@NotNull Context context, @Nullable String clientId, @NotNull String chartType, @NotNull List<? extends com.heytap.health.base.view.recyclercard.a> cardList) {
            Integer num;
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(chartType, "chartType");
            Intrinsics.checkNotNullParameter(cardList, "cardList");
            ArrayList<String> arrayList = new ArrayList<>();
            for (com.heytap.health.base.view.recyclercard.a aVar : cardList) {
                if (aVar instanceof HeartRateCard) {
                    arrayList.add(RecordCombinedLineChart.KEY_HEART_RATE);
                } else if (aVar instanceof PaceCard) {
                    arrayList.add(RecordCombinedLineChart.KEY_PACE);
                } else if (aVar instanceof PaceSwimCard) {
                    arrayList.add(RecordCombinedLineChart.KEY_100M_PACE);
                } else if (aVar instanceof com.heytap.sports.record.details.cards.c) {
                    arrayList.add("elevation");
                } else if (aVar instanceof com.heytap.sports.record.details.cards.f0) {
                    arrayList.add(RecordCombinedLineChart.KEY_STEP_CADENCE);
                } else if (aVar instanceof com.heytap.sports.record.details.cards.g0) {
                    arrayList.add(RecordCombinedLineChart.KEY_STRIDE);
                } else if (aVar instanceof com.heytap.sports.record.details.cards.y) {
                    arrayList.add(RecordCombinedLineChart.KEY_REAL_TIME_SPEED);
                } else if (aVar instanceof com.heytap.sports.record.details.cards.a0) {
                    arrayList.add(RecordCombinedLineChart.KEY_SPEED);
                } else if (aVar instanceof StrokeSpeedDetails2Card) {
                    arrayList.add(RecordCombinedLineChart.KEY_STROKE_FREQ);
                }
            }
            switch (chartType.hashCode()) {
                case -891986215:
                    if (chartType.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                        num = 14;
                        break;
                    } else {
                        num = null;
                        break;
                    }
                case -70023844:
                    if (chartType.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                        num = 13;
                        break;
                    }
                    break;
                case -4379043:
                    if (chartType.equals("elevation")) {
                        num = 15;
                        break;
                    }
                    break;
                case 3432979:
                    if (chartType.equals(RecordCombinedLineChart.KEY_PACE)) {
                        num = 10;
                        break;
                    }
                    break;
                case 109641799:
                    if (!chartType.equals(RecordCombinedLineChart.KEY_SPEED)) {
                    }
                    break;
                case 200416838:
                    if (chartType.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                        num = 12;
                        break;
                    }
                    break;
                case 1130304918:
                    if (!chartType.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                    }
                    break;
            }
            if (num != null) {
                pqc.a().a("moduleid", num).a("position1", 3).b();
            }
            Intent intent2 = new Intent(context, (Class<?>) RecordDetailsChartActivity.class);
            if (clientId != null) {
                intent2.putExtra("EXTRA_KEY_RECORD_SPORT", clientId);
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (intent = activity.getIntent()) != null) {
                intent2.putExtra("EXTRA_KEY_RECORD_IS_NEW", intent.getBooleanExtra("EXTRA_KEY_RECORD_IS_NEW", false));
                OneTimeSport oneTimeSport = (OneTimeSport) intent.getParcelableExtra("new_default_record");
                if (oneTimeSport != null) {
                    intent2.putExtra("new_default_record", oneTimeSport);
                }
            }
            intent2.putExtra("chart_type", chartType);
            intent2.putStringArrayListExtra("chart_type_list", arrayList);
            context.startActivity(intent2);
        }

        public Companion() {
        }
    }
}

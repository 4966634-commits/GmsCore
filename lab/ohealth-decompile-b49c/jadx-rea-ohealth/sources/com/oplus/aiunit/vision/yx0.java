package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/yx0;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "", "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "Q", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvgContactToEarthCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvgContactToEarthCard.kt\ncom/heytap/sports/home/card/sporthighordercard/AvgContactToEarthCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* loaded from: classes7.dex */
public final class yx0 extends jdk {
    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_avg_stance);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        O(string);
        return zpk.INSTANCE.a(u(), context);
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        return Q();
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean D() {
        return !getStatCardBean().b().isEmpty();
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean E() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        pqc.a().a("moduleid", 5).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mutableMapOf(TuplesKt.to("type", "running_posture_touchdown_time")));
    }

    public final float[] Q() {
        int iY = y(getStatCardBean());
        int iZ = z(getStatCardBean());
        int i = iY / 10;
        if (i != 0) {
            iY = (i + 1) * 10;
        }
        if (iZ < 10) {
            iZ = 0;
        } else if (iZ % 10 != 0) {
            iZ = (iZ / 10) * 10;
        }
        if (iY == iZ) {
            int i2 = iY + 10;
            return new float[]{iZ < 10 ? 0 : iZ - 10, ((i2 - r7) / 2) + r7, i2};
        }
        int i3 = iZ - 10;
        int i4 = iY + 10;
        if (i3 < 0) {
            i3 = 0;
        }
        return new float[]{i3, ((i4 - i3) / 2) + i3, i4};
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(com.heytap.sports.R$color.sports_FFCC24);
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600013;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public List<TimeStampedData> v() {
        return s(getStatCardBean());
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String w(@NotNull Context context, @NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        String strE = d3d.e(new BigDecimal(String.valueOf(entry.getY())).setScale(0, RoundingMode.DOWN).intValue());
        Intrinsics.checkNotNullExpressionValue(strE, "formatInteger(...)");
        return strE;
    }
}

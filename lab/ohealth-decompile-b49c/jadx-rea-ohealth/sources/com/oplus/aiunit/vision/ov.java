package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/ov;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "J", "", "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAerobicTrainCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerobicTrainCard.kt\ncom/heytap/sports/home/card/sporthighordercard/AerobicTrainCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
/* loaded from: classes7.dex */
public final class ov extends jdk {
    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zpk.INSTANCE.a(u(), context);
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        return new float[]{0.0f, 3.0f, 6.0f};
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
    public int J() {
        return com.heytap.sports.R$layout.sports_activity_record_details_aerobic_effect_card_instruction;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewF = F(context);
        if (viewF != null) {
            pqc.a().a("moduleid", 1).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
            heh.b().g(new meh("INSTRUCTION_VIEW", viewF));
            u1.c().a("/sports/RecordDetailInstructionActivity").navigation();
        }
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(com.heytap.sports.R$color.sports_color_FF2FB151);
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600010;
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
        String strB = d3d.b(new BigDecimal(String.valueOf(entry.getY())).setScale(1, RoundingMode.DOWN).doubleValue(), 1);
        Intrinsics.checkNotNullExpressionValue(strB, "formatDecimal(...)");
        return strB;
    }
}

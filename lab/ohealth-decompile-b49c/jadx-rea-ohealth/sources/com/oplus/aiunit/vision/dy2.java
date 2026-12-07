package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/dy2;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "J", "Landroid/view/View;", UserInfo.SEX_FEMALE, "(Landroid/content/Context;)Landroid/view/View;", "", "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "", "[I", "levelStringId", "levelExplainStringId", "Ljava/util/List;", "maleLimitStrArr", "femaleLimitStrArr", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiopulmonaryCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiopulmonaryCard.kt\ncom/heytap/sports/home/card/sporthighordercard/CardiopulmonaryCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes7.dex */
public final class dy2 extends jdk {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final int[] levelStringId = {com.heytap.sports.R$string.operation_physique_evaluation_level_to_be_improved, com.heytap.sports.R$string.operation_physique_evaluation_level_range, com.heytap.sports.R$string.operation_physique_evaluation_level_medium, com.heytap.sports.R$string.operation_physique_evaluation_level_good, com.heytap.sports.R$string.operation_physique_evaluation_level_excellent, com.heytap.sports.R$string.operation_physique_evaluation_level_professional};

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final int[] levelExplainStringId = {com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_bad, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_range, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_medium, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_good, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_excellent, com.heytap.sports.R$string.operation_physique_cardiovascular_fitness_interpretation_professional};

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final List<String> maleLimitStrArr = CollectionsKt.listOf((Object[]) new String[]{"57.1-66,54.3-64,52.4-62,49.3-59,45.6-55", "49.7-57,48.2-54.2,46.5-52.3,43.1-49.2,39.7-45.5", "43.8-49.6,42.8-48.1,40.5-46.4,37.6-43,34.4-39.6", "38.1-43.7,36.8-42.7,34.9-40.4,32.1-37.5,28.8-34.3", "31.8-38,31.2-36.7,29.4-34.8,26.9-32,23.6-28.7", "22-31.7,21-31.1,20-29.3,19-26.8,17-23.5"});

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<String> femaleLimitStrArr = CollectionsKt.listOf((Object[]) new String[]{"46.9-59,45.4-57,42.6-55,39.7-52,35.7-48", "41.6-46.8,39.8-45.3,38-42.5,34.7-39.6,31.8-35.6", "37.2-41.5,35.3-39.7,33.9-37.9,31-34.6,28.4-31.7", "32.4-37.1,31-35.2,29.5-33.8,26.9-30.9,24.7-28.3", "27.7-32.3,26-30.9,25.2-29.4,23.1-26.8,21.9-24.6", "22-27.6,19-25.9,18-25.1,17-23,14-21.8"});

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zpk.INSTANCE.a(u(), context);
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        return new float[]{10.0f, 40.0f, 70.0f};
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
    @Nullable
    public View F(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewF = super.F(context);
        if (viewF == null) {
            return null;
        }
        cy2.h(cy2.a, viewF, false, 2, null);
        return viewF;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int J() {
        return cy2.a.n();
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewF = F(context);
        if (viewF != null) {
            pqc.a().a("moduleid", 2).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
            heh.b().g(new meh("INSTRUCTION_VIEW", viewF));
            u1.c().a("/sports/RecordDetailInstructionActivity").navigation();
        }
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(com.heytap.sports.R$color.sports_FF29CD68);
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600011;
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

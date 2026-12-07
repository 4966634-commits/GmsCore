package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.oplus.aiunit.vision.odc;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 %2\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R>\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u001bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c`\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/qb1;", "Lcom/oplus/aiunit/vision/km2;", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "<init>", "(Ljava/util/List;)V", "", "j", "Ljava/time/LocalDate;", "g", "()Ljava/time/LocalDate;", "", "position", "f", "(I)Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "getCycleList", "()Ljava/util/List;", "setCycleList", "Lcom/oplus/aiunit/vision/odc;", "b", "Lcom/oplus/aiunit/vision/odc;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/odc;", "monthDataTransfer", "Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/odc$a;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/HashMap;", "k", "(Ljava/util/HashMap;)V", "monthDataList", "d", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseMenstrualMonthAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMenstrualMonthAdapter.kt\ncom/heytap/health/menstrual_period/adapter/BaseMenstrualMonthAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1#2:73\n382#3,7:74\n1869#4,2:81\n*S KotlinDebug\n*F\n+ 1 BaseMenstrualMonthAdapter.kt\ncom/heytap/health/menstrual_period/adapter/BaseMenstrualMonthAdapter\n*L\n57#1:74,7\n64#1:81,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class qb1 implements km2 {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<Cycle> cycleList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final odc monthDataTransfer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public HashMap<LocalDate, odc.CycleMonthData> monthDataList;

    public qb1(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        this.cycleList = cycleList;
        this.monthDataTransfer = new odc();
        this.monthDataList = new HashMap<>();
        j(this.cycleList);
    }

    @NotNull
    public final LocalDate f(int position) {
        LocalDate localDatePlusMonths = g().plusMonths(position);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        return localDatePlusMonths;
    }

    @NotNull
    public LocalDate g() {
        LocalDate localDateA = CycleDataHandler.INSTANCE.a();
        Intrinsics.checkNotNullExpressionValue(localDateA, "<get-EARLIEST_DAY>(...)");
        return localDateA;
    }

    @NotNull
    public HashMap<LocalDate, odc.CycleMonthData> h() {
        return this.monthDataList;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public odc getMonthDataTransfer() {
        return this.monthDataTransfer;
    }

    public void j(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        this.cycleList = cycleList;
        k(getMonthDataTransfer().g(cycleList));
        bk4.INSTANCE.b("BaseMenstrualMonthAdapter", "refreshMonthData " + h());
    }

    public void k(@NotNull HashMap<LocalDate, odc.CycleMonthData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.monthDataList = map;
    }
}

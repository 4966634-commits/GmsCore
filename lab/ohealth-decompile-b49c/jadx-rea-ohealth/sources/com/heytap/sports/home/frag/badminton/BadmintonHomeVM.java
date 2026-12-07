package com.heytap.sports.home.frag.badminton;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.te9;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R)\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R)\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u001a8\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 R#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u001a8\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 ¨\u0006."}, d2 = {"Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "time", "Ljava/time/LocalDate;", "u", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "v", "(J)Ljava/time/LocalDateTime;", "r", "(J)J", "date", "w", "(Ljava/time/LocalDate;)J", "", "C", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeRepo;", "j", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeRepo;", "repository", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "k", "Landroidx/lifecycle/MutableLiveData;", "y", "()Landroidx/lifecycle/MutableLiveData;", "totalStat", CmcdData.STREAM_TYPE_LIVE, "x", "totalMonthStat", "Lcom/oplus/aiunit/vision/n1l;", CmcdData.OBJECT_TYPE_MANIFEST, "t", "latestRecord", "", "Lcom/oplus/aiunit/vision/te9$b;", "n", CmcdData.STREAMING_FORMAT_SS, "latestAdvanceData", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BadmintonHomeVM extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final BadmintonHomeRepo repository = new BadmintonHomeRepo();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalStat = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthStat = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> latestRecord = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<te9.Data>> latestAdvanceData = new MutableLiveData<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final long r(long time) {
        LocalDate localDateWith = u(time).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return w(localDateWith);
    }

    private final LocalDate u(long time) {
        LocalDate localDate = v(time).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    private final LocalDateTime v(long time) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    private final long w(LocalDate date) {
        return RangesKt.coerceAtLeast(date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0L);
    }

    public final void A() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BadmintonHomeVM$queryLatestRecord$1(this, null), 3, null);
    }

    public final void B() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BadmintonHomeVM$queryMonthTotalStat$1(this, null), 3, null);
    }

    public final void C() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BadmintonHomeVM$queryTotalStat$1(this, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<List<te9.Data>> s() {
        return this.latestAdvanceData;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> t() {
        return this.latestRecord;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> x() {
        return this.totalMonthStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> y() {
        return this.totalStat;
    }

    public final void z() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BadmintonHomeVM$queryLatestAdvanceRecord$1(this, null), 3, null);
    }
}

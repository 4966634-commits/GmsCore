package com.heytap.sports.record.stat.vm;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJK\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000424\u0010\u0012\u001a0\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fRU\u0010&\u001a<\u0012\u0004\u0012\u00020\u0004\u00122\u00120\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "key", "Ljava/time/LocalDate;", "date", "", "r", "(Ljava/lang/String;Ljava/time/LocalDate;)V", "dateKey", "Lkotlin/Function4;", "", "", "Lkotlin/coroutines/Continuation;", "", "", "dataLoad", TtmlNode.TAG_P, "(Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "sportType", "startTime", "endTime", "v", "(Ljava/lang/String;IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;", "j", "Lcom/heytap/health/base/livedata/OLiveData;", "u", "()Lcom/heytap/health/base/livedata/OLiveData;", "dateClickData", "", "k", "Lkotlin/Lazy;", "t", "()Ljava/util/Map;", "dataLoadForDateMap", CmcdData.STREAM_TYPE_LIVE, "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CalendarPanelViewModel extends BaseViewModel {
    public static final int m = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<DateSelectedData> dateClickData = new OLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataLoadForDateMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zm2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalendarPanelViewModel.s();
        }
    });

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;", "", "", "key", "Ljava/time/LocalDate;", "date", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.stat.vm.CalendarPanelViewModel$b, reason: from toString */
    public static final /* data */ class DateSelectedData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate date;

        public DateSelectedData(@NotNull String key, @NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(date, "date");
            this.key = key;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateSelectedData)) {
                return false;
            }
            DateSelectedData dateSelectedData = (DateSelectedData) other;
            return Intrinsics.areEqual(this.key, dateSelectedData.key) && Intrinsics.areEqual(this.date, dateSelectedData.date);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateSelectedData(key=" + this.key + ", date=" + this.date + ")";
        }
    }

    public static final Map s() {
        return new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(@NotNull String dateKey, @NotNull Function4<? super Integer, ? super Long, ? super Long, ? super Continuation<? super Set<LocalDate>>, ? extends Object> dataLoad) {
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        Intrinsics.checkNotNullParameter(dataLoad, "dataLoad");
        t().put(dateKey, dataLoad);
    }

    public final void r(@NotNull String key, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(date, "date");
        this.dateClickData.postValue(new DateSelectedData(key, date));
    }

    public final Map<String, Function4<Integer, Long, Long, Continuation<? super Set<LocalDate>>, Object>> t() {
        return (Map) this.dataLoadForDateMap.getValue();
    }

    @NotNull
    public final OLiveData<DateSelectedData> u() {
        return this.dateClickData;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(@NotNull String str, int i, long j, long j2, @NotNull Continuation<? super Set<LocalDate>> continuation) {
        CalendarPanelViewModel$loadDataForDate$1 calendarPanelViewModel$loadDataForDate$1;
        if (continuation instanceof CalendarPanelViewModel$loadDataForDate$1) {
            calendarPanelViewModel$loadDataForDate$1 = (CalendarPanelViewModel$loadDataForDate$1) continuation;
            int i2 = calendarPanelViewModel$loadDataForDate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                calendarPanelViewModel$loadDataForDate$1.label = i2 - Integer.MIN_VALUE;
            } else {
                calendarPanelViewModel$loadDataForDate$1 = new CalendarPanelViewModel$loadDataForDate$1(this, continuation);
            }
        }
        Object objInvoke = calendarPanelViewModel$loadDataForDate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = calendarPanelViewModel$loadDataForDate$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function4<Integer, Long, Long, Continuation<? super Set<LocalDate>>, Object> function4 = t().get(str);
            f2b.o("CalendarPanelViewModel", "loadDataForDate() " + str + ":" + function4);
            if (function4 != null) {
                Integer numBoxInt = Boxing.boxInt(i);
                Long lBoxLong = Boxing.boxLong(j);
                Long lBoxLong2 = Boxing.boxLong(j2);
                calendarPanelViewModel$loadDataForDate$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                calendarPanelViewModel$loadDataForDate$1.L$1 = SpillingKt.nullOutSpilledVariable(function4);
                calendarPanelViewModel$loadDataForDate$1.I$0 = i;
                calendarPanelViewModel$loadDataForDate$1.J$0 = j;
                calendarPanelViewModel$loadDataForDate$1.J$1 = j2;
                calendarPanelViewModel$loadDataForDate$1.label = 1;
                objInvoke = function4.invoke(numBoxInt, lBoxLong, lBoxLong2, calendarPanelViewModel$loadDataForDate$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return SetsKt.emptySet();
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        Set set = (Set) objInvoke;
        if (set != null) {
            return set;
        }
        return SetsKt.emptySet();
    }
}

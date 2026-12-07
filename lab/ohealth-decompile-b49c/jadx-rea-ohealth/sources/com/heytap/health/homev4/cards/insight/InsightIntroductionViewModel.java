package com.heytap.health.homev4.cards.insight;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.insight.InsightIntroductionViewModel;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002040(8\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,¨\u00068"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "startTime", "endTime", "", CmcdData.STREAMING_FORMAT_SS, "(JJ)V", "Ljava/time/LocalDate;", "startDate", "endDate", "t", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", ExifInterface.GPS_DIRECTION_TRUE, "", "dataList", "Lkotlin/Function1;", "getDateFromData", "", "r", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)I", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "z", "()Ljava/lang/String;", "TAG", "j", "getSsoid", "setSsoid", "(Ljava/lang/String;)V", "ssoid", "Lcom/heytap/health/homev4/cards/insight/InsightIntroductionRepository;", "k", "Lkotlin/Lazy;", "w", "()Lcom/heytap/health/homev4/cards/insight/InsightIntroductionRepository;", "repository", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "x", "()Landroidx/lifecycle/MutableLiveData;", "setSleepLawDataObservable", "(Landroidx/lifecycle/MutableLiveData;)V", "sleepLawDataObservable", CmcdData.OBJECT_TYPE_MANIFEST, "y", "setSportDataObservable", "sportDataObservable", "", "n", "v", "privacyState", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightIntroductionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightIntroductionViewModel.kt\ncom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1563#2:81\n1634#2,3:82\n1068#2:85\n*S KotlinDebug\n*F\n+ 1 InsightIntroductionViewModel.kt\ncom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel\n*L\n52#1:81\n52#1:82,3\n52#1:85\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightIntroductionViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "InsightIntroductionViewModel";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<Integer> sleepLawDataObservable;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<Integer> sportDataObservable;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> privacyState;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 InsightIntroductionViewModel.kt\ncom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel\n*L\n1#1,328:1\n52#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((LocalDate) t2, (LocalDate) t);
        }
    }

    public InsightIntroductionViewModel() {
        String strT = hnh.l().t("user_ssoid");
        Intrinsics.checkNotNullExpressionValue(strT, "getString(...)");
        this.ssoid = strT;
        this.repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.saa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightIntroductionViewModel.A(this.i);
            }
        });
        this.sleepLawDataObservable = new MutableLiveData<>();
        this.sportDataObservable = new MutableLiveData<>();
        this.privacyState = new MutableLiveData<>();
    }

    public static final InsightIntroductionRepository A(InsightIntroductionViewModel insightIntroductionViewModel) {
        return new InsightIntroductionRepository(insightIntroductionViewModel.ssoid);
    }

    public static /* synthetic */ void u(InsightIntroductionViewModel insightIntroductionViewModel, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = LocalDate.now().minusWeeks(2L);
            Intrinsics.checkNotNullExpressionValue(localDate, "minusWeeks(...)");
        }
        if ((i & 2) != 0) {
            localDate2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate2, "now(...)");
        }
        insightIntroductionViewModel.t(localDate, localDate2);
    }

    public final <T> int r(List<? extends T> dataList, Function1<? super T, LocalDate> getDateFromData) {
        List<? extends T> list = dataList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getDateFromData.invoke(it.next()));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new a());
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(listSortedWith.get(i), LocalDate.now().minusDays(i))) {
                return i;
            }
        }
        return listSortedWith.size();
    }

    @SuppressLint({"CheckResult"})
    public final void s(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InsightIntroductionViewModel$fetchSleepLawData$1(this, z45.m(startTime), endTime, null), 3, null);
    }

    public final void t(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InsightIntroductionViewModel$fetchStatData$1(this, startDate, endDate, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> v() {
        return this.privacyState;
    }

    public final InsightIntroductionRepository w() {
        return (InsightIntroductionRepository) this.repository.getValue();
    }

    @NotNull
    public final MutableLiveData<Integer> x() {
        return this.sleepLawDataObservable;
    }

    @NotNull
    public final MutableLiveData<Integer> y() {
        return this.sportDataObservable;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }
}

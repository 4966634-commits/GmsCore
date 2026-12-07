package com.heytap.sports.fatmax;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.FatMaxTrendPageData;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\b0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00106\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u000103030)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010+R\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002030-8\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00101¨\u0006<"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "y", ExifInterface.LONGITUDE_EAST, Constants.JS_VIP_NEXT_BTN_PRESS, "Ljava/time/LocalDate;", "date", UserInfo.SEX_FEMALE, "(Ljava/time/LocalDate;)V", "C", "anchor", "D", "w", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "aligned", "x", "Lcom/heytap/sports/fatmax/FatMaxRepository;", "j", "Lcom/heytap/sports/fatmax/FatMaxRepository;", "repository", "Lkotlinx/coroutines/Job;", "k", "Lkotlinx/coroutines/Job;", "loadJob", CmcdData.STREAM_TYPE_LIVE, "initJob", "Ljava/util/concurrent/atomic/AtomicBoolean;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInitializedAnchor", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "n", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "G", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;)V", "page", "Landroidx/lifecycle/MutableLiveData;", "o", "Landroidx/lifecycle/MutableLiveData;", "_anchorDate", "Landroidx/lifecycle/LiveData;", TtmlNode.TAG_P, "Landroidx/lifecycle/LiveData;", "z", "()Landroidx/lifecycle/LiveData;", "anchorDate", "Lcom/oplus/aiunit/vision/ii7;", "kotlin.jvm.PlatformType", "q", "_pageData", "r", "B", "pageData", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FatMaxTrendViewModel extends BaseViewModel {
    public static final int t = 8;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Job loadJob;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Job initJob;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<LocalDate> _anchorDate;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final LiveData<LocalDate> anchorDate;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<FatMaxTrendPageData> _pageData;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final LiveData<FatMaxTrendPageData> pageData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final FatMaxRepository repository = new FatMaxRepository();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean hasInitializedAnchor = new AtomicBoolean(false);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public FatMaxTrendPage page = FatMaxTrendPage.DAY;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FatMaxTrendPage.values().length];
            try {
                iArr[FatMaxTrendPage.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FatMaxTrendPage.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FatMaxTrendPage.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FatMaxTrendPage.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FatMaxTrendViewModel() {
        MutableLiveData<LocalDate> mutableLiveData = new MutableLiveData<>();
        this._anchorDate = mutableLiveData;
        this.anchorDate = mutableLiveData;
        MutableLiveData<FatMaxTrendPageData> mutableLiveData2 = new MutableLiveData<>(new FatMaxTrendPageData(null, null, null, 7, null));
        this._pageData = mutableLiveData2;
        this.pageData = mutableLiveData2;
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final FatMaxTrendPage getPage() {
        return this.page;
    }

    @NotNull
    public final LiveData<FatMaxTrendPageData> B() {
        return this.pageData;
    }

    public final void C() {
        LocalDate value = this._anchorDate.getValue();
        if (value == null) {
            return;
        }
        D(value);
    }

    public final void D(LocalDate anchor) {
        Job job = this.loadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("FatMaxTrend"), null, new FatMaxTrendViewModel$loadDataForAnchor$1(this, anchor, null), 2, null);
    }

    public final void E() {
        LocalDate localDateMinusDays;
        LocalDate value = this._anchorDate.getValue();
        if (value == null) {
            return;
        }
        int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
        if (i == 1) {
            localDateMinusDays = value.minusDays(1L);
        } else if (i == 2) {
            localDateMinusDays = z45.k(value).minusWeeks(1L);
        } else if (i == 3) {
            localDateMinusDays = YearMonth.from(value).minusMonths(1L).atDay(1);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            localDateMinusDays = LocalDate.of(value.getYear() - 1, 1, 1);
        }
        Intrinsics.checkNotNull(localDateMinusDays);
        F(localDateMinusDays);
    }

    public final void F(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateX = x(w(date));
        this.hasInitializedAnchor.set(true);
        if (Intrinsics.areEqual(this._anchorDate.getValue(), localDateX)) {
            return;
        }
        this._anchorDate.setValue(localDateX);
        C();
    }

    public final void G(@NotNull FatMaxTrendPage fatMaxTrendPage) {
        Intrinsics.checkNotNullParameter(fatMaxTrendPage, "<set-?>");
        this.page = fatMaxTrendPage;
    }

    public final void next() {
        LocalDate localDatePlusDays;
        LocalDate value = this._anchorDate.getValue();
        if (value == null) {
            return;
        }
        int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
        if (i == 1) {
            localDatePlusDays = value.plusDays(1L);
        } else if (i == 2) {
            localDatePlusDays = z45.k(value).plusWeeks(1L);
        } else if (i == 3) {
            localDatePlusDays = YearMonth.from(value).plusMonths(1L).atDay(1);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            localDatePlusDays = LocalDate.of(value.getYear() + 1, 1, 1);
        }
        Intrinsics.checkNotNull(localDatePlusDays);
        F(localDatePlusDays);
    }

    public final LocalDate w(LocalDate date) {
        int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
        if (i == 1) {
            return date;
        }
        if (i == 2) {
            LocalDate localDateK = z45.k(date);
            Intrinsics.checkNotNullExpressionValue(localDateK, "mondayOfWeek(...)");
            return localDateK;
        }
        if (i == 3) {
            LocalDate localDateWithDayOfMonth = date.withDayOfMonth(1);
            Intrinsics.checkNotNullExpressionValue(localDateWithDayOfMonth, "withDayOfMonth(...)");
            return localDateWithDayOfMonth;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        LocalDate localDateOf = LocalDate.of(date.getYear(), 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        return localDateOf;
    }

    public final LocalDate x(LocalDate aligned) {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateW = w(localDateNow);
        return aligned.isAfter(localDateW) ? localDateW : aligned;
    }

    public final void y() {
        if (this.hasInitializedAnchor.get()) {
            return;
        }
        Job job = this.initJob;
        if (job == null || !job.isActive()) {
            this.initJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("FatMaxTrend"), null, new FatMaxTrendViewModel$ensureInitialized$1(this, null), 2, null);
        }
    }

    @NotNull
    public final LiveData<LocalDate> z() {
        return this.anchorDate;
    }
}

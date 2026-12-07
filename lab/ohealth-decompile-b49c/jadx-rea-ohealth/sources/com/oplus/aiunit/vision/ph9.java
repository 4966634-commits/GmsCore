package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0015\u0010\u0014J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001b\u0010*\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010/\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00102\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u0011\u00104\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b3\u0010.¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/ph9;", "Lcom/oplus/aiunit/vision/r51;", "Lcom/oplus/aiunit/vision/srg;", "monthDateRange", "weekDateRange", "", "Lcom/oplus/aiunit/vision/q49;", "last2MonthDataList", "<init>", "(Lcom/oplus/aiunit/vision/srg;Lcom/oplus/aiunit/vision/srg;Ljava/util/List;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/CharSequence;", "Landroid/graphics/drawable/Drawable;", "n", "()Landroid/graphics/drawable/Drawable;", CmcdData.STREAM_TYPE_LIVE, "statList", "", "j", "(Ljava/util/List;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "", "v", "(J)Z", "dateRange", "statusBeanList", "Lcom/oplus/aiunit/vision/qh9;", "r", "(Lcom/oplus/aiunit/vision/srg;Ljava/util/List;)Lcom/oplus/aiunit/vision/qh9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/srg;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/srg;", "b", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/r9a;", "c", "Lkotlin/Lazy;", "o", "()Lcom/oplus/aiunit/vision/r9a;", "insightWord", "d", "Lcom/oplus/aiunit/vision/qh9;", "q", "()Lcom/oplus/aiunit/vision/qh9;", "monthRangeStat", "e", "t", "weekRangeStat", "k", "contentRangeStat", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrContentLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrContentLogic.kt\ncom/heytap/health/insight/singledimen/heartrate/HrContentLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n774#2:119\n865#2,2:120\n774#2:122\n865#2,2:123\n*S KotlinDebug\n*F\n+ 1 HrContentLogic.kt\ncom/heytap/health/insight/singledimen/heartrate/HrContentLogic\n*L\n78#1:119\n78#1:120,2\n85#1:122\n85#1:123,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class ph9 implements r51 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RelativeDateRange monthDateRange;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RelativeDateRange weekDateRange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightWord;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HrDateRangeStat monthRangeStat;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HrDateRangeStat weekRangeStat;

    public ph9(@NotNull RelativeDateRange monthDateRange, @NotNull RelativeDateRange weekDateRange, @NotNull List<? extends q49> last2MonthDataList) {
        Intrinsics.checkNotNullParameter(monthDateRange, "monthDateRange");
        Intrinsics.checkNotNullParameter(weekDateRange, "weekDateRange");
        Intrinsics.checkNotNullParameter(last2MonthDataList, "last2MonthDataList");
        this.monthDateRange = monthDateRange;
        this.weekDateRange = weekDateRange;
        this.insightWord = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oh9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ph9.u();
            }
        });
        this.monthRangeStat = r(monthDateRange, last2MonthDataList);
        this.weekRangeStat = r(weekDateRange, last2MonthDataList);
    }

    public static final r9a u() {
        return new r9a();
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    public p88 e() {
        return super.e();
    }

    public abstract int i(@NotNull List<? extends q49> statList);

    public abstract int j(@NotNull List<? extends q49> statList);

    @NotNull
    public final HrDateRangeStat k() {
        return a() ? this.monthRangeStat : this.weekRangeStat;
    }

    @Nullable
    public final Drawable l() {
        Context contextA = jf8.a();
        Drawable drawable = contextA.getDrawable(com.heytap.health.heartrate.R$drawable.health_heart_rate_decrease);
        if (drawable != null) {
            drawable.setBounds(0, 0, oth.a(contextA, 16.0f), oth.a(contextA, 16.0f));
        }
        return drawable;
    }

    @NotNull
    public abstract CharSequence m();

    @Nullable
    public final Drawable n() {
        Context contextA = jf8.a();
        Drawable drawable = contextA.getDrawable(com.heytap.health.heartrate.R$drawable.health_heart_rate_increase);
        if (drawable != null) {
            drawable.setBounds(0, 0, oth.a(contextA, 16.0f), oth.a(contextA, 16.0f));
        }
        return drawable;
    }

    @NotNull
    public final r9a o() {
        return (r9a) this.insightWord.getValue();
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final RelativeDateRange getMonthDateRange() {
        return this.monthDateRange;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final HrDateRangeStat getMonthRangeStat() {
        return this.monthRangeStat;
    }

    public final HrDateRangeStat r(RelativeDateRange dateRange, List<? extends q49> statusBeanList) {
        List<? extends q49> list = statusBeanList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (w45.a.k(dateRange.f(), dateRange.e(), w45.g(((q49) obj).o()))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (w45.a.k(dateRange.h(), dateRange.g(), w45.g(((q49) obj2).o()))) {
                arrayList2.add(obj2);
            }
        }
        return new HrDateRangeStat(new HeartRateStat(z45.x(dateRange.f()), j(arrayList), i(arrayList)), new HeartRateStat(z45.x(dateRange.h()), j(arrayList2), i(arrayList2)), arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final RelativeDateRange getWeekDateRange() {
        return this.weekDateRange;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final HrDateRangeStat getWeekRangeStat() {
        return this.weekRangeStat;
    }

    public final boolean v(long j) {
        return Intrinsics.areEqual(z45.t(j), LocalDate.now().minusDays(1L));
    }
}

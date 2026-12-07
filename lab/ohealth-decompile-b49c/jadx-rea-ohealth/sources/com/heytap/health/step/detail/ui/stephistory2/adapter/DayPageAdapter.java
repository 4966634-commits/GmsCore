package com.heytap.health.step.detail.ui.stephistory2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat;
import com.heytap.health.step.detail.ui.stephistory2.view.StepDetailVpHolder;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qc7;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0010\u0018\u0000 H2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001IB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020\u00122\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"JI\u0010'\u001a\u00020\u001222\u0010&\u001a.\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015\u0018\u00010#j\u0016\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015\u0018\u0001`%2\u0006\u0010 \u001a\u00020\u0003¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020$0-2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b.\u0010/J-\u00101\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00032\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH\u0002¢\u0006\u0004\b1\u00102J-\u00107\u001a\b\u0012\u0004\u0012\u0002030\u00152\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\u0006\u00106\u001a\u000203H\u0002¢\u0006\u0004\b7\u00108Ju\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0:2.\u00109\u001a*\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00150#j\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015`%2.\u0010&\u001a*\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00150#j\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015`%H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR>\u0010E\u001a*\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00150#j\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0015`%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/adapter/DayPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;", "", "finalCount", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "transfer", "<init>", "(ILcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "y", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;", "holder", "position", "", "w", "(Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;I)V", "", "", "payloads", "x", "(Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;ILjava/util/List;)V", "z", "(Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/zdl;", "statList", "curPos", "B", "(Ljava/util/concurrent/ConcurrentHashMap;I)V", "Ljava/util/HashMap;", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "Lkotlin/collections/HashMap;", "freshData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/HashMap;I)V", "getItemCount", "()I", "u", "(I)Lcom/oplus/aiunit/vision/zdl;", "", "t", "(I)Ljava/util/List;", "refreshData", "C", "(ILjava/util/concurrent/ConcurrentHashMap;)V", "", "needAnimate", "needFreshStat", "needFreshDetail", "v", "(ZZZ)Ljava/util/List;", "oriEntries", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/HashMap;Ljava/util/HashMap;)Ljava/util/Set;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "j", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "k", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/HashMap;", "entries", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/ConcurrentHashMap;", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayPageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayPageAdapter.kt\ncom/heytap/health/step/detail/ui/stephistory2/adapter/DayPageAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
/* loaded from: classes11.dex */
public final class DayPageAdapter extends RecyclerView.Adapter<StepDetailVpHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    public final int finalCount;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StepDetailViewModel detailViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ViewPagerSliceCompat.b transfer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public HashMap<LocalDate, List<HealthSingleBarEntry>> entries;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public ConcurrentHashMap<LocalDate, StepStat> statList;

    public DayPageAdapter(int i, @NotNull StepDetailViewModel detailViewModel, @NotNull ViewPagerSliceCompat.b transfer) {
        Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        this.finalCount = i;
        this.detailViewModel = detailViewModel;
        this.transfer = transfer;
        this.entries = new HashMap<>();
        this.statList = new ConcurrentHashMap<>();
    }

    public final void A(@Nullable HashMap<LocalDate, List<HealthSingleBarEntry>> freshData, int curPos) {
        f2b.c("StepDetailDayPageAdapter", "refreshDetailData curPos:" + this.transfer.S(curPos));
        if (freshData == null) {
            f2b.c("StepDetailDayPageAdapter", "refreshDetailData fresh data is null");
            return;
        }
        Set<LocalDate> setS = s(this.entries, freshData);
        f2b.c("StepDetailDayPageAdapter", "differentKeys:" + setS);
        this.entries = freshData;
        List<Boolean> listV = v(true, false, true);
        if (setS.isEmpty()) {
            return;
        }
        Set<LocalDate> set = setS;
        Iterator<T> it = set.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        LocalDate localDate = (LocalDate) it.next();
        while (it.hasNext()) {
            LocalDate localDate2 = (LocalDate) it.next();
            if (localDate.compareTo(localDate2) > 0) {
                localDate = localDate2;
            }
        }
        Iterator<T> it2 = set.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        LocalDate localDate3 = (LocalDate) it2.next();
        while (it2.hasNext()) {
            LocalDate localDate4 = (LocalDate) it2.next();
            if (localDate3.compareTo(localDate4) < 0) {
                localDate3 = localDate4;
            }
        }
        f2b.c("StepDetailDayPageAdapter", "refreshDetailData notify item changed:" + localDate + " - " + localDate3);
        notifyItemRangeChanged(this.transfer.k(localDate), this.transfer.k(localDate3), listV);
    }

    public final void B(@Nullable ConcurrentHashMap<LocalDate, StepStat> statList, int curPos) {
        f2b.c("StepDetailDayPageAdapter", "refreshData curPos:" + this.transfer.S(curPos));
        C(curPos, statList);
    }

    public final void C(int curPos, ConcurrentHashMap<LocalDate, StepStat> refreshData) {
        f2b.c("StepDetailDayPageAdapter", "refreshStatWithDifferItem");
        LocalDate localDateS = this.transfer.S(curPos - 3);
        LocalDate localDateS2 = this.transfer.S(curPos + 3);
        boolean z = !qc7.a();
        List<Boolean> listV = v(z, true, z);
        if (this.statList.isEmpty()) {
            if (refreshData == null) {
                refreshData = new ConcurrentHashMap<>();
            }
            this.statList = refreshData;
            notifyItemRangeChanged(this.transfer.k(localDateS), z45.d(localDateS, localDateS2), listV);
            return;
        }
        Set<LocalDate> setKeySet = this.statList.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        LocalDate localDate = (LocalDate) it.next();
        while (it.hasNext()) {
            LocalDate localDate2 = (LocalDate) it.next();
            if (localDate.compareTo(localDate2) > 0) {
                localDate = localDate2;
            }
        }
        Set<LocalDate> setKeySet2 = this.statList.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Iterator<T> it2 = setKeySet2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        LocalDate localDate3 = (LocalDate) it2.next();
        while (it2.hasNext()) {
            LocalDate localDate4 = (LocalDate) it2.next();
            if (localDate3.compareTo(localDate4) < 0) {
                localDate3 = localDate4;
            }
        }
        Pair pair = TuplesKt.to(localDate, localDate3);
        ViewPagerSliceCompat.b bVar = this.transfer;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        int iK = bVar.k(localDateNow);
        int iK2 = this.transfer.k(localDateS);
        int iCoerceAtMost = RangesKt.coerceAtMost(this.transfer.k(localDateS2), iK);
        ViewPagerSliceCompat.b bVar2 = this.transfer;
        Object first = pair.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iK3 = bVar2.k((LocalDate) first);
        ViewPagerSliceCompat.b bVar3 = this.transfer;
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        int iK4 = bVar3.k((LocalDate) second);
        f2b.c("StepDetailDayPageAdapter", "refreshStatWithDifferItem oriRange:(" + this.transfer.S(iK3) + Consistents.CONTACT_DOS + this.transfer.S(iK4) + "), refresh:(" + this.transfer.S(iK2) + Consistents.CONTACT_DOS + this.transfer.S(iCoerceAtMost) + ")");
        if (refreshData == null) {
            refreshData = new ConcurrentHashMap<>();
        }
        this.statList = refreshData;
        if (iK2 < iK3) {
            f2b.c("StepDetailDayPageAdapter", "refreshStatWithDifferItem before:(" + this.transfer.S(iK2) + Consistents.SPLIT_DOS + this.transfer.S(iK3 - 1) + ")");
            notifyItemRangeChanged(iK2, (iK3 - iK2) - 1, listV);
        }
        if (iCoerceAtMost > iK4) {
            int i = iK4 + 1;
            f2b.c("StepDetailDayPageAdapter", "refreshStatWithDifferItem after:(" + this.transfer.S(i) + Consistents.SPLIT_DOS + this.transfer.S(iCoerceAtMost) + ")");
            notifyItemRangeChanged(i, iCoerceAtMost - 1, listV);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount, reason: from getter */
    public int getJ() {
        return this.finalCount;
    }

    public final Set<LocalDate> s(HashMap<LocalDate, List<HealthSingleBarEntry>> oriEntries, HashMap<LocalDate, List<HealthSingleBarEntry>> freshData) {
        Set<LocalDate> setKeySet = oriEntries.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<LocalDate> setKeySet2 = freshData.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Set<LocalDate> set = setKeySet;
        Set<LocalDate> set2 = setKeySet2;
        return SetsKt.plus(CollectionsKt.subtract(set2, set), (Iterable) CollectionsKt.subtract(set, set2));
    }

    public final List<HealthSingleBarEntry> t(int position) {
        LocalDate localDateS = this.transfer.S(position);
        f2b.c("StepDetailDayPageAdapter", "find entries:" + localDateS + ",entries:" + this.entries.get(localDateS));
        List<HealthSingleBarEntry> list = this.entries.get(localDateS);
        return list == null ? this.detailViewModel.Y(localDateS) : list;
    }

    public final StepStat u(int position) {
        LocalDate localDateS = this.transfer.S(position);
        f2b.c("StepDetailDayPageAdapter", "find stat:" + localDateS + ",entries:" + this.statList.get(localDateS) + ",size:" + this.statList.size());
        StepStat stepStat = this.statList.get(localDateS);
        return stepStat == null ? this.detailViewModel.Z(localDateS) : stepStat;
    }

    public final List<Boolean> v(boolean needAnimate, boolean needFreshStat, boolean needFreshDetail) {
        return CollectionsKt.mutableListOf(Boolean.valueOf(needAnimate), Boolean.valueOf(needFreshStat), Boolean.valueOf(needFreshDetail));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull StepDetailVpHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.c("StepDetailDayPageAdapter", "onBindViewHolder viewpager item:" + this.transfer.S(position));
        holder.a0(u(position));
        holder.Z(t(position), u(position));
        holder.L();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull StepDetailVpHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        f2b.c("StepDetailDayPageAdapter", "onBindViewHolder payload size:" + payloads.size() + ", date:" + this.transfer.S(position));
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean z = false;
        for (Object obj : payloads) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<*>");
            List listAsMutableList = TypeIntrinsics.asMutableList(obj);
            Boolean bool = (Boolean) CollectionsKt.getOrNull(listAsMutableList, 0);
            boolean zBooleanValue3 = true;
            zBooleanValue |= bool != null ? bool.booleanValue() : true;
            Boolean bool2 = (Boolean) CollectionsKt.getOrNull(listAsMutableList, 1);
            zBooleanValue2 |= bool2 != null ? bool2.booleanValue() : true;
            Boolean bool3 = (Boolean) CollectionsKt.getOrNull(listAsMutableList, 2);
            if (bool3 != null) {
                zBooleanValue3 = bool3.booleanValue();
            }
            z |= zBooleanValue3;
        }
        f2b.c("StepDetailDayPageAdapter", "onBindViewHolder animate:" + zBooleanValue + ", freshStat:" + zBooleanValue2 + ",freshDetail:" + z);
        if (zBooleanValue2) {
            holder.a0(u(position));
        }
        if (z) {
            holder.Z(t(position), u(position));
        }
        if (zBooleanValue) {
            holder.L();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public StepDetailVpHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.step_fragment_step_detail_day_vp_item, (ViewGroup) null, false);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        Intrinsics.checkNotNull(viewInflate);
        return new StepDetailVpHolder(viewInflate, this.detailViewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(@NotNull StepDetailVpHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.W();
    }
}

package com.heytap.health.menstrual_period.adapter;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.odc;
import com.oplus.aiunit.vision.qb1;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000267B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00100\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/menstrual_period/adapter/DetailMonthHolder;", "Lcom/oplus/aiunit/vision/qb1;", "monthViewAdapter", "<init>", "(Lcom/oplus/aiunit/vision/qb1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/menstrual_period/adapter/DetailMonthHolder;", "holderDetail", "position", "", "v", "(Lcom/heytap/health/menstrual_period/adapter/DetailMonthHolder;I)V", "holder", "", "", "payloads", "w", "(Lcom/heytap/health/menstrual_period/adapter/DetailMonthHolder;ILjava/util/List;)V", "getItemCount", "()I", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "y", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", CmcdData.STREAMING_FORMAT_SS, "(I)Ljava/time/LocalDate;", "date", "z", "(Ljava/time/LocalDate;)I", "u", "t", "()Lcom/oplus/aiunit/vision/qb1;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/qb1;", "j", "Ljava/time/LocalDate;", "getCurDate", "()Ljava/time/LocalDate;", "setCurDate", "(Ljava/time/LocalDate;)V", "curDate", "Lcom/oplus/aiunit/vision/uv7;", "k", "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Event", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualMonthAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualMonthAdapter.kt\ncom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,130:1\n382#2,7:131\n*S KotlinDebug\n*F\n+ 1 MenstrualMonthAdapter.kt\ncom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter\n*L\n69#1:131,7\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualMonthAdapter extends RecyclerView.Adapter<DetailMonthHolder> {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final qb1 monthViewAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public LocalDate curDate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final uv7 monthViewBuilder;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter$Event;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "SELECTED", "STYLE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Event {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Event[] $VALUES;
        public static final Event SELECTED = new Event("SELECTED", 0, 1);
        public static final Event STYLE = new Event("STYLE", 1, 2);
        private final int type;

        private static final /* synthetic */ Event[] $values() {
            return new Event[]{SELECTED, STYLE};
        }

        static {
            Event[] eventArr$values = $values();
            $VALUES = eventArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr$values);
        }

        private Event(String str, int i, int i2) {
            this.type = i2;
        }

        @NotNull
        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    public MenstrualMonthAdapter(@NotNull qb1 monthViewAdapter) {
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.curDate = localDateNow;
        this.monthViewBuilder = new uv7(monthViewAdapter, false, 2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getFinalCount() {
        return RangesKt.coerceAtLeast(y45.s(this.monthViewAdapter.g(), CycleDataHandler.INSTANCE.b()) + 1, 0);
    }

    @NotNull
    public final LocalDate s(int position) {
        return this.monthViewAdapter.f(position);
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final qb1 getMonthViewAdapter() {
        return this.monthViewAdapter;
    }

    public final int u(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return y45.s(this.monthViewAdapter.g(), date);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull DetailMonthHolder holderDetail, int position) {
        Intrinsics.checkNotNullParameter(holderDetail, "holderDetail");
        f2b.o("MenstrualMonthAdapter", "onBindViewHolder");
        holderDetail.J(this.monthViewBuilder, this.monthViewAdapter.g().plusMonths(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull DetailMonthHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        f2b.o("MenstrualMonthAdapter", "onBindViewHolder payload:" + payloads);
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj;
        Object orNull = CollectionsKt.getOrNull(list, 0);
        Integer num = orNull instanceof Integer ? (Integer) orNull : null;
        f2b.o("MenstrualMonthAdapter", "onBindViewHolder:" + num);
        int type = Event.SELECTED.getType();
        if (num != null && num.intValue() == type) {
            Object orNull2 = CollectionsKt.getOrNull(list, 1);
            List list2 = TypeIntrinsics.isMutableList(orNull2) ? (List) orNull2 : null;
            if ((list2 != null ? CollectionsKt.getOrNull(list2, 0) : null) instanceof LocalDate) {
                Object orNull3 = CollectionsKt.getOrNull(list2, 0);
                Intrinsics.checkNotNull(orNull3, "null cannot be cast to non-null type java.time.LocalDate");
                holder.K((LocalDate) orNull3);
                return;
            }
            return;
        }
        int type2 = Event.STYLE.getType();
        if (num != null && num.intValue() == type2) {
            Object orNull4 = CollectionsKt.getOrNull(list, 1);
            List list3 = TypeIntrinsics.isMutableList(orNull4) ? (List) orNull4 : null;
            Object orNull5 = list3 != null ? CollectionsKt.getOrNull(list3, 0) : null;
            LocalDate localDate = orNull5 instanceof LocalDate ? (LocalDate) orNull5 : null;
            Object orNull6 = list3 != null ? CollectionsKt.getOrNull(list3, 1) : null;
            LocalDate localDate2 = orNull6 instanceof LocalDate ? (LocalDate) orNull6 : null;
            Object orNull7 = CollectionsKt.getOrNull(list, 2);
            Boolean bool = orNull7 instanceof Boolean ? (Boolean) orNull7 : null;
            f2b.o("MenstrualMonthAdapter", localDate + " - " + localDate2 + Consistents.SPLIT_DOS + bool);
            HashMap<LocalDate, odc.CycleMonthData> mapH = this.monthViewAdapter.h();
            LocalDate localDateF = this.monthViewAdapter.f(position);
            odc.CycleMonthData cycleMonthData = mapH.get(localDateF);
            if (cycleMonthData == null) {
                cycleMonthData = new odc.CycleMonthData(new ArrayList(), new ArrayList(), new ArrayList());
                mapH.put(localDateF, cycleMonthData);
            }
            odc.CycleMonthData cycleMonthData2 = cycleMonthData;
            if (localDate == null || localDate2 == null) {
                return;
            }
            holder.G(cycleMonthData2, localDate, localDate2, bool != null ? bool.booleanValue() : false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public DetailMonthHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DetailMonthHolder(this.monthViewBuilder.a(parent, 300.0f), this.monthViewAdapter.getMonthDataTransfer());
    }

    public final void y(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        f2b.o("MenstrualMonthAdapter", "refreshCycleList size:" + cycleList.size());
        this.monthViewAdapter.j(cycleList);
        notifyDataSetChanged();
    }

    public final int z(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.curDate = date;
        return y45.s(this.monthViewAdapter.g(), date);
    }
}

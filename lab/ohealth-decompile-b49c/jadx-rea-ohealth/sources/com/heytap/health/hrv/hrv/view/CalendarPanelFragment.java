package com.heytap.health.hrv.hrv.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.R$array;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.base.view.calendar.b;
import com.heytap.health.health_base.R$string;
import com.heytap.health.hrv.R$color;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.hrv.model.HrvWeekViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.CalendarPanelFragment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u0003789Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012:\b\u0002\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\u0010\u001a\u001a\u00060\u0019R\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-RI\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001fR\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Ljava/time/LocalDate;", "selectDate", "", "earliestTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "date", "", "clickBackToday", "", "onClickDateCallBack", "<init>", "(Ljava/time/LocalDate;Ljava/lang/Long;Lcom/heytap/health/hrv/hrv/util/HrvDataType;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "data", "Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleAdapter;", "adapter", "refreshMonthView", "(Ljava/util/List;Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleAdapter;)V", "panelView", "initView", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", "setSelectDate", "(Ljava/time/LocalDate;)V", "Ljava/lang/Long;", "getEarliestTime", "()Ljava/lang/Long;", "setEarliestTime", "(Ljava/lang/Long;)V", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "getHrvDataType", "()Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "setHrvDataType", "(Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "Lkotlin/jvm/functions/Function2;", "getOnClickDateCallBack", "()Lkotlin/jvm/functions/Function2;", "minDate", "maxDate", "Lcom/heytap/health/hrv/hrv/model/HrvWeekViewModel;", "dataStatViewModel", "Lcom/heytap/health/hrv/hrv/model/HrvWeekViewModel;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/hrv/hrv/view/CalendarPanelFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,246:1\n1491#2:247\n1516#2,3:248\n1519#2,3:258\n382#3,7:251\n*S KotlinDebug\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/hrv/hrv/view/CalendarPanelFragment\n*L\n137#1:247\n137#1:248,3\n137#1:258,3\n137#1:251,7\n*E\n"})
/* loaded from: classes10.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "SleepCalendar";

    @Nullable
    private HrvWeekViewModel dataStatViewModel;

    @Nullable
    private Long earliestTime;

    @NotNull
    private HrvDataType hrvDataType;
    private LocalDate maxDate;

    @NotNull
    private LocalDate minDate;

    @Nullable
    private final Function2<LocalDate, Boolean, Unit> onClickDateCallBack;

    @Nullable
    private LocalDate selectDate;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010#\u001a\u00020\f2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&RI\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R*\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "date", "", "clickBackToday", "", "onClickDateCallBack", "<init>", "(Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function2;)V", "Lcom/oplus/aiunit/vision/km2;", "t", "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleHolder;", "holder", "position", "v", "(Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "()I", "", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "data", "x", "(Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "j", "k", "Lkotlin/jvm/functions/Function2;", "u", "()Lkotlin/jvm/functions/Function2;", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/uv7;", "fixedMonthBuilder", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/Map;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public final Function2<LocalDate, Boolean, Unit> onClickDateCallBack;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final uv7 fixedMonthBuilder;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public Map<LocalDate, ? extends List<PhysicalMentalStat>> data;
        public final /* synthetic */ CalendarPanelFragment n;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ CalendarPanelFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.hrv.hrv.view.CalendarPanelFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0355a implements a.c {
                public final /* synthetic */ CalendarPanelFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0355a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                    this.a = calendarPanelFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Function2<LocalDate, Boolean, Unit> function2U;
                    Intrinsics.checkNotNullParameter(date, "date");
                    if (this.a.getEarliestTime() != null) {
                        wv8 wv8Var = wv8.a;
                        Long earliestTime = this.a.getEarliestTime();
                        Intrinsics.checkNotNull(earliestTime);
                        if (date.isBefore(wv8Var.i(earliestTime.longValue()))) {
                            return;
                        }
                    }
                    if (date.isAfter(LocalDate.now()) || (function2U = this.b.u()) == null) {
                        return;
                    }
                    function2U.invoke(date, Boolean.FALSE);
                }
            }

            public a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                this.a = calendarPanelFragment;
                this.b = simpleAdapter;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_hrv_month_layout;
            }

            @Override // com.oplus.aiunit.vision.km2
            public Integer b() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.km2
            public com.heytap.health.base.view.calendar.a c(View dayParentView) {
                Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
                float fA = oth.a(dayParentView.getContext(), 5.0f);
                Context context = dayParentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                b bVar = new b(context, dayParentView.getContext().getColor(R$color.health_hrv_chart_line_color), new RectF(fA, fA, fA, fA));
                bVar.setOnClickDayListener(new C0355a(this.a, this.b));
                return bVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
            @Override // com.oplus.aiunit.vision.km2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Boolean boolValueOf;
                boolean z;
                PhysicalMentalStat physicalMentalStat;
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                boolean zAreEqual = Intrinsics.areEqual(actualDay, this.a.getSelectDate());
                Map map = this.b.data;
                boolean z2 = true;
                if (map != null) {
                    CalendarPanelFragment calendarPanelFragment = this.a;
                    List list = (List) map.get(actualDay);
                    boolValueOf = Boolean.valueOf((list == null || (physicalMentalStat = (PhysicalMentalStat) list.get(0)) == null || (calendarPanelFragment.getHrvDataType() != HrvDataType.ALL_DAY ? ((double) physicalMentalStat.getAvgSleepHrv()) <= AudioStats.AUDIO_AMPLITUDE_NONE : ((double) physicalMentalStat.getAvgHrv()) <= AudioStats.AUDIO_AMPLITUDE_NONE)) ? false : true);
                } else {
                    boolValueOf = null;
                }
                f2b.c("SleepCalendar", "reflateDayLayout() actualDay=" + actualDay + " showDot=" + zAreEqual + " haveDate=" + boolValueOf);
                if (dayView instanceof b) {
                    if (this.a.getEarliestTime() != null) {
                        wv8 wv8Var = wv8.a;
                        Long earliestTime = this.a.getEarliestTime();
                        Intrinsics.checkNotNull(earliestTime);
                        z = actualDay.isBefore(wv8Var.i(earliestTime.longValue()));
                    }
                    if (!actualDay.isAfter(LocalDate.now()) && !z) {
                        z2 = false;
                    }
                    ((b) dayView).A(z2, Intrinsics.areEqual(boolValueOf, Boolean.TRUE), actualDay, zAreEqual);
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(wv8.a.p(firstDayOfMonth), "MMM"));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, Function2<? super LocalDate, ? super Boolean, Unit> function2) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.n = calendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateCallBack = function2;
            this.fixedMonthBuilder = new uv7(t(), false, 2, null);
        }

        private final km2 t() {
            return new a(this.n, this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return wv8.a.e(this.minDate, this.maxDate) + 1;
        }

        @Nullable
        public final Function2<LocalDate, Boolean, Unit> u() {
            return this.onClickDateCallBack;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            uv7 uv7Var = this.fixedMonthBuilder;
            LocalDate localDatePlusMonths = this.minDate.plusMonths(position);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            holder.H(uv7Var, localDatePlusMonths);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.fixedMonthBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void x(@NotNull Map<LocalDate, ? extends List<PhysicalMentalStat>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            notifyItemRangeChanged(0, data.size());
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SimpleHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        @Nullable
        /* renamed from: G, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final void H(@NotNull uv7 monthBuilder, @NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(monthBuilder, "monthBuilder");
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            monthBuilder.e((ViewGroup) view, date);
        }
    }

    public CalendarPanelFragment() {
        this(null, null, null, null, 15, null);
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        LocalDate localDate = this.selectDate;
        if (localDate != null && textView != null) {
            wv8 wv8Var = wv8.a;
            textView.setText(wv8Var.x(wv8Var.p(localDate), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(R$string.health_base_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.om2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$4(this.i, view);
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) parent.findViewById(R$id.week_day_text);
        String[] stringArray = parent.getContext().getResources().getStringArray(R$array.lib_base_week_sun_to_sat);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (constraintLayout.getChildAt(i) instanceof TextView) {
                View childAt = constraintLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) childAt).setText(stringArray[RangesKt.coerceAtMost(i, stringArray.length - 1)]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateTextView$lambda$4(CalendarPanelFragment calendarPanelFragment, View view) {
        LocalDate localDateNow = LocalDate.now();
        Function2<LocalDate, Boolean, Unit> function2 = calendarPanelFragment.onClickDateCallBack;
        if (function2 != null) {
            Intrinsics.checkNotNull(localDateNow);
            function2.invoke(localDateNow, Boolean.TRUE);
        }
    }

    private final void refreshMonthView(List<PhysicalMentalStat> data, SimpleAdapter adapter) {
        List<PhysicalMentalStat> list = data;
        if (list == null || list.isEmpty()) {
            return;
        }
        f2b.o("SleepCalendar", "refreshMonthView,data size:" + data.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : data) {
            LocalDate localDateI = wv8.a.i(h55.a(((PhysicalMentalStat) obj).getDate()));
            Object arrayList = linkedHashMap.get(localDateI);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(localDateI, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.earliestTime = Long.valueOf(wv8.a.f(data.get(0).getDate()));
        adapter.x(linkedHashMap);
    }

    @Nullable
    public final Long getEarliestTime() {
        return this.earliestTime;
    }

    @NotNull
    public final HrvDataType getHrvDataType() {
        return this.hrvDataType;
    }

    @Nullable
    public final Function2<LocalDate, Boolean, Unit> getOnClickDateCallBack() {
        return this.onClickDateCallBack;
    }

    @Nullable
    public final LocalDate getSelectDate() {
        return this.selectDate;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        OLiveData<mi9> oLiveDataS;
        super.initView(panelView);
        wv8 wv8Var = wv8.a;
        LocalDate localDateWith = LocalDateTime.ofInstant(Instant.ofEpochMilli(wv8Var.n(System.currentTimeMillis())), wv8Var.c()).toLocalDate().with(TemporalAdjusters.lastDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        this.maxDate = localDateWith;
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_hrv_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.hrv.hrv.view.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("SleepCalendar", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.hrv.hrv.view.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("SleepCalendar", "recyclerView date:" + date);
                        if (textView != null) {
                            wv8 wv8Var2 = wv8.a;
                            textView.setText(wv8Var2.x(wv8Var2.p(date), "yyyy"));
                        }
                    }
                }
            });
            LocalDate localDate = this.minDate;
            LocalDate localDate2 = this.maxDate;
            if (localDate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maxDate");
                localDate2 = null;
            }
            SimpleAdapter simpleAdapter = new SimpleAdapter(this, localDate, localDate2, this.onClickDateCallBack);
            recyclerView.setAdapter(simpleAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            LocalDate localDate3 = this.minDate;
            LocalDate localDate4 = this.selectDate;
            if (localDate4 == null && (localDate4 = this.maxDate) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maxDate");
                localDate4 = null;
            }
            recyclerView.scrollToPosition(wv8Var.e(localDate3, localDate4));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                HrvWeekViewModel hrvWeekViewModel = (HrvWeekViewModel) new ViewModelProvider(activity).get(HrvWeekViewModel.class);
                this.dataStatViewModel = hrvWeekViewModel;
                mi9 value = (hrvWeekViewModel == null || (oLiveDataS = hrvWeekViewModel.s()) == null) ? null : oLiveDataS.getValue();
                refreshMonthView(value != null ? value.f() : null, simpleAdapter);
            }
        }
    }

    public final void setEarliestTime(@Nullable Long l) {
        this.earliestTime = l;
    }

    public final void setHrvDataType(@NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "<set-?>");
        this.hrvDataType = hrvDataType;
    }

    public final void setSelectDate(@Nullable LocalDate localDate) {
        this.selectDate = localDate;
    }

    public /* synthetic */ CalendarPanelFragment(LocalDate localDate, Long l, HrvDataType hrvDataType, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : localDate, (i & 2) != 0 ? null : l, (i & 4) != 0 ? HrvDataType.ALL_DAY : hrvDataType, (i & 8) != 0 ? null : function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarPanelFragment(@Nullable LocalDate localDate, @Nullable Long l, @NotNull HrvDataType hrvDataType, @Nullable Function2<? super LocalDate, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.selectDate = localDate;
        this.earliestTime = l;
        this.hrvDataType = hrvDataType;
        this.onClickDateCallBack = function2;
        this.minDate = wv8.a.h();
    }
}

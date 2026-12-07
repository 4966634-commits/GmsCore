package com.heytap.sports.record.stat.date;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.base.view.calendar.b;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.TimeExtensionKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.z45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.TemporalAdjusters;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0007\b\u0007\u0018\u0000 72\u00020\u0001:\u000389:B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0002\u0010\u000eJ;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010)R(\u0010+\u001a\b\u0018\u00010*R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010!R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010 R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010 R&\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/heytap/sports/record/stat/date/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "", CalendarPanelFragment.ARGUMENTS_SPORT_TYPE, "Ljava/time/LocalDate;", CalendarPanelFragment.ARGUMENTS_SELECT_DATE, "", CalendarPanelFragment.ARGUMENTS_FIRST_RECORD_TIME, "", CalendarPanelFragment.ARGUMENTS_CAN_CLICK_NO_DATA, "", CalendarPanelFragment.ARGUMENTS_DATE_KEY, "(ILjava/time/LocalDate;Ljava/lang/Long;ZLjava/lang/String;)V", "", "init", "localDate", "", "fetchCurMonthStatData", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "panelView", "initView", "I", "Ljava/time/LocalDate;", "J", "Z", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "viewmodel$delegate", "Lkotlin/Lazy;", "getViewmodel", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "viewmodel", "Ljava/lang/String;", "Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter;", "mAdapter", "Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter;", "getMAdapter", "()Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter;", "setMAdapter", "(Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter;)V", "earliestTime", "minDate", "maxDate", "", "dateStatMap", "Ljava/util/Map;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/sports/record/stat/date/CalendarPanelFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,361:1\n1#2:362\n382#3,7:363\n*S KotlinDebug\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/sports/record/stat/date/CalendarPanelFragment\n*L\n158#1:363,7\n*E\n"})
/* loaded from: classes7.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    private static final String ARGUMENTS_CAN_CLICK_NO_DATA = "canClickNoData";

    @NotNull
    private static final String ARGUMENTS_DATE_KEY = "dateKey";

    @NotNull
    private static final String ARGUMENTS_FIRST_RECORD_TIME = "firstRecordTime";

    @NotNull
    private static final String ARGUMENTS_SELECT_DATE = "selectDate";

    @NotNull
    private static final String ARGUMENTS_SPORT_TYPE = "sportType";

    @NotNull
    private static final String TAG = "CalendarPanelFragment";
    private boolean canClickNoData;

    @NotNull
    private String dateKey;

    @NotNull
    private final Map<LocalDate, Set<LocalDate>> dateStatMap;
    private long earliestTime;
    private long firstRecordTime;

    @Nullable
    private SimpleAdapter mAdapter;

    @NotNull
    private final LocalDate maxDate;
    private LocalDate minDate;
    private LocalDate selectDate;
    private int sportType;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewmodel;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u00030\u0001B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleHolder;", "Lcom/heytap/sports/record/stat/date/CalendarPanelFragment;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "viewmodel", "<init>", "(Lcom/heytap/sports/record/stat/date/CalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;)V", "Lcom/oplus/aiunit/vision/km2;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleHolder;", "holder", "position", "", "u", "(Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "j", "k", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "t", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public final CalendarPanelViewModel viewmodel;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final uv7 monthViewBuilder;
        public final /* synthetic */ CalendarPanelFragment m;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nCalendarPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter$getMonthViewAdapter$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,361:1\n256#2,2:362\n*S KotlinDebug\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter$getMonthViewAdapter$1\n*L\n329#1:362,2\n*E\n"})
        public static final class a implements km2 {
            public final /* synthetic */ CalendarPanelFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.sports.record.stat.date.CalendarPanelFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0493a implements a.c {
                public final /* synthetic */ CalendarPanelFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0493a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                    this.a = calendarPanelFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Intrinsics.checkNotNullParameter(date, "date");
                    if (TimeExtensionKt.getTimeMills(date) >= this.a.earliestTime && !date.isAfter(LocalDate.now())) {
                        if (!this.a.canClickNoData) {
                            Set set = (Set) this.a.dateStatMap.get(date.with(TemporalAdjusters.firstDayOfMonth()));
                            if (!(set != null ? set.contains(date) : false)) {
                                return;
                            }
                        }
                        pqc.a().a("moduleid", 3).a("position1", 2).a("element", date).b();
                        CalendarPanelViewModel viewmodel = this.b.getViewmodel();
                        if (viewmodel != null) {
                            viewmodel.r(this.a.dateKey, date);
                        }
                    }
                }
            }

            public a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                this.a = calendarPanelFragment;
                this.b = simpleAdapter;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.sports_view_month_layout;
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
                b bVar = new b(context, dayParentView.getContext().getColor(R$color.sports_29CD68), new RectF(fA, fA, fA, fA));
                bVar.setOnClickDayListener(new C0493a(this.a, this.b));
                return bVar;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                LocalDate localDate = this.a.selectDate;
                if (localDate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(CalendarPanelFragment.ARGUMENTS_SELECT_DATE);
                    localDate = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(actualDay, localDate);
                f2b.c("CalendarPanelFragment", "reflateDayLayout() actualDay=" + actualDay + " showDot=" + zAreEqual);
                if (dayView instanceof b) {
                    Set set = (Set) this.a.dateStatMap.get(actualDay.with(TemporalAdjusters.firstDayOfMonth()));
                    boolean zContains = set != null ? set.contains(actualDay) : false;
                    f2b.c("CalendarPanelFragment", "reflateDayLayout() haveData=" + zContains);
                    ((b) dayView).A(actualDay.isAfter(LocalDate.now()) || ((TimeExtensionKt.getTimeMills(actualDay) > this.a.earliestTime ? 1 : (TimeExtensionKt.getTimeMills(actualDay) == this.a.earliestTime ? 0 : -1)) < 0), zContains, actualDay, zAreEqual);
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                TextView textView = (TextView) monthParentView.findViewById(R$id.congratulation);
                Intrinsics.checkNotNull(textView);
                textView.setVisibility(8);
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(w45.i(firstDayOfMonth), "MMM"));
            }
        }

        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, CalendarPanelViewModel calendarPanelViewModel) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.m = calendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.viewmodel = calendarPanelViewModel;
            this.monthViewBuilder = new uv7(s(), true);
        }

        private final km2 s() {
            return new a(this.m, this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return w45.a.b(this.minDate, this.maxDate) + 1;
        }

        @Nullable
        /* renamed from: t, reason: from getter */
        public final CalendarPanelViewModel getViewmodel() {
            return this.viewmodel;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            uv7 uv7Var = this.monthViewBuilder;
            LocalDate localDatePlusMonths = this.minDate.plusMonths(position);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            holder.H(uv7Var, localDatePlusMonths);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(this.m, uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/record/stat/date/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/sports/record/stat/date/CalendarPanelFragment;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "localDate", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "date", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public LocalDate date;
        public final /* synthetic */ CalendarPanelFragment j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleHolder(@NotNull CalendarPanelFragment calendarPanelFragment, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.j = calendarPanelFragment;
        }

        @Nullable
        /* renamed from: G, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final void H(@NotNull uv7 monthBuilder, @NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(monthBuilder, "monthBuilder");
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfMonth());
            this.date = localDateWith;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            LocalDate localDate2 = this.date;
            Intrinsics.checkNotNull(localDate2);
            monthBuilder.e((ViewGroup) view, localDate2);
            if (this.j.dateStatMap.containsKey(localDateWith)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.j), null, null, new CalendarPanelFragment$SimpleHolder$refreshHolder$1(this.j, localDateWith, monthBuilder, this, null), 3, null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.stat.date.CalendarPanelFragment", f = "CalendarPanelFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {161}, m = "fetchCurMonthStatData", n = {"localDate", "firstDayOfMonth", "$this$getOrPut$iv", "key$iv", "value$iv", "startTime", "endTime", "$i$f$getOrPut", "$i$a$-getOrPut-CalendarPanelFragment$fetchCurMonthStatData$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "I$0", "I$1"})
    /* renamed from: com.heytap.sports.record.stat.date.CalendarPanelFragment$fetchCurMonthStatData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CalendarPanelFragment.this.fetchCurMonthStatData(null, this);
        }
    }

    public CalendarPanelFragment() {
        this.canClickNoData = true;
        this.viewmodel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xm2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CalendarPanelFragment.viewmodel_delegate$lambda$0(this.i);
            }
        });
        this.dateKey = "";
        LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        this.maxDate = localDateWith;
        this.dateStatMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchCurMonthStatData(LocalDate localDate, Continuation<? super Set<LocalDate>> continuation) {
        AnonymousClass1 anonymousClass1;
        LocalDate localDate2;
        Map<LocalDate, Set<LocalDate>> map;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfMonth());
            if (localDateWith.compareTo((ChronoLocalDate) LocalDate.now()) > 0) {
                f2b.o("CalendarPanelFragment", "getCurMonthStatData() " + localDateWith + " > now(" + LocalDate.now() + ") ");
                return SetsKt.emptySet();
            }
            LocalDate localDate3 = this.minDate;
            LocalDate localDate4 = null;
            if (localDate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minDate");
                localDate3 = null;
            }
            if (localDateWith.compareTo((ChronoLocalDate) localDate3) < 0) {
                LocalDate localDate5 = this.minDate;
                if (localDate5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("minDate");
                } else {
                    localDate4 = localDate5;
                }
                f2b.o("CalendarPanelFragment", "getCurMonthStatData() " + localDateWith + " < minDate(" + localDate4 + ")");
                return SetsKt.emptySet();
            }
            LocalDateTime localDateTimeAtStartOfDay = localDateWith.atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
            long jY = z45.y(localDateTimeAtStartOfDay);
            LocalDateTime localDateTimeAtStartOfDay2 = localDateWith.plusMonths(1L).atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
            long jY2 = z45.y(localDateTimeAtStartOfDay2) - 1;
            Map<LocalDate, Set<LocalDate>> map2 = this.dateStatMap;
            Set<LocalDate> set = map2.get(localDateWith);
            if (set != null) {
                return set;
            }
            f2b.o("CalendarPanelFragment", "getCurMonthStatData() month=" + localDateWith + " ,no cache requestFromNet");
            CalendarPanelViewModel viewmodel = getViewmodel();
            String str = this.dateKey;
            int i3 = this.sportType;
            anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(localDateWith);
            anonymousClass12.L$2 = map2;
            anonymousClass12.L$3 = localDateWith;
            anonymousClass12.L$4 = SpillingKt.nullOutSpilledVariable(set);
            anonymousClass12.J$0 = jY;
            anonymousClass12.J$1 = jY2;
            anonymousClass12.I$0 = 0;
            anonymousClass12.I$1 = 0;
            anonymousClass12.label = 1;
            Object objV = viewmodel.v(str, i3, jY, jY2, anonymousClass12);
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objV;
            localDate2 = localDateWith;
            map = map2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate2 = (LocalDate) anonymousClass12.L$3;
            map = (Map) anonymousClass12.L$2;
            ResultKt.throwOnFailure(obj);
        }
        Set<LocalDate> set2 = (Set) obj;
        map.put(localDate2, set2);
        return set2;
    }

    private final CalendarPanelViewModel getViewmodel() {
        return (CalendarPanelViewModel) this.viewmodel.getValue();
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        LocalDate localDate = this.selectDate;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ARGUMENTS_SELECT_DATE);
            localDate = null;
        }
        if (textView != null) {
            textView.setText(op9.d(w45.i(localDate), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(R$string.sports_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$7(this.i, view);
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) parent.findViewById(R$id.week_day_text);
        String[] stringArray = parent.getContext().getResources().getStringArray(R$array.lib_base_week_sun_to_sat);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int length = stringArray.length;
        String[] strArr = new String[length];
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            strArr[i] = stringArray[i2 % stringArray.length];
            i = i2;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (constraintLayout.getChildAt(i3) instanceof TextView) {
                View childAt = constraintLayout.getChildAt(i3);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) childAt).setText(strArr[RangesKt.coerceAtMost(i3, length - 1)]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateTextView$lambda$7(CalendarPanelFragment calendarPanelFragment, View view) {
        pqc.a().a("moduleid", 3).a("position1", 1).b();
        LocalDate localDateNow = LocalDate.now();
        CalendarPanelViewModel viewmodel = calendarPanelFragment.getViewmodel();
        String str = calendarPanelFragment.dateKey;
        Intrinsics.checkNotNull(localDateNow);
        viewmodel.r(str, localDateNow);
    }

    private final void init(int sportType, LocalDate selectDate, Long firstRecordTime, boolean canClickNoData, String dateKey) {
        this.sportType = sportType;
        if (selectDate == null) {
            selectDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(selectDate, "now(...)");
        }
        this.selectDate = selectDate;
        long jLongValue = firstRecordTime != null ? firstRecordTime.longValue() : SlicePageUtil.CHART_DETAILS_START_TIME;
        this.firstRecordTime = jLongValue;
        this.canClickNoData = canClickNoData;
        this.dateKey = dateKey;
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(jLongValue), ZoneId.systemDefault()).toLocalDate();
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        this.earliestTime = z45.y(localDateTimeAtStartOfDay);
        LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        this.minDate = localDateWith;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CalendarPanelViewModel viewmodel_delegate$lambda$0(CalendarPanelFragment calendarPanelFragment) {
        FragmentActivity fragmentActivityRequireActivity = calendarPanelFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CalendarPanelViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CalendarPanelViewModel.class);
    }

    @Nullable
    public final SimpleAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        if (panelView != null) {
            pqc.d().a("moduleid", -1).b();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(panelView.getContext());
            int i = R$layout.sports_view_step2_calendar_layout;
            View contentView = getContentView();
            final View viewInflate = layoutInflaterFrom.inflate(i, contentView instanceof ViewGroup ? (ViewGroup) contentView : null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.sports.record.stat.date.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("CalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.sports.record.stat.date.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("CalendarPanelFragment", "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(w45.i(date), "yyyy"));
                        }
                    }
                }
            });
            LocalDate localDate = this.minDate;
            if (localDate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minDate");
                localDate = null;
            }
            SimpleAdapter simpleAdapter = new SimpleAdapter(this, localDate, this.maxDate, getViewmodel());
            this.mAdapter = simpleAdapter;
            recyclerView.setAdapter(simpleAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            w45 w45Var = w45.a;
            LocalDate localDate2 = this.minDate;
            if (localDate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minDate");
                localDate2 = null;
            }
            LocalDate localDate3 = this.selectDate;
            if (localDate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ARGUMENTS_SELECT_DATE);
                localDate3 = null;
            }
            recyclerView.scrollToPosition(w45Var.b(localDate2, localDate3));
            View contentView2 = getContentView();
            ViewGroup viewGroup = contentView2 instanceof ViewGroup ? (ViewGroup) contentView2 : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        f2b.o("CalendarPanelFragment", "default constructor arguments:" + (getArguments() != null));
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt(ARGUMENTS_SPORT_TYPE);
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(arguments.getLong(ARGUMENTS_SELECT_DATE)), ZoneId.systemDefault()).toLocalDate();
            Long lValueOf = Long.valueOf(arguments.getLong(ARGUMENTS_FIRST_RECORD_TIME));
            boolean z = arguments.getBoolean(ARGUMENTS_CAN_CLICK_NO_DATA);
            String string = arguments.getString(ARGUMENTS_DATE_KEY, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            init(i, localDate, lValueOf, z, string);
        }
    }

    public final void setMAdapter(@Nullable SimpleAdapter simpleAdapter) {
        this.mAdapter = simpleAdapter;
    }

    public CalendarPanelFragment(int i, @Nullable LocalDate localDate, @Nullable Long l, boolean z, @NotNull String dateKey) {
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        this.canClickNoData = true;
        this.viewmodel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xm2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CalendarPanelFragment.viewmodel_delegate$lambda$0(this.i);
            }
        });
        this.dateKey = "";
        LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        this.maxDate = localDateWith;
        this.dateStatMap = new LinkedHashMap();
        Bundle bundle = new Bundle();
        bundle.putInt(ARGUMENTS_SPORT_TYPE, i);
        localDate = localDate == null ? LocalDate.now() : localDate;
        Intrinsics.checkNotNull(localDate);
        bundle.putLong(ARGUMENTS_SELECT_DATE, TimeExtensionKt.getTimeMills(localDate));
        bundle.putLong(ARGUMENTS_FIRST_RECORD_TIME, l != null ? l.longValue() : SlicePageUtil.CHART_DETAILS_START_TIME);
        bundle.putBoolean(ARGUMENTS_CAN_CLICK_NO_DATA, z);
        bundle.putString(ARGUMENTS_DATE_KEY, dateKey);
        setArguments(bundle);
    }
}

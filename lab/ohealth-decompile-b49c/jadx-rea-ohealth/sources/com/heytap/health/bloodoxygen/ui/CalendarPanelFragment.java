package com.heytap.health.bloodoxygen.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.base.R$array;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.ui.CalendarPanelFragment;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenViewModel;
import com.heytap.health.health_base.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.ny0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.oy0;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.ul2;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0003234BR\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\u0010\u0018\u001a\u00060\u0017R\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R4\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010 R\u001e\u0010-\u001a\n ,*\u0004\u0018\u00010\u00040\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010 R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "ssoid", "Ljava/time/LocalDate;", "selectDate", "", "earliestTime", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "data", "Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleAdapter;", "adapter", "refreshMonthView", "(Ljava/util/List;Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleAdapter;)V", "panelView", "initView", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", "setSelectDate", "(Ljava/time/LocalDate;)V", "Ljava/lang/Long;", "getEarliestTime", "()Ljava/lang/Long;", "Lkotlin/jvm/functions/Function1;", "getOnClickDateCallBack", "()Lkotlin/jvm/functions/Function1;", "minDate", "kotlin.jvm.PlatformType", "maxDate", "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "weekDataViewModel", "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/bloodoxygen/ui/CalendarPanelFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,269:1\n1491#2:270\n1516#2,3:271\n1519#2,3:281\n382#3,7:274\n*S KotlinDebug\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/bloodoxygen/ui/CalendarPanelFragment\n*L\n156#1:270\n156#1:271,3\n156#1:281,3\n156#1:274,7\n*E\n"})
/* loaded from: classes8.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "BloodOxygenCalendarPanelFragment";

    @Nullable
    private final Long earliestTime;
    private LocalDate maxDate;

    @NotNull
    private LocalDate minDate;

    @Nullable
    private final Function1<LocalDate, Unit> onClickDateCallBack;

    @Nullable
    private LocalDate selectDate;

    @Nullable
    private final String ssoid;

    @Nullable
    private BloodOxygenViewModel weekDataViewModel;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B<\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001e\u001a\u00020\n2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R4\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleHolder;", "holder", "position", "v", "(Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "()I", "", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "data", "x", "(Ljava/util/Map;)V", "Lcom/oplus/aiunit/vision/km2;", "t", "()Lcom/oplus/aiunit/vision/km2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "getMinDate", "()Ljava/time/LocalDate;", "j", "getMaxDate", "k", "Lkotlin/jvm/functions/Function1;", "u", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/Map;", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public final Function1<LocalDate, Unit> onClickDateCallBack;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final uv7 monthViewBuilder;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public Map<LocalDate, ? extends List<? extends BloodOxygenSaturationDataStat>> data;
        public final /* synthetic */ CalendarPanelFragment n;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ CalendarPanelFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.bloodoxygen.ui.CalendarPanelFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0327a implements a.c {
                public final /* synthetic */ CalendarPanelFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0327a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                    this.a = calendarPanelFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Intrinsics.checkNotNullParameter(date, "date");
                    if ((this.a.getEarliestTime() == null || !date.isBefore(ny0.INSTANCE.e(this.a.getEarliestTime().longValue()))) && !date.isAfter(LocalDate.now())) {
                        qy0.INSTANCE.a().h(date);
                        Function1<LocalDate, Unit> function1U = this.b.u();
                        if (function1U != null) {
                            function1U.invoke(date);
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
                return R$layout.health_blood_oxygen_month_layout;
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
                ul2 ul2Var = new ul2(context, new RectF(fA, fA, fA, fA));
                ul2Var.setOnClickDayListener(new C0327a(this.a, this.b));
                return ul2Var;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Boolean boolValueOf;
                BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat;
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                boolean zAreEqual = Intrinsics.areEqual(actualDay, this.a.getSelectDate());
                Map map = this.b.data;
                if (map != null) {
                    List list = (List) map.get(actualDay);
                    boolValueOf = Boolean.valueOf((list == null || (bloodOxygenSaturationDataStat = (BloodOxygenSaturationDataStat) list.get(0)) == null || bloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation() <= 0) ? false : true);
                } else {
                    boolValueOf = null;
                }
                oy0.a(CalendarPanelFragment.TAG, "reflateDayLayout() actualDay=" + actualDay + " showDot=" + zAreEqual + " haveDate=" + boolValueOf);
                if (dayView instanceof ul2) {
                    ul2 ul2Var = (ul2) dayView;
                    ul2Var.z(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), actualDay, zAreEqual);
                    boolean z = this.a.getEarliestTime() != null && actualDay.isBefore(ny0.INSTANCE.e(this.a.getEarliestTime().longValue()));
                    if (actualDay.isAfter(LocalDate.now()) || z) {
                        ul2Var.y(xt7.b(R$color.health_base_A000000), xt7.b(R$color.health_base_26000000));
                    }
                    if (Intrinsics.areEqual(actualDay, LocalDate.now())) {
                        String string = jf8.a().getString(R$string.lib_base_today_short_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        ul2Var.A(string);
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(w45.i(firstDayOfMonth), "MMM"));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, Function1<? super LocalDate, Unit> function1) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.n = calendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateCallBack = function1;
            this.monthViewBuilder = new uv7(t(), false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return w45.a.b(this.minDate, this.maxDate) + 1;
        }

        public final km2 t() {
            return new a(this.n, this);
        }

        @Nullable
        public final Function1<LocalDate, Unit> u() {
            return this.onClickDateCallBack;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            uv7 uv7Var = this.monthViewBuilder;
            LocalDate localDatePlusMonths = this.minDate.plusMonths(position);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            holder.H(uv7Var, localDatePlusMonths);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void x(@NotNull Map<LocalDate, ? extends List<? extends BloodOxygenSaturationDataStat>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            notifyDataSetChanged();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public CalendarPanelFragment() {
        this(null, null, null, null, 15, null);
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            LocalDate localDate = this.selectDate;
            textView.setText(op9.d(localDate != null ? ny0.INSTANCE.g(localDate) : System.currentTimeMillis(), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(com.heytap.health.health_base.R$string.health_base_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$3(this.i, view);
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
    public static final void inflateTextView$lambda$3(CalendarPanelFragment calendarPanelFragment, View view) {
        LocalDate localDateNow = LocalDate.now();
        qy0 qy0VarA = qy0.INSTANCE.a();
        Intrinsics.checkNotNull(localDateNow);
        qy0VarA.h(localDateNow);
        Function1<LocalDate, Unit> function1 = calendarPanelFragment.onClickDateCallBack;
        if (function1 != null) {
            function1.invoke(localDateNow);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2$lambda$1$lambda$0(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter, List list) {
        calendarPanelFragment.refreshMonthView(list, simpleAdapter);
        return Unit.INSTANCE;
    }

    private final void refreshMonthView(List<? extends BloodOxygenSaturationDataStat> data, SimpleAdapter adapter) {
        oy0.c(TAG, "refreshMonthView,data size:" + (data != null ? Integer.valueOf(data.size()) : null));
        if (data == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : data) {
            LocalDate localDateE = ny0.INSTANCE.e(h55.a(((BloodOxygenSaturationDataStat) obj).getDate()));
            Object arrayList = linkedHashMap.get(localDateE);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(localDateE, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        adapter.x(linkedHashMap);
    }

    @Nullable
    public final Long getEarliestTime() {
        return this.earliestTime;
    }

    @Nullable
    public final Function1<LocalDate, Unit> getOnClickDateCallBack() {
        return this.onClickDateCallBack;
    }

    @Nullable
    public final LocalDate getSelectDate() {
        return this.selectDate;
    }

    @Nullable
    public final String getSsoid() {
        return this.ssoid;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        if (this.onClickDateCallBack == null && getActivity() != null) {
            f2b.o(TAG, "onClickDateCallBack is null, activity is not null");
            if (getParentFragment() instanceof COUIBottomSheetDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.coui.appcompat.panel.COUIBottomSheetDialogFragment");
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
                cOUIBottomSheetDialogFragment.dismiss();
                cOUIBottomSheetDialogFragment.onDestroyView();
                cOUIBottomSheetDialogFragment.onDestroy();
                return;
            }
            return;
        }
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_blood_oxygen_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.bloodoxygen.ui.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o(CalendarPanelFragment.TAG, "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.bloodoxygen.ui.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o(CalendarPanelFragment.TAG, "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(w45.i(date), "yyyy"));
                        }
                    }
                }
            });
            LocalDate localDate = this.minDate;
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            final SimpleAdapter simpleAdapter = new SimpleAdapter(this, localDate, maxDate, this.onClickDateCallBack);
            recyclerView.setAdapter(simpleAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            w45 w45Var = w45.a;
            LocalDate localDate2 = this.minDate;
            LocalDate localDate3 = this.selectDate;
            if (localDate3 == null) {
                localDate3 = this.maxDate;
            }
            Intrinsics.checkNotNull(localDate3);
            recyclerView.scrollToPosition(w45Var.b(localDate2, localDate3));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                BloodOxygenViewModel bloodOxygenViewModel = (BloodOxygenViewModel) new ViewModelProvider(activity).get(BloodOxygenViewModel.class);
                this.weekDataViewModel = bloodOxygenViewModel;
                Intrinsics.checkNotNull(bloodOxygenViewModel);
                bloodOxygenViewModel.B(this.ssoid);
                BloodOxygenViewModel bloodOxygenViewModel2 = this.weekDataViewModel;
                Intrinsics.checkNotNull(bloodOxygenViewModel2);
                bloodOxygenViewModel2.A(ny0.INSTANCE.d(), System.currentTimeMillis(), 4).observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.ym2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CalendarPanelFragment.initView$lambda$2$lambda$1$lambda$0(this.i, simpleAdapter, (List) obj);
                    }
                }));
            }
        }
    }

    public final void setSelectDate(@Nullable LocalDate localDate) {
        this.selectDate = localDate;
    }

    public /* synthetic */ CalendarPanelFragment(String str, LocalDate localDate, Long l, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : localDate, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarPanelFragment(@Nullable String str, @Nullable LocalDate localDate, @Nullable Long l, @Nullable Function1<? super LocalDate, Unit> function1) {
        this.ssoid = str;
        this.selectDate = localDate;
        this.earliestTime = l;
        this.onClickDateCallBack = function1;
        this.minDate = ny0.INSTANCE.c();
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    }
}

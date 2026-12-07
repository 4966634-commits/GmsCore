package com.heytap.health.wrist_temperature.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.util.Log;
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
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.R$array;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.wrist_temperature.R$color;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag;
import com.heytap.health.wrist_temperature.viewmodel.WristCalendarViewModel;
import com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.uv7;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u0003678BF\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u001e\u0010)\u001a\n (*\u0004\u0018\u00010\u00050\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010 R\u001e\u0010*\u001a\n (*\u0004\u0018\u00010\u00050\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010 R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lcom/oplus/aiunit/vision/fra;", "", "ssoid", "Ljava/time/LocalDate;", "selectDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "parent", "initInflateView", "(Landroid/view/View;)V", "panelView", "initView", "", "lastDataTime", "callBack", "(Ljava/lang/Long;)V", "firstDataTime", "", "object", "(Ljava/lang/Long;Ljava/lang/Object;)V", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", "setSelectDate", "(Ljava/time/LocalDate;)V", "Lkotlin/jvm/functions/Function1;", "getOnClickDateCallBack", "()Lkotlin/jvm/functions/Function1;", "kotlin.jvm.PlatformType", "minDate", "maxDate", "Lcom/heytap/health/wrist_temperature/viewmodel/WristStoreViewMode;", "wristStoreViewMode", "Lcom/heytap/health/wrist_temperature/viewmodel/WristStoreViewMode;", "getWristStoreViewMode", "()Lcom/heytap/health/wrist_temperature/viewmodel/WristStoreViewMode;", "setWristStoreViewMode", "(Lcom/heytap/health/wrist_temperature/viewmodel/WristStoreViewMode;)V", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTCalendarPanelFrag extends COUIPanelFragment implements fra {

    @NotNull
    public static final String TAG = "WristTCalendarPanelFrag";
    private RecyclerView mRecyclerView;
    private LocalDate maxDate;
    private LocalDate minDate;

    @Nullable
    private final Function1<LocalDate, Unit> onClickDateCallBack;

    @Nullable
    private LocalDate selectDate;

    @Nullable
    private final String ssoid;
    public WristStoreViewMode wristStoreViewMode;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001BD\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012#\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u000b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010$\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "firstDataDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/km2;", "u", "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleHolder;", "holder", "position", "w", "(Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleHolder;I)V", "getItemCount", "()I", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "data", "y", "(Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "j", "k", "t", "()Ljava/time/LocalDate;", "z", "(Ljava/time/LocalDate;)V", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/jvm/functions/Function1;", "v", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", "n", "Ljava/util/Map;", "dataMap", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public LocalDate firstDataDate;

        /* renamed from: l, reason: from kotlin metadata */
        @Nullable
        public final Function1<LocalDate, Unit> onClickDateCallBack;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final uv7 monthViewBuilder;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public Map<LocalDate, WristTemperatureStat> dataMap;
        public final /* synthetic */ WristTCalendarPanelFrag o;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ WristTCalendarPanelFrag b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0461a implements a.c {
                public final /* synthetic */ SimpleAdapter a;

                public C0461a(SimpleAdapter simpleAdapter) {
                    this.a = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Intrinsics.checkNotNullParameter(date, "date");
                    f2b.o(WristTCalendarPanelFrag.TAG, "date: " + date);
                    if (date.isAfter(LocalDate.now()) || date.isBefore(this.a.getFirstDataDate())) {
                        return;
                    }
                    Function1<LocalDate, Unit> function1V = this.a.v();
                    if (function1V != null) {
                        function1V.invoke(date);
                    }
                    pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", date.toString()).b();
                }
            }

            public a(WristTCalendarPanelFrag wristTCalendarPanelFrag) {
                this.b = wristTCalendarPanelFrag;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_wrist_temp_view_month;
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
                com.heytap.health.base.view.calendar.b bVar = new com.heytap.health.base.view.calendar.b(context, dayParentView.getContext().getColor(R$color.health_wrist_temperature_calendar_data), new RectF(fA, fA, fA, fA));
                bVar.setOnClickDayListener(new C0461a(SimpleAdapter.this));
                return bVar;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                WristTemperatureStat wristTemperatureStat = (WristTemperatureStat) SimpleAdapter.this.dataMap.get(actualDay);
                boolean z = true;
                boolean z2 = !(wristTemperatureStat != null && wristTemperatureStat.getDayBaseLineWristTemperature() == 0);
                if (dayView instanceof com.heytap.health.base.view.calendar.b) {
                    com.heytap.health.base.view.calendar.b bVar = (com.heytap.health.base.view.calendar.b) dayView;
                    if (!actualDay.isBefore(SimpleAdapter.this.getFirstDataDate()) && !actualDay.isAfter(LocalDate.now())) {
                        z = false;
                    }
                    bVar.A(z, z2, actualDay, this.b.getSelectDate() != null ? actualDay.isEqual(this.b.getSelectDate()) : false);
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(firstDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "MMM"));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SimpleAdapter(@NotNull WristTCalendarPanelFrag wristTCalendarPanelFrag, @NotNull LocalDate minDate, @NotNull LocalDate maxDate, @Nullable LocalDate firstDataDate, Function1<? super LocalDate, Unit> function1) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            Intrinsics.checkNotNullParameter(firstDataDate, "firstDataDate");
            this.o = wristTCalendarPanelFrag;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.firstDataDate = firstDataDate;
            this.onClickDateCallBack = function1;
            this.monthViewBuilder = new uv7(u(), false, 2, null);
            this.dataMap = new LinkedHashMap();
        }

        private final km2 u() {
            return new a(this.o);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return ((((this.maxDate.getYear() - this.minDate.getYear()) * 12) + this.maxDate.getMonthValue()) - this.minDate.getMonthValue()) + 1;
        }

        @NotNull
        /* renamed from: t, reason: from getter */
        public final LocalDate getFirstDataDate() {
            return this.firstDataDate;
        }

        @Nullable
        public final Function1<LocalDate, Unit> v() {
            return this.onClickDateCallBack;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.monthViewBuilder, this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void y(@NotNull Map<LocalDate, WristTemperatureStat> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.dataMap = data;
            notifyDataSetChanged();
        }

        public final void z(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.firstDataDate = localDate;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTCalendarPanelFrag$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        public final void H(@NotNull uv7 monthBuilder, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(monthBuilder, "monthBuilder");
            this.date = date;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            Intrinsics.checkNotNull(date);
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

    public WristTCalendarPanelFrag() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callBack$lambda$5(WristTCalendarPanelFrag wristTCalendarPanelFrag, SimpleAdapter simpleAdapter) {
        RecyclerView recyclerView = null;
        if (wristTCalendarPanelFrag.selectDate == null) {
            RecyclerView recyclerView2 = wristTCalendarPanelFrag.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.scrollToPosition(simpleAdapter.getJ() - 1);
            return;
        }
        RecyclerView recyclerView3 = wristTCalendarPanelFrag.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        LocalDate localDate = wristTCalendarPanelFrag.selectDate;
        Intrinsics.checkNotNull(localDate);
        int year = (localDate.getYear() - wristTCalendarPanelFrag.minDate.getYear()) * 12;
        LocalDate localDate2 = wristTCalendarPanelFrag.selectDate;
        Intrinsics.checkNotNull(localDate2);
        recyclerView.scrollToPosition((year + localDate2.getMonthValue()) - wristTCalendarPanelFrag.minDate.getMonthValue());
    }

    private final void initInflateView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            textView.setText(op9.d(System.currentTimeMillis(), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(R$string.health_wrist_temperature_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nwp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WristTCalendarPanelFrag.initInflateView$lambda$4(this.i, view);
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
    public static final void initInflateView$lambda$4(WristTCalendarPanelFrag wristTCalendarPanelFrag, View view) {
        Function1<LocalDate, Unit> function1 = wristTCalendarPanelFrag.onClickDateCallBack;
        if (function1 != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            function1.invoke(localDateNow);
        }
        pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$2$lambda$0(SimpleAdapter simpleAdapter, Map map) {
        Intrinsics.checkNotNull(map);
        simpleAdapter.y(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$2$lambda$1(SimpleAdapter simpleAdapter, WristTCalendarPanelFrag wristTCalendarPanelFrag, Long l) {
        Intrinsics.checkNotNull(l);
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(l.longValue()), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNull(localDate);
        simpleAdapter.z(localDate);
        LocalDate localDate2 = wristTCalendarPanelFrag.selectDate;
        wristTCalendarPanelFrag.selectDate = localDate2 != null ? (LocalDate) RangesKt.coerceAtLeast(localDate2, localDate) : null;
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(@Nullable Long lastDataTime) {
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

    @NotNull
    public final WristStoreViewMode getWristStoreViewMode() {
        WristStoreViewMode wristStoreViewMode = this.wristStoreViewMode;
        if (wristStoreViewMode != null) {
            return wristStoreViewMode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wristStoreViewMode");
        return null;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable final View panelView) throws Resources.NotFoundException {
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
        WristCalendarViewModel wristCalendarViewModel = (WristCalendarViewModel) new ViewModelProvider(this).get(WristCalendarViewModel.class);
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_wristtemp_view_calendar, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            initInflateView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.mRecyclerView = recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o(WristTCalendarPanelFrag.TAG, "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag.SimpleHolder");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition2 = recyclerView2.findViewHolderForLayoutPosition(iFindLastVisibleItemPosition);
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition2, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag.SimpleHolder");
                    WristTCalendarPanelFrag.SimpleHolder simpleHolder = (WristTCalendarPanelFrag.SimpleHolder) viewHolderFindViewHolderForLayoutPosition2;
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((WristTCalendarPanelFrag.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o(WristTCalendarPanelFrag.TAG, "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "yyyy"));
                        }
                    }
                    if (simpleHolder.getDate() != null) {
                        View view = viewInflate;
                        View view2 = panelView;
                        TextView textView2 = (TextView) view.findViewById(R$id.back_to_today);
                        Context context = view2.getContext();
                        Intrinsics.checkNotNull(context);
                        textView2.setTextColor(context.getColor(com.heytap.health.health_base.R$color.health_base_black_85alpha));
                    }
                }
            });
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            LocalDate minDate2 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
            final SimpleAdapter simpleAdapter = new SimpleAdapter(this, minDate, maxDate, minDate2, this.onClickDateCallBack);
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(simpleAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            RecyclerView recyclerView3 = this.mRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setLayoutManager(linearLayoutManager);
            int year = (((LocalDate.now().getYear() - this.minDate.getYear()) * 12) + LocalDate.now().getMonthValue()) - this.minDate.getMonthValue();
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView4 = null;
            }
            recyclerView4.scrollToPosition(year);
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                wristCalendarViewModel.s().observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.owp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WristTCalendarPanelFrag.initView$lambda$3$lambda$2$lambda$0(simpleAdapter, (Map) obj);
                    }
                }));
                String str = this.ssoid;
                if (str == null) {
                    WristCalendarViewModel.v(wristCalendarViewModel, null, 1, null);
                    setWristStoreViewMode(new WristStoreViewMode());
                    getWristStoreViewMode().p(this);
                    return;
                }
                Log.e(TAG, "is folk ssoid is " + str);
                wristCalendarViewModel.u(this.ssoid);
                wristCalendarViewModel.t().observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.pwp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WristTCalendarPanelFrag.initView$lambda$3$lambda$2$lambda$1(simpleAdapter, this, (Long) obj);
                    }
                }));
                wristCalendarViewModel.r(this.ssoid);
            }
        }
    }

    public final void setSelectDate(@Nullable LocalDate localDate) {
        this.selectDate = localDate;
    }

    public final void setWristStoreViewMode(@NotNull WristStoreViewMode wristStoreViewMode) {
        Intrinsics.checkNotNullParameter(wristStoreViewMode, "<set-?>");
        this.wristStoreViewMode = wristStoreViewMode;
    }

    public /* synthetic */ WristTCalendarPanelFrag(String str, LocalDate localDate, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : localDate, (i & 4) != 0 ? null : function1);
    }

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(@Nullable Long firstDataTime, @Nullable Object object) {
        LocalDate localDate;
        Log.i(TAG, "callBack: " + firstDataTime);
        Intrinsics.checkNotNull(firstDataTime);
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(firstDataTime.longValue()), ZoneId.systemDefault()).toLocalDate();
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTCalendarPanelFrag.SimpleAdapter");
        final SimpleAdapter simpleAdapter = (SimpleAdapter) adapter;
        LocalDate localDate3 = this.selectDate;
        if (localDate3 != null) {
            Intrinsics.checkNotNull(localDate2);
            localDate = (LocalDate) RangesKt.coerceAtLeast(localDate3, localDate2);
        } else {
            localDate = null;
        }
        this.selectDate = localDate;
        Intrinsics.checkNotNull(localDate2);
        simpleAdapter.z(localDate2);
        simpleAdapter.notifyDataSetChanged();
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.post(new Runnable() { // from class: com.oplus.aiunit.vision.mwp
            @Override // java.lang.Runnable
            public final void run() {
                WristTCalendarPanelFrag.callBack$lambda$5(this.i, simpleAdapter);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WristTCalendarPanelFrag(@Nullable String str, @Nullable LocalDate localDate, @Nullable Function1<? super LocalDate, Unit> function1) {
        this.ssoid = str;
        this.selectDate = localDate;
        this.onClickDateCallBack = function1;
        this.minDate = LocalDate.of(2023, 1, 1);
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    }
}

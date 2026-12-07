package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment;
import com.oplus.aiunit.vision.aec;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.li2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.t45;
import com.oplus.aiunit.vision.x45;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 &2\u00020\u0001:\u0004'()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR\u001e\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "parent", "", "inflateTextView", "(Landroid/view/View;)V", "panelView", "initView", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "minDate", "Ljava/time/LocalDate;", "maxDate", "firstDataDate", "localDate", "getLocalDate", "()Ljava/time/LocalDate;", "setLocalDate", "(Ljava/time/LocalDate;)V", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "onClickDateListener", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "getOnClickDateListener", "()Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;)V", "", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "allMonthDataMap", "Ljava/util/Map;", "getAllMonthDataMap", "()Ljava/util/Map;", "setAllMonthDataMap", "(Ljava/util/Map;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "b", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "CalendarPanelFragment";

    @NotNull
    private Map<Long, CSData> allMonthDataMap;

    @NotNull
    private LocalDate localDate;

    @Nullable
    private b onClickDateListener;
    private LocalDate minDate = LocalDate.of(2022, 1, 1);
    private LocalDate maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    private LocalDate firstDataDate = LocalDate.of(2022, 1, 1);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "onClickDateListener", "<init>", "(Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleHolder;", "holder", "position", "", "u", "(Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "()I", "Lcom/oplus/aiunit/vision/aec;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/aec;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "getMinDate", "()Ljava/time/LocalDate;", "j", "k", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "t", "()Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;)V", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/aec;", "monthView", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public b onClickDateListener;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final aec monthView;
        public final /* synthetic */ CalendarPanelFragment m;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ CalendarPanelFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0331a implements a.c {
                public final /* synthetic */ CalendarPanelFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0331a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                    this.a = calendarPanelFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    b onClickDateListener;
                    Intrinsics.checkNotNullParameter(date, "date");
                    if (date.isAfter(LocalDate.now()) || date.isBefore(this.a.firstDataDate) || (onClickDateListener = this.b.getOnClickDateListener()) == null) {
                        return;
                    }
                    onClickDateListener.a(date);
                }
            }

            public a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                this.a = calendarPanelFragment;
                this.b = simpleAdapter;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_cs_view_month_layout;
            }

            @Override // com.oplus.aiunit.vision.km2
            public Integer b() {
                return super.b();
            }

            @Override // com.oplus.aiunit.vision.km2
            public com.heytap.health.base.view.calendar.a c(View dayParentView) {
                Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
                float fA = oth.a(dayParentView.getContext(), 5.0f);
                Context context = dayParentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                li2 li2Var = new li2(context, new RectF(fA, fA, fA, fA));
                li2Var.setOnClickDayListener(new C0331a(this.a, this.b));
                return li2Var;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                CSData cSData = this.a.getAllMonthDataMap().get(Long.valueOf(x45.b(actualDay)));
                int i = 0;
                if (cSData != null && !cSData.isNullData()) {
                    i = cSData.isGood() ? 1 : cSData.isHeavy() ? 4 : 2;
                }
                if (dayView instanceof li2) {
                    li2 li2Var = (li2) dayView;
                    li2Var.B(actualDay.isEqual(this.a.getLocalDate()));
                    li2Var.A(i, actualDay);
                    if (actualDay.isAfter(LocalDate.now()) || actualDay.isBefore(this.a.firstDataDate)) {
                        li2Var.z(Color.parseColor("#0A000000"), Color.parseColor("#26000000"));
                    } else if (actualDay.isEqual(LocalDate.now())) {
                        String string = jf8.a().getString(R$string.lib_base_today_short_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        li2Var.C(string);
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                TextView textView = (TextView) monthParentView.findViewById(R$id.month_value);
                textView.setText(op9.d(t45.INSTANCE.e(firstDayOfMonth), "MMM"));
            }
        }

        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, b bVar) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.m = calendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateListener = bVar;
            this.monthView = s();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getFinalCount() {
            return t45.INSTANCE.b(this.minDate, this.maxDate) + 1;
        }

        public final aec s() {
            return new aec(new a(this.m, this));
        }

        public final void setOnClickDateListener(@Nullable b bVar) {
            this.onClickDateListener = bVar;
        }

        @Nullable
        /* renamed from: t, reason: from getter */
        public final b getOnClickDateListener() {
            return this.onClickDateListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(this.monthView.a(parent), this.monthView);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lcom/oplus/aiunit/vision/aec;", "monthView", "<init>", "(Landroid/view/View;Lcom/oplus/aiunit/vision/aec;)V", "Ljava/time/LocalDate;", "date", "", "H", "(Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/aec;", "j", "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SimpleHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final aec monthView;

        /* renamed from: j, reason: from kotlin metadata */
        @Nullable
        public LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleHolder(@NotNull View itemView, @NotNull aec monthView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(monthView, "monthView");
            this.monthView = monthView;
        }

        @Nullable
        /* renamed from: G, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final void H(@Nullable LocalDate date) {
            this.date = date;
            aec aecVar = this.monthView;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            Intrinsics.checkNotNull(date);
            aecVar.b((ViewGroup) view, date);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull LocalDate date);
    }

    public CalendarPanelFragment() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.localDate = localDateNow;
        this.allMonthDataMap = new LinkedHashMap();
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            textView.setText(op9.d(x45.b(this.localDate), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_back_to_today));
        }
        View viewFindViewById = parent.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        final RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$1(recyclerView, this, view);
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
    public static final void inflateTextView$lambda$1(RecyclerView recyclerView, CalendarPanelFragment calendarPanelFragment, View view) {
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        f2b.o("CalendarPanelFragment", "click backToday:" + ((adapter != null ? adapter.getFinalCount() : 1) - 1));
        b bVar = calendarPanelFragment.onClickDateListener;
        if (bVar != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            bVar.a(localDateNow);
        }
    }

    @NotNull
    public final Map<Long, CSData> getAllMonthDataMap() {
        return this.allMonthDataMap;
    }

    @NotNull
    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    @Nullable
    public final b getOnClickDateListener() {
        return this.onClickDateListener;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        if (getActivity() instanceof CervicalSpineActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity");
            CervicalSpineActivity cervicalSpineActivity = (CervicalSpineActivity) activity;
            this.allMonthDataMap.putAll(cervicalSpineActivity.ta());
            long mFirstDataTime = cervicalSpineActivity.getMFirstDataTime();
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            this.firstDataDate = x45.c(RangesKt.coerceAtLeast(mFirstDataTime, x45.b(minDate)));
        }
        LocalDate localDate = this.localDate;
        LocalDate firstDataDate = this.firstDataDate;
        Intrinsics.checkNotNullExpressionValue(firstDataDate, "firstDataDate");
        this.localDate = (LocalDate) RangesKt.coerceAtLeast(localDate, firstDataDate);
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_cs_view__calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("CalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("CalendarPanelFragment", "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(t45.INSTANCE.e(date), "yyyy"));
                        }
                    }
                }
            });
            LocalDate minDate2 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            recyclerView.setAdapter(new SimpleAdapter(this, minDate2, maxDate, this.onClickDateListener));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            t45.Companion companion = t45.INSTANCE;
            LocalDate minDate3 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate3, "minDate");
            recyclerView.scrollToPosition(companion.b(minDate3, this.localDate));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
    }

    public final void setAllMonthDataMap(@NotNull Map<Long, CSData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.allMonthDataMap = map;
    }

    public final void setLocalDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.localDate = localDate;
    }

    public final void setOnClickDateListener(@Nullable b bVar) {
        this.onClickDateListener = bVar;
    }
}

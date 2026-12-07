package com.heytap.health.daily.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.daily.R$color;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.CalendarPanelFragment;
import com.oplus.aiunit.vision.c04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 &2\u00020\u0001:\u0004'()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR\u001e\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "parent", "", "inflateTextView", "(Landroid/view/View;)V", "panelView", "initView", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "minDate", "Ljava/time/LocalDate;", "maxDate", "firstDataDate", "localDate", "getLocalDate", "()Ljava/time/LocalDate;", "setLocalDate", "(Ljava/time/LocalDate;)V", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "onClickDateListener", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "getOnClickDateListener", "()Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;)V", "", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "allMonthDataMap", "Ljava/util/Map;", "getAllMonthDataMap", "()Ljava/util/Map;", "setAllMonthDataMap", "(Ljava/util/Map;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "b", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "CalendarPanelFragment";

    @NotNull
    private Map<Long, ConsumptionCompareData> allMonthDataMap;

    @NotNull
    private LocalDate localDate;

    @Nullable
    private b onClickDateListener;
    private LocalDate minDate = LocalDate.of(2015, 1, 1);
    private LocalDate maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    private LocalDate firstDataDate = LocalDate.of(2015, 1, 1);

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "onClickDateListener", "<init>", "(Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;)V", "Lcom/oplus/aiunit/vision/km2;", "y", "()Lcom/oplus/aiunit/vision/km2;", "firstDayOfMonth", "", "x", "(Ljava/time/LocalDate;)Ljava/lang/String;", "", "u", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "C", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleHolder;", "holder", "position", "", "B", "(Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "", "timestamp", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "w", "(J)Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "date", "v", "(Ljava/time/LocalDate;)I", "startDate", "endDate", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "getMinDate", "()Ljava/time/LocalDate;", "j", "k", "Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "z", "()Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;)V", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCalendarPanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleAdapter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,299:1\n536#2:300\n521#2,6:301\n536#2:307\n521#2,6:308\n*S KotlinDebug\n*F\n+ 1 CalendarPanelFragment.kt\ncom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleAdapter\n*L\n255#1:300\n255#1:301,6\n262#1:307\n262#1:308,6\n*E\n"})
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
        public final uv7 monthViewBuilder;
        public final /* synthetic */ CalendarPanelFragment m;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ CalendarPanelFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.daily.ui.fragment.CalendarPanelFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0333a implements a.c {
                public final /* synthetic */ CalendarPanelFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0333a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                    this.a = calendarPanelFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Intrinsics.checkNotNullParameter(date, "date");
                    if (date.isAfter(LocalDate.now()) || date.isBefore(this.a.firstDataDate)) {
                        return;
                    }
                    pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", date.toString()).b();
                    b onClickDateListener = this.b.getOnClickDateListener();
                    if (onClickDateListener != null) {
                        onClickDateListener.a(date);
                    }
                }
            }

            public a(CalendarPanelFragment calendarPanelFragment, SimpleAdapter simpleAdapter) {
                this.a = calendarPanelFragment;
                this.b = simpleAdapter;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_daily_consumption_view_month_layout;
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
                c04 c04Var = new c04(context, new RectF(fA, fA, fA, fA));
                c04Var.setOnClickDayListener(new C0333a(this.a, this.b));
                return c04Var;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                this.a.getAllMonthDataMap();
                ConsumptionCompareData consumptionCompareDataW = this.b.w(u45.INSTANCE.y(actualDay));
                float fCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((consumptionCompareDataW != null ? Double.valueOf(consumptionCompareDataW.getCalorie()) : Float.valueOf(0.0f)).floatValue() / (consumptionCompareDataW != null ? consumptionCompareDataW.getCalorieGoal() : 1), 1.0f), 0.0f);
                if (dayView instanceof c04) {
                    c04 c04Var = (c04) dayView;
                    c04Var.C(actualDay.isEqual(this.a.getLocalDate()));
                    c04Var.B(fCoerceAtLeast, actualDay);
                    if (actualDay.isAfter(LocalDate.now()) || actualDay.isBefore(this.a.firstDataDate)) {
                        c04Var.A(xt7.b(R$color.health_daily_0A000000), xt7.b(R$color.health_daily_26000000));
                    }
                    if (Intrinsics.areEqual(actualDay, LocalDate.now())) {
                        String string = jf8.a().getString(R$string.lib_base_today_short_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c04Var.D(string);
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                TextView textView = (TextView) monthParentView.findViewById(R$id.month_value);
                TextView textView2 = (TextView) monthParentView.findViewById(R$id.congratulation);
                textView.setText(op9.d(u45.INSTANCE.p(firstDayOfMonth), "MMM"));
                if (textView2 != null) {
                    textView2.setText(this.b.x(firstDayOfMonth));
                }
            }
        }

        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, b bVar) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.m = calendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateListener = bVar;
            this.monthViewBuilder = new uv7(y(), false, 2, null);
        }

        private final int u() {
            LocalDate localDateNow = LocalDate.now();
            u45.Companion companion = u45.INSTANCE;
            Intrinsics.checkNotNull(localDateNow);
            ConsumptionCompareData consumptionCompareDataW = w(companion.y(localDateNow));
            int i = 0;
            while (consumptionCompareDataW != null && consumptionCompareDataW.getCalorie() >= consumptionCompareDataW.getCalorieGoal() && consumptionCompareDataW.getCalorieGoal() > 0) {
                i++;
                u45.Companion companion2 = u45.INSTANCE;
                Intrinsics.checkNotNull(localDateNow);
                LocalDate localDateNow2 = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                if (!companion2.w(localDateNow, localDateNow2)) {
                    return i;
                }
                localDateNow = localDateNow.minusDays(1L);
                Intrinsics.checkNotNull(localDateNow);
                consumptionCompareDataW = w(companion2.y(localDateNow));
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String x(LocalDate firstDayOfMonth) {
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            if (!companion.w(firstDayOfMonth, localDateNow)) {
                String strE = xt7.e(R$plurals.health_daily_reach_goal_day, v(firstDayOfMonth), Integer.valueOf(v(firstDayOfMonth)), Integer.valueOf(companion.n(firstDayOfMonth)));
                Intrinsics.checkNotNullExpressionValue(strE, "findQuantityString(...)");
                return strE;
            }
            int iU = u();
            LocalDate localDateNow2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
            if (w(companion.y(localDateNow2)) == null || iU == 0) {
                String strE2 = xt7.e(R$plurals.health_daily_reach_goal_day, v(firstDayOfMonth), Integer.valueOf(v(firstDayOfMonth)), Integer.valueOf(companion.n(firstDayOfMonth)));
                Intrinsics.checkNotNull(strE2);
                return strE2;
            }
            String strE3 = xt7.e(R$plurals.health_daily_reach_goal_day_continue, iU, Integer.valueOf(iU));
            Intrinsics.checkNotNull(strE3);
            return strE3;
        }

        private final km2 y() {
            return new a(this.m, this);
        }

        public final int A(LocalDate startDate, LocalDate endDate) {
            Map<Long, ConsumptionCompareData> allMonthDataMap = this.m.getAllMonthDataMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, ConsumptionCompareData> entry : allMonthDataMap.entrySet()) {
                u45.Companion companion = u45.INSTANCE;
                if (companion.v(startDate, endDate, companion.z(entry.getKey().longValue()))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (((ConsumptionCompareData) entry2.getValue()).getCalorie() > AudioStats.AUDIO_AMPLITUDE_NONE && ((ConsumptionCompareData) entry2.getValue()).getCalorieGoal() > 0 && ((ConsumptionCompareData) entry2.getValue()).getCalorie() >= ((ConsumptionCompareData) entry2.getValue()).getCalorieGoal()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return RangesKt.coerceAtLeast(linkedHashMap2.size(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.monthViewBuilder, this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return u45.INSTANCE.b(this.minDate, this.maxDate) + 1;
        }

        public final void setOnClickDateListener(@Nullable b bVar) {
            this.onClickDateListener = bVar;
        }

        public final int v(LocalDate date) {
            LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            LocalDate localDateWith2 = date.with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
            return A(localDateWith, localDateWith2);
        }

        public final ConsumptionCompareData w(long timestamp) {
            return this.m.getAllMonthDataMap().get(Long.valueOf(timestamp));
        }

        @Nullable
        /* renamed from: z, reason: from getter */
        public final b getOnClickDateListener() {
            return this.onClickDateListener;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/CalendarPanelFragment$b;", "", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            textView.setText(op9.d(u45.INSTANCE.y(this.localDate), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(com.heytap.health.daily.R$string.health_daily_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$1(this.i, view);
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
    public static final void inflateTextView$lambda$1(CalendarPanelFragment calendarPanelFragment, View view) {
        b bVar = calendarPanelFragment.onClickDateListener;
        if (bVar != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            bVar.a(localDateNow);
        }
        pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
    }

    @NotNull
    public final Map<Long, ConsumptionCompareData> getAllMonthDataMap() {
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
        if (getActivity() instanceof ConsumptionHistoryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.ConsumptionHistoryActivity");
            ConsumptionHistoryActivity consumptionHistoryActivity = (ConsumptionHistoryActivity) activity;
            this.allMonthDataMap = consumptionHistoryActivity.ra();
            u45.Companion companion = u45.INSTANCE;
            long firstDataTime = consumptionHistoryActivity.getFirstDataTime();
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            this.firstDataDate = companion.z(RangesKt.coerceAtLeast(firstDataTime, companion.y(minDate)));
        }
        LocalDate localDate = this.localDate;
        LocalDate firstDataDate = this.firstDataDate;
        Intrinsics.checkNotNullExpressionValue(firstDataDate, "firstDataDate");
        this.localDate = (LocalDate) RangesKt.coerceAtLeast(localDate, firstDataDate);
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_daily_consumption_view__calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.daily.ui.fragment.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("CalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.daily.ui.fragment.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("CalendarPanelFragment", "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(u45.INSTANCE.p(date), "yyyy"));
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
            u45.Companion companion2 = u45.INSTANCE;
            LocalDate minDate3 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate3, "minDate");
            recyclerView.scrollToPosition(companion2.b(minDate3, this.localDate));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
    }

    public final void setAllMonthDataMap(@NotNull Map<Long, ConsumptionCompareData> map) {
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

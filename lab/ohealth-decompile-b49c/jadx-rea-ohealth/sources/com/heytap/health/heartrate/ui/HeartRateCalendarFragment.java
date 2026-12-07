package com.heytap.health.heartrate.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.health_base.R$color;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.ui.HeartRateCalendarFragment;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u79;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.x39;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collection;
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

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 <2\u00020\u0001:\u0004=>?@B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010'\u001a\n &*\u0004\u0018\u00010\u00100\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010)\u001a\n &*\u0004\u0018\u00010\u00100\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010(R\u001c\u00103\u001a\b\u0018\u000102R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u00106\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "timestamp", "", "dayFragment", "<init>", "(JZ)V", "", "initData", "()V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleEntry;", "candleListData", "mapData", "(Ljava/util/List;)V", "Ljava/time/LocalDate;", "startDate", "endDate", "", "getDateRangeMonths", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "panelView", "initView", "J", "getTimestamp", "()J", "setTimestamp", "(J)V", "Z", "getDayFragment", "()Z", "setDayFragment", "(Z)V", "kotlin.jvm.PlatformType", "minDate", "Ljava/time/LocalDate;", "maxDate", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "mViewModel", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "startBorder", "localDate", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleAdapter;", "mAdapter", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleAdapter;", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "onClickDateListener", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "getOnClickDateListener", "()Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "b", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateCalendarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateCalendarFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateCalendarFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,295:1\n774#2:296\n865#2,2:297\n1491#2:299\n1516#2,3:300\n1519#2,3:310\n382#3,7:303\n*S KotlinDebug\n*F\n+ 1 HeartRateCalendarFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateCalendarFragment\n*L\n149#1:296\n149#1:297,2\n152#1:299\n152#1:300,3\n152#1:310,3\n152#1:303,7\n*E\n"})
/* loaded from: classes10.dex */
public final class HeartRateCalendarFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "CalendarPanelFragment";
    private boolean dayFragment;

    @NotNull
    private LocalDate localDate;

    @Nullable
    private SimpleAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private HeartRateCardViewModel mViewModel;
    private LocalDate maxDate;
    private LocalDate minDate;

    @Nullable
    private b onClickDateListener;

    @NotNull
    private LocalDate startBorder;
    private long timestamp;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001e\u001a\u00020\u00152\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "onClickDateListener", "<init>", "(Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;)V", "Lcom/oplus/aiunit/vision/km2;", "t", "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleHolder;", "holder", "position", "", "v", "(Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleHolder;I)V", "getItemCount", "()I", "", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleEntry;", "data", "x", "(Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "getMinDate", "()Ljava/time/LocalDate;", "j", "getMaxDate", "k", "Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "u", "()Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "setOnClickDateListener", "(Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;)V", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Map;", "dataMap", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public Map<LocalDate, ? extends List<? extends TimeStampedCandleEntry>> dataMap;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final uv7 monthViewBuilder;
        public final /* synthetic */ HeartRateCalendarFragment n;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ HeartRateCalendarFragment a;
            public final /* synthetic */ SimpleAdapter b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.heartrate.ui.HeartRateCalendarFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0351a implements a.c {
                public final /* synthetic */ HeartRateCalendarFragment a;
                public final /* synthetic */ SimpleAdapter b;

                public C0351a(HeartRateCalendarFragment heartRateCalendarFragment, SimpleAdapter simpleAdapter) {
                    this.a = heartRateCalendarFragment;
                    this.b = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Intrinsics.checkNotNullParameter(date, "date");
                    if (date.isBefore(this.a.startBorder) || date.isAfter(LocalDate.now())) {
                        return;
                    }
                    b onClickDateListener = this.b.getOnClickDateListener();
                    if (onClickDateListener != null) {
                        onClickDateListener.a(date);
                    }
                    pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", date.toString()).b();
                }
            }

            public a(HeartRateCalendarFragment heartRateCalendarFragment, SimpleAdapter simpleAdapter) {
                this.a = heartRateCalendarFragment;
                this.b = simpleAdapter;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_heart_rate_calendar_month_layout;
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
                x39 x39Var = new x39(context, new RectF(fA, fA, fA, fA));
                x39Var.setOnClickDayListener(new C0351a(this.a, this.b));
                return x39Var;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                Collection collection = (Collection) this.b.dataMap.get(actualDay);
                float f = (collection == null || collection.isEmpty()) ? 0.0f : 1.0f;
                if (dayView instanceof x39) {
                    x39 x39Var = (x39) dayView;
                    x39Var.A(f, actualDay, this.a.localDate);
                    if (actualDay.isBefore(this.a.startBorder) || actualDay.isAfter(LocalDate.now())) {
                        x39Var.z(jf8.a().getColor(R$color.health_base_A000000), jf8.a().getColor(com.heytap.health.base.R$color.lib_base_color_text_disable));
                    } else if (actualDay.isEqual(LocalDate.now())) {
                        String string = jf8.a().getString(R$string.lib_base_today_short_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        x39Var.B(string);
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(firstDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "MMM"));
            }
        }

        public SimpleAdapter(@NotNull HeartRateCalendarFragment heartRateCalendarFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, b bVar) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.n = heartRateCalendarFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateListener = bVar;
            this.dataMap = new LinkedHashMap();
            this.monthViewBuilder = new uv7(t(), false, 2, null);
        }

        private final km2 t() {
            return new a(this.n, this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.n.getDateRangeMonths(this.minDate, this.maxDate) + 1;
        }

        public final void setOnClickDateListener(@Nullable b bVar) {
            this.onClickDateListener = bVar;
        }

        @Nullable
        /* renamed from: u, reason: from getter */
        public final b getOnClickDateListener() {
            return this.onClickDateListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.monthViewBuilder, this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void x(@NotNull Map<LocalDate, ? extends List<? extends TimeStampedCandleEntry>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.dataMap = data;
            notifyDataSetChanged();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateCalendarFragment$b;", "", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull LocalDate date);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    public HeartRateCalendarFragment() {
        this(0L, false, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDateRangeMonths(LocalDate startDate, LocalDate endDate) {
        return (((endDate.getYear() - startDate.getYear()) * 12) + endDate.getMonthValue()) - startDate.getMonthValue();
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            textView.setText(op9.d(this.localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(com.heytap.health.heartrate.R$string.health_heart_rate_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateCalendarFragment.inflateTextView$lambda$4(this.i, view);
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
    public static final void inflateTextView$lambda$4(HeartRateCalendarFragment heartRateCalendarFragment, View view) {
        b bVar = heartRateCalendarFragment.onClickDateListener;
        if (bVar != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            bVar.a(localDateNow);
        }
        pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
    }

    private final void initData() {
        HeartRateCardViewModel heartRateCardViewModel = (HeartRateCardViewModel) ViewModelProviders.of(requireActivity()).get(HeartRateCardViewModel.class);
        this.mViewModel = heartRateCardViewModel;
        HeartRateCardViewModel heartRateCardViewModel2 = null;
        if (heartRateCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            heartRateCardViewModel = null;
        }
        heartRateCardViewModel.F().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.h29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateCalendarFragment.initData$lambda$1(this.i, (u79) obj);
            }
        }));
        HeartRateCardViewModel heartRateCardViewModel3 = this.mViewModel;
        if (heartRateCardViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            heartRateCardViewModel3 = null;
        }
        if (heartRateCardViewModel3.F().getValue() == null) {
            HeartRateCardViewModel heartRateCardViewModel4 = this.mViewModel;
            if (heartRateCardViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                heartRateCardViewModel2 = heartRateCardViewModel4;
            }
            heartRateCardViewModel2.D(this.minDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), this.maxDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
            return;
        }
        HeartRateCardViewModel heartRateCardViewModel5 = this.mViewModel;
        if (heartRateCardViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            heartRateCardViewModel2 = heartRateCardViewModel5;
        }
        u79 value = heartRateCardViewModel2.F().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.heytap.health.heartrate.bean.HeartRateMinuteDataBean");
        u79 u79Var = value;
        if (!this.dayFragment) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(u79Var.c()), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            this.startBorder = localDate;
        }
        this.localDate = (LocalDate) RangesKt.coerceAtLeast(this.localDate, this.startBorder);
        List<TimeStampedCandleEntry> listF = u79Var.f();
        Intrinsics.checkNotNullExpressionValue(listF, "getTimeStampedCandleList(...)");
        mapData(listF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initData$lambda$1(HeartRateCalendarFragment heartRateCalendarFragment, u79 u79Var) {
        if (!heartRateCalendarFragment.dayFragment) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(u79Var.c()), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            heartRateCalendarFragment.startBorder = localDate;
        }
        heartRateCalendarFragment.localDate = (LocalDate) RangesKt.coerceAtLeast(heartRateCalendarFragment.localDate, heartRateCalendarFragment.startBorder);
        List<TimeStampedCandleEntry> listF = u79Var.f();
        Intrinsics.checkNotNullExpressionValue(listF, "getTimeStampedCandleList(...)");
        heartRateCalendarFragment.mapData(listF);
        return Unit.INSTANCE;
    }

    private final void mapData(List<? extends TimeStampedCandleEntry> candleListData) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : candleListData) {
            TimeStampedCandleEntry timeStampedCandleEntry = (TimeStampedCandleEntry) obj;
            if (timeStampedCandleEntry.getLow() != 0.0f && timeStampedCandleEntry.getHigh() != 0.0f) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedCandleEntry) obj2).getTimestamp()), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toLocalDate();
            Object arrayList2 = linkedHashMap.get(localDate);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(localDate, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        SimpleAdapter simpleAdapter = this.mAdapter;
        if (simpleAdapter != null) {
            simpleAdapter.x(linkedHashMap);
        }
    }

    public final boolean getDayFragment() {
        return this.dayFragment;
    }

    @Nullable
    public final b getOnClickDateListener() {
        return this.onClickDateListener;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        long j = this.timestamp;
        if (j != 0) {
            f2b.c("CalendarPanelFragment", "timestamp: " + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.timestamp), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            this.localDate = localDate;
        }
        if (this.timestamp == 0 && getActivity() != null) {
            f2b.o("CalendarPanelFragment", "onClickDateCallBack is null, activity is not null");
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
        RecyclerView recyclerView = null;
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_heart_rate_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView2 = (RecyclerView) viewFindViewById;
            this.mRecyclerView = recyclerView2;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView2 = null;
            }
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.heartrate.ui.HeartRateCalendarFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView3, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    f2b.o("CalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView3.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.heartrate.ui.HeartRateCalendarFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((HeartRateCalendarFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        long epochMilli = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                        f2b.o("CalendarPanelFragment", "recyclerView date: " + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
                        if (textView != null) {
                            textView.setText(op9.d(epochMilli, "yyyy"));
                        }
                    }
                }
            });
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            this.mAdapter = new SimpleAdapter(this, minDate, maxDate, this.onClickDateListener);
            RecyclerView recyclerView3 = this.mRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setAdapter(this.mAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setLayoutManager(linearLayoutManager);
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
        initData();
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView5;
        }
        LocalDate minDate2 = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
        recyclerView.scrollToPosition(getDateRangeMonths(minDate2, this.localDate));
    }

    public final void setDayFragment(boolean z) {
        this.dayFragment = z;
    }

    public final void setOnClickDateListener(@Nullable b bVar) {
        this.onClickDateListener = bVar;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public HeartRateCalendarFragment(long j, boolean z) {
        this.timestamp = j;
        this.dayFragment = z;
        this.minDate = LocalDate.of(2019, 1, 1);
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        LocalDate localDateOf = LocalDate.of(2019, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        this.startBorder = localDateOf;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.localDate = localDateNow;
    }

    public /* synthetic */ HeartRateCalendarFragment(long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? true : z);
    }
}

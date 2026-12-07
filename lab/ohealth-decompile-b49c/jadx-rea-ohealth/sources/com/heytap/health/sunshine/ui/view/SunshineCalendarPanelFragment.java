package com.heytap.health.sunshine.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.health_base.R$string;
import com.heytap.health.sunshine.R$id;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0003/01Bb\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R1\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u001e\u0010)\u001a\n (*\u0004\u0018\u00010\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u001e\u0010*\u001a\n (*\u0004\u0018\u00010\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0019R\u001a\u0010,\u001a\u00060+R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Ljava/time/LocalDate;", "selectDate", "", "earliestTime", "", "", "mapDate", "", "color", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Ljava/time/LocalDate;Ljava/lang/Long;Ljava/util/Map;ILkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "panelView", "initView", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", "setSelectDate", "(Ljava/time/LocalDate;)V", "Ljava/lang/Long;", "getEarliestTime", "()Ljava/lang/Long;", "Ljava/util/Map;", "getMapDate", "()Ljava/util/Map;", "I", "getColor", "()I", "Lkotlin/jvm/functions/Function1;", "kotlin.jvm.PlatformType", "minDate", "maxDate", "Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$b;", "mAdapter", "Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$b;", "Companion", "b", "SimpleHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SunshineCalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    private static final String TAG = "SunshineCalendarPanel";
    private final int color;

    @Nullable
    private final Long earliestTime;
    private b mAdapter;

    @NotNull
    private final Map<LocalDate, Float> mapDate;
    private LocalDate maxDate;
    private LocalDate minDate;

    @Nullable
    private final Function1<LocalDate, Unit> onClickDateCallBack;

    @Nullable
    private LocalDate selectDate;
    public static final int $stable = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B<\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010!\u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R4\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/km2;", "u", "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$SimpleHolder;", "holder", "position", "w", "(Lcom/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "()I", "", "", "data", "selectColor", "y", "(Ljava/util/Map;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "j", "k", "Lkotlin/jvm/functions/Function1;", "v", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/uv7;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/Map;", "n", "I", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.Adapter<SimpleHolder> {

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
        public Map<LocalDate, Float> data;

        /* renamed from: n, reason: from kotlin metadata */
        public int selectColor;
        public final /* synthetic */ SunshineCalendarPanelFragment o;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$b$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ SunshineCalendarPanelFragment b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/sunshine/ui/view/SunshineCalendarPanelFragment$b$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment$b$a$a, reason: collision with other inner class name */
            public static final class C0399a implements a.c {
                public final /* synthetic */ SunshineCalendarPanelFragment a;
                public final /* synthetic */ b b;

                public C0399a(SunshineCalendarPanelFragment sunshineCalendarPanelFragment, b bVar) {
                    this.a = sunshineCalendarPanelFragment;
                    this.b = bVar;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Function1<LocalDate, Unit> function1V;
                    Intrinsics.checkNotNullParameter(date, "date");
                    if ((this.a.getEarliestTime() != null && date.isBefore(z45.t(this.a.getEarliestTime().longValue()))) || date.isAfter(LocalDate.now()) || (function1V = this.b.v()) == null) {
                        return;
                    }
                    function1V.invoke(date);
                }
            }

            public a(SunshineCalendarPanelFragment sunshineCalendarPanelFragment) {
                this.b = sunshineCalendarPanelFragment;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_sunshine_calendar_month_layout;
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
                com.heytap.health.base.view.calendar.b bVar = new com.heytap.health.base.view.calendar.b(context, b.this.selectColor, new RectF(fA, fA, fA, fA));
                bVar.setOnClickDayListener(new C0399a(this.b, b.this));
                return bVar;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Float f;
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                boolean zAreEqual = Intrinsics.areEqual(actualDay, this.b.getSelectDate());
                Map map = b.this.data;
                float fFloatValue = (map == null || (f = (Float) map.get(actualDay)) == null) ? 0.0f : f.floatValue();
                if (dayView instanceof com.heytap.health.base.view.calendar.b) {
                    ((com.heytap.health.base.view.calendar.b) dayView).z(actualDay.isAfter(LocalDate.now()) || (this.b.getEarliestTime() != null && actualDay.isBefore(z45.t(this.b.getEarliestTime().longValue()))), fFloatValue, actualDay, zAreEqual);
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
        public b(@NotNull SunshineCalendarPanelFragment sunshineCalendarPanelFragment, @NotNull LocalDate minDate, @Nullable LocalDate maxDate, Function1<? super LocalDate, Unit> function1) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.o = sunshineCalendarPanelFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.onClickDateCallBack = function1;
            this.monthViewBuilder = new uv7(u(), false, 2, null);
        }

        private final km2 u() {
            return new a(this.o);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getFinalCount() {
            return w45.a.b(this.minDate, this.maxDate) + 1;
        }

        @Nullable
        public final Function1<LocalDate, Unit> v() {
            return this.onClickDateCallBack;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            uv7 uv7Var = this.monthViewBuilder;
            LocalDate localDatePlusMonths = this.minDate.plusMonths(position);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            holder.H(uv7Var, localDatePlusMonths);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void y(@NotNull Map<LocalDate, Float> data, int selectColor) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.selectColor = selectColor;
            notifyDataSetChanged();
        }
    }

    public /* synthetic */ SunshineCalendarPanelFragment(LocalDate localDate, Long l, Map map, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : localDate, (i2 & 2) != 0 ? null : l, map, i, (i2 & 16) != 0 ? null : function1);
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        LocalDate localDate = this.selectDate;
        textView.setText(op9.d(localDate != null ? z45.n(localDate) : System.currentTimeMillis(), "yyyy"));
        textView2.setText(parent.getContext().getString(R$string.health_base_back_to_today));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.utl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SunshineCalendarPanelFragment.inflateTextView$lambda$1(this.i, view);
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) parent.findViewById(R$id.week_day_text);
        String[] stringArray = parent.getContext().getResources().getStringArray(R$array.lib_base_week_sun_to_sat);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(stringArray[RangesKt.coerceAtMost(i, stringArray.length - 1)]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateTextView$lambda$1(SunshineCalendarPanelFragment sunshineCalendarPanelFragment, View view) {
        Function1<LocalDate, Unit> function1 = sunshineCalendarPanelFragment.onClickDateCallBack;
        if (function1 != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            function1.invoke(localDateNow);
        }
    }

    public final int getColor() {
        return this.color;
    }

    @Nullable
    public final Long getEarliestTime() {
        return this.earliestTime;
    }

    @NotNull
    public final Map<LocalDate, Float> getMapDate() {
        return this.mapDate;
    }

    @Nullable
    public final LocalDate getSelectDate() {
        return this.selectDate;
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
        b bVar = null;
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_sunshine_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    SunshineCalendarPanelFragment.SimpleHolder simpleHolder = viewHolderFindViewHolderForLayoutPosition instanceof SunshineCalendarPanelFragment.SimpleHolder ? (SunshineCalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition : null;
                    if (simpleHolder == null) {
                        return;
                    }
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = simpleHolder.getDate();
                    if (date != null) {
                        textView.setText(op9.d(w45.i(date), "yyyy"));
                    }
                }
            });
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            b bVar2 = new b(this, minDate, maxDate, this.onClickDateCallBack);
            this.mAdapter = bVar2;
            recyclerView.setAdapter(bVar2);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            w45 w45Var = w45.a;
            LocalDate minDate2 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
            LocalDate localDate = this.selectDate;
            if (localDate == null) {
                localDate = this.maxDate;
            }
            Intrinsics.checkNotNull(localDate);
            recyclerView.scrollToPosition(w45Var.b(minDate2, localDate));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
        b bVar3 = this.mAdapter;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            bVar = bVar3;
        }
        bVar.y(this.mapDate, this.color);
    }

    public final void setSelectDate(@Nullable LocalDate localDate) {
        this.selectDate = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SunshineCalendarPanelFragment(@Nullable LocalDate localDate, @Nullable Long l, @NotNull Map<LocalDate, Float> mapDate, int i, @Nullable Function1<? super LocalDate, Unit> function1) {
        Intrinsics.checkNotNullParameter(mapDate, "mapDate");
        this.selectDate = localDate;
        this.earliestTime = l;
        this.mapDate = mapDate;
        this.color = i;
        this.onClickDateCallBack = function1;
        this.minDate = LocalDate.of(2023, 1, 1);
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    }
}

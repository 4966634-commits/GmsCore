package com.heytap.health.daily.ui;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.DailyActivityCalendarDayBean;
import com.heytap.health.daily.calendar.CalendarMonthViewModel;
import com.heytap.health.daily.ui.DailyCalendarPanelFrag;
import com.heytap.health.daily.ui.DailyView;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fv4;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.pt4;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0003)*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\u00062\u0016\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\n\u0010\u000e\u001a\u00060\rR\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\bR\u001e\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\n0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\n \u0018*\u0004\u0018\u00010\n0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\"\u0010\u001c\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0015R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "parent", "", "inflateTextView", "(Landroid/view/View;)V", "", "Ljava/time/LocalDate;", "Lcom/heytap/health/daily/bean/DailyActivityCalendarDayBean;", "data", "Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleAdapter;", "adapter", "refreshMonthView", "(Ljava/util/Map;Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleAdapter;)V", "dismiss", "", "ssoid", "initSsoid", "(Ljava/lang/String;)V", "panelView", "initView", "kotlin.jvm.PlatformType", "minDate", "Ljava/time/LocalDate;", "maxDate", "localDate", "getLocalDate", "()Ljava/time/LocalDate;", "setLocalDate", "(Ljava/time/LocalDate;)V", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "setSsoid", "Lcom/heytap/health/daily/calendar/CalendarMonthViewModel;", "viewModel", "Lcom/heytap/health/daily/calendar/CalendarMonthViewModel;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DailyCalendarPanelFrag extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "StepDetailCalendarPanelFragment";

    @NotNull
    private LocalDate localDate;

    @Nullable
    private String ssoid;

    @Nullable
    private CalendarMonthViewModel viewModel;
    private LocalDate minDate = LocalDate.of(2019, 1, 1);
    private LocalDate maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00122\u0016\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\u00122\u0016\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010+\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R(\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R(\u0010/\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, d2 = {"Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "", "isOnePlus", "<init>", "(Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag;Ljava/time/LocalDate;Ljava/time/LocalDate;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "z", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleHolder;", "holder", "position", "", "y", "(Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleHolder;I)V", "getItemCount", "()I", "", "Lcom/heytap/health/daily/bean/DailyActivityCalendarDayBean;", "data", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/Map;)V", "Lcom/oplus/aiunit/vision/br4;", "B", "Lcom/oplus/aiunit/vision/fv4;", "x", "(Z)Lcom/oplus/aiunit/vision/fv4;", "firstDayOfMonth", "", "w", "(Ljava/time/LocalDate;)Ljava/lang/String;", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "j", "k", "Lcom/oplus/aiunit/vision/fv4;", "monthView", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Map;", CmcdData.OBJECT_TYPE_MANIFEST, "monthStatdata", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final fv4 monthView;

        /* renamed from: l, reason: from kotlin metadata */
        @Nullable
        public Map<LocalDate, ? extends DailyActivityCalendarDayBean> data;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public Map<LocalDate, ? extends br4> monthStatdata;
        public final /* synthetic */ DailyCalendarPanelFrag n;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/pt4;", "", "b", "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/daily/ui/DailyView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)Lcom/heytap/health/daily/ui/DailyView;", "monthParentView", "Ljava/time/LocalDate;", "firstDayOfMonth", "", "d", "(Landroid/view/View;Ljava/time/LocalDate;)V", "dailyView", "actualDay", "c", "(Lcom/heytap/health/daily/ui/DailyView;Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends pt4 {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ DailyCalendarPanelFrag b;
            public final /* synthetic */ SimpleAdapter c;

            public a(boolean z, DailyCalendarPanelFrag dailyCalendarPanelFrag, SimpleAdapter simpleAdapter) {
                this.a = z;
                this.b = dailyCalendarPanelFrag;
                this.c = simpleAdapter;
            }

            public static final void f(DailyCalendarPanelFrag dailyCalendarPanelFrag, LocalDate localDate) throws Resources.NotFoundException {
                if (dailyCalendarPanelFrag.getActivity() instanceof DailyActivityDetailActivity) {
                    FragmentActivity activity = dailyCalendarPanelFrag.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyActivityDetailActivity");
                    ((DailyActivityDetailActivity) activity).Ea(localDate);
                    dailyCalendarPanelFrag.dismiss();
                }
            }

            @Override // com.oplus.aiunit.vision.pt4
            @SuppressLint({"InflateParams"})
            public DailyView a(View dayParentView) {
                DailyView dailyView;
                Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
                if (this.a) {
                    View viewInflate = LayoutInflater.from(dayParentView.getContext()).inflate(R$layout.health_daily_calendar_oneplus_recycleview_item, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyView");
                    dailyView = (DailyView) viewInflate;
                } else {
                    View viewInflate2 = LayoutInflater.from(dayParentView.getContext()).inflate(R$layout.health_daily_calendar_recycleview_item, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyView");
                    dailyView = (DailyView) viewInflate2;
                }
                final DailyCalendarPanelFrag dailyCalendarPanelFrag = this.b;
                dailyView.t = new DailyView.a() { // from class: com.oplus.aiunit.vision.tt4
                    @Override // com.heytap.health.daily.ui.DailyView.a
                    public final void a(LocalDate localDate) throws Resources.NotFoundException {
                        DailyCalendarPanelFrag.SimpleAdapter.a.f(dailyCalendarPanelFrag, localDate);
                    }
                };
                return dailyView;
            }

            @Override // com.oplus.aiunit.vision.pt4
            public int b() {
                return R$layout.health_daily_view_month_layout;
            }

            @Override // com.oplus.aiunit.vision.pt4
            public void c(DailyView dailyView, LocalDate actualDay) {
                Intrinsics.checkNotNullParameter(dailyView, "dailyView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                Map map = this.c.data;
                DailyActivityCalendarDayBean dailyActivityCalendarDayBean = map != null ? (DailyActivityCalendarDayBean) map.get(actualDay) : null;
                if (dailyActivityCalendarDayBean != null) {
                    dailyActivityCalendarDayBean.setCalories(fwk.e(dailyActivityCalendarDayBean.getCalories()));
                }
                if (dailyActivityCalendarDayBean != null) {
                    dailyView.d(dailyActivityCalendarDayBean, Boolean.valueOf(this.a));
                } else {
                    dailyView.d(new DailyActivityCalendarDayBean(actualDay, 0, 0, 0, 0, 300, 8000, 12, 30, 0), Boolean.valueOf(this.a));
                }
            }

            @Override // com.oplus.aiunit.vision.pt4
            public void d(View monthParentView, LocalDate firstDayOfMonth) {
                int iIntValue;
                int iE;
                Integer numValueOf;
                Map map;
                br4 br4Var;
                br4 br4Var2;
                br4 br4Var3;
                br4 br4Var4;
                br4 br4Var5;
                br4 br4Var6;
                int iIntValue2;
                br4 br4Var7;
                br4 br4Var8;
                br4 br4Var9;
                Map map2;
                br4 br4Var10;
                br4 br4Var11;
                br4 br4Var12;
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                TextView textView = (TextView) monthParentView.findViewById(R$id.avg_calories);
                TextView textView2 = (TextView) monthParentView.findViewById(R$id.month_value);
                TextView textView3 = (TextView) monthParentView.findViewById(R$id.congratulation);
                textView.setText(fwk.K() ? monthParentView.getContext().getString(R$string.health_daily_calendar_avg_kilojoule) : monthParentView.getContext().getString(R$string.health_daily_calendar_avg_calorie));
                TextView textView4 = (TextView) monthParentView.findViewById(R$id.avg_step_value);
                TextView textView5 = (TextView) monthParentView.findViewById(R$id.avg_calories_value);
                TextView textView6 = (TextView) monthParentView.findViewById(R$id.avg_workout_value);
                TextView textView7 = (TextView) monthParentView.findViewById(R$id.avg_activity_value);
                textView2.setText(op9.d(u45.INSTANCE.p(firstDayOfMonth), "MMM"));
                textView3.setText(this.c.w(firstDayOfMonth));
                if (this.c.monthStatdata != null) {
                    Map map3 = this.c.monthStatdata;
                    Integer numValueOf2 = null;
                    Integer numValueOf3 = (map3 == null || (br4Var12 = (br4) map3.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var12.h());
                    Intrinsics.checkNotNull(numValueOf3);
                    int iIntValue3 = 0;
                    if (numValueOf3.intValue() == 0 || (map2 = this.c.monthStatdata) == null || (br4Var10 = (br4) map2.get(firstDayOfMonth)) == null) {
                        iIntValue = 0;
                    } else {
                        int iD = br4Var10.d();
                        Map map4 = this.c.monthStatdata;
                        Integer numValueOf4 = (map4 == null || (br4Var11 = (br4) map4.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var11.h());
                        Intrinsics.checkNotNull(numValueOf4);
                        iIntValue = iD / numValueOf4.intValue();
                    }
                    textView4.setText(xt7.e(R$plurals.health_daily_activity_step_unit, iIntValue, Integer.valueOf(iIntValue)));
                    Map map5 = this.c.monthStatdata;
                    Integer numValueOf5 = (map5 == null || (br4Var9 = (br4) map5.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var9.g());
                    Intrinsics.checkNotNull(numValueOf5);
                    if (numValueOf5.intValue() != 0) {
                        Map map6 = this.c.monthStatdata;
                        if (map6 == null || (br4Var7 = (br4) map6.get(firstDayOfMonth)) == null) {
                            iIntValue2 = 0;
                        } else {
                            int iC = br4Var7.c();
                            Map map7 = this.c.monthStatdata;
                            Integer numValueOf6 = (map7 == null || (br4Var8 = (br4) map7.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var8.g());
                            Intrinsics.checkNotNull(numValueOf6);
                            iIntValue2 = iC / numValueOf6.intValue();
                        }
                        iE = fwk.e(iIntValue2);
                    } else {
                        iE = 0;
                    }
                    textView5.setText(fwk.K() ? xt7.e(R$plurals.health_daily_activity_kilojoule, iE, Integer.valueOf(iE)) : xt7.g(R$string.health_daily_activity_consumption_unit, Integer.valueOf(iE)));
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String strF = xt7.f(R$string.health_daily_activity_duration_unit);
                    Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
                    Map map8 = this.c.monthStatdata;
                    Integer numValueOf7 = (map8 == null || (br4Var6 = (br4) map8.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var6.i());
                    Intrinsics.checkNotNull(numValueOf7);
                    if (numValueOf7.intValue() != 0) {
                        Map map9 = this.c.monthStatdata;
                        if (map9 == null || (br4Var4 = (br4) map9.get(firstDayOfMonth)) == null) {
                            numValueOf = null;
                        } else {
                            int iE2 = br4Var4.e();
                            Map map10 = this.c.monthStatdata;
                            Integer numValueOf8 = (map10 == null || (br4Var5 = (br4) map10.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var5.i());
                            Intrinsics.checkNotNull(numValueOf8);
                            numValueOf = Integer.valueOf(iE2 / numValueOf8.intValue());
                        }
                    } else {
                        numValueOf = 0;
                    }
                    String str = String.format(strF, Arrays.copyOf(new Object[]{numValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView6.setText(str);
                    Map map11 = this.c.monthStatdata;
                    Integer numValueOf9 = (map11 == null || (br4Var3 = (br4) map11.get(firstDayOfMonth)) == null) ? null : Integer.valueOf(br4Var3.f());
                    Intrinsics.checkNotNull(numValueOf9);
                    if (numValueOf9.intValue() != 0 && (map = this.c.monthStatdata) != null && (br4Var = (br4) map.get(firstDayOfMonth)) != null) {
                        int iB = br4Var.b();
                        Map map12 = this.c.monthStatdata;
                        if (map12 != null && (br4Var2 = (br4) map12.get(firstDayOfMonth)) != null) {
                            numValueOf2 = Integer.valueOf(br4Var2.f());
                        }
                        Intrinsics.checkNotNull(numValueOf2);
                        iIntValue3 = iB / numValueOf2.intValue();
                    }
                    textView7.setText(xt7.e(R$plurals.health_daily_activity_frequency_unit, iIntValue3, Integer.valueOf(iIntValue3)));
                }
            }
        }

        public SimpleAdapter(@NotNull DailyCalendarPanelFrag dailyCalendarPanelFrag, @NotNull LocalDate minDate, LocalDate maxDate, boolean z) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            this.n = dailyCalendarPanelFrag;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.monthView = x(z);
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void A(@NotNull Map<LocalDate, ? extends DailyActivityCalendarDayBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            notifyDataSetChanged();
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void B(@NotNull Map<LocalDate, ? extends br4> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.monthStatdata = data;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return u45.INSTANCE.b(this.minDate, this.maxDate) + 1;
        }

        public final int v() {
            Map<LocalDate, ? extends DailyActivityCalendarDayBean> map;
            DailyActivityCalendarDayBean dailyActivityCalendarDayBean;
            LocalDate localDateNow = LocalDate.now();
            int monthValue = localDateNow.getMonthValue();
            int i = 0;
            while (monthValue == localDateNow.getMonthValue() && (map = this.data) != null && (dailyActivityCalendarDayBean = map.get(localDateNow)) != null && dailyActivityCalendarDayBean.getGoalComplete() == 1) {
                i++;
                localDateNow = localDateNow.plusDays(-1L);
            }
            return i;
        }

        public final String w(LocalDate firstDayOfMonth) {
            Integer num;
            br4 br4Var;
            br4 br4Var2;
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            Integer numValueOf = null;
            if (!companion.w(firstDayOfMonth, localDateNow)) {
                Map<LocalDate, ? extends br4> map = this.monthStatdata;
                if (map != null && (br4Var = map.get(firstDayOfMonth)) != null) {
                    numValueOf = Integer.valueOf(br4Var.a());
                }
                num = numValueOf != null ? numValueOf : 0;
                String strE = xt7.e(R$plurals.health_daily_reach_goal_day, num.intValue(), num, Integer.valueOf(firstDayOfMonth.lengthOfMonth()));
                Intrinsics.checkNotNullExpressionValue(strE, "findQuantityString(...)");
                return strE;
            }
            int iV = v();
            if (iV >= 1) {
                String strE2 = xt7.e(R$plurals.health_daily_reach_goal_day_continue, iV, Integer.valueOf(iV));
                Intrinsics.checkNotNull(strE2);
                return strE2;
            }
            Map<LocalDate, ? extends br4> map2 = this.monthStatdata;
            if (map2 != null && (br4Var2 = map2.get(firstDayOfMonth)) != null) {
                numValueOf = Integer.valueOf(br4Var2.a());
            }
            num = numValueOf != null ? numValueOf : 0;
            String strE3 = xt7.e(R$plurals.health_daily_reach_goal_day, num.intValue(), num, Integer.valueOf(firstDayOfMonth.lengthOfMonth()));
            Intrinsics.checkNotNull(strE3);
            return strE3;
        }

        public final fv4 x(boolean isOnePlus) {
            return new fv4(new a(isOnePlus, this.n, this));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(this.monthView.a(parent), this.monthView);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/daily/ui/DailyCalendarPanelFrag$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lcom/oplus/aiunit/vision/fv4;", "monthView", "<init>", "(Landroid/view/View;Lcom/oplus/aiunit/vision/fv4;)V", "Ljava/time/LocalDate;", "date", "", "H", "(Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/fv4;", "j", "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SimpleHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final fv4 monthView;

        /* renamed from: j, reason: from kotlin metadata */
        @Nullable
        public LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleHolder(@NotNull View itemView, @NotNull fv4 monthView) {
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
            fv4 fv4Var = this.monthView;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            Intrinsics.checkNotNull(date);
            fv4Var.b((ViewGroup) view, date);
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

    public DailyCalendarPanelFrag() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.localDate = localDateNow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss() {
        f2b.o("StepDetailCalendarPanelFragment", "dismiss");
        if (getParentFragment() instanceof COUIBottomSheetDialogFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.coui.appcompat.panel.COUIBottomSheetDialogFragment");
            ((COUIBottomSheetDialogFragment) parentFragment).dismiss();
        }
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            textView.setText(op9.d(u45.INSTANCE.p(this.localDate), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(R$string.health_daily_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                DailyCalendarPanelFrag.inflateTextView$lambda$5(this.i, view);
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
    public static final void inflateTextView$lambda$5(DailyCalendarPanelFrag dailyCalendarPanelFrag, View view) throws Resources.NotFoundException {
        if (dailyCalendarPanelFrag.ssoid == null) {
            pqc.a().a("moduleid", 2).a("position1", 3).a("position2", 1).b();
        }
        if (dailyCalendarPanelFrag.getActivity() instanceof DailyActivityDetailActivity) {
            FragmentActivity activity = dailyCalendarPanelFrag.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyActivityDetailActivity");
            ((DailyActivityDetailActivity) activity).Ea(LocalDate.now());
            dailyCalendarPanelFrag.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$3$lambda$1(DailyCalendarPanelFrag dailyCalendarPanelFrag, SimpleAdapter simpleAdapter, Map localDateDailyActivityCalendarDayBeanMap) {
        Intrinsics.checkNotNullParameter(localDateDailyActivityCalendarDayBeanMap, "localDateDailyActivityCalendarDayBeanMap");
        dailyCalendarPanelFrag.refreshMonthView(localDateDailyActivityCalendarDayBeanMap, simpleAdapter);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$3$lambda$2(SimpleAdapter simpleAdapter, Map map) {
        if (map != null) {
            simpleAdapter.B(map);
        }
        return Unit.INSTANCE;
    }

    private final void refreshMonthView(Map<LocalDate, ? extends DailyActivityCalendarDayBean> data, SimpleAdapter adapter) {
        adapter.A(data);
    }

    @NotNull
    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    @Nullable
    public final String getSsoid() {
        return this.ssoid;
    }

    public final void initSsoid(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        CalendarMonthViewModel calendarMonthViewModel = this.viewModel;
        if (calendarMonthViewModel != null) {
            calendarMonthViewModel.p(ssoid);
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    @SuppressLint({"InflateParams"})
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        MutableLiveData<Map<LocalDate, br4>> mutableLiveDataO;
        MutableLiveData<Map<LocalDate, DailyActivityCalendarDayBean>> mutableLiveDataN;
        super.initView(panelView);
        CalendarMonthViewModel calendarMonthViewModel = (CalendarMonthViewModel) ViewModelProviders.of(this).get(CalendarMonthViewModel.class);
        this.viewModel = calendarMonthViewModel;
        String str = this.ssoid;
        if (str != null && calendarMonthViewModel != null) {
            calendarMonthViewModel.p(str);
        }
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_daily_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.daily.ui.DailyCalendarPanelFrag$initView$2$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("StepDetailCalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyCalendarPanelFrag.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((DailyCalendarPanelFrag.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("StepDetailCalendarPanelFragment", "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(u45.INSTANCE.p(date), "yyyy"));
                        }
                    }
                }
            });
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            LocalDate maxDate = this.maxDate;
            Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
            final SimpleAdapter simpleAdapter = new SimpleAdapter(this, minDate, maxDate, DailyActivityDetailActivity.B);
            recyclerView.setAdapter(simpleAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            u45.Companion companion = u45.INSTANCE;
            LocalDate minDate2 = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
            recyclerView.scrollToPosition(companion.b(minDate2, this.localDate));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                CalendarMonthViewModel calendarMonthViewModel2 = this.viewModel;
                if (calendarMonthViewModel2 != null && (mutableLiveDataN = calendarMonthViewModel2.n()) != null) {
                    mutableLiveDataN.observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.rt4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DailyCalendarPanelFrag.initView$lambda$4$lambda$3$lambda$1(this.i, simpleAdapter, (Map) obj);
                        }
                    }));
                }
                CalendarMonthViewModel calendarMonthViewModel3 = this.viewModel;
                if (calendarMonthViewModel3 != null && (mutableLiveDataO = calendarMonthViewModel3.o()) != null) {
                    mutableLiveDataO.observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.st4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DailyCalendarPanelFrag.initView$lambda$4$lambda$3$lambda$2(simpleAdapter, (Map) obj);
                        }
                    }));
                }
                CalendarMonthViewModel calendarMonthViewModel4 = this.viewModel;
                if (calendarMonthViewModel4 != null) {
                    calendarMonthViewModel4.r();
                }
                CalendarMonthViewModel calendarMonthViewModel5 = this.viewModel;
                if (calendarMonthViewModel5 != null) {
                    calendarMonthViewModel5.s();
                }
            }
        }
    }

    public final void setLocalDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.localDate = localDate;
    }

    public final void setSsoid(@Nullable String str) {
        this.ssoid = str;
    }
}

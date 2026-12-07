package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.step.R$color;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.StepDetailActivity;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.b;
import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.e73;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fz3;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.kza;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0005)*+,-B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006."}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "attr", "", "ssoid", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;Ljava/lang/String;)V", "", "dismiss", "()V", "obtainFragmentAttr", "()Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "Landroid/view/View;", "parent", "inflateTextView", "(Landroid/view/View;)V", "panelView", "initView", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "setSsoid", "(Ljava/lang/String;)V", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel$delegate", "Lkotlin/Lazy;", "getDetailViewModel", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "minDate", "Ljava/time/LocalDate;", "maxDate", "localDate", "Lcom/oplus/aiunit/vision/gsn;", "trackUtil", "Lcom/oplus/aiunit/vision/gsn;", "Companion", "b", "SimpleAdapter", "SimpleHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CalendarPanelFragment extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "StepDetailCalendarPanelFragment";

    @NotNull
    private a attr;

    /* renamed from: detailViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailViewModel;

    @NotNull
    private LocalDate localDate;
    private LocalDate maxDate;
    private final LocalDate minDate;

    @Nullable
    private String ssoid;

    @NotNull
    private final gsn trackUtil;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010!R\u001e\u00107\u001a\n 5*\u0004\u0018\u00010\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010!¨\u00068"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleHolder;", "Ljava/time/LocalDate;", "selectedDate", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "calendarAttr", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment;Ljava/time/LocalDate;Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;)V", "", "y", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", ExifInterface.LONGITUDE_EAST, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleHolder;", "holder", "position", "", "D", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleHolder;I)V", "getItemCount", "Lcom/oplus/aiunit/vision/km2;", "x", "()Lcom/oplus/aiunit/vision/km2;", "firstDayOfMonth", "", "B", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "date", "z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "C", "()Ljava/time/LocalDate;", "j", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "setCalendarAttr", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;)V", "Lcom/oplus/aiunit/vision/uv7;", "k", "Lcom/oplus/aiunit/vision/uv7;", "fixedMonthBuilder", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/zdl;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/concurrent/ConcurrentHashMap;", "data", CmcdData.OBJECT_TYPE_MANIFEST, "minClickableDate", "kotlin.jvm.PlatformType", "n", "dataFirstDate", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final LocalDate selectedDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public a calendarAttr;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final uv7 fixedMonthBuilder;

        /* renamed from: l, reason: from kotlin metadata */
        @Nullable
        public ConcurrentHashMap<LocalDate, StepStat> data;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public final LocalDate minClickableDate;

        /* renamed from: n, reason: from kotlin metadata */
        public LocalDate dataFirstDate;
        public final /* synthetic */ CalendarPanelFragment o;

        public SimpleAdapter(@NotNull CalendarPanelFragment calendarPanelFragment, @NotNull LocalDate selectedDate, a calendarAttr) {
            Set<LocalDate> setKeySet;
            Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
            Intrinsics.checkNotNullParameter(calendarAttr, "calendarAttr");
            this.o = calendarPanelFragment;
            this.selectedDate = selectedDate;
            this.calendarAttr = calendarAttr;
            LocalDate localDate = null;
            this.fixedMonthBuilder = new uv7(x(), false, 2, null);
            ConcurrentHashMap<LocalDate, StepStat> value = calendarPanelFragment.getDetailViewModel().u0().getValue();
            this.data = value;
            if (value != null && (setKeySet = value.keySet()) != null) {
                localDate = (LocalDate) CollectionsKt.minOrThrow((Iterable<Double>) setKeySet);
            }
            this.minClickableDate = localDate;
            this.dataFirstDate = calendarPanelFragment.minDate;
        }

        private final int y() {
            LocalDate localDateMinusDays = LocalDate.now().minusDays(1L);
            ConcurrentHashMap<LocalDate, StepStat> concurrentHashMap = this.data;
            StepStat stepStat = concurrentHashMap != null ? concurrentHashMap.get(localDateMinusDays) : null;
            int i = 0;
            while (stepStat != null && stepStat.getStep() > stepStat.getStepGoal() && stepStat.getStepGoal() > 0) {
                i++;
                a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                Intrinsics.checkNotNull(localDateMinusDays);
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (!companion.y(localDateMinusDays, localDateNow)) {
                    break;
                }
                localDateMinusDays = localDateMinusDays.minusDays(1L);
                ConcurrentHashMap<LocalDate, StepStat> concurrentHashMap2 = this.data;
                stepStat = concurrentHashMap2 != null ? concurrentHashMap2.get(localDateMinusDays) : null;
            }
            ConcurrentHashMap<LocalDate, StepStat> concurrentHashMap3 = this.data;
            StepStat stepStat2 = concurrentHashMap3 != null ? concurrentHashMap3.get(LocalDate.now()) : null;
            if (stepStat2 == null) {
                return i;
            }
            int step = stepStat2.getStep();
            int stepGoal = stepStat2.getStepGoal();
            return (1 > stepGoal || stepGoal >= step) ? i : i + 1;
        }

        @NotNull
        /* renamed from: A, reason: from getter */
        public final a getCalendarAttr() {
            return this.calendarAttr;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object B(LocalDate localDate, Continuation<? super String> continuation) {
            CalendarPanelFragment$SimpleAdapter$getMonthDes$1 calendarPanelFragment$SimpleAdapter$getMonthDes$1;
            int i;
            String str;
            LocalDate localDate2;
            Object[] objArr;
            Object[] objArr2;
            LocalDate localDate3;
            int i2;
            Object[] objArr3;
            Object[] objArr4;
            String str2;
            if (continuation instanceof CalendarPanelFragment$SimpleAdapter$getMonthDes$1) {
                calendarPanelFragment$SimpleAdapter$getMonthDes$1 = (CalendarPanelFragment$SimpleAdapter$getMonthDes$1) continuation;
                int i3 = calendarPanelFragment$SimpleAdapter$getMonthDes$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    calendarPanelFragment$SimpleAdapter$getMonthDes$1.label = i3 - Integer.MIN_VALUE;
                } else {
                    calendarPanelFragment$SimpleAdapter$getMonthDes$1 = new CalendarPanelFragment$SimpleAdapter$getMonthDes$1(this, continuation);
                }
            }
            Object objZ = calendarPanelFragment$SimpleAdapter$getMonthDes$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = calendarPanelFragment$SimpleAdapter$getMonthDes$1.label;
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = calendarPanelFragment$SimpleAdapter$getMonthDes$1.I$1;
                    objArr3 = (Object[]) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$3;
                    objArr4 = (Object[]) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$2;
                    str2 = (String) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$1;
                    localDate3 = (LocalDate) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$0;
                    ResultKt.throwOnFailure(objZ);
                    objArr3[i2] = objZ;
                    objArr4[1] = Boxing.boxInt(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.n(localDate3));
                    String str3 = String.format(str2, Arrays.copyOf(objArr4, objArr4.length));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    return str3;
                }
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = calendarPanelFragment$SimpleAdapter$getMonthDes$1.I$0;
                objArr = (Object[]) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$3;
                objArr2 = (Object[]) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$2;
                str = (String) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$1;
                localDate2 = (LocalDate) calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$0;
                ResultKt.throwOnFailure(objZ);
                objArr[i] = objZ;
                objArr2[1] = Boxing.boxInt(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.n(localDate2));
                String str4 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                return str4;
            }
            ResultKt.throwOnFailure(objZ);
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            if (companion.y(localDate, localDateNow)) {
                int iY = y();
                ConcurrentHashMap<LocalDate, StepStat> concurrentHashMap = this.data;
                if ((concurrentHashMap != null ? concurrentHashMap.get(LocalDate.now()) : null) != null && iY != 0) {
                    String strE = xt7.e(R$plurals.step_reach_goal_day_continue, iY, Boxing.boxInt(iY));
                    Intrinsics.checkNotNull(strE);
                    return strE;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String strF = xt7.f(R$string.step_reach_goal_day);
                Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
                Object[] objArr5 = new Object[2];
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$0 = localDate;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$1 = strF;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$2 = objArr5;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$3 = objArr5;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.I$0 = iY;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.I$1 = 0;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.label = 1;
                objZ = z(localDate, calendarPanelFragment$SimpleAdapter$getMonthDes$1);
                if (objZ != coroutine_suspended) {
                    localDate3 = localDate;
                    i2 = 0;
                    objArr3 = objArr5;
                    objArr4 = objArr3;
                    str2 = strF;
                    objArr3[i2] = objZ;
                    objArr4[1] = Boxing.boxInt(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.n(localDate3));
                    String str32 = String.format(str2, Arrays.copyOf(objArr4, objArr4.length));
                    Intrinsics.checkNotNullExpressionValue(str32, "format(...)");
                    return str32;
                }
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String strF2 = xt7.f(R$string.step_reach_goal_day);
                Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
                Object[] objArr6 = new Object[2];
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$0 = localDate;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$1 = strF2;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$2 = objArr6;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.L$3 = objArr6;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.I$0 = 0;
                calendarPanelFragment$SimpleAdapter$getMonthDes$1.label = 2;
                Object objZ2 = z(localDate, calendarPanelFragment$SimpleAdapter$getMonthDes$1);
                if (objZ2 != coroutine_suspended) {
                    objZ = objZ2;
                    i = 0;
                    str = strF2;
                    localDate2 = localDate;
                    objArr = objArr6;
                    objArr2 = objArr;
                    objArr[i] = objZ;
                    objArr2[1] = Boxing.boxInt(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.n(localDate2));
                    String str42 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
                    Intrinsics.checkNotNullExpressionValue(str42, "format(...)");
                    return str42;
                }
            }
            return coroutine_suspended;
        }

        @NotNull
        /* renamed from: C, reason: from getter */
        public final LocalDate getSelectedDate() {
            return this.selectedDate;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.fixedMonthBuilder, this.o.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.fixedMonthBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate localDate = this.o.minDate;
            Intrinsics.checkNotNullExpressionValue(localDate, "access$getMinDate$p(...)");
            LocalDate localDate2 = this.o.maxDate;
            Intrinsics.checkNotNullExpressionValue(localDate2, "access$getMaxDate$p(...)");
            return companion.b(localDate, localDate2) + 1;
        }

        public final km2 x() {
            final CalendarPanelFragment calendarPanelFragment = this.o;
            return new km2() { // from class: com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1

                @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class a implements a.c {
                    public final /* synthetic */ CalendarPanelFragment.SimpleAdapter a;
                    public final /* synthetic */ CalendarPanelFragment b;

                    public a(CalendarPanelFragment.SimpleAdapter simpleAdapter, CalendarPanelFragment calendarPanelFragment) {
                        this.a = simpleAdapter;
                        this.b = calendarPanelFragment;
                    }

                    @Override // com.heytap.health.base.view.calendar.a.c
                    public void a(LocalDate date) {
                        Intrinsics.checkNotNullParameter(date, "date");
                        if (date.isAfter(LocalDate.now()) || date.isBefore(this.a.dataFirstDate)) {
                            return;
                        }
                        if (this.a.minClickableDate != null && date.isBefore(this.a.minClickableDate)) {
                            iin.e(w0h.j(R$string.step_unclickable_tip));
                        } else {
                            this.a.getCalendarAttr().a(date);
                            this.b.dismiss();
                        }
                    }
                }

                @Override // com.oplus.aiunit.vision.km2
                public int a() {
                    return R$layout.step_view_month_layout;
                }

                @Override // com.oplus.aiunit.vision.km2
                public Integer b() {
                    return null;
                }

                @Override // com.oplus.aiunit.vision.km2
                public com.heytap.health.base.view.calendar.a c(View dayParentView) {
                    Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
                    Context context = dayParentView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    e73 e73Var = new e73(context, null, 2, null);
                    e73Var.setOnClickDayListener(new a(this.a, calendarPanelFragment));
                    return e73Var;
                }

                @Override // com.oplus.aiunit.vision.km2
                public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                    StepStat stepStat;
                    Intrinsics.checkNotNullParameter(dayView, "dayView");
                    Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                    ConcurrentHashMap concurrentHashMap = this.a.data;
                    float step = (concurrentHashMap == null || (stepStat = (StepStat) concurrentHashMap.get(actualDay)) == null) ? 0.0f : stepStat.getStep() / RangesKt.coerceAtLeast(stepStat.getStepGoal(), 1.0f);
                    if (dayView instanceof e73) {
                        e73 e73Var = (e73) dayView;
                        e73Var.C(actualDay.isEqual(this.a.getSelectedDate()));
                        e73Var.B(step, actualDay);
                        if (actualDay.isAfter(LocalDate.now()) || actualDay.isBefore(this.a.dataFirstDate)) {
                            e73Var.A(xt7.b(R$color.step_color_0A000000), xt7.b(R$color.step_color_26000000));
                        } else if (kza.b() && actualDay.isEqual(LocalDate.now())) {
                            String string = jf8.a().getString(com.heytap.health.base.R$string.lib_base_today_short_text);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            e73Var.D(string);
                        }
                    }
                }

                @Override // com.oplus.aiunit.vision.km2
                public void e(View monthParentView, LocalDate firstDayOfMonth) {
                    Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                    Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                    TextView textView = (TextView) monthParentView.findViewById(R$id.month_value);
                    TextView textView2 = (TextView) monthParentView.findViewById(R$id.congratulation);
                    textView.setText(op9.d(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.p(firstDayOfMonth), "MMM"));
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new CalendarPanelFragment$SimpleAdapter$buildMonthViewAdapter$1$reflateMonthLayout$1(textView2, this.a, firstDayOfMonth, null), 3, null);
                }
            };
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(LocalDate localDate, Continuation<? super Integer> continuation) {
            CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1 calendarPanelFragment$SimpleAdapter$countReachGoalDays$1;
            if (continuation instanceof CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1) {
                calendarPanelFragment$SimpleAdapter$countReachGoalDays$1 = (CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1) continuation;
                int i = calendarPanelFragment$SimpleAdapter$countReachGoalDays$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    calendarPanelFragment$SimpleAdapter$countReachGoalDays$1.label = i - Integer.MIN_VALUE;
                } else {
                    calendarPanelFragment$SimpleAdapter$countReachGoalDays$1 = new CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1(this, continuation);
                }
            }
            CalendarPanelFragment$SimpleAdapter$countReachGoalDays$1 calendarPanelFragment$SimpleAdapter$countReachGoalDays$12 = calendarPanelFragment$SimpleAdapter$countReachGoalDays$1;
            Object objY0 = calendarPanelFragment$SimpleAdapter$countReachGoalDays$12.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = calendarPanelFragment$SimpleAdapter$countReachGoalDays$12.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objY0);
                StepDetailViewModel detailViewModel = this.o.getDetailViewModel();
                LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfMonth());
                Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
                LocalDate localDateWith2 = localDate.with(TemporalAdjusters.lastDayOfMonth());
                Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
                calendarPanelFragment$SimpleAdapter$countReachGoalDays$12.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
                calendarPanelFragment$SimpleAdapter$countReachGoalDays$12.label = 1;
                objY0 = StepDetailViewModel.y0(detailViewModel, localDateWith, localDateWith2, false, calendarPanelFragment$SimpleAdapter$countReachGoalDays$12, 4, null);
                if (objY0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objY0);
            }
            return Boxing.boxInt(((StepStat) objY0).getReachGoalDays());
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "", "Ljava/time/LocalDate;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull LocalDate date);

        @NotNull
        LocalDate l();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$c;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "<init>", "()V", "Ljava/time/LocalDate;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a {

        @NotNull
        public static final c i = new c();

        @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
        public void a(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
        }

        @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
        @NotNull
        public LocalDate l() {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            return localDateNow;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarPanelFragment() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepDetailViewModel detailViewModel_delegate$lambda$0(CalendarPanelFragment calendarPanelFragment) {
        FragmentActivity fragmentActivityRequireActivity = calendarPanelFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (StepDetailViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(StepDetailViewModel.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final StepDetailViewModel getDetailViewModel() {
        return (StepDetailViewModel) this.detailViewModel.getValue();
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            textView.setText(op9.d(b.m(this.attr.l()), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(R$string.step_back_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarPanelFragment.inflateTextView$lambda$2(this.i, view);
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
    public static final void inflateTextView$lambda$2(CalendarPanelFragment calendarPanelFragment, View view) {
        calendarPanelFragment.trackUtil.g();
        a aVarObtainFragmentAttr = calendarPanelFragment.obtainFragmentAttr();
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        aVarObtainFragmentAttr.a(localDateNow);
        calendarPanelFragment.dismiss();
    }

    private final a obtainFragmentAttr() {
        a aVar = this.attr;
        c cVar = c.i;
        if (!Intrinsics.areEqual(aVar, cVar)) {
            return this.attr;
        }
        if (getActivity() instanceof StepDetailActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.StepDetailActivity");
            if (((StepDetailActivity) activity).ya() != null) {
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.StepDetailActivity");
                StepDetailBaseFrag stepDetailBaseFragYa = ((StepDetailActivity) activity2).ya();
                Intrinsics.checkNotNull(stepDetailBaseFragYa, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.CalendarFragmentAttr");
                this.attr = stepDetailBaseFragYa;
                f2b.o("StepDetailCalendarPanelFragment", "cur attr:" + stepDetailBaseFragYa);
                return this.attr;
            }
        }
        return cVar;
    }

    @Nullable
    public final String getSsoid() {
        return this.ssoid;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        if (panelView != null) {
            final View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.step_view_step2_calendar_layout, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment$initView$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    f2b.o("StepDetailCalendarPanelFragment", "recyclerView onScrollStateChanged");
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.SimpleHolder");
                    TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                    LocalDate date = ((CalendarPanelFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                    if (date != null) {
                        f2b.o("StepDetailCalendarPanelFragment", "recyclerView date:" + date);
                        if (textView != null) {
                            textView.setText(op9.d(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.p(date), "yyyy"));
                        }
                    }
                }
            });
            recyclerView.setAdapter(new SimpleAdapter(this, this.localDate, obtainFragmentAttr()));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(panelView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate minDate = this.minDate;
            Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
            recyclerView.scrollToPosition(companion.b(minDate, this.localDate));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
    }

    public final void setSsoid(@Nullable String str) {
        this.ssoid = str;
    }

    public /* synthetic */ CalendarPanelFragment(a aVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? c.i : aVar, (i & 2) != 0 ? null : str);
    }

    public CalendarPanelFragment(@NotNull a attr, @Nullable String str) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.attr = attr;
        this.ssoid = str;
        this.detailViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wm2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CalendarPanelFragment.detailViewModel_delegate$lambda$0(this.i);
            }
        });
        this.minDate = fz3.a;
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        this.localDate = obtainFragmentAttr().l();
        this.trackUtil = new gsn();
    }
}

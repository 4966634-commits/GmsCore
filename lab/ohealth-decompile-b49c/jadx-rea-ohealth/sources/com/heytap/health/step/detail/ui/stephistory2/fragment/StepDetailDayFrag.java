package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.OnPageChangeCallback;
import com.heytap.health.sport.IDialogService;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.adapter.DayPageAdapter;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailDayFrag;
import com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat;
import com.heytap.health.step.detail.ui.stephistory2.view.StepDetailVpHolder;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ael;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fz3;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.qc7;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xim;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 w2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002DxB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\fJ\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0016H\u0014¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u0010+J\u001f\u00104\u001a\u00020\u00062\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u00062\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u0019\u0010@\u001a\u00020?2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\fJ\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0005J\r\u0010H\u001a\u00020\u0016¢\u0006\u0004\bH\u0010+J\u000f\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010\u0005J\u000f\u0010J\u001a\u00020\tH\u0016¢\u0006\u0004\bJ\u0010CJ\u000f\u0010K\u001a\u00020\tH\u0016¢\u0006\u0004\bK\u0010CR\u001b\u0010P\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001b\u0010Y\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010M\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010M\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010M\u001a\u0004\ba\u0010bR\u001b\u0010g\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010M\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010M\u001a\u0004\bj\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006y"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$c;", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat$b;", "<init>", "()V", "", "O4", "O3", "Ljava/time/LocalDate;", "jumpDate", "Q4", "(Ljava/time/LocalDate;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "R4", "(Landroidx/viewpager2/widget/ViewPager2;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "beforeViewHolder", "afterViewHolder", "g5", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "", "position", "Z3", "(I)V", "step", "f5", "date", "p5", "", "M3", "(Ljava/time/LocalDate;)Ljava/lang/String;", "j4", "localDate", "m5", CityBean.POS, "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;", "a4", "(I)Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;", "Z4", "a5", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "H", ExifInterface.LONGITUDE_EAST, "startDate", "endDate", "g", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "w", "S", "(I)Ljava/time/LocalDate;", "k", "(Ljava/time/LocalDate;)I", "initData", Constants.JS_ACTION_ON_RESUME, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", "S0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/CalendarPanelFragment$a;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "M0", "U1", "G2", "P3", "onDestroy", "k1", "j1", "C", "Lkotlin/Lazy;", "h4", "()Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lcom/heytap/health/step/detail/ui/stephistory2/adapter/DayPageAdapter;", "D", "c4", "()Lcom/heytap/health/step/detail/ui/stephistory2/adapter/DayPageAdapter;", "dayPageAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "d4", "()Landroidx/recyclerview/widget/RecyclerView;", "dayRecyclerView", "Landroid/widget/LinearLayout;", UserInfo.SEX_FEMALE, "g4", "()Landroid/widget/LinearLayout;", "loadingLayout", "Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat;", "G", "i4", "()Lcom/heytap/health/step/detail/ui/stephistory2/tools/ViewPagerSliceCompat;", "viewpagerSliceCompat", "Lcom/oplus/aiunit/vision/pda;", "c1", "()Lcom/oplus/aiunit/vision/pda;", "intentHandler", "Landroid/widget/TextView;", "I", "b4", "()Landroid/widget/TextView;", "dateText", "Landroid/widget/ImageView;", "L", "Landroid/widget/ImageView;", "lastDayBtn", "M", "nextDayBtn", "Lcom/oplus/aiunit/vision/ael;", "Q", "Lcom/oplus/aiunit/vision/ael;", "stepStatViewHelper", "R", "OnPageChangeListener", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailDayFrag extends StepDetailBaseFrag implements ViewPagerSliceCompat.c, ViewPagerSliceCompat.b {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.q5(this.i);
        }
    });

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy dayPageAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.V3(this.i);
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy dayRecyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.Y3(this.i);
        }
    });

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.W4(this.i);
        }
    });

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewpagerSliceCompat = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.s5(this.i);
        }
    });

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy intentHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.T4();
        }
    });

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateText = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f9l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailDayFrag.Q3(this.i);
        }
    });

    /* renamed from: L, reason: from kotlin metadata */
    public ImageView lastDayBtn;

    /* renamed from: M, reason: from kotlin metadata */
    public ImageView nextDayBtn;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public ael stepStatViewHelper;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag$OnPageChangeListener;", "Lcom/heytap/health/base/view/OnPageChangeCallback;", "Landroidx/viewpager2/widget/ViewPager2;", "vp2", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;Landroidx/viewpager2/widget/ViewPager2;)V", "", "position", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "beforeViewHolder", "afterViewHolder", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OnPageChangeListener extends OnPageChangeCallback {
        public final /* synthetic */ StepDetailDayFrag j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPageChangeListener(@NotNull StepDetailDayFrag stepDetailDayFrag, ViewPager2 vp2) {
            super(vp2);
            Intrinsics.checkNotNullParameter(vp2, "vp2");
            this.j = stepDetailDayFrag;
        }

        @Override // com.heytap.health.base.view.OnPageChangeCallback
        public void a(int position, @Nullable RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ViewHolder beforeViewHolder, @Nullable RecyclerView.ViewHolder afterViewHolder) {
            super.a(position, viewHolder, beforeViewHolder, afterViewHolder);
            f2b.o("StepDetailDayFrag", "======  onPageSelected position:" + this.j.S(position) + "======");
            this.j.getDetailViewModel().U0(this.j.S(position));
            this.j.g5(beforeViewHolder, afterViewHolder);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStepDetailDayFrag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailDayFrag.kt\ncom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag$checkAndEvaluate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,427:1\n1869#2,2:428\n*S KotlinDebug\n*F\n+ 1 StepDetailDayFrag.kt\ncom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag$checkAndEvaluate$1\n*L\n237#1:428,2\n*E\n"})
    public static final class b<T> implements a04 {
        public final /* synthetic */ IDialogService i;
        public final /* synthetic */ StepDetailDayFrag j;

        public b(IDialogService iDialogService, StepDetailDayFrag stepDetailDayFrag) {
            this.i = iDialogService;
            this.j = stepDetailDayFrag;
        }

        public static final void c(IDialogService iDialogService, StepDetailDayFrag stepDetailDayFrag) {
            iDialogService.g1(stepDetailDayFrag.getActivity(), stepDetailDayFrag.getString(R$string.step_goal_completed));
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object obj = it.getObj();
            boolean z = false;
            if (it.getErrorCode() == 0 && (obj instanceof List) && ((List) obj).size() >= 3) {
                boolean z2 = true;
                for (T t : (Iterable) obj) {
                    if ((t instanceof SportDataStat) && ((SportDataStat) t).getStepsGoalComplete() != 1) {
                        z2 = false;
                    }
                }
                z = z2;
            }
            f2b.c("StepDetailDayFrag", "checkAndEvaluate, errorCode " + it.getErrorCode() + " showEvaluate " + z);
            if (z) {
                final IDialogService iDialogService = this.i;
                final StepDetailDayFrag stepDetailDayFrag = this.j;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.x9l
                    @Override // java.lang.Runnable
                    public final void run() {
                        StepDetailDayFrag.b.c(iDialogService, stepDetailDayFrag);
                    }
                }, 300L);
            }
        }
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

    public static final Unit C4(StepDetailDayFrag stepDetailDayFrag, Integer num) {
        f2b.c("StepDetailDayFrag", "initData() called curDayStep step = " + num);
        Intrinsics.checkNotNull(num);
        stepDetailDayFrag.f5(num.intValue());
        return Unit.INSTANCE;
    }

    public static final void K4(StepDetailDayFrag stepDetailDayFrag) {
        stepDetailDayFrag.O3();
    }

    public static final void L4(StepDetailDayFrag stepDetailDayFrag, View view) {
        stepDetailDayFrag.L2();
    }

    private final String M3(LocalDate date) {
        String strS = i55.s(date);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        return strS;
    }

    public static final void N4(StepDetailDayFrag stepDetailDayFrag, View view) {
        stepDetailDayFrag.L2();
    }

    private final void O3() {
        Object objNavigation = u1.c().a("/sports/IDialogService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.sport.IDialogService");
        IDialogService iDialogService = (IDialogService) objNavigation;
        boolean zL3 = iDialogService.L3();
        f2b.c("StepDetailDayFrag", "checkAndEvaluate " + zL3);
        if (zL3) {
            DataReadOption dataReadOption = new DataReadOption();
            long epochMilli = LocalDate.now().minusDays(2L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(epochMilli);
            dataReadOption.setEndTime(System.currentTimeMillis());
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1002);
            ((wdd) SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).h0(mqh.d()).P0(kfh.b(this))).d(new b(iDialogService, this));
        }
    }

    private final void O4() {
        final ViewPager2 viewPager2H4 = h4();
        h4().setOffscreenPageLimit(1);
        viewPager2H4.setOrientation(0);
        viewPager2H4.setAdapter(c4());
        R4(viewPager2H4);
        if (xim.H()) {
            viewPager2H4.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.i9l
                @Override // java.lang.Runnable
                public final void run() {
                    StepDetailDayFrag.P4(this.i, viewPager2H4);
                }
            }, 300L);
            return;
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        viewPager2H4.setCurrentItem(k(localDateNow), false);
    }

    public static final void P4(StepDetailDayFrag stepDetailDayFrag, ViewPager2 viewPager2) {
        if (stepDetailDayFrag.h4() != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            viewPager2.setCurrentItem(stepDetailDayFrag.k(localDateNow), false);
        }
    }

    public static final TextView Q3(StepDetailDayFrag stepDetailDayFrag) {
        return (TextView) stepDetailDayFrag.g0(R$id.step_date);
    }

    public static final pda T4() {
        return new pda();
    }

    public static final DayPageAdapter V3(StepDetailDayFrag stepDetailDayFrag) {
        return new DayPageAdapter(stepDetailDayFrag.H(), stepDetailDayFrag.getDetailViewModel(), stepDetailDayFrag);
    }

    public static final LinearLayout W4(StepDetailDayFrag stepDetailDayFrag) {
        return (LinearLayout) stepDetailDayFrag.g0(R$id.loading_layout);
    }

    public static final RecyclerView Y3(StepDetailDayFrag stepDetailDayFrag) {
        return (RecyclerView) stepDetailDayFrag.g0(R$id.stat_recycle_view);
    }

    public static final Unit h5(StepDetailDayFrag stepDetailDayFrag) {
        gsn gsnVarR1 = stepDetailDayFrag.r1();
        View viewG0 = stepDetailDayFrag.g0(R$id.vp_view);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        gsnVarR1.h((NestedScrollView) viewG0);
        return Unit.INSTANCE;
    }

    public static final void k4(final StepDetailDayFrag stepDetailDayFrag, View view) {
        final ViewPager2 viewPager2H4 = stepDetailDayFrag.h4();
        int currentItem = viewPager2H4.getCurrentItem() - 1;
        RecyclerView.Adapter adapter = viewPager2H4.getAdapter();
        f2b.o("StepDetailDayFrag", "click lastDayBtn,setPagerItem:" + currentItem + ",now pageSize:" + (adapter != null ? adapter.getFinalCount() : -1));
        viewPager2H4.setCurrentItem(viewPager2H4.getCurrentItem() + (-1));
        stepDetailDayFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.n9l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailDayFrag.l4(this.i, viewPager2H4);
            }
        });
    }

    public static final Unit l4(StepDetailDayFrag stepDetailDayFrag, ViewPager2 viewPager2) {
        stepDetailDayFrag.r1().f(true, stepDetailDayFrag.M3(stepDetailDayFrag.S(viewPager2.getCurrentItem())));
        return Unit.INSTANCE;
    }

    public static final void m4(final StepDetailDayFrag stepDetailDayFrag, View view) {
        final ViewPager2 viewPager2H4 = stepDetailDayFrag.h4();
        int currentItem = viewPager2H4.getCurrentItem() - 1;
        RecyclerView.Adapter adapter = viewPager2H4.getAdapter();
        f2b.o("StepDetailDayFrag", "click nextDayBtn,setPagerItem:" + currentItem + ",now pageSize:" + (adapter != null ? adapter.getFinalCount() : -1));
        viewPager2H4.setCurrentItem(viewPager2H4.getCurrentItem() + 1);
        stepDetailDayFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.m9l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailDayFrag.r4(this.i, viewPager2H4);
            }
        });
    }

    public static final ViewPager2 q5(StepDetailDayFrag stepDetailDayFrag) {
        return (ViewPager2) stepDetailDayFrag.g0(R$id.viewpager_for_chart);
    }

    public static final Unit r4(StepDetailDayFrag stepDetailDayFrag, ViewPager2 viewPager2) {
        stepDetailDayFrag.r1().f(false, stepDetailDayFrag.M3(stepDetailDayFrag.S(viewPager2.getCurrentItem())));
        return Unit.INSTANCE;
    }

    public static final ViewPagerSliceCompat s5(StepDetailDayFrag stepDetailDayFrag) {
        return new ViewPagerSliceCompat(stepDetailDayFrag, stepDetailDayFrag);
    }

    public static final Unit w4(StepDetailDayFrag stepDetailDayFrag, LocalDate localDate) {
        f2b.o("StepDetailDayFrag", "curDayLiveDataChange:" + localDate);
        Intrinsics.checkNotNull(localDate);
        int iK = stepDetailDayFrag.k(localDate);
        stepDetailDayFrag.p5(localDate);
        stepDetailDayFrag.m5(localDate);
        stepDetailDayFrag.Z3(iK);
        if (iK != stepDetailDayFrag.P3()) {
            stepDetailDayFrag.h4().setCurrentItem(iK, false);
        }
        f2b.c("StepDetailDayFrag", "initData() called curDayLiveData date = " + localDate);
        return Unit.INSTANCE;
    }

    public static final Unit x4(StepDetailDayFrag stepDetailDayFrag, LocalDate localDate, ConcurrentHashMap concurrentHashMap) {
        f2b.o("StepDetailDayFrag", "all stat data has back");
        LocalDate localDateL = stepDetailDayFrag.l();
        f2b.c("StepDetailDayFrag", "day stat data back");
        stepDetailDayFrag.m5(localDateL);
        stepDetailDayFrag.Z4();
        stepDetailDayFrag.getDetailViewModel().a0(localDate);
        stepDetailDayFrag.c4().B(concurrentHashMap, stepDetailDayFrag.P3());
        return stepDetailDayFrag.R1() ? Unit.INSTANCE : Unit.INSTANCE;
    }

    public static final Unit z4(StepDetailDayFrag stepDetailDayFrag, HashMap map) {
        f2b.c("StepDetailDayFrag", "initData() detailLiveData back " + stepDetailDayFrag.P3());
        stepDetailDayFrag.Z4();
        stepDetailDayFrag.c4().A(map, stepDetailDayFrag.P3());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public int E() {
        return 3;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void G2() {
        P0(new Function0() { // from class: com.oplus.aiunit.vision.j9l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailDayFrag.h5(this.i);
            }
        });
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public int H() {
        LocalDate StepMinDate = fz3.a;
        Intrinsics.checkNotNullExpressionValue(StepMinDate, "StepMinDate");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.b(StepMinDate, localDateNow);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void M0() {
        Z3(P3());
    }

    public final int P3() {
        return h4().getCurrentItem();
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public void Q(int i, int i2) {
        super.Q(i, i2);
    }

    public final void Q4(LocalDate jumpDate) {
        StepDetailViewModel.DayExistDataRange dayExistDataRangeN0 = getDetailViewModel().n0(jumpDate);
        i4().j(k(jumpDate), k(dayExistDataRangeN0.getStartDate()), k(dayExistDataRangeN0.getEndDate()));
    }

    public final void R4(ViewPager2 viewPager2) {
        viewPager2.registerOnPageChangeCallback(new OnPageChangeListener(this, viewPager2));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.b
    @NotNull
    public LocalDate S(int pos) {
        LocalDate localDatePlusDays = fz3.a.plusDays(pos);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public CalendarPanelFragment.a S0(@Nullable COUIBottomSheetDialogFragment dialogFragment) {
        return this;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void U1() {
        f2b.o("StepDetailDayFrag", "onDayAroundFragmentUnSelected");
        StepDetailVpHolder stepDetailVpHolderA4 = a4(h4().getCurrentItem());
        if (stepDetailVpHolderA4 != null) {
            stepDetailVpHolderA4.V();
        }
    }

    public final void Z3(int position) {
        f2b.c("StepDetailDayFrag", "doAnimation:" + S(position));
        StepDetailVpHolder stepDetailVpHolderA4 = a4(position);
        if (stepDetailVpHolderA4 != null) {
            stepDetailVpHolderA4.L();
        }
        ael aelVar = this.stepStatViewHelper;
        if (aelVar != null) {
            aelVar.b();
        }
    }

    public final void Z4() {
        g4().setVisibility(4);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("StepDetailDayFrag", "refreshViewOnClickDate:" + date);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailDayFrag$onClickDate$1(this, date, null), 3, null);
    }

    public final StepDetailVpHolder a4(int pos) {
        View childAt = h4().getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(pos);
        if (viewHolderFindViewHolderForAdapterPosition instanceof StepDetailVpHolder) {
            return (StepDetailVpHolder) viewHolderFindViewHolderForAdapterPosition;
        }
        return null;
    }

    public final void a5() {
        g4().setVisibility(0);
    }

    public final TextView b4() {
        Object value = this.dateText.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final pda c1() {
        return (pda) this.intentHandler.getValue();
    }

    public final DayPageAdapter c4() {
        return (DayPageAdapter) this.dayPageAdapter.getValue();
    }

    public final RecyclerView d4() {
        Object value = this.dayRecyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void f5(int step) {
        f2b.o("StepDetailDayFrag", S(P3()) + " onProviderStepChanged：" + step);
        if (Intrinsics.areEqual(S(P3()), LocalDate.now())) {
            RecyclerView.Adapter adapter = h4().getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(P3());
            }
            StepDetailViewModel detailViewModel = getDetailViewModel();
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            detailViewModel.c0(localDateNow);
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public void g(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("StepDetailDayFrag", "onSlideLeftEnd " + startDate + " - " + endDate);
        if (qc7.a()) {
            a5();
            getDetailViewModel().d0(startDate, endDate);
            getDetailViewModel().b0(startDate, endDate);
        }
    }

    public final LinearLayout g4() {
        Object value = this.loadingLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final void g5(RecyclerView.ViewHolder beforeViewHolder, RecyclerView.ViewHolder afterViewHolder) {
        f2b.o("StepDetailDayFrag", "refreshSurroundView");
        StepDetailVpHolder stepDetailVpHolder = (StepDetailVpHolder) beforeViewHolder;
        if (stepDetailVpHolder != null) {
            stepDetailVpHolder.V();
        }
        StepDetailVpHolder stepDetailVpHolder2 = (StepDetailVpHolder) afterViewHolder;
        if (stepDetailVpHolder2 != null) {
            stepDetailVpHolder2.V();
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.step_fragment_step_detail_day;
    }

    public final ViewPager2 h4() {
        Object value = this.viewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    public final ViewPagerSliceCompat i4() {
        return (ViewPagerSliceCompat) this.viewpagerSliceCompat.getValue();
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        getDetailViewModel().P0(E());
        G2();
        final LocalDate localDateC = c1().c(this, R1());
        getDetailViewModel().j0().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.d9l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailDayFrag.w4(this.i, (LocalDate) obj);
            }
        }));
        getDetailViewModel().u0().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.o9l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailDayFrag.x4(this.i, localDateC, (ConcurrentHashMap) obj);
            }
        }));
        getDetailViewModel().p0().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.p9l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailDayFrag.z4(this.i, (HashMap) obj);
            }
        }));
        getDetailViewModel().l0().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.q9l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailDayFrag.C4(this.i, (Integer) obj);
            }
        }));
        getDetailViewModel().U0(localDateC);
        Q4(localDateC);
        getDetailViewModel().c0(localDateC);
        f2b.o("StepDetailDayFrag", "initData jumpDate = " + localDateC);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.r9l
            @Override // java.lang.Runnable
            public final void run() {
                StepDetailDayFrag.K4(this.i);
            }
        }, 300L);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        j4();
        O4();
        v1();
        a5();
        ((TextView) g0(R$id.step_date)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.g9l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepDetailDayFrag.L4(this.i, view2);
            }
        });
        ((ImageView) g0(R$id.iv_down)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.h9l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepDetailDayFrag.N4(this.i, view2);
            }
        });
        this.stepStatViewHelper = new ael(R1(), d4(), getDetailViewModel(), this, null, 16, null);
        i4().i(h4());
        rlo.d(this, g0(R$id.top_view));
        rlo.d(this, g0(R$id.view_pager_host));
        rlo.d(this, g0(R$id.stat_recycle_view));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public void j(int i, int i2) {
        super.j(i, i2);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate j1() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    public final void j4() {
        View viewG0 = g0(R$id.iv_last);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.lastDayBtn = (ImageView) viewG0;
        View viewG02 = g0(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.nextDayBtn = (ImageView) viewG02;
        ImageView imageView = this.lastDayBtn;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastDayBtn");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k9l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepDetailDayFrag.k4(this.i, view);
            }
        });
        ImageView imageView3 = this.nextDayBtn;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextDayBtn");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l9l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepDetailDayFrag.m4(this.i, view);
            }
        });
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.b
    public int k(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate StepMinDate = fz3.a;
        Intrinsics.checkNotNullExpressionValue(StepMinDate, "StepMinDate");
        return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.a(StepMinDate, date);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate k1() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    @NotNull
    public LocalDate l() {
        return S(P3());
    }

    public final void m5(LocalDate localDate) {
        LocalDate localDate2 = fz3.a;
        f2b.o("StepDetailDayFrag", "setBtnVisibility localDate:" + localDate + ", stepMin:" + localDate2);
        ImageView imageView = this.nextDayBtn;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextDayBtn");
            imageView = null;
        }
        imageView.setVisibility(localDate.plusDays(1L).isAfter(LocalDate.now()) ? 4 : 0);
        ImageView imageView3 = this.lastDayBtn;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastDayBtn");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setVisibility(localDate.isAfter(localDate2) ? 0 : 4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ael aelVar = this.stepStatViewHelper;
        if (aelVar != null) {
            aelVar.c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f2b.o("StepDetailDayFrag", Constants.JS_ACTION_ON_RESUME);
        ael aelVar = this.stepStatViewHelper;
        if (aelVar != null) {
            aelVar.a();
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void p5(LocalDate date) {
        b4().setText(M3(date));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.tools.ViewPagerSliceCompat.c
    public void w(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("StepDetailDayFrag", "onSlideRightEnd " + startDate + " - " + endDate);
        if (qc7.a()) {
            a5();
            getDetailViewModel().d0(startDate, endDate);
            getDetailViewModel().b0(startDate, endDate);
        }
    }
}

package com.heytap.health.heartrate.ui;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$string;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.ui.HeartRateHistoryDayFragment;
import com.heytap.health.heartrate.ui.card.AtrialFibrilWarnCard;
import com.heytap.health.heartrate.ui.card.HeartDetailCard;
import com.heytap.health.heartrate.ui.card.HeartWarnCard;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.heartrate.utils.ChartType;
import com.heytap.health.heartrate.view.HeartRateDayView;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.heytap.health.heartrate.viewmodel.HeartRateChartStyleViewModel;
import com.oplus.aiunit.vision.ct8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.i59;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.r49;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.sm8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 f2\u00020\u0001:\u0001gB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010\u001dJ'\u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0017H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0003J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u001bH\u0016¢\u0006\u0004\b5\u0010\u001dR\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010JR \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010JR\u0016\u0010c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010JR\u0016\u0010e\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010J¨\u0006h"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment;", "<init>", "()V", "", "n3", "m3", "l3", "o1", "g3", "", "Lcom/oplus/aiunit/vision/r49;", "dataList", "w3", "(Ljava/util/List;)V", "dayBean", "B3", "(Lcom/oplus/aiunit/vision/r49;)V", "", "timestamp", "", "b3", "(J)Ljava/lang/String;", "", "isLine", "c3", "(Z)V", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "u1", "t1", "y0", "startTime", "endTime", "skip", "z1", "(JJZ)V", "A0", "(J)J", "W0", "i1", "z2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "w0", "()Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "v1", "s1", "V0", "Lcom/heytap/health/heartrate/view/HeartRateDayView;", "Q", "Lcom/heytap/health/heartrate/view/HeartRateDayView;", "mHeartRateDayView", "Lcom/heytap/health/heartrate/ui/card/HeartDetailCard;", "R", "Lcom/heytap/health/heartrate/ui/card/HeartDetailCard;", "mDetailCardView", "Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", "mWarnCardView", "Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "X", "Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "mAtrialFibrilWarnCard", "Lcom/oplus/aiunit/vision/i59;", "Y", "Lcom/oplus/aiunit/vision/i59;", "mHeartRateDayPaging", "Z", "I", "mCurrentPosition", "", "d0", "Ljava/lang/Object;", "mLoadingTaskToken", "e0", "Lcom/oplus/aiunit/vision/r49;", "mCurrentData", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "f0", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "mOnPageChangeListener", "g0", "J", "mDefaultTimestamp", "firstLoading", "Landroidx/lifecycle/Observer;", "i0", "Landroidx/lifecycle/Observer;", "mObserverDetailData", "j0", "isChartShowReported", "k0", "isDetailCardReported", "l0", "isWarnCardReported", "m0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateHistoryDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateHistoryDayFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,431:1\n254#2:432\n*S KotlinDebug\n*F\n+ 1 HeartRateHistoryDayFragment.kt\ncom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment\n*L\n223#1:432\n*E\n"})
/* loaded from: classes10.dex */
public final class HeartRateHistoryDayFragment extends HeartRateHistoryBaseFragment {

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q, reason: from kotlin metadata */
    public HeartRateDayView mHeartRateDayView;

    /* renamed from: R, reason: from kotlin metadata */
    public HeartDetailCard mDetailCardView;

    /* renamed from: W, reason: from kotlin metadata */
    public HeartWarnCard mWarnCardView;

    /* renamed from: X, reason: from kotlin metadata */
    public AtrialFibrilWarnCard mAtrialFibrilWarnCard;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public i59 mHeartRateDayPaging;

    /* renamed from: d0, reason: from kotlin metadata */
    @Nullable
    public Object mLoadingTaskToken;

    /* renamed from: e0, reason: from kotlin metadata */
    @Nullable
    public r49 mCurrentData;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public ViewPager.OnPageChangeListener mOnPageChangeListener;

    /* renamed from: g0, reason: from kotlin metadata */
    public long mDefaultTimestamp;

    /* renamed from: j0, reason: from kotlin metadata */
    public boolean isChartShowReported;

    /* renamed from: k0, reason: from kotlin metadata */
    public boolean isDetailCardReported;

    /* renamed from: l0, reason: from kotlin metadata */
    public boolean isWarnCardReported;

    /* renamed from: Z, reason: from kotlin metadata */
    public int mCurrentPosition = -1;

    /* renamed from: h0, reason: from kotlin metadata */
    public boolean firstLoading = true;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<r49>> mObserverDetailData = new Observer() { // from class: com.oplus.aiunit.vision.e69
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws Resources.NotFoundException {
            HeartRateHistoryDayFragment.v3(this.i, (List) obj);
        }
    };

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment$a;", "", "<init>", "()V", "", "timestamp", "Lcom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Lcom/heytap/health/heartrate/ui/HeartRateHistoryDayFragment;", "", "TAG", "Ljava/lang/String;", "TAG_TIME_STAMP", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.heartrate.ui.HeartRateHistoryDayFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeartRateHistoryDayFragment a(long timestamp) {
            Bundle bundle = new Bundle();
            bundle.putLong("tag_time_stamp", timestamp);
            HeartRateHistoryDayFragment heartRateHistoryDayFragment = new HeartRateHistoryDayFragment();
            heartRateHistoryDayFragment.setArguments(bundle);
            return heartRateHistoryDayFragment;
        }

        public Companion() {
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

    public static final void A3(HeartRateHistoryDayFragment heartRateHistoryDayFragment, int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = heartRateHistoryDayFragment.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    public static final Unit d3(boolean z) {
        pqc.a().a("moduleid", 2).a("position1", 1).a("position2", Integer.valueOf(z ? 2 : 1)).b();
        return Unit.INSTANCE;
    }

    private final void g3() {
        sm8.a("HeartRateDayFragment", "fetchHeartRateHistoryBorDer");
        if (System.currentTimeMillis() < SlicePageUtil.CHART_DETAILS_START_TIME) {
            r49 r49Var = new r49();
            r49Var.m();
            final ArrayList arrayList = new ArrayList();
            arrayList.add(r49Var);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j69
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    HeartRateHistoryDayFragment.h3(this.i, arrayList);
                }
            });
            return;
        }
        long j = this.mDefaultTimestamp;
        long jW0 = j != 0 ? W0(j) : getMDefaultShowStartTime();
        i59 i59Var = this.mHeartRateDayPaging;
        if (i59Var != null) {
            i59Var.g(jW0);
        }
        sm8.c("HeartRateDayFragment", "first time defaultTime is " + h55.i(jW0));
    }

    public static final void h3(HeartRateHistoryDayFragment heartRateHistoryDayFragment, List list) throws Resources.NotFoundException {
        heartRateHistoryDayFragment.w3(list);
        Object obj = heartRateHistoryDayFragment.mLoadingTaskToken;
        if (obj != null) {
            ThreadUtils.removeTask(obj);
        }
        View mLoadingView = heartRateHistoryDayFragment.getMLoadingView();
        if (mLoadingView != null) {
            mLoadingView.setVisibility(8);
        }
        HeartRateDayView heartRateDayView = heartRateHistoryDayFragment.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.setVisibility(0);
        heartRateHistoryDayFragment.mLoadingTaskToken = null;
    }

    public static final Unit j3(HeartRateHistoryDayFragment heartRateHistoryDayFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        heartRateHistoryDayFragment.c3(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void l3() {
        if (r1()) {
            HeartRateDayView heartRateDayView = this.mHeartRateDayView;
            if (heartRateDayView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                heartRateDayView = null;
            }
            FamilyMoreDataDetailConfigBean familyDetailConfig = getFamilyDetailConfig();
            heartRateDayView.setSsoid(familyDetailConfig != null ? familyDetailConfig.getSsoid() : null);
        }
    }

    private final void m3() {
        this.mOnPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.heartrate.ui.HeartRateHistoryDayFragment$initMonitor$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int pageIndex) {
                sm8.a("HeartRateDayFragment", "onPageSelected pageIndex is " + pageIndex + " ,mCurrentPosition is " + this.i.mCurrentPosition);
                HeartRateDayView heartRateDayView = this.i.mHeartRateDayView;
                HeartRateDayView heartRateDayView2 = null;
                if (heartRateDayView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                    heartRateDayView = null;
                }
                int currentItem = heartRateDayView.getCurrentItem();
                HeartRateDayView heartRateDayView3 = this.i.mHeartRateDayView;
                if (heartRateDayView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                    heartRateDayView3 = null;
                }
                r49 r49Var = heartRateDayView3.getData().get(currentItem);
                Intrinsics.checkNotNullExpressionValue(r49Var, "get(...)");
                r49 r49Var2 = r49Var;
                long jW0 = this.i.W0(r49Var2.h());
                if (this.i.getMLastStartTime() != 0 && jW0 != this.i.getMLastStartTime()) {
                    HeartRateHistoryDayFragment heartRateHistoryDayFragment = this.i;
                    heartRateHistoryDayFragment.A1(jW0 < heartRateHistoryDayFragment.getMLastStartTime());
                }
                this.i.m2(jW0);
                HeartRateHistoryDayFragment heartRateHistoryDayFragment2 = this.i;
                heartRateHistoryDayFragment2.h2(heartRateHistoryDayFragment2.A0(r49Var2.d()));
                i59 i59Var = this.i.mHeartRateDayPaging;
                if (i59Var != null) {
                    i59Var.c(pageIndex);
                }
                this.i.B3(r49Var2);
                HeartRateDayView heartRateDayView4 = this.i.mHeartRateDayView;
                if (heartRateDayView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                } else {
                    heartRateDayView2 = heartRateDayView4;
                }
                heartRateDayView2.k(pageIndex);
                this.i.mCurrentPosition = pageIndex;
                this.i.mCurrentData = r49Var2;
            }
        };
        HeartRateDayView heartRateDayView = this.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        Intrinsics.checkNotNull(onPageChangeListener);
        heartRateDayView.addOnPageChangeListener(onPageChangeListener);
    }

    public static final void q3(final HeartRateHistoryDayFragment heartRateHistoryDayFragment, long j, long j2) {
        sm8.a("HeartRateDayFragment", "HeartRateDayViewpagePaging start is " + h55.i(j) + " end is " + h55.i(j2));
        heartRateHistoryDayFragment.U0().z(j, j2).observe(heartRateHistoryDayFragment.requireActivity(), heartRateHistoryDayFragment.mObserverDetailData);
        if (heartRateHistoryDayFragment.firstLoading) {
            Object obj = heartRateHistoryDayFragment.mLoadingTaskToken;
            if (obj != null) {
                ThreadUtils.removeTask(obj);
            }
            heartRateHistoryDayFragment.mLoadingTaskToken = ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l69
                @Override // java.lang.Runnable
                public final void run() {
                    HeartRateHistoryDayFragment.s3(this.i);
                }
            }, 500L);
        } else {
            View mLoadingView = heartRateHistoryDayFragment.getMLoadingView();
            if (mLoadingView != null) {
                mLoadingView.setVisibility(0);
            }
        }
        HeartRateDayView heartRateDayView = heartRateHistoryDayFragment.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.setVisibility(4);
        heartRateHistoryDayFragment.firstLoading = false;
    }

    public static final void s3(HeartRateHistoryDayFragment heartRateHistoryDayFragment) {
        View mLoadingView = heartRateHistoryDayFragment.getMLoadingView();
        if (mLoadingView != null) {
            mLoadingView.setVisibility(0);
        }
    }

    public static final void t3(View.OnScrollChangeListener onScrollChangeListener, LinearLayout linearLayout, HeartRateHistoryDayFragment heartRateHistoryDayFragment, View view, int i, int i2, int i3, int i4) {
        View view2;
        if (onScrollChangeListener != null) {
            view2 = view;
            onScrollChangeListener.onScrollChange(view2, i, i2, i3, i4);
        } else {
            view2 = view;
        }
        Rect rect = new Rect();
        view2.getHitRect(rect);
        Intrinsics.checkNotNull(linearLayout);
        int i5 = 1;
        for (View view3 : ViewGroupKt.getChildren(linearLayout)) {
            if (view3 instanceof HeartDetailCard) {
                i5++;
                if (!heartRateHistoryDayFragment.isDetailCardReported && view3.getLocalVisibleRect(rect)) {
                    heartRateHistoryDayFragment.C1(i5, "心率详情");
                    heartRateHistoryDayFragment.isDetailCardReported = true;
                }
            } else if (view3 instanceof HeartWarnCard) {
                if (view3.getVisibility() == 0) {
                    i5++;
                    if (!heartRateHistoryDayFragment.isWarnCardReported && view3.getLocalVisibleRect(rect)) {
                        heartRateHistoryDayFragment.C1(i5, "安静心率预警");
                        heartRateHistoryDayFragment.isWarnCardReported = true;
                    }
                }
            } else if ((view3 instanceof FrameLayout) && !heartRateHistoryDayFragment.isChartShowReported && view3.getLocalVisibleRect(rect)) {
                heartRateHistoryDayFragment.C1(i5, "心率范围");
                heartRateHistoryDayFragment.isChartShowReported = true;
            }
        }
    }

    public static final Unit u3(HeartRateHistoryDayFragment heartRateHistoryDayFragment) {
        heartRateHistoryDayFragment.o1();
        return Unit.INSTANCE;
    }

    public static final void v3(HeartRateHistoryDayFragment heartRateHistoryDayFragment, List dataList) throws Resources.NotFoundException {
        List<r49> listEmptyList;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        i59 i59Var = heartRateHistoryDayFragment.mHeartRateDayPaging;
        if (i59Var == null || (listEmptyList = i59Var.j(dataList)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        sm8.c("HeartRateDayFragment", "observe heartrate chart data size is " + listEmptyList.size());
        Object obj = heartRateHistoryDayFragment.mLoadingTaskToken;
        if (obj != null) {
            ThreadUtils.removeTask(obj);
        }
        View mLoadingView = heartRateHistoryDayFragment.getMLoadingView();
        if (mLoadingView != null) {
            mLoadingView.setVisibility(8);
        }
        HeartRateDayView heartRateDayView = heartRateHistoryDayFragment.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.setVisibility(0);
        heartRateHistoryDayFragment.mLoadingTaskToken = null;
        heartRateHistoryDayFragment.w3(listEmptyList);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long A0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).plusDays(1L).toInstant().toEpochMilli() - 1000;
    }

    public final void B3(r49 dayBean) {
        sm8.a("HeartRateDayFragment", "refreshContentView, data time = " + i55.a(dayBean.h(), "yyyy-MM-dd HH:mm:ss"));
        N1(b3(dayBean.h()), dayBean.h() > SlicePageUtil.CHART_DETAILS_START_TIME, dayBean.d() < getMEndTime());
        HeartDetailCard heartDetailCard = this.mDetailCardView;
        AtrialFibrilWarnCard atrialFibrilWarnCard = null;
        if (heartDetailCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailCardView");
            heartDetailCard = null;
        }
        heartDetailCard.l(dayBean.f(), dayBean.e());
        HeartWarnCard heartWarnCard = this.mWarnCardView;
        if (heartWarnCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWarnCardView");
            heartWarnCard = null;
        }
        heartWarnCard.b(dayBean.e(), dayBean.q());
        AtrialFibrilWarnCard atrialFibrilWarnCard2 = this.mAtrialFibrilWarnCard;
        if (atrialFibrilWarnCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAtrialFibrilWarnCard");
        } else {
            atrialFibrilWarnCard = atrialFibrilWarnCard2;
        }
        atrialFibrilWarnCard.d(dayBean.h());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int V0() {
        return 1;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long W0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final String b3(long timestamp) {
        String[] strArr = {getString(R$string.lib_base_date_monday), getString(R$string.lib_base_date_tuesday), getString(R$string.lib_base_date_wednesday), getString(R$string.lib_base_date_thursday), getString(R$string.lib_base_date_friday), getString(R$string.lib_base_date_saturday), getString(R$string.lib_base_date_sunday)};
        String str = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().getYear() != LocalDate.now(ZoneId.systemDefault()).getYear() ? "yyyyMMMdd" : "MMMd";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s，%s", Arrays.copyOf(new Object[]{op9.d(timestamp, str), strArr[r0.getDayOfWeek().getValue() - 1]}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void c3(final boolean isLine) {
        ChartType chartType = isLine ? ChartType.LINE : ChartType.BAR;
        B2(new Function0() { // from class: com.oplus.aiunit.vision.g69
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryDayFragment.d3(isLine);
            }
        });
        HeartRateDayView heartRateDayView = this.mHeartRateDayView;
        HeartRateDayView heartRateDayView2 = null;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.i(chartType);
        HeartRateDayView heartRateDayView3 = this.mHeartRateDayView;
        if (heartRateDayView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
        } else {
            heartRateDayView2 = heartRateDayView3;
        }
        heartRateDayView2.h();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_heart_rate_fragment_history_day;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long i1(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ((HeartRateChartStyleViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HeartRateChartStyleViewModel.class)).r().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.d69
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateHistoryDayFragment.j3(this.i, (Boolean) obj);
            }
        }));
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        long dayTime;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        View viewFindViewById = view.findViewById(R$id.view_heart_rate_day);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mHeartRateDayView = (HeartRateDayView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.heart_detail_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mDetailCardView = (HeartDetailCard) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.heart_warn_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mWarnCardView = (HeartWarnCard) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.heart_atrial_fibril_warn_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        AtrialFibrilWarnCard atrialFibrilWarnCard = (AtrialFibrilWarnCard) viewFindViewById4;
        this.mAtrialFibrilWarnCard = atrialFibrilWarnCard;
        HeartWarnCard heartWarnCard = null;
        if (atrialFibrilWarnCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAtrialFibrilWarnCard");
            atrialFibrilWarnCard = null;
        }
        FamilyMoreDataDetailConfigBean familyDetailConfig = getFamilyDetailConfig();
        atrialFibrilWarnCard.setViewModelSsoid(familyDetailConfig != null ? familyDetailConfig.getSsoid() : null);
        AtrialFibrilWarnCard atrialFibrilWarnCard2 = this.mAtrialFibrilWarnCard;
        if (atrialFibrilWarnCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAtrialFibrilWarnCard");
            atrialFibrilWarnCard2 = null;
        }
        atrialFibrilWarnCard2.setHealthFrgType(HealthFrgType.DAY);
        HeartWarnCard heartWarnCard2 = this.mWarnCardView;
        if (heartWarnCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWarnCardView");
        } else {
            heartWarnCard = heartWarnCard2;
        }
        heartWarnCard.setShowArrow(true);
        int i = R$id.layout_date_picker;
        rlo.d(this, view.findViewById(i));
        rlo.d(this, g0(R$id.content_container));
        rlo.e(this, g0(R$id.frame_heart_rate_chart));
        view.findViewById(i).setBackgroundResource(R$color.lib_base_card_white_bg);
        if (r1()) {
            FamilyMoreDataDetailConfigBean familyDetailConfig2 = getFamilyDetailConfig();
            Intrinsics.checkNotNull(familyDetailConfig2);
            dayTime = familyDetailConfig2.getDayTime();
        } else {
            Bundle arguments = getArguments();
            dayTime = arguments != null ? arguments.getLong("tag_time_stamp") : 0L;
        }
        this.mDefaultTimestamp = dayTime;
        m3();
        B2(new Function0() { // from class: com.oplus.aiunit.vision.f69
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryDayFragment.u3(this.i);
            }
        });
        l3();
    }

    public final void n3() {
        this.mHeartRateDayPaging = new i59(getMStartTime(), getMEndTime(), new ct8() { // from class: com.oplus.aiunit.vision.i69
            @Override // com.oplus.aiunit.vision.ct8
            public final void a(long j, long j2) {
                HeartRateHistoryDayFragment.q3(this.a, j, j2);
            }
        });
    }

    public final void o1() {
        final View.OnScrollChangeListener onScrollChangeListenerK = R0().k();
        final LinearLayout linearLayout = (LinearLayout) g0(R$id.content_container);
        S0().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.h69
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                HeartRateHistoryDayFragment.t3(onScrollChangeListenerK, linearLayout, this, view, i, i2, i3, i4);
            }
        });
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void s1() {
        HeartRateDayView heartRateDayView = this.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.l();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void t1() throws Resources.NotFoundException {
        sm8.a("HeartRateDayFragment", "onNextClick");
        i59 i59Var = this.mHeartRateDayPaging;
        if (i59Var != null) {
            HeartRateDayView heartRateDayView = this.mHeartRateDayView;
            if (heartRateDayView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                heartRateDayView = null;
            }
            heartRateDayView.setCurrentItem(i59Var.getCurIndex() + 1, true);
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void u1() throws Resources.NotFoundException {
        sm8.a("HeartRateDayFragment", "onPreClick");
        i59 i59Var = this.mHeartRateDayPaging;
        if (i59Var != null) {
            HeartRateDayView heartRateDayView = this.mHeartRateDayView;
            if (heartRateDayView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                heartRateDayView = null;
            }
            heartRateDayView.setCurrentItem(i59Var.getCurIndex() - 1, true);
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void v1() {
        sm8.a("HeartRateDayFragment", "doAnimation");
        HeartRateDayView heartRateDayView = this.mHeartRateDayView;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.h();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    @NotNull
    public HeartRateCardViewModel w0() {
        return (HeartRateCardViewModel) new ViewModelProvider(this).get(HeartRateCardViewModel.class);
    }

    public final void w3(List<? extends r49> dataList) throws Resources.NotFoundException {
        i59 i59Var = this.mHeartRateDayPaging;
        final int curIndex = i59Var != null ? i59Var.getCurIndex() : 0;
        HeartRateDayView heartRateDayView = this.mHeartRateDayView;
        HeartRateDayView heartRateDayView2 = null;
        if (heartRateDayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
            heartRateDayView = null;
        }
        heartRateDayView.setData(dataList);
        sm8.c("HeartRateDayFragment", "refreshChartView, currentItem = " + curIndex + ", data size = " + dataList.size() + " mCurrentPosition is " + this.mCurrentPosition);
        if (this.mCurrentPosition == curIndex) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k69
                @Override // java.lang.Runnable
                public final void run() {
                    HeartRateHistoryDayFragment.A3(this.i, curIndex);
                }
            }, 50L);
            return;
        }
        HeartRateDayView heartRateDayView3 = this.mHeartRateDayView;
        if (heartRateDayView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
        } else {
            heartRateDayView2 = heartRateDayView3;
        }
        heartRateDayView2.setCurrentItem(curIndex, false);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int y0() {
        return ChartTimeUnit.DAY.getTimeUnit();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z1(long startTime, long endTime, boolean skip) throws Resources.NotFoundException {
        i59 i59Var = this.mHeartRateDayPaging;
        if (i59Var != null) {
            int iF = i59Var.f(startTime);
            sm8.a("HeartRateDayFragment", "onTimeRangeChanged index is " + iF);
            if (iF != -1) {
                HeartRateDayView heartRateDayView = this.mHeartRateDayView;
                if (heartRateDayView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeartRateDayView");
                    heartRateDayView = null;
                }
                heartRateDayView.setCurrentItem(iF, false);
            }
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z2() {
        n3();
        g3();
    }
}

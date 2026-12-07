package com.heytap.health.sleep.week.card;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.SleepHistoryBaseFragment;
import com.heytap.health.sleep.listener.SleepHistoryChartTouchListener;
import com.heytap.health.sleep.view.CalendarPanelFragment;
import com.heytap.health.sleep.view.SleepCustBarChart;
import com.heytap.health.sleep.week.SleepHistoryWeekFragment;
import com.heytap.health.sleep.week.card.SleepBaseViewPageCard;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;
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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\b'\u0018\u0000 92\u00020\u0001:\u0002\u008b\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000fH&¢\u0006\u0004\b \u0010\u001eJ\u001d\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\rH&¢\u0006\u0004\b%\u0010\u0011J'\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u000f¢\u0006\u0004\b-\u0010\u001eJ\u0017\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H&¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010=\u001a\u0002068\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010A\u001a\u0002068\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\"\u0010E\u001a\u0002068\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bB\u00108\u001a\u0004\bC\u0010:\"\u0004\bD\u0010<R\"\u0010L\u001a\u00020F8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020M8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b%\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010Y\u001a\u00020\u00168\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bH\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010c\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010\u0011R\"\u0010h\u001a\u00020&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010d\u001a\u0004\be\u0010f\"\u0004\b_\u0010gR\"\u0010l\u001a\u00020&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bi\u0010d\u001a\u0004\bj\u0010f\"\u0004\bk\u0010gR$\u0010r\u001a\u0004\u0018\u00010m8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010n\u001a\u0004\bd\u0010o\"\u0004\bp\u0010qR\"\u0010y\u001a\u00020s8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\be\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010|\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bu\u0010_\u001a\u0004\bz\u0010a\"\u0004\b{\u0010\u0011R\"\u0010\u007f\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010d\u001a\u0004\b^\u0010f\"\u0004\b~\u0010gR%\u0010\u0082\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0080\u0001\u0010d\u001a\u0004\b[\u0010f\"\u0005\b\u0081\u0001\u0010gR%\u0010\u0084\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bO\u0010d\u001a\u0005\b\u0080\u0001\u0010f\"\u0005\b\u0083\u0001\u0010gR$\u0010\u0086\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bU\u0010d\u001a\u0004\b}\u0010f\"\u0005\b\u0085\u0001\u0010gR\u001d\u0010\u0088\u0001\u001a\u00020&8DX\u0084\u0084\u0002¢\u0006\r\n\u0005\b5\u0010\u0087\u0001\u001a\u0004\b5\u0010fR\u001a\u0010\u008a\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0089\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/heytap/health/sleep/week/card/SleepBaseViewPageCard;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;", "mFragment", "", "chartCardPosition", "<init>", "(Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;I)V", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "z", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "isNext", "", "u", "(Z)V", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "o0", "()V", "U", "N", "firstPosition", "n0", "(ZI)V", "startAni", "v", "", "startTime", "endTime", "", "str", "d0", "(JJLjava/lang/String;)V", "m0", "Ljava/time/LocalDate;", "date", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/time/LocalDate;)V", TtmlNode.TAG_P, "Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;", "q", "I", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "M", "()Landroid/widget/TextView;", "l0", "(Landroid/widget/TextView;)V", "tvTitle", CmcdData.STREAMING_FORMAT_SS, "K", "j0", "tvNoData", "t", "L", "k0", "tvSleepTime", "Lcom/heytap/health/sleep/view/SleepCustBarChart;", "Lcom/heytap/health/sleep/view/SleepCustBarChart;", "w", "()Lcom/heytap/health/sleep/view/SleepCustBarChart;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/heytap/health/sleep/view/SleepCustBarChart;)V", "barChart", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "G", "()Landroid/widget/LinearLayout;", "e0", "(Landroid/widget/LinearLayout;)V", "linRem", "Landroid/view/View;", "H", "()Landroid/view/View;", "f0", "(Landroid/view/View;)V", "loadingView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "x", "Landroidx/constraintlayout/widget/ConstraintLayout;", "sleepChartContainer", "y", "Z", "R", "()Z", "h0", "isNotData", "J", "C", "()J", "(J)V", "chartLowestVisibleTime", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "Y", "chartHighestVisibleTime", "Lcom/oplus/aiunit/vision/kwi;", "Lcom/oplus/aiunit/vision/kwi;", "()Lcom/oplus/aiunit/vision/kwi;", "i0", "(Lcom/oplus/aiunit/vision/kwi;)V", "sleepChartDataBean", "Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "D", "()Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "a0", "(Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;)V", "chartTouchListener", "Q", "g0", "isNeedCalibrationChart", ExifInterface.LONGITUDE_EAST, "X", "borderStartTime", UserInfo.SEX_FEMALE, ExifInterface.LONGITUDE_WEST, "borderEndTime", "c0", "curDayStartTime", "b0", "curDayEndTime", "Lkotlin/Lazy;", "locationTime", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepBaseViewPageCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepBaseViewPageCard.kt\ncom/heytap/health/sleep/week/card/SleepBaseViewPageCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,294:1\n1869#2,2:295\n*S KotlinDebug\n*F\n+ 1 SleepBaseViewPageCard.kt\ncom/heytap/health/sleep/week/card/SleepBaseViewPageCard\n*L\n259#1:295,2\n*E\n"})
/* loaded from: classes11.dex */
public abstract class SleepBaseViewPageCard extends ss8 {
    public static final int Q = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public kwi sleepChartDataBean;

    /* renamed from: C, reason: from kotlin metadata */
    public SleepHistoryChartTouchListener chartTouchListener;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isNeedCalibrationChart;

    /* renamed from: E, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: F, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: G, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: H, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationTime;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final SleepHistoryWeekFragment mFragment;

    /* renamed from: q, reason: from kotlin metadata */
    public final int chartCardPosition;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView tvTitle;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvNoData;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView tvSleepTime;

    /* renamed from: u, reason: from kotlin metadata */
    public SleepCustBarChart barChart;

    /* renamed from: v, reason: from kotlin metadata */
    public LinearLayout linRem;

    /* renamed from: w, reason: from kotlin metadata */
    public View loadingView;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout sleepChartContainer;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isNotData;

    /* renamed from: z, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/sleep/week/card/SleepBaseViewPageCard$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            SleepBaseViewPageCard.this.w().j = -1;
            SleepBaseViewPageCard.this.o0();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            int iRoundToInt = MathKt.roundToInt(e != null ? e.getX() : -1.0f);
            f2b.c("SleepViewPage", "onValueSelected index=" + iRoundToInt);
            SleepBaseViewPageCard.this.w().j = iRoundToInt;
            SleepBaseViewPageCard.this.o0();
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

    public SleepBaseViewPageCard(@NotNull SleepHistoryWeekFragment mFragment, int i) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.mFragment = mFragment;
        this.chartCardPosition = i;
        this.isNotData = true;
        this.locationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yui
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(SleepBaseViewPageCard.S(this.i));
            }
        });
    }

    public static final Unit A(SleepBaseViewPageCard sleepBaseViewPageCard, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        sleepBaseViewPageCard.T(date);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final String O(int i, double d) {
        return c3d.h((int) (d / 3600000)) + "H";
    }

    public static final Unit P(final SleepBaseViewPageCard sleepBaseViewPageCard, LifecycleOwner lifecycleOwner) {
        final Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.heytap.health.sleep.week.card.SleepBaseViewPageCard$initView$3$1$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final /* synthetic */ class a {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        try {
                            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i = a.$EnumSwitchMapping$0[event.ordinal()];
                    if (i == 1 || i == 2) {
                        this.i.U();
                    } else {
                        if (i != 3) {
                            return;
                        }
                        lifecycle.removeObserver(this);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final long S(SleepBaseViewPageCard sleepBaseViewPageCard) {
        Bundle arguments = sleepBaseViewPageCard.mFragment.getArguments();
        return arguments != null ? arguments.getLong("location_Time") : RangesKt.coerceAtMost(0L, System.currentTimeMillis());
    }

    private final COUIPanelFragment z(final COUIBottomSheetDialogFragment dialogFragment) {
        return new CalendarPanelFragment(null, LocalDateTime.ofInstant(Instant.ofEpochMilli(this.chartLowestVisibleTime), ZoneId.systemDefault()).toLocalDate(), Long.valueOf(this.borderStartTime), new Function1() { // from class: com.oplus.aiunit.vision.vui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBaseViewPageCard.A(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    /* renamed from: B, reason: from getter */
    public final long getChartHighestVisibleTime() {
        return this.chartHighestVisibleTime;
    }

    /* renamed from: C, reason: from getter */
    public final long getChartLowestVisibleTime() {
        return this.chartLowestVisibleTime;
    }

    @NotNull
    public final SleepHistoryChartTouchListener D() {
        SleepHistoryChartTouchListener sleepHistoryChartTouchListener = this.chartTouchListener;
        if (sleepHistoryChartTouchListener != null) {
            return sleepHistoryChartTouchListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chartTouchListener");
        return null;
    }

    /* renamed from: E, reason: from getter */
    public final long getCurDayEndTime() {
        return this.curDayEndTime;
    }

    /* renamed from: F, reason: from getter */
    public final long getCurDayStartTime() {
        return this.curDayStartTime;
    }

    @NotNull
    public final LinearLayout G() {
        LinearLayout linearLayout = this.linRem;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linRem");
        return null;
    }

    @NotNull
    public final View H() {
        View view = this.loadingView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final long I() {
        return ((Number) this.locationTime.getValue()).longValue();
    }

    @Nullable
    /* renamed from: J, reason: from getter */
    public final kwi getSleepChartDataBean() {
        return this.sleepChartDataBean;
    }

    @NotNull
    public final TextView K() {
        TextView textView = this.tvNoData;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
        return null;
    }

    @NotNull
    public final TextView L() {
        TextView textView = this.tvSleepTime;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvSleepTime");
        return null;
    }

    @NotNull
    public final TextView M() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        return null;
    }

    public abstract void N();

    /* renamed from: Q, reason: from getter */
    public final boolean getIsNeedCalibrationChart() {
        return this.isNeedCalibrationChart;
    }

    /* renamed from: R, reason: from getter */
    public final boolean getIsNotData() {
        return this.isNotData;
    }

    public abstract void T(@NotNull LocalDate date);

    public void U() {
        Lifecycle lifecycle;
        FragmentActivity activity = this.mFragment.getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.RESUMED && this.barChart != null) {
            w().animateReset();
        }
    }

    public final void V(@NotNull SleepCustBarChart sleepCustBarChart) {
        Intrinsics.checkNotNullParameter(sleepCustBarChart, "<set-?>");
        this.barChart = sleepCustBarChart;
    }

    public final void W(long j) {
        this.borderEndTime = j;
    }

    public final void X(long j) {
        this.borderStartTime = j;
    }

    public final void Y(long j) {
        this.chartHighestVisibleTime = j;
    }

    public final void Z(long j) {
        this.chartLowestVisibleTime = j;
    }

    public final void a0(@NotNull SleepHistoryChartTouchListener sleepHistoryChartTouchListener) {
        Intrinsics.checkNotNullParameter(sleepHistoryChartTouchListener, "<set-?>");
        this.chartTouchListener = sleepHistoryChartTouchListener;
    }

    public final void b0(long j) {
        this.curDayEndTime = j;
    }

    public final void c0(long j) {
        this.curDayStartTime = j;
    }

    public final void d0(long startTime, long endTime, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ImageView ivLast = this.mFragment.getIvLast();
        if (ivLast != null) {
            ivLast.setVisibility(startTime <= this.borderStartTime ? 8 : 0);
        }
        ImageView ivNext = this.mFragment.getIvNext();
        if (ivNext != null) {
            wv8 wv8Var = wv8.a;
            ivNext.setVisibility(wv8Var.d(endTime) >= wv8Var.d(this.borderEndTime) ? 8 : 0);
        }
        TextView tvSleepDate = this.mFragment.getTvSleepDate();
        if (tvSleepDate != null) {
            tvSleepDate.setText(str);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_item_base_viewpager;
    }

    public final void e0(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.linRem = linearLayout;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        ConstraintLayout constraintLayout = this.sleepChartContainer;
        if (constraintLayout != null) {
            rlo.d(this.mFragment, constraintLayout);
        }
    }

    public final void f0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.loadingView = view;
    }

    public final void g0(boolean z) {
        this.isNeedCalibrationChart = z;
    }

    public final void h0(boolean z) {
        this.isNotData = z;
    }

    public final void i0(@Nullable kwi kwiVar) {
        this.sleepChartDataBean = kwiVar;
    }

    public final void j0(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvNoData = textView;
    }

    public final void k0(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvSleepTime = textView;
    }

    public final void l0(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTitle = textView;
    }

    public final void m0() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        if (this.sleepChartDataBean == null || (activity = this.mFragment.getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof SleepHistoryBaseFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(z(cOUIBottomSheetDialogFragment3));
                FragmentActivity activity2 = this.mFragment.getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    public final void n0(boolean isNext, int firstPosition) {
        if (firstPosition <= this.chartCardPosition) {
            float fA = D().a(isNext);
            w().animateWaveY(Float.valueOf(fA), Float.valueOf(fA + w().getVisibleXRange()));
            return;
        }
        this.isNeedCalibrationChart = true;
        f2b.c("SleepViewPage", "slidingDate 1 lowestVisibleX:" + w().getLowestVisibleX());
        u(isNext);
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewFindViewById = cardView.findViewById(R$id.tv_all_sleep_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        l0((TextView) viewFindViewById);
        View viewFindViewById2 = cardView.findViewById(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        j0((TextView) viewFindViewById2);
        View viewFindViewById3 = cardView.findViewById(R$id.tv_sleep_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        k0((TextView) viewFindViewById3);
        View viewFindViewById4 = cardView.findViewById(R$id.view_sleep_history_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        V((SleepCustBarChart) viewFindViewById4);
        View viewFindViewById5 = cardView.findViewById(R$id.lin_rem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        e0((LinearLayout) viewFindViewById5);
        View viewFindViewById6 = cardView.findViewById(R$id.rank_loading_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        f0(viewFindViewById6);
        this.sleepChartContainer = (ConstraintLayout) cardView.findViewById(R$id.sleep_chart_container);
        SleepCustBarChart sleepCustBarChartW = w();
        sleepCustBarChartW.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.wui
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepBaseViewPageCard.O(i, d);
            }
        });
        sleepCustBarChartW.setHighlightPerTapEnabled(true);
        sleepCustBarChartW.setHighlightPerDragEnabled(false);
        sleepCustBarChartW.setYAxisLabelCount(3);
        sleepCustBarChartW.setUseDefaultLabelPosition(true);
        sleepCustBarChartW.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(context, 3.67f), UIUtil.dip(context, 3.67f)}, 0.0f));
        sleepCustBarChartW.getXAxis().setGranularityEnabled(true);
        sleepCustBarChartW.enableSkipBarWidthOffset();
        sleepCustBarChartW.setShowYAxisStartLine(false);
        w().setOnChartValueSelectedListener(new b());
        w().setFocusableInTouchMode(true);
        w().requestFocus();
        N();
        this.mFragment.getViewLifecycleOwnerLiveData().observe(this.mFragment.requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.xui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBaseViewPageCard.P(this.i, (LifecycleOwner) obj);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0() {
        boolean z;
        float fCeil = (float) Math.ceil(w().getLowestVisibleX());
        float fFloor = (float) Math.floor(w().getHighestVisibleX());
        double xAxisOffset = w().getXAxisOffset();
        int i = w().j;
        f2b.c("SleepViewPage", "updateRangeValueVisible() xStart=" + xAxisOffset + " low=" + fCeil + "; high=" + fFloor + "; selectedIndex=" + w().j + " ");
        if (i >= 0) {
            float f = i;
            z = f >= fCeil && f <= fFloor;
        }
        float alpha = M().getAlpha();
        float f2 = z ? 0.0f : 1.0f;
        if (alpha == f2) {
            return;
        }
        M().setAlpha(f2);
        L().setAlpha(f2);
        K().setAlpha(f2);
    }

    public final void u(boolean isNext) {
        if (isNext) {
            long j = 604800000;
            this.chartLowestVisibleTime += j;
            long j2 = this.chartHighestVisibleTime + j;
            this.chartHighestVisibleTime = j2;
            long j3 = this.borderEndTime;
            if (j2 > j3) {
                this.chartLowestVisibleTime = (j3 - j) + 1000;
                this.chartHighestVisibleTime = j3;
            }
        } else {
            long j4 = 604800000;
            long j5 = this.chartLowestVisibleTime - j4;
            this.chartLowestVisibleTime = j5;
            this.chartHighestVisibleTime -= j4;
            long j6 = this.borderStartTime;
            if (j5 < j6) {
                this.chartLowestVisibleTime = j6;
                this.chartHighestVisibleTime = j6 + j4;
            }
        }
        f2b.o("SleepViewPage", "changeDate: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", this.chartLowestVisibleTime)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", this.chartHighestVisibleTime)) + ",isNext:" + isNext);
        wv8 wv8Var = wv8.a;
        this.curDayStartTime = wv8Var.o(this.chartLowestVisibleTime);
        this.curDayEndTime = wv8Var.n(this.chartHighestVisibleTime);
        v(false);
    }

    public abstract void v(boolean startAni);

    @NotNull
    public final SleepCustBarChart w() {
        SleepCustBarChart sleepCustBarChart = this.barChart;
        if (sleepCustBarChart != null) {
            return sleepCustBarChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barChart");
        return null;
    }

    /* renamed from: x, reason: from getter */
    public final long getBorderEndTime() {
        return this.borderEndTime;
    }

    /* renamed from: y, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }
}

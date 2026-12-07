package com.heytap.health.main.card;

import android.content.Context;
import android.support.v4.app.ActivityOptionsCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.MenstrualPeriodCard;
import com.heytap.health.main.card.common.HealthCommonCardView;
import com.heytap.health.main.view.MenstrualChartType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual.inter.MenstrualAlarmService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gt8;
import com.oplus.aiunit.vision.gyb;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zzd;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001IB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\nJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010\u0013J\u000f\u0010/\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u0010\u0013J\u0017\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0018\u0010<\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/heytap/health/main/card/MenstrualPeriodCard;", "Lcom/oplus/aiunit/vision/gt8;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "", "U", "()Z", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", "", "q", "()V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "position", "Landroid/content/Context;", "context", "n", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "v", "(Landroid/content/Context;)V", CmcdData.STREAMING_FORMAT_SS, "queryCloudSetting", "Q", "(Z)V", "Landroid/view/View;", "commonView", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "a0", "(Landroid/view/View;Ljava/util/List;)V", "", NotificationCompat.CATEGORY_MESSAGE, "time", "c0", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "path", "Y", "(Ljava/lang/String;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "copyWritingDays", "B", "Ljava/util/List;", "C", "periodSettingDays", "D", "Landroid/view/View;", "mCommonView", "Lcom/heytap/health/menstrual/inter/MenstrualService;", ExifInterface.LONGITUDE_EAST, "Lkotlin/Lazy;", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "menstrualService", "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", UserInfo.SEX_FEMALE, "S", "()Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "alarmService", "G", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualPeriodCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualPeriodCard.kt\ncom/heytap/health/main/card/MenstrualPeriodCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n1#2:383\n1869#3,2:384\n1563#3:386\n1634#3,3:387\n*S KotlinDebug\n*F\n+ 1 MenstrualPeriodCard.kt\ncom/heytap/health/main/card/MenstrualPeriodCard\n*L\n199#1:384,2\n374#1:386\n374#1:387,3\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualPeriodCard extends gt8 {
    public static final int H = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public final int copyWritingDays;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public List<Cycle> cycleList;

    /* renamed from: C, reason: from kotlin metadata */
    public int periodSettingDays;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public View mCommonView;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy menstrualService;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy alarmService;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MenstrualChartType.values().length];
            try {
                iArr[MenstrualChartType.MENSTRUATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MenstrualChartType.PREDICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MenstrualChartType.OVULATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MenstrualChartType.OVULATION_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MenstrualChartType.EMPTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualPeriodCard(@NotNull FragmentActivity activity, @Nullable MultiLayoutAdapter multiLayoutAdapter) {
        super(activity, multiLayoutAdapter);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.copyWritingDays = 3;
        this.cycleList = CollectionsKt.emptyList();
        this.menstrualService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zzb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualPeriodCard.X();
            }
        });
        this.alarmService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a0c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualPeriodCard.P();
            }
        });
        T().b4().observe(activity, new c(new Function1() { // from class: com.oplus.aiunit.vision.b0c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualPeriodCard.J(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit J(MenstrualPeriodCard menstrualPeriodCard, Pair pair) {
        f2b.o("MenstrualPeriodCard", "setting change");
        menstrualPeriodCard.Q(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenstrualAlarmService P() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualAlarmService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualAlarmService");
        return (MenstrualAlarmService) objNavigation;
    }

    public static /* synthetic */ void R(MenstrualPeriodCard menstrualPeriodCard, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        menstrualPeriodCard.Q(z);
    }

    private final MenstrualAlarmService S() {
        return (MenstrualAlarmService) this.alarmService.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstrualService T() {
        return (MenstrualService) this.menstrualService.getValue();
    }

    private final boolean U() {
        if (!T().N1()) {
            return true;
        }
        List<Cycle> list = this.cycleList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Cycle) it.next()).e());
        }
        List list2 = (List) CollectionsKt.firstOrNull((List) arrayList);
        return (list2 != null ? (Period) CollectionsKt.firstOrNull(list2) : null) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenstrualService X() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        return (MenstrualService) objNavigation;
    }

    public static final void Z(MenstrualPeriodCard menstrualPeriodCard, Context context, View view) {
        menstrualPeriodCard.v(context);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit b0(List list, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-613893421, i, -1, "com.heytap.health.main.card.MenstrualPeriodCard.processData.<anonymous> (MenstrualPeriodCard.kt:184)");
            }
            gyb.l(list, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void Q(boolean queryCloudSetting) {
        f2b.o("MenstrualPeriodCard", "fetchData queryCloudSetting=" + queryCloudSetting);
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mActivity), fw8.a.f(), null, new MenstrualPeriodCard$fetchData$1(queryCloudSetting, this, null), 2, null);
    }

    public final void V() {
        f2b.o(this.i, "jumpToDetail");
        Y(T().g() ? "/menstrual_period/MenstrualDetailActivity" : "/menstrual_period/MenstrualDetailActivityV2");
    }

    public final void W() {
        f2b.o(this.i, "jumpToSetting");
        Y("/menstrual_period/CycleSettingActivity");
    }

    public final void Y(String path) {
        if (a.m(this.k).p().getValue() == NearUIConfig.Status.UNFOLD) {
            u1.c().a(path).navigation();
            return;
        }
        at.Companion companion = at.INSTANCE;
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNullExpressionValue(healthCommonCardView, "healthCommonCardView");
        ActivityOptionsCompat activityOptionsCompatA = companion.a(mActivity, healthCommonCardView);
        u1.c().a(path).withString("CUS_TRANSITION_NAME", this.p.getTransitionName()).withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null)).navigation(this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(View commonView, final List<Cycle> cycleList) {
        String string;
        String str;
        if (cycleList.isEmpty()) {
            return;
        }
        ((ComposeView) commonView.findViewById(R$id.menstrual_compose_view)).setContent(ComposableLambdaKt.composableLambdaInstance(-613893421, true, new Function2() { // from class: com.oplus.aiunit.vision.yzb
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualPeriodCard.b0(cycleList, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        ArrayList arrayList = new ArrayList();
        int i = 7;
        ArrayList arrayList2 = new ArrayList(7);
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            arrayList2.add(MenstrualChartType.EMPTY);
        }
        arrayList.addAll(arrayList2);
        Object objFirst = CollectionsKt.first((List<? extends Object>) cycleList);
        LocalDate localDateNow = LocalDate.now(y45.O());
        int i4 = 3;
        LocalDate localDateMinusDays = localDateNow.minusDays(3);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jE = y45.E(localDateMinusDays, null, 1, null);
        while (true) {
            String str2 = "plusDays(...)";
            if (i2 >= i) {
                break;
            }
            for (Cycle cycle : cycleList) {
                if (y45.m(jE, cycle.getStartDate(), cycle.getEndDate())) {
                    if (i2 == i4) {
                        objFirst = cycle;
                    }
                    Iterator<Period> it = cycle.e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Period next = it.next();
                            if (y45.m(jE, next.getStartDate(), next.getEndDate())) {
                                arrayList.set(i2, next.getCloseStatus() == PeriodCloseStatus.PREDICT ? MenstrualChartType.PREDICT : MenstrualChartType.MENSTRUATION);
                            }
                        } else {
                            zzd ovulation = cycle.getOvulation();
                            if (ovulation != null) {
                                LocalDate localDateA = y45.A(jE, null, 1, null);
                                Long ovulationDay = ovulation.getOvulationDay();
                                str = str2;
                                if (Intrinsics.areEqual(localDateA, ovulationDay != null ? y45.A(ovulationDay.longValue(), null, 1, null) : null)) {
                                    arrayList.set(i2, MenstrualChartType.OVULATION_DAY);
                                } else if (y45.m(jE, ovulation.getStartDate(), ovulation.getEndDate())) {
                                    arrayList.set(i2, MenstrualChartType.OVULATION);
                                }
                            }
                        }
                    }
                    str = str2;
                } else {
                    str = str2;
                }
                str2 = str;
                i4 = 3;
            }
            LocalDate localDatePlusDays = y45.A(jE, null, 1, null).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, str2);
            jE = y45.E(localDatePlusDays, null, 1, null);
            i2++;
            i = 7;
            i4 = 3;
        }
        int i5 = i4;
        int i6 = b.$EnumSwitchMapping$0[((MenstrualChartType) arrayList.get(i5)).ordinal()];
        if (i6 == 1) {
            Period period = (Period) CollectionsKt.last((List) ((Cycle) objFirst).e());
            long startDate = period.getStartDate();
            Intrinsics.checkNotNull(localDateNow);
            int iE = y45.e(startDate, y45.E(localDateNow, null, 1, null));
            boolean zAreEqual = Intrinsics.areEqual(y45.A(period.getEndDate(), null, 1, null), localDateNow);
            if (iE < this.periodSettingDays) {
                string = this.j.getString(R$string.health_home_menstrual_expect_end_someday, y45.G(period.getEndDate()));
                Intrinsics.checkNotNull(string);
            } else if (zAreEqual && period.getCloseStatus() == PeriodCloseStatus.OPENING) {
                string = this.j.getString(R$string.health_home_menstrual_expect_end_today);
                Intrinsics.checkNotNull(string);
            } else if (zAreEqual && period.getCloseStatus() == PeriodCloseStatus.MANUAL_CLOSE) {
                string = this.j.getString(R$string.health_home_menstrual_end_today);
                Intrinsics.checkNotNull(string);
            } else {
                string = this.j.getString(R$string.health_home_menstrual_today);
                Intrinsics.checkNotNull(string);
            }
        } else if (i6 == 2) {
            string = this.j.getString(R$string.health_home_menstrual_today);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (i6 == i5 || i6 == 4) {
            Context context = this.j;
            int i7 = R$string.health_home_menstrual_end_someday;
            zzd ovulation2 = ((Cycle) objFirst).getOvulation();
            Intrinsics.checkNotNull(ovulation2);
            string = context.getString(i7, y45.G(ovulation2.getEndDate()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (i6 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            Cycle cycle2 = (Cycle) objFirst;
            if (cycle2.getOvulation() != null) {
                zzd ovulation3 = cycle2.getOvulation();
                Intrinsics.checkNotNull(ovulation3);
                if (localDateNow.isBefore(y45.A(ovulation3.getStartDate(), null, 1, null))) {
                    Intrinsics.checkNotNull(localDateNow);
                    zzd ovulation4 = cycle2.getOvulation();
                    Intrinsics.checkNotNull(ovulation4);
                    if (y45.f(localDateNow, y45.A(ovulation4.getStartDate(), null, 1, null)) - 1 <= this.copyWritingDays) {
                        Context context2 = this.j;
                        int i8 = R$string.health_home_menstrual_start_someday;
                        zzd ovulation5 = cycle2.getOvulation();
                        Intrinsics.checkNotNull(ovulation5);
                        string = context2.getString(i8, y45.G(ovulation5.getStartDate()));
                        Intrinsics.checkNotNull(string);
                    } else {
                        Context context3 = this.j;
                        int i9 = R$string.health_home_menstrual_end_someday;
                        zzd ovulation6 = cycle2.getOvulation();
                        Intrinsics.checkNotNull(ovulation6);
                        LocalDate localDateR = y45.r(ovulation6.getStartDate(), 1);
                        Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
                        string = context3.getString(i9, y45.H(localDateR));
                        Intrinsics.checkNotNull(string);
                    }
                } else {
                    Intrinsics.checkNotNull(localDateNow);
                    if (y45.f(localDateNow, y45.A(cycle2.getEndDate(), null, 1, null)) <= this.copyWritingDays) {
                        Context context4 = this.j;
                        int i10 = R$string.health_home_menstrual_expect_start_someday;
                        LocalDate localDateT = y45.t(cycle2.getEndDate(), 1);
                        Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
                        string = context4.getString(i10, y45.H(localDateT));
                        Intrinsics.checkNotNull(string);
                    } else {
                        string = this.j.getString(R$string.health_home_menstrual_end_someday, y45.G(cycle2.getEndDate()));
                        Intrinsics.checkNotNull(string);
                    }
                }
            }
        }
        MenstrualService menstrualServiceT = T();
        Intrinsics.checkNotNull(localDateNow);
        c0(commonView, menstrualServiceT.Z2(localDateNow, cycleList), string);
    }

    public final void c0(View commonView, String msg, String time) {
        TextView textView = commonView != null ? (TextView) commonView.findViewById(R$id.menstrual_record_time) : null;
        TextView textView2 = commonView != null ? (TextView) commonView.findViewById(R$id.menstrual_msg) : null;
        if (textView2 != null) {
            textView2.setText(msg);
        }
        if (textView2 != null) {
            textView2.setTextSize(18.0f);
        }
        if (textView != null) {
            textView.setText(time);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.MENSTRUAL_PERIOD;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable final Context context) {
        String string;
        String string2;
        boolean zU = U();
        f2b.c("MenstrualPeriodCard", "onCommonBindViewHolder, isEmpty:" + zU);
        super.n(holder, position, context);
        this.p.setTitleIcon(R$drawable.health_icon_menstrual_period);
        if (!zU) {
            this.p.setDataModel(context != null ? context.getString(R$string.health_home_card_menstrual_title) : null);
            if (this.mCommonView == null) {
                this.mCommonView = LayoutInflater.from(context).inflate(R$layout.health_menstrual_common_card, (ViewGroup) this.p.getFrameLayout(), false);
            }
            if (this.y != 2) {
                this.p.addView(this.mCommonView);
                this.y = 2;
            }
            try {
                View view = this.mCommonView;
                Intrinsics.checkNotNull(view);
                a0(view, this.cycleList);
                return;
            } catch (Exception e) {
                f2b.h(this.i, "processData error!", e);
                return;
            }
        }
        HealthCommonCardView healthCommonCardView = this.p;
        if (context == null || (string = context.getString(R$string.health_home_card_menstrual_title)) == null) {
            string = "";
        }
        if (context == null || (string2 = context.getString(R$string.health_menstrual_no_data_content)) == null) {
            string2 = "";
        }
        healthCommonCardView.e(string, string2, "", false);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_menstrual_guide, (ViewGroup) this.p.getFrameLayout(), false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.findViewById(R$id.tv_health_menstrual_card_empty).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xzb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MenstrualPeriodCard.Z(this.i, context, view2);
            }
        });
        if (this.y != 1) {
            this.p.addView(viewGroup);
            this.y = 1;
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o("MenstrualPeriodCard", Constants.JsbConstants.METHOD_REFRESH);
        R(this, false, 1, null);
        S().T();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(@Nullable Context context) {
        boolean zN1 = T().N1();
        f2b.o("MenstrualPeriodCard", "rootViewOnClick hasLocalSetting:" + zN1);
        if (zN1) {
            V();
        } else {
            W();
        }
    }
}

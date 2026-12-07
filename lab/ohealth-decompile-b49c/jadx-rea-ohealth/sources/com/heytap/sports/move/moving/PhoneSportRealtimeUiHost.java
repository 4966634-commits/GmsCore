package com.heytap.sports.move.moving;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$string;
import com.heytap.sports.move.moving.PhoneSportRealtimeUiHost;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimeGpsLevel;
import com.heytap.sports.realtimeui.RealtimeLayout;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimePhase;
import com.heytap.sports.realtimeui.RealtimeSportScreenKt;
import com.heytap.sports.realtimeui.RealtimeSurface;
import com.oplus.aiunit.vision.PhoneRealtimeSnapshot;
import com.oplus.aiunit.vision.RealtimeControlState;
import com.oplus.aiunit.vision.RealtimeCountdownUi;
import com.oplus.aiunit.vision.RealtimeGoalUi;
import com.oplus.aiunit.vision.RealtimeGpsUi;
import com.oplus.aiunit.vision.RealtimeMetricUi;
import com.oplus.aiunit.vision.RealtimeSportUiState;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.sfe;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.xn3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b*\u0010(J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b+\u0010(J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b,\u0010(J\u001d\u00100\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020-¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000205¢\u0006\u0004\b:\u00108J\r\u0010;\u001a\u00020\u000e¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR+\u0010J\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010'¨\u0006M"}, d2 = {"Lcom/heytap/sports/move/moving/PhoneSportRealtimeUiHost;", "", "Landroid/app/Activity;", "activity", "Lcom/heytap/health/sport/model/MovingGoal;", "goal", "Lcom/oplus/aiunit/vision/sfe;", "commandSink", "<init>", "(Landroid/app/Activity;Lcom/heytap/health/sport/model/MovingGoal;Lcom/oplus/aiunit/vision/sfe;)V", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/tfe;", "Lkotlin/ExtensionFunctionType;", "transform", "", ExifInterface.LONGITUDE_EAST, "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/arf;", "o", "()Lcom/oplus/aiunit/vision/arf;", "", "Lcom/heytap/sports/move/moving/MetricKey;", "v", "()Ljava/util/List;", "", "B", "()Ljava/lang/String;", "Lcom/heytap/sports/realtimeui/RealtimeAction;", Constants.EXTRA_INTENT_ACTION, CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/realtimeui/RealtimeAction;)V", "", zzfjs.zzad, "t", "(J)V", "Landroid/view/View;", TtmlNode.TAG_P, "()Landroid/view/View;", "value", "J", "(Ljava/lang/String;)V", "H", UserInfo.SEX_FEMALE, "R", "N", "", "progress", "max", "P", "(II)V", DBPhysicalMentalAchievement.LEVEL, "L", "(I)V", "", "paused", "y", "(Z)V", "locked", "w", "C", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Activity;", "b", "Lcom/heytap/health/sport/model/MovingGoal;", "c", "Lcom/oplus/aiunit/vision/sfe;", "<set-?>", "d", "Landroidx/compose/runtime/MutableState;", "r", "()Lcom/oplus/aiunit/vision/tfe;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/tfe;)V", "snapshot", "e", "nextCountdownToken", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportRealtimeUiHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportRealtimeUiHost.kt\ncom/heytap/sports/move/moving/PhoneSportRealtimeUiHost\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,240:1\n81#2:241\n107#2,2:242\n1563#3:244\n1634#3,3:245\n827#3:249\n855#3,2:250\n1#4:248\n1225#5,6:252\n1225#5,6:258\n*S KotlinDebug\n*F\n+ 1 PhoneSportRealtimeUiHost.kt\ncom/heytap/sports/move/moving/PhoneSportRealtimeUiHost\n*L\n53#1:241\n53#1:242,2\n107#1:244\n107#1:245,3\n186#1:249\n186#1:250,2\n69#1:252,6\n70#1:258,6\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneSportRealtimeUiHost {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MovingGoal goal;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final sfe commandSink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MutableState snapshot;

    /* renamed from: e, reason: from kotlin metadata */
    public long nextCountdownToken;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MetricKey.values().length];
            try {
                iArr[MetricKey.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetricKey.DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MetricKey.CALORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MetricKey.STEPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MetricKey.PACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RealtimeAction.values().length];
            try {
                iArr2[RealtimeAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RealtimeAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RealtimeAction.LOCK_INTERACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RealtimeAction.UNLOCK_INTERACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RealtimeAction.SWITCH_TO_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RealtimeAction.OPEN_SETTINGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[RealtimeAction.REQUEST_END.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public PhoneSportRealtimeUiHost(@NotNull Activity activity, @NotNull MovingGoal goal, @NotNull sfe commandSink) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(commandSink, "commandSink");
        this.activity = activity;
        this.goal = goal;
        this.commandSink = commandSink;
        this.snapshot = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new PhoneRealtimeSnapshot(null, null, null, null, null, null, null, false, false, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null), null, 2, null);
        this.nextCountdownToken = 1L;
    }

    public static final PhoneRealtimeSnapshot D(PhoneSportRealtimeUiHost phoneSportRealtimeUiHost, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        long j = phoneSportRealtimeUiHost.nextCountdownToken;
        phoneSportRealtimeUiHost.nextCountdownToken = 1 + j;
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, null, null, false, false, Long.valueOf(j), 511, null);
    }

    public static final PhoneRealtimeSnapshot G(String str, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, str, null, null, null, null, false, false, null, 1019, null);
    }

    public static final PhoneRealtimeSnapshot I(String str, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, str, null, null, null, null, null, false, false, null, 1021, null);
    }

    public static final PhoneRealtimeSnapshot K(String str, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, str, null, null, null, null, null, null, false, false, null, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, null);
    }

    public static final PhoneRealtimeSnapshot M(int i, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, null, i > 0 ? RealtimeGpsLevel.STRONG : i == 0 ? RealtimeGpsLevel.WEAK : RealtimeGpsLevel.UNAVAILABLE, false, false, null, 959, null);
    }

    public static final PhoneRealtimeSnapshot O(String str, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, str, null, null, false, false, null, 1007, null);
    }

    public static final PhoneRealtimeSnapshot Q(int i, int i2, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, i > 0 ? Float.valueOf(i2 / i) : null, null, false, false, null, 991, null);
    }

    public static final PhoneRealtimeSnapshot S(String str, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, str, null, null, null, false, false, null, 1015, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(PhoneSportRealtimeUiHost phoneSportRealtimeUiHost, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1631042800, i, -1, "com.heytap.sports.move.moving.PhoneSportRealtimeUiHost.createView.<anonymous>.<anonymous> (PhoneSportRealtimeUiHost.kt:61)");
            }
            RealtimeSportUiState realtimeSportUiStateO = phoneSportRealtimeUiHost.o();
            Function3<Modifier, Composer, Integer, Unit> function3B = uhe.c(phoneSportRealtimeUiHost.goal.getSportMode()) ? xn3.a.b() : null;
            boolean zChangedInstance = composer.changedInstance(phoneSportRealtimeUiHost);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new PhoneSportRealtimeUiHost$createView$1$1$1$1(phoneSportRealtimeUiHost);
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(phoneSportRealtimeUiHost);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new PhoneSportRealtimeUiHost$createView$1$1$2$1(phoneSportRealtimeUiHost);
                composer.updateRememberedValue(objRememberedValue2);
            }
            RealtimeSportScreenKt.i1(realtimeSportUiStateO, function3B, null, function1, (Function1) objRememberedValue2, composer, RealtimeSportUiState.n, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final PhoneRealtimeSnapshot u(PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, null, null, false, false, null, 511, null);
    }

    public static final PhoneRealtimeSnapshot x(boolean z, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, null, null, false, z, null, 767, null);
    }

    public static final PhoneRealtimeSnapshot z(boolean z, PhoneRealtimeSnapshot update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return PhoneRealtimeSnapshot.b(update, null, null, null, null, null, null, null, z, false, null, 895, null);
    }

    public final void A(PhoneRealtimeSnapshot phoneRealtimeSnapshot) {
        this.snapshot.setValue(phoneRealtimeSnapshot);
    }

    public final String B() {
        int sportMode = this.goal.getSportMode();
        if (sportMode == 1) {
            String string = this.activity.getString(R$string.sports_walk_in_oppo_health_app_i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (sportMode != 10) {
            String string2 = this.activity.getString(R$string.sports_run_title_oversea);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = this.activity.getString(R$string.sports_running_indoor);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void C() {
        E(new Function1() { // from class: com.oplus.aiunit.vision.the
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.D(this.i, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void E(Function1<? super PhoneRealtimeSnapshot, PhoneRealtimeSnapshot> transform) {
        A(transform.invoke(r()));
    }

    public final void F(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(new Function1() { // from class: com.oplus.aiunit.vision.qhe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.G(value, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void H(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(new Function1() { // from class: com.oplus.aiunit.vision.lhe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.I(value, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void J(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(new Function1() { // from class: com.oplus.aiunit.vision.ohe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.K(value, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void L(final int level) {
        E(new Function1() { // from class: com.oplus.aiunit.vision.ihe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.M(level, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void N(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(new Function1() { // from class: com.oplus.aiunit.vision.mhe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.O(value, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void P(final int progress, final int max) {
        E(new Function1() { // from class: com.oplus.aiunit.vision.phe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.Q(max, progress, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void R(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(new Function1() { // from class: com.oplus.aiunit.vision.nhe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.S(value, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final RealtimeSportUiState o() {
        RealtimeGoalUi realtimeGoalUi;
        RealtimeMetricUi realtimeMetricUi;
        PhoneRealtimeSnapshot phoneRealtimeSnapshotR = r();
        List<MetricKey> listV = v();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listV, 10));
        Iterator<T> it = listV.iterator();
        while (it.hasNext()) {
            int i = a.$EnumSwitchMapping$0[((MetricKey) it.next()).ordinal()];
            if (i == 1) {
                String string = this.activity.getString(uhe.b(fwk.L()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                realtimeMetricUi = new RealtimeMetricUi("distance", string, phoneRealtimeSnapshotR.getDistance(), null, null, null, null, null, 248, null);
            } else if (i == 2) {
                String string2 = this.activity.getString(R$string.sports_time_duration);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                realtimeMetricUi = new RealtimeMetricUi("duration", string2, phoneRealtimeSnapshotR.getDuration(), null, null, null, null, null, 248, null);
            } else if (i == 3) {
                String string3 = this.activity.getString(uhe.a(fwk.K()));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                realtimeMetricUi = new RealtimeMetricUi("calories", string3, phoneRealtimeSnapshotR.getCalories(), null, null, null, null, null, 248, null);
            } else if (i == 4) {
                String string4 = this.activity.getString(R$string.sports_steps);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                realtimeMetricUi = new RealtimeMetricUi(DBTableConstants.DBSportDetailTable.STEPS, string4, phoneRealtimeSnapshotR.getSteps(), null, null, null, null, null, 248, null);
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                String string5 = this.activity.getString(R$string.sports_pace);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                realtimeMetricUi = new RealtimeMetricUi(RecordCombinedLineChart.KEY_PACE, string5, phoneRealtimeSnapshotR.getPace(), null, null, null, null, null, 248, null);
            }
            arrayList.add(realtimeMetricUi);
        }
        RealtimePhase realtimePhase = phoneRealtimeSnapshotR.getPaused() ? RealtimePhase.PAUSED : RealtimePhase.RUNNING;
        RealtimeLayout realtimeLayout = uhe.c(this.goal.getSportMode()) ? RealtimeLayout.MAP : RealtimeLayout.NO_MAP;
        RealtimeMetricUi realtimeMetricUi2 = (RealtimeMetricUi) CollectionsKt.first((List) arrayList);
        List listDrop = CollectionsKt.drop(arrayList, 1);
        String strB = B();
        RealtimeGpsLevel gps = phoneRealtimeSnapshotR.getGps();
        if (this.goal.getSportMode() == 10) {
            gps = null;
        }
        RealtimeGpsUi realtimeGpsUi = gps != null ? new RealtimeGpsUi(gps, "GPS") : null;
        Long countdownToken = phoneRealtimeSnapshotR.getCountdownToken();
        RealtimeCountdownUi realtimeCountdownUi = countdownToken != null ? new RealtimeCountdownUi(countdownToken.longValue(), "3", false, false, 12, null) : null;
        Float progress = phoneRealtimeSnapshotR.getProgress();
        if (progress != null) {
            float fFloatValue = progress.floatValue();
            RealtimeMetricUi realtimeMetricUi3 = (RealtimeMetricUi) CollectionsKt.first((List) arrayList);
            realtimeGoalUi = new RealtimeGoalUi(RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f), realtimeMetricUi3.getFormattedValue(), "--", null, realtimeMetricUi3.getKey(), null, null, 104, null);
        } else {
            realtimeGoalUi = null;
        }
        RealtimePanelState realtimePanelState = phoneRealtimeSnapshotR.getLocked() ? RealtimePanelState.LOCKED : RealtimePanelState.COLLAPSED;
        RealtimeSurface realtimeSurface = RealtimeSurface.FULLSCREEN;
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        setCreateSetBuilder.add(RealtimeAction.LOCK_INTERACTION);
        setCreateSetBuilder.add(RealtimeAction.UNLOCK_INTERACTION);
        setCreateSetBuilder.add(RealtimeAction.SWITCH_TO_FLOAT);
        setCreateSetBuilder.add(RealtimeAction.OPEN_SETTINGS);
        setCreateSetBuilder.add(RealtimeAction.REQUEST_END);
        setCreateSetBuilder.add(phoneRealtimeSnapshotR.getPaused() ? RealtimeAction.RESUME : RealtimeAction.PAUSE);
        Unit unit = Unit.INSTANCE;
        return new RealtimeSportUiState(realtimeLayout, realtimeMetricUi2, listDrop, strB, null, null, realtimeGoalUi, realtimeGpsUi, realtimeCountdownUi, null, null, null, new RealtimeControlState(realtimePhase, null, realtimePanelState, realtimeSurface, SetsKt.build(setCreateSetBuilder), null, null, 98, null), 3632, null);
    }

    @NotNull
    public final View p() {
        ComposeView composeView = new ComposeView(this.activity, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1631042800, true, new Function2() { // from class: com.oplus.aiunit.vision.jhe
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PhoneSportRealtimeUiHost.q(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PhoneRealtimeSnapshot r() {
        return (PhoneRealtimeSnapshot) this.snapshot.getValue();
    }

    public final void s(RealtimeAction action) {
        PhoneRealtimeCommand phoneRealtimeCommand;
        switch (a.$EnumSwitchMapping$1[action.ordinal()]) {
            case 1:
                phoneRealtimeCommand = PhoneRealtimeCommand.PAUSE;
                break;
            case 2:
                phoneRealtimeCommand = PhoneRealtimeCommand.RESUME;
                break;
            case 3:
                phoneRealtimeCommand = PhoneRealtimeCommand.LOCK;
                break;
            case 4:
                phoneRealtimeCommand = PhoneRealtimeCommand.UNLOCK;
                break;
            case 5:
                phoneRealtimeCommand = PhoneRealtimeCommand.SWITCH_TO_FLOAT;
                break;
            case 6:
                phoneRealtimeCommand = PhoneRealtimeCommand.OPEN_SETTINGS;
                break;
            case 7:
                phoneRealtimeCommand = PhoneRealtimeCommand.REQUEST_END;
                break;
            default:
                phoneRealtimeCommand = null;
                break;
        }
        if (phoneRealtimeCommand != null) {
            this.commandSink.a(phoneRealtimeCommand);
        }
    }

    public final void t(long token) {
        Long countdownToken = r().getCountdownToken();
        if (countdownToken != null && countdownToken.longValue() == token) {
            E(new Function1() { // from class: com.oplus.aiunit.vision.she
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhoneSportRealtimeUiHost.u((PhoneRealtimeSnapshot) obj);
                }
            });
            this.commandSink.a(PhoneRealtimeCommand.COUNTDOWN_COMPLETE);
        }
    }

    public final List<MetricKey> v() {
        List<MetricKey> listListOf = this.goal.getSportMode() == 1 ? CollectionsKt.listOf((Object[]) new MetricKey[]{MetricKey.DISTANCE, MetricKey.DURATION, MetricKey.CALORIES, MetricKey.STEPS}) : CollectionsKt.listOf((Object[]) new MetricKey[]{MetricKey.DISTANCE, MetricKey.DURATION, MetricKey.CALORIES, MetricKey.PACE});
        int goalType = this.goal.getGoalType();
        MetricKey metricKey = goalType != 0 ? goalType != 1 ? goalType != 2 ? null : MetricKey.DURATION : MetricKey.CALORIES : MetricKey.DISTANCE;
        if (metricKey == null) {
            return listListOf;
        }
        List listListOf2 = CollectionsKt.listOf(metricKey);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((MetricKey) obj) != metricKey) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList);
    }

    public final void w(final boolean locked) {
        E(new Function1() { // from class: com.oplus.aiunit.vision.rhe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.x(locked, (PhoneRealtimeSnapshot) obj);
            }
        });
    }

    public final void y(final boolean paused) {
        E(new Function1() { // from class: com.oplus.aiunit.vision.khe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneSportRealtimeUiHost.z(paused, (PhoneRealtimeSnapshot) obj);
            }
        });
    }
}

package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$menu;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.bean.QuicklyCheckupV2CardType;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity;
import com.heytap.health.cardiovascular.ui.c;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.do3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ijf;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/QuicklyCheckupDetailV2Activity")
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0081\u0001\u0010\u001e\u001a\u00020\t*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2&\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011j\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013`\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00182\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\tH\u0014¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0007¢\u0006\u0004\b1\u00102R$\u00109\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020>0=0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;¨\u0006G²\u0006\u000e\u0010E\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010F\u001a\u0004\u0018\u00010\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailV2Activity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TypedValues.CycleType.S_WAVE_OFFSET, "", "scrollOffsetChange", "Ja", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/lazy/LazyListScope;", "", DBHealthReviewPlan.TITLE, "icon", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "", "Lkotlin/collections/LinkedHashMap;", "cardMap", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "Landroidx/compose/runtime/MutableState;", "expendState", "Lkotlin/Function0;", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgDataProvider", "snoreEnableProvider", "ib", "(Landroidx/compose/foundation/lazy/LazyListScope;IILjava/util/LinkedHashMap;Lcom/heytap/databaseengine/model/AssessmentRecord;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isFullScreen", "()Z", "allowViewSizeControl", "lb", Constants.JS_ACTION_ON_RESUME, "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Za", "(Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/AssessmentRecord;", "kb", "()Lcom/heytap/databaseengine/model/AssessmentRecord;", "setMRecordData", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "mRecordData", "j", "Landroidx/compose/runtime/MutableState;", "mEcgData", "Lkotlin/Pair;", "", "k", "mUserNameToAvatar", CmcdData.STREAM_TYPE_LIVE, "mSnoreEnable", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "scrollOffset", "ecgData", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupDetailV2Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupDetailV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailV2Activity\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 14 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,514:1\n77#2:515\n77#2:516\n77#2:576\n1225#3,6:517\n1225#3,6:523\n1225#3,6:565\n1225#3,6:577\n1225#3,6:583\n1225#3,6:589\n1225#3,6:595\n1225#3,3:606\n1228#3,3:612\n1225#3,6:616\n1225#3,6:639\n1225#3,6:645\n73#4,7:529\n80#4:564\n84#4:575\n78#5,11:536\n91#5:574\n456#6,8:547\n464#6,3:561\n467#6,3:571\n3737#7,6:555\n481#8:601\n480#8,4:602\n484#8,2:609\n488#8:615\n480#9:611\n154#10:622\n174#11,12:623\n81#12:635\n107#12,2:636\n81#12:638\n1869#13,2:651\n1869#13,2:653\n1869#13,2:655\n536#14:657\n521#14,6:658\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupDetailV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailV2Activity\n*L\n213#1:515\n218#1:516\n263#1:576\n223#1:517,6\n240#1:523,6\n251#1:565,6\n265#1:577,6\n266#1:583,6\n269#1:589,6\n271#1:595,6\n278#1:606,3\n278#1:612,3\n285#1:616,6\n302#1:639,6\n307#1:645,6\n245#1:529,7\n245#1:564\n245#1:575\n245#1:536,11\n245#1:574\n245#1:547,8\n245#1:561,3\n245#1:571,3\n245#1:555,6\n278#1:601\n278#1:602,4\n278#1:609,2\n278#1:615\n278#1:611\n290#1:622\n397#1:623,12\n223#1:635\n223#1:636,2\n265#1:638\n322#1:651,2\n339#1:653,2\n356#1:655,2\n391#1:657\n391#1:658,6\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDetailV2Activity extends BaseActivity {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AssessmentRecord mRecordData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<ECGRecord> mEcgData = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<String, String>> mUserNameToAvatar = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to("", ""), null, 2, null);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mSnoreEnable = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailV2Activity$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "", "KEY_INTENT_60S_RECORD", "Ljava/lang/String;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context mContext, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(record, "record");
            Intent intent = new Intent(mContext, (Class<?>) QuicklyCheckupDetailV2Activity.class);
            intent.putExtra("KEY_INTENT_60S_RECORD", record);
            mContext.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$onResume$1", f = "QuicklyCheckupDetailV2Activity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$onResume$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, Boolean bool) {
            f2b.c("QuicklyCheckupNoRiskDetailV2Activity", "syncSnoreSetting() mSnoreEnable = " + bool);
            MutableState mutableState = quicklyCheckupDetailV2Activity.mSnoreEnable;
            Intrinsics.checkNotNull(bool);
            mutableState.setValue(bool);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QuicklyCheckupDetailV2Activity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            final QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity = QuicklyCheckupDetailV2Activity.this;
            ((IDeviceSettingService) objNavigation).f3(currActiveMac, new ci3() { // from class: com.heytap.health.cardiovascular.ui.b
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    QuicklyCheckupDetailV2Activity.AnonymousClass1.invokeSuspend$lambda$0(quicklyCheckupDetailV2Activity, (Boolean) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit Ka(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, Function1 function1, int i, Composer composer, int i2) {
        quicklyCheckupDetailV2Activity.Ja(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ECGRecord La(MutableState<ECGRecord> mutableState) {
        return mutableState.getValue();
    }

    public static final Unit Ma(Function1 function1, float f) {
        f2b.c("CardListContent", "CardListContent() offset = " + f);
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    public static final Unit Na(Ref.IntRef intRef, final AssessmentRecord assessmentRecord, QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, MutableState mutableState, final MutableState mutableState2, final LinkedHashMap linkedHashMap, final LinkedHashMap linkedHashMap2, final CoroutineScope coroutineScope, final LazyListState lazyListState, final MutableState mutableState3, final MutableState mutableState4, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1520314031, true, new Function3() { // from class: com.oplus.aiunit.vision.kaf
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return QuicklyCheckupDetailV2Activity.Oa(assessmentRecord, mutableState2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        intRef.element++;
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1327291130, true, new Function3() { // from class: com.oplus.aiunit.vision.laf
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return QuicklyCheckupDetailV2Activity.Qa(assessmentRecord, linkedHashMap, linkedHashMap2, coroutineScope, lazyListState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        intRef.element++;
        QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
        LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB = companion.b(companion.g(assessmentRecord), assessmentRecord);
        intRef.element++;
        Set<QuicklyCheckupV2CardType> setKeySet = linkedHashMapB.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            linkedHashMap2.put((QuicklyCheckupV2CardType) it.next(), Integer.valueOf(intRef.element));
            intRef.element++;
        }
        quicklyCheckupDetailV2Activity.ib(LazyColumn, R$string.health_cardiovascular_60s_cardio_title, R$drawable.health_cardiovascular_cardio_icon, linkedHashMapB, assessmentRecord, mutableState, new Function0() { // from class: com.oplus.aiunit.vision.maf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Sa(mutableState3);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.naf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Ta(mutableState4);
            }
        });
        QuicklyCheckupV2DateUtil.Companion companion2 = QuicklyCheckupV2DateUtil.INSTANCE;
        LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB2 = companion2.b(companion2.k(assessmentRecord), assessmentRecord);
        intRef.element++;
        Set<QuicklyCheckupV2CardType> setKeySet2 = linkedHashMapB2.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Iterator<T> it2 = setKeySet2.iterator();
        while (it2.hasNext()) {
            linkedHashMap2.put((QuicklyCheckupV2CardType) it2.next(), Integer.valueOf(intRef.element));
            intRef.element++;
        }
        quicklyCheckupDetailV2Activity.ib(LazyColumn, R$string.health_cardiovascular_60s_v2_sleep_title, R$drawable.health_cardiovascular_sleep_icon, linkedHashMapB2, assessmentRecord, mutableState, new Function0() { // from class: com.oplus.aiunit.vision.oaf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Ua(mutableState3);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.paf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Va(mutableState4);
            }
        });
        QuicklyCheckupV2DateUtil.Companion companion3 = QuicklyCheckupV2DateUtil.INSTANCE;
        LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB3 = companion3.b(companion3.i(), assessmentRecord);
        intRef.element++;
        Set<QuicklyCheckupV2CardType> setKeySet3 = linkedHashMapB3.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
        Iterator<T> it3 = setKeySet3.iterator();
        while (it3.hasNext()) {
            linkedHashMap2.put((QuicklyCheckupV2CardType) it3.next(), Integer.valueOf(intRef.element));
            intRef.element++;
        }
        quicklyCheckupDetailV2Activity.ib(LazyColumn, R$string.health_cardiovascular_60s_v2_hrv_title, R$drawable.health_cardiovascular_hrv_icon, linkedHashMapB3, assessmentRecord, mutableState, new Function0() { // from class: com.oplus.aiunit.vision.qaf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Wa(mutableState3);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.raf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailV2Activity.Xa(mutableState4);
            }
        });
        LazyListScope.item$default(LazyColumn, null, null, do3.a.b(), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Oa(AssessmentRecord assessmentRecord, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1520314031, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.CardListContent.<anonymous>.<anonymous> (QuicklyCheckupDetailV2Activity.kt:300)");
            }
            UserBodyInfo userBodyInfo = (UserBodyInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getUserBodyInfo(), UserBodyInfo.class);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vaf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupDetailV2Activity.Pa(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            pjf.k(userBodyInfo, (Function0) objRememberedValue, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair Pa(MutableState mutableState) {
        return (Pair) mutableState.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Qa(AssessmentRecord assessmentRecord, LinkedHashMap linkedHashMap, final LinkedHashMap linkedHashMap2, final CoroutineScope coroutineScope, final LazyListState lazyListState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1327291130, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.CardListContent.<anonymous>.<anonymous> (QuicklyCheckupDetailV2Activity.kt:305)");
            }
            boolean zN = QuicklyCheckupV2DateUtil.INSTANCE.n(assessmentRecord);
            boolean zChangedInstance = composer.changedInstance(linkedHashMap2) | composer.changedInstance(coroutineScope) | composer.changed(lazyListState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.saf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupDetailV2Activity.Ra(linkedHashMap2, coroutineScope, lazyListState, (QuicklyCheckupV2CardType) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            pjf.g(zN, linkedHashMap, assessmentRecord, (Function1) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(LinkedHashMap linkedHashMap, CoroutineScope coroutineScope, LazyListState lazyListState, QuicklyCheckupV2CardType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = (Integer) linkedHashMap.get(type);
        f2b.c("QuicklyCheckupDetailV2Activity", "Page() tagSelectCallBack type:" + type + ", position:" + num);
        if (num != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new QuicklyCheckupDetailV2Activity$CardListContent$2$2$1$1$1(lazyListState, num, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final ECGRecord Sa(MutableState mutableState) {
        return La(mutableState);
    }

    public static final Boolean Ta(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final ECGRecord Ua(MutableState mutableState) {
        return La(mutableState);
    }

    public static final Boolean Va(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final ECGRecord Wa(MutableState mutableState) {
        return La(mutableState);
    }

    public static final Boolean Xa(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final Unit Ya(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, Function1 function1, int i, Composer composer, int i2) {
        quicklyCheckupDetailV2Activity.Ja(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ab(MutableState mutableState, float f) {
        eb(mutableState, f);
        return Unit.INSTANCE;
    }

    public static final Unit bb(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, int i, Composer composer, int i2) {
        quicklyCheckupDetailV2Activity.Za(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit cb(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, int i, Composer composer, int i2) {
        quicklyCheckupDetailV2Activity.Za(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float db(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void eb(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final IntOffset fb(MutableState mutableState, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m4489boximpl(IntOffsetKt.IntOffset(0, (int) db(mutableState)));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit jb(int i, int i2, LinkedHashMap linkedHashMap, LazyItemScope item, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i3 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(72106386, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.addHealthModelCards.<anonymous> (QuicklyCheckupDetailV2Activity.kt:387)");
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ijf.j(i, i2, TuplesKt.to(Integer.valueOf(linkedHashMap2.size()), Integer.valueOf(linkedHashMap.size())), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit mb(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, AccountUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        f2b.c("QuicklyCheckupDetailV2Activity", "requestUserNameToAvatar() avatarUrl=" + userInfo.avatarUrl + "; userInfo=" + userInfo);
        MutableState<Pair<String, String>> mutableState = quicklyCheckupDetailV2Activity.mUserNameToAvatar;
        String str = userInfo.userName;
        if (str == null) {
            str = "";
        }
        String str2 = userInfo.avatarUrl;
        mutableState.setValue(TuplesKt.to(str, str2 != null ? str2 : ""));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit nb(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-177988979, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.onCreate.<anonymous> (QuicklyCheckupDetailV2Activity.kt:131)");
            }
            quicklyCheckupDetailV2Activity.Za(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ja(final Function1<? super Float, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1606559387);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1606559387, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.CardListContent (QuicklyCheckupDetailV2Activity.kt:260)");
            }
            final AssessmentRecord assessmentRecord = this.mRecordData;
            if (assessmentRecord == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.abf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupDetailV2Activity.Ka(this.i, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            final LinkedHashMap<QuicklyCheckupV2CardType, String> linkedHashMapF = QuicklyCheckupV2DateUtil.INSTANCE.f((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), assessmentRecord);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = this.mEcgData;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = this.mUserNameToAvatar;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = this.mSnoreEnable;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            final LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            int i3 = i2;
            final Ref.IntRef intRef = new Ref.IntRef();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue5 = compositionScopedCoroutineScopeCanceller;
            }
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue5).getCoroutineScope();
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(dv0.c(Modifier.INSTANCE), 0.0f, 1, null);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.bbf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupDetailV2Activity.Ma(function1, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(PaddingKt.m556paddingVpY3zN4$default(OverScrollModifierKt.g(modifierFillMaxHeight$default, false, null, 0.0f, 0.0f, null, (Function1) objRememberedValue6, 31, null), Dp.m4370constructorimpl(16), 0.0f, 2, null), lazyListStateRememberLazyListState, null, false, null, null, null, false, new Function1() { // from class: com.oplus.aiunit.vision.cbf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QuicklyCheckupDetailV2Activity.Na(intRef, assessmentRecord, this, mutableState3, mutableState2, linkedHashMapF, linkedHashMap, coroutineScope, lazyListStateRememberLazyListState, mutableState, mutableState4, (LazyListScope) obj);
                }
            }, composer2, 0, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.dbf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDetailV2Activity.Ya(this.i, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Za(@Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-133292376);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-133292376, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity.Page (QuicklyCheckupDetailV2Activity.kt:210)");
            }
            f2b.c("QuicklyCheckupDetailV2Activity", "Page() onRecompose()");
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            AssessmentRecord assessmentRecord = this.mRecordData;
            if (assessmentRecord == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.uaf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupDetailV2Activity.cb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            LinkedHashMap<QuicklyCheckupV2CardType, String> linkedHashMapF = QuicklyCheckupV2DateUtil.INSTANCE.f(context, assessmentRecord);
            float fMo302toDpu2uoSUM = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo302toDpu2uoSUM(oth.g());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Painter painterPainterResource = PainterResources_androidKt.painterResource(!linkedHashMapF.isEmpty() ? R$drawable.health_cardiovascular_risk_bg : R$drawable.health_cardiovascular_normal_bg, composerStartRestartGroup, 0);
            ContentScale fillWidth = ContentScale.INSTANCE.getFillWidth();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 1.125f, false, 2, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.waf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupDetailV2Activity.fb(mutableState, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            int i3 = i2;
            ImageKt.Image(painterPainterResource, (String) null, OffsetKt.offset(modifierAspectRatio$default, (Function1) objRememberedValue2), (Alignment) null, fillWidth, 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, fMo302toDpu2uoSUM), composerStartRestartGroup, 0);
            String string = getString(R$string.health_cardiovascular_60s_title_v2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(this, string, composerStartRestartGroup, i3 & 14);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.xaf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupDetailV2Activity.ab(mutableState, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Ja((Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.yaf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDetailV2Activity.bb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void ib(LazyListScope lazyListScope, final int i, final int i2, final LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMap, final AssessmentRecord assessmentRecord, final MutableState<Boolean> mutableState, final Function0<? extends ECGRecord> function0, final Function0<Boolean> function02) {
        LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(72106386, true, new Function3() { // from class: com.oplus.aiunit.vision.taf
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return QuicklyCheckupDetailV2Activity.jb(i, i2, linkedHashMap, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        Set<QuicklyCheckupV2CardType> setKeySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        final List list = CollectionsKt.toList(setKeySet);
        lazyListScope.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$addHealthModelCards$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @Nullable
            public final Object invoke(int i3) {
                list.get(i3);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$addHealthModelCards$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            @Composable
            public final void invoke(@NotNull LazyItemScope lazyItemScope, int i3, @Nullable Composer composer, int i4) {
                int i5;
                if ((i4 & 14) == 0) {
                    i5 = (composer.changed(lazyItemScope) ? 4 : 2) | i4;
                } else {
                    i5 = i4;
                }
                if ((i4 & 112) == 0) {
                    i5 |= composer.changed(i3) ? 32 : 16;
                }
                if ((i5 & 731) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, i5, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:183)");
                }
                QuicklyCheckupV2CardType quicklyCheckupV2CardType = (QuicklyCheckupV2CardType) list.get(i3);
                composer.startReplaceGroup(-276334378);
                AssessmentRecord assessmentRecord2 = assessmentRecord;
                Intrinsics.checkNotNull(quicklyCheckupV2CardType);
                c.p(assessmentRecord2, quicklyCheckupV2CardType, true, mutableState, function0, function02).invoke(composer, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composer, 6);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Nullable
    /* renamed from: kb, reason: from getter */
    public final AssessmentRecord getMRecordData() {
        return this.mRecordData;
    }

    public final void lb() {
        AssessmentRecord assessmentRecord = (AssessmentRecord) getIntent().getParcelableExtra("KEY_INTENT_60S_RECORD");
        this.mRecordData = assessmentRecord;
        QuicklyCheckupV2DateUtil.INSTANCE.p(assessmentRecord);
        AssessmentRecord assessmentRecord2 = this.mRecordData;
        String ecgId = assessmentRecord2 != null ? assessmentRecord2.getEcgId() : null;
        if (ecgId != null && ecgId.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuicklyCheckupDetailV2Activity$initData$1(this, null), 3, null);
        }
        bm.a().m().observe(this, new c.b(new Function1() { // from class: com.oplus.aiunit.vision.zaf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupDetailV2Activity.mb(this.i, (AccountUserInfo) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(getResources().getDrawable(R$color.lib_base_common_background_color));
        }
        lb();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-177988979, true, new Function2() { // from class: com.oplus.aiunit.vision.jaf
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupDetailV2Activity.nb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_cardiovascular_menu_details, menu);
        bc6.b(menu.findItem(R$id.health_cardiovascular_menu_share), com.heytap.health.base.R$drawable.lib_base_menu_share_xiaomi);
        bc6.b(menu.findItem(R$id.health_cardiovascular_detail_menu_information), com.heytap.health.base.R$drawable.lib_base_menu_information_xiaomi);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.health_cardiovascular_menu_share) {
            QuicklyCheckupShareV2Activity.Companion aVar = QuicklyCheckupShareV2Activity.INSTANCE;
            AssessmentRecord assessmentRecord = this.mRecordData;
            Intrinsics.checkNotNull(assessmentRecord);
            aVar.a(this, assessmentRecord, this.mEcgData.getValue());
            u03.a.x();
        } else if (item.getItemId() == R$id.health_cardiovascular_detail_menu_information) {
            u1.c().a("/cardiovascular/QuicklyCheckupDescriptionV2Activity").navigation(this);
            u03.a.v();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }
}

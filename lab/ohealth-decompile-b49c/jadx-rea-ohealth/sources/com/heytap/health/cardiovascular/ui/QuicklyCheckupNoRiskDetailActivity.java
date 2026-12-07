package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.model.DataType;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.SignsData;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.kdf;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y4h;
import com.oplus.aiunit.vision.yff;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010!\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b!\u0010\"J-\u0010(\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b*\u0010\u001eR$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00109\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010>\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\"\u0010I\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\u0017\"\u0004\bG\u0010HR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupNoRiskDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "hint", "", "currentDays", "totalDays", "", "Xa", "(Ljava/lang/String;Ljava/lang/String;IILandroidx/compose/runtime/Composer;I)V", "", "isNormal", "Landroidx/compose/ui/text/TextStyle;", "jb", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "allowViewSizeControl", "()Z", Constants.JS_ACTION_ON_RESUME, "eb", "La", "(Landroidx/compose/runtime/Composer;I)V", "ecgDiagnosisResults", "Ha", "(Ljava/lang/Integer;Landroidx/compose/runtime/Composer;I)V", "isValid", "age", "Ua", "(ZLjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/runtime/Composer;I)V", "state", "Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "analysis", "Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;", "singleWristInfo", "Za", "(Ljava/lang/Integer;Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;Landroidx/compose/runtime/Composer;I)V", "Pa", "Lcom/heytap/databaseengine/model/AssessmentRecord;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/AssessmentRecord;", "getMRecordData", "()Lcom/heytap/databaseengine/model/AssessmentRecord;", "setMRecordData", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "mRecordData", "j", "I", "getMDefaultIndex", "()I", "setMDefaultIndex", "(I)V", "mDefaultIndex", "k", "Lkotlin/Lazy;", "cb", "()Ljava/lang/String;", "mCurMac", "Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", CmcdData.STREAM_TYPE_LIVE, "db", "()Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "mDeviceSettingService", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "getNeedRefreshOsaState", "setNeedRefreshOsaState", "(Z)V", "needRefreshOsaState", "Landroidx/compose/runtime/MutableState;", "n", "Landroidx/compose/runtime/MutableState;", "getOsaOnOffStr", "()Landroidx/compose/runtime/MutableState;", "osaOnOffStr", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupNoRiskDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupNoRiskDetailActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupNoRiskDetailActivity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,531:1\n73#2,7:532\n80#2:567\n84#2:579\n74#2,6:581\n80#2:615\n84#2:668\n78#3,11:539\n91#3:578\n78#3,11:587\n78#3,11:626\n91#3:662\n91#3:667\n78#3,11:717\n91#3:750\n456#4,8:550\n464#4,3:564\n467#4,3:575\n456#4,8:598\n464#4,3:612\n456#4,8:637\n464#4,3:651\n467#4,3:659\n467#4,3:664\n456#4,8:728\n464#4,3:742\n467#4,3:747\n3737#5,6:558\n3737#5,6:606\n3737#5,6:645\n3737#5,6:736\n154#6:568\n154#6:580\n154#6:616\n154#6:617\n154#6:618\n154#6:619\n154#6:655\n154#6:656\n154#6:657\n154#6:658\n154#6:690\n154#6:691\n154#6:693\n154#6:694\n154#6:695\n154#6:696\n154#6:709\n154#6:710\n154#6:746\n1225#7,6:569\n1225#7,6:697\n1225#7,6:703\n87#8,6:620\n93#8:654\n97#8:663\n87#8,6:711\n93#8:745\n97#8:751\n774#9:669\n865#9,2:670\n774#9:672\n865#9,2:673\n774#9:675\n865#9,2:676\n174#10,12:678\n1#11:692\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupNoRiskDetailActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupNoRiskDetailActivity\n*L\n108#1:532,7\n108#1:567\n108#1:579\n368#1:581,6\n368#1:615\n368#1:668\n108#1:539,11\n108#1:578\n368#1:587,11\n390#1:626,11\n390#1:662\n368#1:667\n464#1:717,11\n464#1:750\n108#1:550,8\n108#1:564,3\n108#1:575,3\n368#1:598,8\n368#1:612,3\n390#1:637,8\n390#1:651,3\n390#1:659,3\n368#1:664,3\n464#1:728,8\n464#1:742,3\n464#1:747,3\n108#1:558,6\n368#1:606,6\n390#1:645,6\n464#1:736,6\n119#1:568\n368#1:580\n378#1:616\n388#1:617\n392#1:618\n394#1:619\n398#1:655\n399#1:656\n400#1:657\n409#1:658\n178#1:690\n218#1:691\n312#1:693\n326#1:694\n354#1:695\n450#1:696\n476#1:709\n478#1:710\n508#1:746\n121#1:569,6\n454#1:697,6\n469#1:703,6\n390#1:620,6\n390#1:654\n390#1:663\n464#1:711,6\n464#1:745\n464#1:751\n123#1:669\n123#1:670,2\n125#1:672\n125#1:673,2\n125#1:675\n125#1:676,2\n126#1:678,12\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupNoRiskDetailActivity extends BaseActivity {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AssessmentRecord mRecordData;

    /* renamed from: j, reason: from kotlin metadata */
    public int mDefaultIndex;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean needRefreshOsaState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mCurMac = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mcf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupNoRiskDetailActivity.fb();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceSettingService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vbf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupNoRiskDetailActivity.gb();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> osaOnOffStr = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("--", null, 2, null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupNoRiskDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", "index", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;I)V", "", "KEY_INTENT_60S_RECORD_RISK", "Ljava/lang/String;", "KEY_INTENT_60S_RECORD_RISK_INDEX", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context mContext, @NotNull AssessmentRecord record, int index) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(record, "record");
            Intent intent = new Intent(mContext, (Class<?>) QuicklyCheckupNoRiskDetailActivity.class);
            intent.putExtra("KEY_INTENT_60S_RECORD_RISK", record);
            intent.putExtra("KEY_INTENT_60S_RECORD_RISK_INDEX", index);
            mContext.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final Unit Ia(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Integer num, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.Ha(num, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ja(int i, QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, boolean z, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1807097464, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.CardioNoRiskCard.<anonymous> (QuicklyCheckupNoRiskDetailActivity.kt:169)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(z, composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ka(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Integer num, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.Ha(num, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ma(final AssessmentRecord assessmentRecord, final QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<y4h> listI = com.heytap.health.cardiovascular.util.b.INSTANCE.i(assessmentRecord);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!((y4h) obj).getIsRisk()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Integer state = ((y4h) obj2).getState();
            if (state != null && state.intValue() == 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            Integer state2 = ((y4h) obj3).getState();
            if (state2 == null || state2.intValue() != 0) {
                arrayList3.add(obj3);
            }
        }
        final List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
        LazyColumn.items(listPlus.size(), null, new Function1<Integer, Object>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity$Page$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @Nullable
            public final Object invoke(int i) {
                listPlus.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity$Page$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$3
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
            public final void invoke(@NotNull LazyItemScope lazyItemScope, int i, @Nullable Composer composer, int i2) {
                int i3;
                if ((i2 & 14) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 112) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 731) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:183)");
                }
                y4h y4hVar = (y4h) listPlus.get(i);
                composer.startReplaceGroup(872913538);
                boolean z = false;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(i == 0 ? 8 : 12)), composer, 0);
                if (y4hVar instanceof y4h.a) {
                    composer.startReplaceGroup(873044636);
                    quicklyCheckupNoRiskDetailActivity.Ha(assessmentRecord.getEcgDiagnosisResults(), composer, 0);
                    composer.endReplaceGroup();
                } else if (y4hVar instanceof y4h.c) {
                    composer.startReplaceGroup(873205867);
                    QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity2 = quicklyCheckupNoRiskDetailActivity;
                    Integer state3 = y4hVar.getState();
                    if (state3 != null && state3.intValue() == 0) {
                        z = true;
                    }
                    UserBodyInfo userBodyInfo = (UserBodyInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getUserBodyInfo(), UserBodyInfo.class);
                    quicklyCheckupNoRiskDetailActivity2.Ua(z, userBodyInfo != null ? userBodyInfo.getAge() : null, assessmentRecord.getEcgDiagnosisResults(), composer, 0);
                    composer.endReplaceGroup();
                } else if (y4hVar instanceof y4h.d) {
                    composer.startReplaceGroup(873593398);
                    QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity3 = quicklyCheckupNoRiskDetailActivity;
                    Integer state4 = y4hVar.getState();
                    y4h.d dVar = (y4h.d) y4hVar;
                    quicklyCheckupNoRiskDetailActivity3.Za(state4, dVar.getAnalysis(), dVar.getSingleWristInfo(), composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(y4hVar instanceof y4h.b)) {
                        composer.startReplaceGroup(-110386072);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(873784482);
                    quicklyCheckupNoRiskDetailActivity.Pa(y4hVar.getState(), composer, 0);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit Na(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.La(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Oa(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.La(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Qa(int i, QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, boolean z, int i2, Integer num, Composer composer, int i3) {
        final QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity2;
        T t;
        Composer composer2;
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(445304926, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.SleepSnoreNoRiskCard.<anonymous> (QuicklyCheckupNoRiskDetailActivity.kt:441)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(z, composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
            TextStyle textStyleD = yff.d(composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleD, composer, 48, 0, 65532);
            if (num != null && num.intValue() == 1) {
                composer.startReplaceGroup(-1074466898);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion2 = Composer.INSTANCE;
                if (objRememberedValue == companion2.getEmpty()) {
                    quicklyCheckupNoRiskDetailActivity2 = quicklyCheckupNoRiskDetailActivity;
                    MutableState<String> mutableState = quicklyCheckupNoRiskDetailActivity2.osaOnOffStr;
                    composer.updateRememberedValue(mutableState);
                    t = mutableState;
                } else {
                    quicklyCheckupNoRiskDetailActivity2 = quicklyCheckupNoRiskDetailActivity;
                    t = objRememberedValue;
                }
                objectRef.element = t;
                quicklyCheckupNoRiskDetailActivity2.needRefreshOsaState = true;
                quicklyCheckupNoRiskDetailActivity2.db().f3(quicklyCheckupNoRiskDetailActivity2.cb(), new ci3() { // from class: com.oplus.aiunit.vision.ybf
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj) {
                        QuicklyCheckupNoRiskDetailActivity.Ra(objectRef, quicklyCheckupNoRiskDetailActivity2, (Boolean) obj);
                    }
                });
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                    composer.updateRememberedValue(objRememberedValue2);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue2;
                boolean zChangedInstance = composer.changedInstance(quicklyCheckupNoRiskDetailActivity2);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == companion2.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.zbf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QuicklyCheckupNoRiskDetailActivity.Sa(this.i);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(ClickableKt.m234clickableO2vRcR0$default(companion, mutableInteractionSource, null, true, null, null, (Function0) objRememberedValue3, 24, null), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null), 0.0f, 1, null), Dp.m4370constructorimpl(52));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composer.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_risk_sleep_snore_setting, composer, 0);
                long sp = TextUnitKt.getSp(16);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
                FontWeight fontWeight = new FontWeight(500);
                int i4 = R$color.lib_ui_black;
                TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorResources_androidKt.colorResource(i4, composer, 0), sp, fontWeight, (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer, 0);
                String str = (String) ((MutableState) objectRef.element).getValue();
                long sp2 = TextUnitKt.getSp(14);
                Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                TextKt.m1514Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i4, composer, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m4262getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744412, (DefaultConstructorMarker) null), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                composer2 = composer;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_cardiovascular_arrow_right, composer2, 0), (String) null, hw0.b(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(24))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(-1094642876);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Ra(Ref.ObjectRef objectRef, QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Boolean bool) {
        String string;
        MutableState mutableState = (MutableState) objectRef.element;
        if (bool.booleanValue()) {
            string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_on);
            Intrinsics.checkNotNull(string);
        } else {
            string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_off);
            Intrinsics.checkNotNull(string);
        }
        mutableState.setValue(string);
    }

    public static final Unit Sa(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity) {
        quicklyCheckupNoRiskDetailActivity.db().t1(quicklyCheckupNoRiskDetailActivity, quicklyCheckupNoRiskDetailActivity.cb());
        return Unit.INSTANCE;
    }

    public static final Unit Ta(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Integer num, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.Pa(num, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Va(int i, QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, boolean z, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(954212652, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.VascularNoRiskCard.<anonymous> (QuicklyCheckupNoRiskDetailActivity.kt:209)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(z, composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Wa(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, boolean z, Integer num, Integer num2, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.Ua(z, num, num2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ya(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, String str, String str2, int i, int i2, int i3, Composer composer, int i4) {
        quicklyCheckupNoRiskDetailActivity.Xa(str, str2, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ab(boolean z, TempCrossAnalysis tempCrossAnalysis, WristTemperatureInfo wristTemperatureInfo, QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, int i, boolean z2, int i2, Composer composer, int i3) {
        List<SignsData> details;
        String string;
        Object next;
        Object next2;
        Integer baseLineLeftTime;
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            int iIntValue = -1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-99475844, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.WristTempNoRiskCard.<anonymous> (QuicklyCheckupNoRiskDetailActivity.kt:249)");
            }
            if (z) {
                composer.startReplaceGroup(42740478);
                if (tempCrossAnalysis == null) {
                    f2b.b("WristTempNoRiskCard() state=1 analysis=null");
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    return Unit.INSTANCE;
                }
                MultipleSignsAnalysis analysisResult = tempCrossAnalysis.getAnalysisResult();
                if (analysisResult != null && (details = analysisResult.getDetails()) != null) {
                    Iterator<T> it = details.iterator();
                    while (true) {
                        string = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Integer type = ((SignsData) next).getType();
                        int type2 = DataType.WRIST_TEMPER.getType();
                        if (type != null && type.intValue() == type2) {
                            break;
                        }
                    }
                    SignsData signsData = (SignsData) next;
                    if (signsData != null) {
                        Iterator<T> it2 = tempCrossAnalysis.getAnalysisResult().getDetails().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            Integer type3 = ((SignsData) next2).getType();
                            int type4 = DataType.SLEEP_HR.getType();
                            if (type3 != null && type3.intValue() == type4) {
                                break;
                            }
                        }
                        SignsData signsData2 = (SignsData) next2;
                        if (signsData2 == null) {
                            composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            return Unit.INSTANCE;
                        }
                        Integer currentDays = signsData.getCurrentDays();
                        int iIntValue2 = currentDays != null ? currentDays.intValue() : 0;
                        Integer currentDays2 = signsData2.getCurrentDays();
                        int iIntValue3 = currentDays2 != null ? currentDays2.intValue() : 0;
                        Integer state = wristTemperatureInfo != null ? wristTemperatureInfo.getState() : null;
                        boolean z3 = true;
                        if (state != null && state.intValue() == 0) {
                            iIntValue = 0;
                        } else if (state != null && state.intValue() == 1 && (baseLineLeftTime = wristTemperatureInfo.getBaseLineLeftTime()) != null) {
                            iIntValue = baseLineLeftTime.intValue();
                        }
                        int i4 = 5 - iIntValue2;
                        int i5 = 7 - iIntValue3;
                        if (i4 != 0 || i5 != 0) {
                            if (iIntValue > 0 && i4 > 0 && iIntValue != i4) {
                                string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_60s_wrist_temp_nobase_line_hint1_extra);
                            } else if (iIntValue == 0 && i4 > 0) {
                                if (i5 != 0) {
                                    string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_60s_wrist_temp_nobase_line_hint1_extra);
                                }
                            }
                            z3 = false;
                        }
                        String str = string;
                        if (z3) {
                            composer.startReplaceGroup(45293669);
                            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(false, composer, 6), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_risk_wrist_temp_hint7, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            return Unit.INSTANCE;
                        }
                        composer.startReplaceGroup(31527654);
                        composer.endReplaceGroup();
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(false, composer, 6), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_risk_wrist_temp_hint2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
                        String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_temp_range1, composer, 0);
                        int i6 = R$string.health_cardiovascular_60s_wrist_temp_nobase_line_hint1;
                        String strStringResource2 = StringResources_androidKt.stringResource(i6, new Object[]{String.valueOf(5), String.valueOf(iIntValue2)}, composer, 0);
                        if (str == null) {
                            str = "";
                        }
                        quicklyCheckupNoRiskDetailActivity.Xa(strStringResource, strStringResource2 + str, iIntValue2, 5, composer, ConfigPackage.FRAME_SIZE_4);
                        quicklyCheckupNoRiskDetailActivity.Xa(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_temp_range2, composer, 0), StringResources_androidKt.stringResource(i6, new Object[]{String.valueOf(7), String.valueOf(iIntValue3)}, composer, 0), iIntValue3, 7, composer, ConfigPackage.FRAME_SIZE_4);
                        composer.endReplaceGroup();
                    }
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            composer.startReplaceGroup(47195519);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, quicklyCheckupNoRiskDetailActivity.jb(z2, composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit bb(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Integer num, TempCrossAnalysis tempCrossAnalysis, WristTemperatureInfo wristTemperatureInfo, int i, Composer composer, int i2) {
        quicklyCheckupNoRiskDetailActivity.Za(num, tempCrossAnalysis, wristTemperatureInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String fb() {
        return lo4.managerApi.getCurrActiveMac();
    }

    public static final IDeviceSettingService gb() {
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        return (IDeviceSettingService) objNavigation;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit hb(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1683130459, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.onCreate.<anonymous> (QuicklyCheckupNoRiskDetailActivity.kt:79)");
            }
            quicklyCheckupNoRiskDetailActivity.La(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ib(QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity, Boolean bool) {
        String string;
        MutableState<String> mutableState = quicklyCheckupNoRiskDetailActivity.osaOnOffStr;
        if (bool.booleanValue()) {
            string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_on);
            Intrinsics.checkNotNull(string);
        } else {
            string = quicklyCheckupNoRiskDetailActivity.getString(R$string.health_cardiovascular_off);
            Intrinsics.checkNotNull(string);
        }
        mutableState.setValue(string);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ha(@Nullable final Integer num, @Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Pair pair;
        Composer composerStartRestartGroup = composer.startRestartGroup(1300881088);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1300881088, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.CardioNoRiskCard (QuicklyCheckupNoRiskDetailActivity.kt:159)");
            }
            final boolean z = num != null && num.intValue() == 0;
            if (num != null && num.intValue() == 0) {
                pair = TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_ecg_arr_nml), Integer.valueOf(R$string.health_cardiovascular_60s_risk_cardio_normal_hint));
            } else if (num != null && num.intValue() == 9) {
                pair = TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_heart_valid), Integer.valueOf(R$string.health_cardiovascular_60s_risk_cardio_nodata_hint));
            } else {
                if (num == null || num.intValue() != 10) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.jcf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return QuicklyCheckupNoRiskDetailActivity.Ia(this.i, num, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        scopeUpdateScopeEndRestartGroup.updateScope(function2);
                    }
                    return;
                }
                pair = TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_heart_valid), Integer.valueOf(R$string.health_cardiovascular_60s_risk_cardio_nodata_hint));
            }
            final int iIntValue = ((Number) pair.component1()).intValue();
            final int iIntValue2 = ((Number) pair.component2()).intValue();
            kdf.F(R$string.health_cardiovascular_60s_cardio_title, R$string.health_cardiovascular_60s_cardio_sub_title, null, ComposableLambdaKt.rememberComposableLambda(1807097464, true, new Function2() { // from class: com.oplus.aiunit.vision.kcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Ja(iIntValue, this, z, iIntValue2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.lcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Ka(this.i, num, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void La(@Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(155922624);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(155922624, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.Page (QuicklyCheckupNoRiskDetailActivity.kt:105)");
            }
            final AssessmentRecord assessmentRecord = this.mRecordData;
            if (assessmentRecord == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.acf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupNoRiskDetailActivity.Oa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = getString(R$string.health_cardiovascular_records_label_risk);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(this, string, composerStartRestartGroup, i2 & 14);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(this.mDefaultIndex, 0, composerStartRestartGroup, 48, 0);
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(dv0.c(companion), 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(8));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(assessmentRecord) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.bcf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupNoRiskDetailActivity.Ma(assessmentRecord, this, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            LazyDslKt.LazyColumn(modifierM555paddingVpY3zN4, lazyListStateRememberLazyListState, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 0, 252);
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
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ccf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Na(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Pa(@Nullable Integer num, @Nullable Composer composer, final int i) {
        int i2;
        final QuicklyCheckupNoRiskDetailActivity quicklyCheckupNoRiskDetailActivity;
        final Integer num2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1886727334);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            quicklyCheckupNoRiskDetailActivity = this;
            num2 = num;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1886727334, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.SleepSnoreNoRiskCard (QuicklyCheckupNoRiskDetailActivity.kt:429)");
            }
            final boolean z = num != null && num.intValue() == 0;
            Pair pair = (num != null && num.intValue() == 0) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_snore_risk_week_normal), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint1)) : (num != null && num.intValue() == 1) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint2)) : (num != null && num.intValue() == 2) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint3)) : (num != null && num.intValue() == 3) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint4)) : (num != null && num.intValue() == 4) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint5)) : TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_sleep_snore_hint3));
            final int iIntValue = ((Number) pair.component1()).intValue();
            final int iIntValue2 = ((Number) pair.component2()).intValue();
            quicklyCheckupNoRiskDetailActivity = this;
            num2 = num;
            kdf.F(R$string.health_cardiovascular_60s_sleep_snore_single_title, R$string.health_cardiovascular_60s_sleep_snore_single_sub_title, null, ComposableLambdaKt.rememberComposableLambda(445304926, true, new Function2() { // from class: com.oplus.aiunit.vision.gcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Qa(iIntValue, quicklyCheckupNoRiskDetailActivity, z, iIntValue2, num2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Ta(this.i, num2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ua(final boolean z, @Nullable final Integer num, @Nullable final Integer num2, @Nullable Composer composer, final int i) {
        int i2;
        Pair pair;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1025916044);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(num2) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1025916044, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.VascularNoRiskCard (QuicklyCheckupNoRiskDetailActivity.kt:190)");
            }
            if (z) {
                pair = TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_vascular_indec_1), Integer.valueOf((num != null ? num.intValue() : 0) > 70 ? R$string.health_cardiovascular_60s_vascular_risk_hint3 : R$string.health_cardiovascular_60s_risk_vascular_normal_hint));
            } else {
                pair = (num2 != null && num2.intValue() == 1) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_vascular_ecg_valid), Integer.valueOf(R$string.health_cardiovascular_60s_risk_vascular_nodata_hint_2)) : TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_detail_invalid), Integer.valueOf(R$string.health_cardiovascular_60s_risk_vascular_nodata_hint));
            }
            final int iIntValue = ((Number) pair.component1()).intValue();
            final int iIntValue2 = ((Number) pair.component2()).intValue();
            kdf.F(R$string.health_cardiovascular_60s_vascular_title, R$string.health_cardiovascular_60s_vascular_sub_title, null, ComposableLambdaKt.rememberComposableLambda(954212652, true, new Function2() { // from class: com.oplus.aiunit.vision.wbf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Va(iIntValue, this, z, iIntValue2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xbf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Wa(this.i, z, num, num2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Xa(final String str, final String str2, final int i, final int i2, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        int i5;
        RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-135079914);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 2048 : 1024;
        }
        int i6 = i4;
        if ((i6 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-135079914, i6, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.WristTempBaseLinePercent (QuicklyCheckupNoRiskDetailActivity.kt:362)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(4289159167L);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.1f, 0.0f, 0.0f, 0.0f, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            long sp = TextUnitKt.getSp(16);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            float f = 12;
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource, sp, new FontWeight(500), (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null), composerStartRestartGroup, (i6 & 14) | 48, 0, 65532);
            long sp2 = TextUnitKt.getSp(12);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(3), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composerStartRestartGroup, ((i6 >> 3) & 14) | 48, 0, 65532);
            composer2 = composerStartRestartGroup;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(f));
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2.startReplaceGroup(-2000528060);
            int i7 = 1;
            if (1 <= i2) {
                int i8 = 1;
                while (true) {
                    long j = i8 <= i ? jColor : jM2058copywmQWz5c$default;
                    if (i8 == i7) {
                        i5 = 2;
                        float f2 = 2;
                        roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f2), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 6, null);
                    } else {
                        i5 = 2;
                        if (i8 == i2) {
                            float f3 = 2;
                            roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), 0.0f, 9, null);
                        } else {
                            roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(0));
                        }
                    }
                    RoundedCornerShape roundedCornerShape = roundedCornerShapeM823RoundedCornerShape0680j_4;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion4, 1.0f, false, 2, null), 0.0f, 1, null), j, roundedCornerShape), composer2, 0);
                    if (i8 < i2) {
                        composer2.startReplaceGroup(-1886227647);
                        BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(i5)), 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composer2, 0), null, 2, null), composer2, 0);
                    } else {
                        composer2.startReplaceGroup(-1904280590);
                    }
                    composer2.endReplaceGroup();
                    if (i8 == i2) {
                        break;
                    }
                    i8++;
                    i7 = 1;
                }
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.Ya(this.i, str, str2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Za(@Nullable final Integer num, @Nullable final TempCrossAnalysis tempCrossAnalysis, @Nullable final WristTemperatureInfo wristTemperatureInfo, @Nullable Composer composer, final int i) {
        int i2;
        WristTemperatureInfo wristTemperatureInfo2;
        final boolean z;
        MultipleSignsAnalysis analysisResult;
        MultipleSignsAnalysis analysisResult2;
        Integer status;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1906115780);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(tempCrossAnalysis) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            wristTemperatureInfo2 = wristTemperatureInfo;
            i2 |= composerStartRestartGroup.changed(wristTemperatureInfo2) ? 256 : 128;
        } else {
            wristTemperatureInfo2 = wristTemperatureInfo;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1906115780, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.WristTempNoRiskCard (QuicklyCheckupNoRiskDetailActivity.kt:234)");
            }
            if (num != null && num.intValue() == -1) {
                z = true;
                final boolean z2 = num != null && num.intValue() == 0;
                Pair pair = (num != null && num.intValue() == 0) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_snore_risk_week_normal), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint1)) : (num != null && num.intValue() == 1) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint3)) : (num != null && num.intValue() == 2) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint4)) : (num != null && num.intValue() == 3) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint5)) : (num != null && num.intValue() == 4) ? TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint6)) : TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_nodata), Integer.valueOf(R$string.health_cardiovascular_60s_risk_wrist_temp_hint3));
                final int iIntValue = ((Number) pair.component1()).intValue();
                final int iIntValue2 = ((Number) pair.component2()).intValue();
                final WristTemperatureInfo wristTemperatureInfo3 = wristTemperatureInfo2;
                composer2 = composerStartRestartGroup;
                kdf.F(R$string.health_cardiovascular_60s_wrist_temp_title, R$string.health_cardiovascular_60s_wrist_temp_sub_title, null, ComposableLambdaKt.rememberComposableLambda(-99475844, true, new Function2() { // from class: com.oplus.aiunit.vision.ecf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QuicklyCheckupNoRiskDetailActivity.ab(z, tempCrossAnalysis, wristTemperatureInfo3, this, iIntValue, z2, iIntValue2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ConfigPackage.FRAME_SIZE_4, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (num != null && num.intValue() == 0) {
                    if (tempCrossAnalysis == null || (analysisResult2 = tempCrossAnalysis.getAnalysisResult()) == null || (status = analysisResult2.getStatus()) == null || status.intValue() != 0) {
                        if (Intrinsics.areEqual((tempCrossAnalysis == null || (analysisResult = tempCrossAnalysis.getAnalysisResult()) == null) ? null : analysisResult.getCode(), "feverUnBase")) {
                        }
                        if (num != null) {
                            if (num != null) {
                                final int iIntValue3 = ((Number) pair.component1()).intValue();
                                final int iIntValue22 = ((Number) pair.component2()).intValue();
                                final WristTemperatureInfo wristTemperatureInfo32 = wristTemperatureInfo2;
                                composer2 = composerStartRestartGroup;
                                kdf.F(R$string.health_cardiovascular_60s_wrist_temp_title, R$string.health_cardiovascular_60s_wrist_temp_sub_title, null, ComposableLambdaKt.rememberComposableLambda(-99475844, true, new Function2() { // from class: com.oplus.aiunit.vision.ecf
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return QuicklyCheckupNoRiskDetailActivity.ab(z, tempCrossAnalysis, wristTemperatureInfo32, this, iIntValue3, z2, iIntValue22, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composer2, ConfigPackage.FRAME_SIZE_4, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            }
                        }
                    }
                    z = true;
                    if (num != null) {
                    }
                }
                z = false;
                if (num != null) {
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupNoRiskDetailActivity.bb(this.i, num, tempCrossAnalysis, wristTemperatureInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    public final String cb() {
        return (String) this.mCurMac.getValue();
    }

    public final IDeviceSettingService db() {
        return (IDeviceSettingService) this.mDeviceSettingService.getValue();
    }

    public final void eb() {
        this.mRecordData = (AssessmentRecord) getIntent().getParcelableExtra("KEY_INTENT_60S_RECORD_RISK");
        int intExtra = getIntent().getIntExtra("KEY_INTENT_60S_RECORD_RISK_INDEX", 0);
        this.mDefaultIndex = intExtra;
        f2b.b("NoRiskDetailAC() mDefaultIndex=" + intExtra);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Composable
    public final TextStyle jb(boolean z, Composer composer, int i) {
        long jColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-362642886, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity.valueTextStyle (QuicklyCheckupNoRiskDetailActivity.kt:518)");
        }
        Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
        FontWeight fontWeight = new FontWeight(600);
        long sp = TextUnitKt.getSp(20);
        if (z) {
            composer.startReplaceGroup(-607453109);
            composer.endReplaceGroup();
            jColor = ColorKt.Color(4281974614L);
        } else {
            composer.startReplaceGroup(-607450357);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composer, 0), 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
            composer.endReplaceGroup();
            jColor = jM2058copywmQWz5c$default;
        }
        TextStyle textStyle = new TextStyle(jColor, sp, fontWeight, (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textStyle;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        eb();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1683130459, true, new Function2() { // from class: com.oplus.aiunit.vision.icf
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupNoRiskDetailActivity.hb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.needRefreshOsaState) {
            db().f3(cb(), new ci3() { // from class: com.oplus.aiunit.vision.ubf
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    QuicklyCheckupNoRiskDetailActivity.ib(this.a, (Boolean) obj);
                }
            });
        }
    }
}

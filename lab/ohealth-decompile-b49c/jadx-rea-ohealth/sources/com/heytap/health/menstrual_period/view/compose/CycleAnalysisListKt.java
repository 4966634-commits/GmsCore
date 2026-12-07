package com.heytap.health.menstrual_period.view.compose;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.BodyTemperatureMeasurementLocation;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.heytap.health.sport.services.SportRecommendService;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.LifeSuggestionItem;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.md9;
import com.oplus.aiunit.vision.ota;
import com.oplus.aiunit.vision.px2;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u001ay\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\u0015\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001a\u001a'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010%\u001a'\u0010(\u001a\u00020\u000b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a'\u0010*\u001a\u00020\u000b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010)\u001a\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.\u001aK\u00105\u001a\u00020\b2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u000102H\u0003¢\u0006\u0004\b5\u00106\"\u0014\u00109\u001a\u00020+8\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108¨\u0006G²\u0006\u0014\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\nX\u008a\u0084\u0002²\u0006 \u0010=\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u001c\u0018\u00010;8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020+8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Lkotlin/Function1;", "Ljava/time/LocalDate;", "", "onGoToSymptomDetail", "Lkotlin/Function3;", "", "onCycleChange", "showLifeSuggestions", "showWristTemperature", "showSymptomCard", "D", "(Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ZZZLandroidx/compose/runtime/Composer;II)V", "R", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LiveData;", "initial", "Landroidx/compose/runtime/State;", "o0", "(Landroidx/lifecycle/LiveData;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "N", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Landroidx/compose/runtime/Composer;I)V", "e0", "", "Lcom/oplus/aiunit/vision/xh4;", "allCycle", "H", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "r0", "(Ljava/util/List;)V", "curDateCycle", "s0", "(Lcom/oplus/aiunit/vision/xh4;)Z", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$c;", "cycleStat", "n0", "(Ljava/util/List;Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$c;)Z", "m0", "", "spCycle", "l0", "(Lcom/oplus/aiunit/vision/xh4;Ljava/lang/String;)Z", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "highlight", "Lkotlin/Function0;", "onClickClose", "onClickHighlight", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "cycleList", "", "Lcom/oplus/aiunit/vision/tzl;", "allSymptom", "wellnessText", "sportText", "suggestionTitle", "tagText", "buttonText", "", "tagColor", "tagTextColor", BodyTemperatureMeasurementLocation.WRIST, "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleAnalysisList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleAnalysisList.kt\ncom/heytap/health/menstrual_period/view/compose/CycleAnalysisListKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,448:1\n154#2:449\n154#2:485\n154#2:552\n154#2:565\n154#2:647\n154#2:648\n154#2:715\n154#2:716\n154#2:728\n164#2:729\n154#2:730\n154#2:782\n74#3,6:450\n80#3:484\n84#3:490\n73#3,7:611\n80#3:646\n74#3,6:649\n80#3:683\n84#3:781\n84#3:787\n78#4,11:456\n91#4:489\n78#4,11:618\n78#4,11:655\n78#4,11:686\n91#4:726\n78#4,11:736\n91#4:775\n91#4:780\n91#4:786\n456#5,8:467\n464#5,3:481\n467#5,3:486\n456#5,8:629\n464#5,3:643\n456#5,8:666\n464#5,3:680\n456#5,8:697\n464#5,3:711\n467#5,3:723\n456#5,8:747\n464#5,3:761\n467#5,3:772\n467#5,3:777\n467#5,3:783\n3737#6,6:475\n3737#6,6:637\n3737#6,6:674\n3737#6,6:705\n3737#6,6:755\n77#7:491\n77#7:771\n1225#8,6:492\n1225#8,6:498\n1225#8,6:504\n1225#8,6:510\n1225#8,6:516\n1225#8,6:522\n1225#8,6:528\n1225#8,6:534\n1225#8,6:540\n1225#8,6:546\n1225#8,6:553\n1225#8,6:559\n1225#8,6:566\n1225#8,6:572\n1225#8,6:578\n1225#8,6:584\n1225#8,6:717\n1225#8,6:765\n1225#8,6:803\n1225#8,6:809\n1563#9:590\n1634#9,2:591\n1636#9:594\n774#9:595\n865#9,2:596\n774#9:598\n865#9,2:599\n1563#9:601\n1634#9,3:602\n774#9:605\n865#9,2:606\n774#9:608\n865#9,2:609\n1#10:593\n91#11,2:684\n93#11:714\n97#11:727\n88#11,5:731\n93#11:764\n97#11:776\n81#12:788\n81#12:789\n81#12:795\n81#12:796\n81#12:797\n81#12:798\n81#12:799\n81#12:800\n81#12:801\n81#12:802\n64#13,5:790\n*S KotlinDebug\n*F\n+ 1 CycleAnalysisList.kt\ncom/heytap/health/menstrual_period/view/compose/CycleAnalysisListKt\n*L\n91#1:449\n110#1:485\n151#1:552\n184#1:565\n390#1:647\n392#1:648\n405#1:715\n406#1:716\n415#1:728\n416#1:729\n429#1:730\n445#1:782\n88#1:450,6\n88#1:484\n88#1:490\n386#1:611,7\n386#1:646\n387#1:649,6\n387#1:683\n387#1:781\n386#1:787\n88#1:456,11\n88#1:489\n386#1:618,11\n387#1:655,11\n393#1:686,11\n393#1:726\n426#1:736,11\n426#1:775\n387#1:780\n386#1:786\n88#1:467,8\n88#1:481,3\n88#1:486,3\n386#1:629,8\n386#1:643,3\n387#1:666,8\n387#1:680,3\n393#1:697,8\n393#1:711,3\n393#1:723,3\n426#1:747,8\n426#1:761,3\n426#1:772,3\n387#1:777,3\n386#1:783,3\n88#1:475,6\n386#1:637,6\n387#1:674,6\n393#1:705,6\n426#1:755,6\n118#1:491\n437#1:771\n119#1:492,6\n123#1:498,6\n136#1:504,6\n137#1:510,6\n138#1:516,6\n139#1:522,6\n140#1:528,6\n141#1:534,6\n142#1:540,6\n143#1:546,6\n168#1:553,6\n180#1:559,6\n193#1:566,6\n205#1:572,6\n188#1:578,6\n253#1:584,6\n407#1:717,6\n434#1:765,6\n259#1:803,6\n265#1:809,6\n312#1:590\n312#1:591,2\n312#1:594\n316#1:595\n316#1:596,2\n318#1:598\n318#1:599,2\n344#1:601\n344#1:602,3\n348#1:605\n348#1:606,2\n349#1:608\n349#1:609,2\n393#1:684,2\n393#1:714\n393#1:727\n426#1:731,5\n426#1:764\n426#1:776\n95#1:788\n96#1:789\n136#1:795\n137#1:796\n138#1:797\n139#1:798\n140#1:799\n141#1:800\n142#1:801\n180#1:802\n126#1:790,5\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleAnalysisListKt {

    @NotNull
    public static final String a = "MenstrualCycleAnalysis";

    public static final Unit A(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit B(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit C(String str, String str2, String str3, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        z(str, str2, str3, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(@NotNull final SymptomViewModel symptomViewModel, @NotNull final CycleViewModel cycleViewModel, @NotNull final HistoryAnalysisViewModel historyAnalysisViewModel, @NotNull final Function1<? super LocalDate, Unit> onGoToSymptomDetail, @NotNull final Function3<? super LocalDate, ? super LocalDate, ? super Boolean, Unit> onCycleChange, boolean z, boolean z2, boolean z3, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(symptomViewModel, "symptomViewModel");
        Intrinsics.checkNotNullParameter(cycleViewModel, "cycleViewModel");
        Intrinsics.checkNotNullParameter(historyAnalysisViewModel, "historyAnalysisViewModel");
        Intrinsics.checkNotNullParameter(onGoToSymptomDetail, "onGoToSymptomDetail");
        Intrinsics.checkNotNullParameter(onCycleChange, "onCycleChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(-938752093);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(symptomViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(cycleViewModel) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(historyAnalysisViewModel) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onGoToSymptomDetail) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCycleChange) ? 16384 : 8192;
        }
        int i6 = 32 & i2;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                z4 = z;
                i3 |= composerStartRestartGroup.changed(z4) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
                z5 = z2;
            } else {
                z5 = z2;
                if ((i & 1572864) == 0) {
                    i3 |= composerStartRestartGroup.changed(z5) ? 1048576 : 524288;
                }
            }
            i5 = 128 & i2;
            if (i5 == 0) {
                i3 |= 12582912;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 12582912) == 0) {
                    i3 |= composerStartRestartGroup.changed(z6) ? 8388608 : 4194304;
                }
            }
            if ((i3 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    z4 = true;
                }
                if (i4 != 0) {
                    z5 = true;
                }
                if (i5 != 0) {
                    z6 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-938752093, i3, -1, "com.heytap.health.menstrual_period.view.compose.CycleAnalysisList (CycleAnalysisList.kt:86)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m555paddingVpY3zN4(dv0.c(companion), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(20)), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                f2b.o(a, "CycleAnalysisList rebuild");
                State stateObserveAsState = LiveDataAdapterKt.observeAsState(cycleViewModel.a0(), composerStartRestartGroup, 0);
                State stateO0 = o0(symptomViewModel.E(), symptomViewModel.E().getValue(), composerStartRestartGroup, 0);
                int i7 = i3 >> 3;
                int i8 = i7 & 14;
                H(cycleViewModel, E(stateObserveAsState), composerStartRestartGroup, i8);
                composer2 = composerStartRestartGroup;
                px2.p(cycleViewModel, symptomViewModel, onGoToSymptomDetail, onCycleChange, composer2, ((i3 << 3) & 112) | i8 | (i7 & 896) | (i7 & 7168));
                if (z4) {
                    composer2.startReplaceGroup(112874985);
                } else {
                    composer2.startReplaceGroup(117476811);
                    N(cycleViewModel, composer2, i8);
                }
                composer2.endReplaceGroup();
                if (z5) {
                    composer2.startReplaceGroup(112874985);
                } else {
                    composer2.startReplaceGroup(117573066);
                    e0(cycleViewModel, composer2, i8);
                }
                composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(12)), composer2, 6);
                boolean z8 = z6;
                md9.g(historyAnalysisViewModel, E(stateObserveAsState), F(stateO0), z8, composer2, ((i3 >> 12) & 7168) | ((i3 >> 6) & 14), 0);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                z7 = z6;
            }
            final boolean z9 = z5;
            final boolean z10 = z4;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ji4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CycleAnalysisListKt.G(symptomViewModel, cycleViewModel, historyAnalysisViewModel, onGoToSymptomDetail, onCycleChange, z10, z9, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z4 = z;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        i5 = 128 & i2;
        if (i5 == 0) {
        }
        if ((i3 & 4793491) == 4793490) {
            if (i6 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(PaddingKt.m555paddingVpY3zN4(dv0.c(companion3), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(20)), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                f2b.o(a, "CycleAnalysisList rebuild");
                State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(cycleViewModel.a0(), composerStartRestartGroup, 0);
                State stateO02 = o0(symptomViewModel.E(), symptomViewModel.E().getValue(), composerStartRestartGroup, 0);
                int i72 = i3 >> 3;
                int i82 = i72 & 14;
                H(cycleViewModel, E(stateObserveAsState2), composerStartRestartGroup, i82);
                composer2 = composerStartRestartGroup;
                px2.p(cycleViewModel, symptomViewModel, onGoToSymptomDetail, onCycleChange, composer2, ((i3 << 3) & 112) | i82 | (i72 & 896) | (i72 & 7168));
                if (z4) {
                }
                composer2.endReplaceGroup();
                if (z5) {
                }
                composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(12)), composer2, 6);
                boolean z82 = z6;
                md9.g(historyAnalysisViewModel, E(stateObserveAsState2), F(stateO02), z82, composer2, ((i3 >> 12) & 7168) | ((i3 >> 6) & 14), 0);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                z7 = z82;
            }
        }
        final boolean z92 = z5;
        final boolean z102 = z4;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final List<Cycle> E(State<? extends List<Cycle>> state) {
        return state.getValue();
    }

    public static final Map<LocalDate, List<SymptomWithTime>> F(State<? extends Map<LocalDate, List<SymptomWithTime>>> state) {
        return state.getValue();
    }

    public static final Unit G(SymptomViewModel symptomViewModel, CycleViewModel cycleViewModel, HistoryAnalysisViewModel historyAnalysisViewModel, Function1 function1, Function3 function3, boolean z, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        D(symptomViewModel, cycleViewModel, historyAnalysisViewModel, function1, function3, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(@NotNull final CycleViewModel cycleViewModel, @Nullable final List<Cycle> list, @Nullable Composer composer, final int i) {
        int i2;
        String strO;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(cycleViewModel, "cycleViewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1379917200);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycleViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1379917200, i2, -1, "com.heytap.health.menstrual_period.view.compose.CycleCorrectionCard (CycleAnalysisList.kt:222)");
            }
            CycleViewModel.CycleStat cycleStatE0 = cycleViewModel.e0();
            final boolean zN0 = n0(list, cycleStatE0);
            final boolean zM0 = m0(list, cycleStatE0);
            final dsn dsnVar = new dsn();
            bk4.INSTANCE.b(a, "CycleCorrectionCard cycleStat:" + cycleStatE0 + ", needPeriod:" + zN0 + ", needCycle:" + zM0);
            if (!zN0 && !zM0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.gi4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CycleAnalysisListKt.I(cycleViewModel, list, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            if (zN0 && !zM0) {
                int i3 = R$string.menstrual_history_correction_period;
                int i4 = R$plurals.menstrual_single_day;
                strO = w0h.n(i3, w0h.h(i4, cycleStatE0.getAvgPeriodDur()), w0h.h(i4, fl4.INSTANCE.s()));
            } else if (zN0 || !zM0) {
                int i5 = R$string.menstrual_history_correction_period_cycle;
                int i6 = R$plurals.menstrual_single_day;
                String strH = w0h.h(i6, cycleStatE0.getAvgPeriodDur());
                String strH2 = w0h.h(i6, cycleStatE0.getAvgCycleDur());
                fl4.Companion companion = fl4.INSTANCE;
                strO = w0h.o(i5, strH, strH2, w0h.h(i6, companion.s()), w0h.h(i6, companion.r()));
            } else {
                int i7 = R$string.menstrual_history_correction_cycle;
                int i8 = R$plurals.menstrual_single_day;
                strO = w0h.n(i7, w0h.h(i8, cycleStatE0.getAvgCycleDur()), w0h.h(i8, fl4.INSTANCE.r()));
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                z = false;
                final String str = strO;
                AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1003950952, true, new Function3() { // from class: com.oplus.aiunit.vision.hi4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CycleAnalysisListKt.J(str, dsnVar, zN0, zM0, list, mutableState, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (s0(list != null ? (Cycle) CollectionsKt.last((List) list) : null)) {
                    z = true;
                }
                final String str2 = strO;
                AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1003950952, true, new Function3() { // from class: com.oplus.aiunit.vision.hi4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CycleAnalysisListKt.J(str2, dsnVar, zN0, zM0, list, mutableState, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ii4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CycleAnalysisListKt.M(cycleViewModel, list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit I(CycleViewModel cycleViewModel, List list, int i, Composer composer, int i2) {
        H(cycleViewModel, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit J(String str, final dsn dsnVar, final boolean z, final boolean z2, final List list, final MutableState mutableState, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1003950952, i, -1, "com.heytap.health.menstrual_period.view.compose.CycleCorrectionCard.<anonymous> (CycleAnalysisList.kt:254)");
        }
        String strJ = w0h.j(R$string.menstrual_cycle_correction_title);
        String strJ2 = w0h.j(R$string.menstrual_modify);
        boolean zChanged = composer.changed(dsnVar) | composer.changed(z) | composer.changed(z2) | composer.changedInstance(list);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.ki4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CycleAnalysisListKt.K(dsnVar, z, z2, mutableState, list);
                }
            };
            composer.updateRememberedValue(function0);
            objRememberedValue = function0;
        }
        Function0 function02 = (Function0) objRememberedValue;
        boolean zChangedInstance = composer.changedInstance(list) | composer.changed(dsnVar) | composer.changed(z) | composer.changed(z2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            Function0 function03 = new Function0() { // from class: com.oplus.aiunit.vision.li4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CycleAnalysisListKt.L(mutableState, list, dsnVar, z, z2);
                }
            };
            composer.updateRememberedValue(function03);
            objRememberedValue2 = function03;
        }
        z(strJ, str, strJ2, function02, (Function0) objRememberedValue2, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit K(dsn dsnVar, boolean z, boolean z2, MutableState mutableState, List list) {
        dsnVar.f(z, z2);
        f2b.o(a, "CycleCorrection has clicked close");
        mutableState.setValue(Boolean.TRUE);
        r0(list);
        return Unit.INSTANCE;
    }

    public static final Unit L(MutableState mutableState, List list, dsn dsnVar, boolean z, boolean z2) {
        mutableState.setValue(Boolean.TRUE);
        r0(list);
        dsnVar.g(z, z2);
        u1.c().a("/menstrual_period/PeriodSettingActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit M(CycleViewModel cycleViewModel, List list, int i, Composer composer, int i2) {
        H(cycleViewModel, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void N(final CycleViewModel cycleViewModel, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2129139572);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycleViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2129139572, i2, -1, "com.heytap.health.menstrual_period.view.compose.LifeSuggestionsSection (CycleAnalysisList.kt:134)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.vi4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.O(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.wi4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.Q(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State state2 = (State) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.zh4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.S(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            State state3 = (State) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.ai4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.U(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            State state4 = (State) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.bi4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.W(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            State state5 = (State) objRememberedValue5;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.ci4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(CycleAnalysisListKt.Y(cycleViewModel));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            State state6 = (State) objRememberedValue6;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.di4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(CycleAnalysisListKt.a0(cycleViewModel));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            State state7 = (State) objRememberedValue7;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == companion.getEmpty()) {
                Object objNavigation = u1.c().a("/recommend/SportRecommendService").navigation();
                objRememberedValue8 = objNavigation instanceof SportRecommendService ? (SportRecommendService) objNavigation : null;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            SportRecommendService sportRecommendService = (SportRecommendService) objRememberedValue8;
            if (sportRecommendService == null || !sportRecommendService.Z3() || StringsKt.isBlank(P(state)) || StringsKt.isBlank(R(state2)) || StringsKt.isBlank(T(state3))) {
                composerStartRestartGroup.startReplaceGroup(1114418830);
            } else {
                composerStartRestartGroup.startReplaceGroup(1121118581);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
                LifeSuggestionItem lifeSuggestionItem = new LifeSuggestionItem(R$drawable.health_menstrual_period_preservation, w0h.j(R$string.health_menstrual_period_health_preservation), P(state));
                LifeSuggestionItem lifeSuggestionItem2 = new LifeSuggestionItem(R$drawable.health_menstrual_period_walking, w0h.j(R$string.health_menstrual_period_exercise), R(state2));
                String strT = T(state3);
                String strV = V(state4);
                long jColorResource = ColorResources_androidKt.colorResource(Z(state6), composerStartRestartGroup, 0);
                long jColorResource2 = ColorResources_androidKt.colorResource(b0(state7), composerStartRestartGroup, 0);
                String strX = X(state5);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == companion.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.oplus.aiunit.vision.ei4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CycleAnalysisListKt.c0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ota.c(lifeSuggestionItem, lifeSuggestionItem2, strT, strV, jColorResource, jColorResource2, strX, (Function0) objRememberedValue9, composerStartRestartGroup, 12582912);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fi4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CycleAnalysisListKt.d0(cycleViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String O(CycleViewModel cycleViewModel) {
        return cycleViewModel.b0().getValue();
    }

    public static final String P(State<String> state) {
        return state.getValue();
    }

    public static final String Q(CycleViewModel cycleViewModel) {
        return cycleViewModel.d0().getValue();
    }

    public static final String R(State<String> state) {
        return state.getValue();
    }

    public static final String S(CycleViewModel cycleViewModel) {
        return cycleViewModel.l0().getValue();
    }

    public static final String T(State<String> state) {
        return state.getValue();
    }

    public static final String U(CycleViewModel cycleViewModel) {
        return cycleViewModel.k0().getValue();
    }

    public static final String V(State<String> state) {
        return state.getValue();
    }

    public static final String W(CycleViewModel cycleViewModel) {
        return cycleViewModel.T().getValue();
    }

    public static final String X(State<String> state) {
        return state.getValue();
    }

    public static final int Y(CycleViewModel cycleViewModel) {
        return cycleViewModel.i0().getValue().intValue();
    }

    public static final int Z(State<Integer> state) {
        return state.getValue().intValue();
    }

    public static final int a0(CycleViewModel cycleViewModel) {
        return cycleViewModel.j0().getValue().intValue();
    }

    public static final int b0(State<Integer> state) {
        return state.getValue().intValue();
    }

    public static final Unit c0() {
        u1.c().a("/recommend/RecommendDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit d0(CycleViewModel cycleViewModel, int i, Composer composer, int i2) {
        N(cycleViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e0(final CycleViewModel cycleViewModel, Composer composer, final int i) {
        int i2;
        final CycleViewModel cycleViewModel2;
        Composer composerStartRestartGroup = composer.startRestartGroup(524325958);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycleViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            cycleViewModel2 = cycleViewModel;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524325958, i2, -1, "com.heytap.health.menstrual_period.view.compose.WristTemperatureSection (CycleAnalysisList.kt:178)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.qi4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CycleAnalysisListKt.f0(cycleViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            if (g0(state).length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-601194849);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
                String strG0 = g0(state);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(cycleViewModel);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ri4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CycleAnalysisListKt.h0(cycleViewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(cycleViewModel);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.si4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CycleAnalysisListKt.i0(cycleViewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function0 function02 = (Function0) objRememberedValue3;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.ti4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CycleAnalysisListKt.j0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                cycleViewModel2 = cycleViewModel;
                VitalSignsCardKt.f(cycleViewModel2, strG0, function0, function02, (Function0) objRememberedValue4, composerStartRestartGroup, (i2 & 14) | 24576, 0);
            } else {
                cycleViewModel2 = cycleViewModel;
                composerStartRestartGroup.startReplaceGroup(-609103972);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ui4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CycleAnalysisListKt.k0(cycleViewModel2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String f0(CycleViewModel cycleViewModel) {
        return cycleViewModel.r0().getValue();
    }

    public static final String g0(State<String> state) {
        return state.getValue();
    }

    public static final Unit h0(CycleViewModel cycleViewModel) {
        u1.c().a("/wrist_temperature/WristTemperatureHistoryActivity").withString("tab", "1").withLong("jump_date", y45.E(cycleViewModel.U(), null, 1, null)).withBoolean("is_natural", false).withString("wisdom_card_type", "wisdom_card_month").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit i0(CycleViewModel cycleViewModel) {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        r0c.x0(z45.s(localDateNow));
        u1.c().a("/menstrual_period/TemperaturePeriodDescActivity").navigation();
        cycleViewModel.P0();
        return Unit.INSTANCE;
    }

    public static final Unit j0() {
        u1.c().a("/menstrual_period/TemperaturePeriodDescActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit k0(CycleViewModel cycleViewModel, int i, Composer composer, int i2) {
        e0(cycleViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean l0(Cycle cycle, String str) throws NumberFormatException {
        if (str.length() > 0) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            try {
                if (listSplit$default.size() == 2) {
                    long j = Long.parseLong((String) listSplit$default.get(0));
                    long j2 = Long.parseLong((String) listSplit$default.get(1));
                    if (j == cycle.getStartDate()) {
                        if (j2 == cycle.getEndDate()) {
                            return true;
                        }
                    }
                }
            } catch (NumberFormatException unused) {
                f2b.g(a, "shouldSeeAutoEndCard parseError:" + str);
            }
        }
        return false;
    }

    public static final boolean m0(List<Cycle> list, CycleViewModel.CycleStat cycleStat) {
        List<Cycle> listC = new CycleDataHandler().C(list);
        f2b.o(a, "needCorrectCycle judgeCycleList size:" + listC.size());
        if (!listC.isEmpty() && listC.size() >= 10) {
            List<Cycle> listTakeLast = CollectionsKt.takeLast(listC, 10);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
            for (Cycle cycle : listTakeLast) {
                arrayList.add(Integer.valueOf(y45.e(cycle.getStartDate(), cycle.getEndDate())));
            }
            int iR = fl4.INSTANCE.r();
            f2b.o(a, "needCorrectCycle cycleDays:" + arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (Math.abs(((Number) obj).intValue() - iR) >= 8) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            List listTakeLast2 = CollectionsKt.takeLast(arrayList, 4);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listTakeLast2) {
                if (((Number) obj2).intValue() != iR) {
                    arrayList3.add(obj2);
                }
            }
            boolean z = arrayList3.size() == 4;
            boolean z2 = iR != cycleStat.getAvgCycleDur();
            f2b.o(a, "cycleStat:" + cycleStat + ", cycleDays:" + fl4.INSTANCE.r() + ", differCycleNum:" + size + ", nearCycle:" + z + ", notEqual:" + z2);
            if (size > 5 && z && z2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean n0(List<Cycle> list, CycleViewModel.CycleStat cycleStat) {
        List<Cycle> listC = new CycleDataHandler().C(list);
        f2b.o(a, "needCorrectPeriod toJudgeCycleList:" + listC.size());
        if (listC.isEmpty() || listC.size() < 4) {
            return false;
        }
        List listTakeLast = CollectionsKt.takeLast(listC, 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
        Iterator it = listTakeLast.iterator();
        while (it.hasNext()) {
            int iE = 0;
            for (Period period : ((Cycle) it.next()).e()) {
                iE += y45.e(period.getStartDate(), period.getEndDate());
            }
            arrayList.add(Integer.valueOf(iE));
        }
        int iS = fl4.INSTANCE.s();
        f2b.o(a, "needCorrectPeriod days map:" + arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Math.abs(((Number) obj).intValue() - iS) >= 2) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        List listTakeLast2 = CollectionsKt.takeLast(arrayList, 2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listTakeLast2) {
            if (((Number) obj2).intValue() != iS) {
                arrayList3.add(obj2);
            }
        }
        boolean z = arrayList3.size() == 2;
        boolean z2 = iS != cycleStat.getAvgPeriodDur();
        bk4.INSTANCE.b(a, "cycleStat:" + cycleStat + ", differPeriodNum:" + size + ", nearPeriod:" + z + ", notEqual:" + z2);
        return size > 2 && z && z2;
    }

    @Composable
    @NotNull
    public static final <R, T extends R> State<R> o0(@NotNull final LiveData<T> liveData, R r, @Nullable Composer composer, int i) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2142108580, i, -1, "com.heytap.health.menstrual_period.view.compose.observeAsNeverEqualState (CycleAnalysisList.kt:116)");
        }
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            if (liveData.isInitialized()) {
                r = liveData.getValue();
            }
            objRememberedValue = SnapshotStateKt.mutableStateOf(r, SnapshotStateKt.neverEqualPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        final MutableState mutableState = (MutableState) objRememberedValue;
        boolean zChangedInstance = composer.changedInstance(liveData) | composer.changedInstance(lifecycleOwner);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.yh4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CycleAnalysisListKt.p0(liveData, lifecycleOwner, mutableState, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(liveData, lifecycleOwner, (Function1) objRememberedValue2, composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }

    public static final DisposableEffectResult p0(final LiveData liveData, LifecycleOwner lifecycleOwner, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Observer observer = new Observer() { // from class: com.oplus.aiunit.vision.pi4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CycleAnalysisListKt.q0(mutableState, obj);
            }
        };
        liveData.observe(lifecycleOwner, observer);
        return new DisposableEffectResult() { // from class: com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt$observeAsNeverEqualState$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                liveData.removeObserver(observer);
            }
        };
    }

    public static final void q0(MutableState mutableState, Object obj) {
        mutableState.setValue(obj);
    }

    public static final void r0(List<Cycle> list) {
        Cycle cycle;
        f2b.o(a, "saveCycleCorrectionHasShow");
        if (list == null || (cycle = (Cycle) CollectionsKt.last((List) list)) == null) {
            return;
        }
        r0c.W(cycle.getStartDate() + "/" + cycle.getEndDate());
    }

    public static final boolean s0(Cycle cycle) throws NumberFormatException {
        String str = a;
        f2b.o(str, "shouldSeeCycleCorrectionCard");
        if (cycle == null || cycle.e().isEmpty()) {
            return false;
        }
        String strC = r0c.c();
        Intrinsics.checkNotNull(strC);
        boolean zL0 = l0(cycle, strC);
        f2b.o(str, "shouldSeeCycleCorrCard cycleCorr:" + strC + ",hasCancel:" + zL0);
        return !zL0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x031f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z(final String str, final String str2, final String str3, Function0<Unit> function0, Function0<Unit> function02, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function03;
        int i4;
        Function0<Unit> function04;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        final Function0<Unit> function05;
        boolean z;
        Object objRememberedValue;
        final Function0<Unit> function06;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-808414760);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                function03 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function03) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function04 = function02;
                    i3 |= composerStartRestartGroup.changedInstance(function04) ? 16384 : 8192;
                }
                if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function06 = function04;
                    function05 = function03;
                } else {
                    if (i5 != 0) {
                        function03 = null;
                    }
                    if (i4 != 0) {
                        function04 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-808414760, i3, -1, "com.heytap.health.menstrual_period.view.compose.CommonDescView (CycleAnalysisList.kt:384)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Vertical top = arrangement.getTop();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor);
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    float f = 12;
                    float f2 = 16;
                    float f3 = 10;
                    Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(companion, ColorKt.Color(w0h.e(R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor2);
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
                    Alignment.Vertical centerVertically = companion2.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor3);
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    final Function0<Unit> function07 = function04;
                    function05 = function03;
                    TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(R$color.menstrual_85_D9000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                    float f4 = 14;
                    Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), Dp.m4370constructorimpl(f4));
                    z = (i3 & 7168) != 2048;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.mi4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CycleAnalysisListKt.A(function05);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.support.snackbar.R$drawable.coui_menu_ic_cancel_normal, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierM608width3ABfNKs, false, null, null, (Function0) objRememberedValue, 7, null), (Alignment) null, (ContentScale) null, 0.85f, (ColorFilter) null, composerStartRestartGroup, 196656, 88);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(11), 0.0f, Dp.m4370constructorimpl(f2), 5, null), Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.common_line_devider, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                    TextKt.m1514Text4IGK_g(str2, (Modifier) null, ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (str3.length() <= 0) {
                        composerStartRestartGroup.startReplaceGroup(2112486200);
                        Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(3), 0.0f, 9, null);
                        Arrangement.Horizontal end = arrangement.getEnd();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(end, companion2.getTop(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        boolean z2 = (57344 & i3) == 16384;
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ni4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CycleAnalysisListKt.B(function07);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        TextKt.m1514Text4IGK_g(str3, ClickableKt.m236clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue2, 7, null), ColorKt.Color(zb2.a((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$attr.couiColorPrimary)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 >> 6) & 14, 0, 131064);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2094641174);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function06 = function07;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oi4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CycleAnalysisListKt.C(str, str2, str3, function05, function06, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 24576;
            function04 = function02;
            if ((i3 & 9363) == 9362) {
                if (i5 != 0) {
                }
                if (i4 != 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.Vertical top2 = arrangement2.getTop();
                Alignment.Companion companion22 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(top2, companion22.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor5 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion4);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy3, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    float f5 = 12;
                    float f22 = 16;
                    float f32 = 10;
                    Modifier modifierM557paddingqDBjuR02 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(companion4, ColorKt.Color(w0h.e(R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5))), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f22));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion22.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR02);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy22, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical spaceBetween2 = arrangement2.getSpaceBetween();
                        Alignment.Vertical centerVertically2 = companion22.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor32 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting()) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            final Function0 function072 = function04;
                            function05 = function03;
                            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(R$color.menstrual_85_D9000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                            float f42 = 14;
                            Modifier modifierM608width3ABfNKs2 = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f42)), Dp.m4370constructorimpl(f42));
                            if ((i3 & 7168) != 2048) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.mi4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CycleAnalysisListKt.A(function05);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                ImageKt.Image(PainterResources_androidKt.painterResource(com.support.snackbar.R$drawable.coui_menu_ic_cancel_normal, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierM608width3ABfNKs2, false, null, null, (Function0) objRememberedValue, 7, null), (Alignment) null, (ContentScale) null, 0.85f, (ColorFilter) null, composerStartRestartGroup, 196656, 88);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(11), 0.0f, Dp.m4370constructorimpl(f22), 5, null), Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.common_line_devider, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                                TextKt.m1514Text4IGK_g(str2, (Modifier) null, ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                                composerStartRestartGroup = composerStartRestartGroup;
                                if (str3.length() <= 0) {
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f5)), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function06 = function072;
                            }
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function03 = function0;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        function04 = function02;
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }
}

package com.heytap.health.menstrual_period.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.menstrual.inter.MenstrualAlarmService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.ui.CycleChooseDialog;
import com.heytap.health.menstrual_period.ui.PeriodSettingActivity;
import com.heytap.health.menstrual_period.viewhelper.MenstrualDialogHelper;
import com.heytap.health.menstrual_period.viewmodel.PeriodSettingViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.ede;
import com.oplus.aiunit.vision.eqc;
import com.oplus.aiunit.vision.esn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.k9n;
import com.oplus.aiunit.vision.mj4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.wyl;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/PeriodSettingActivity")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006N²\u0006\f\u0010L\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/PeriodSettingActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Ma", "(Landroidx/compose/runtime/Composer;I)V", "vb", "Eb", "nb", "wb", "", "loadingStartTime", "ob", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tb", "db", "Wa", "", "day", "Cb", "(I)V", "Ab", "", "lb", "()Z", "allowViewSizeControl", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Pa", "onDestroy", "onBackPressed", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/heytap/health/menstrual_period/viewmodel/PeriodSettingViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "sb", "()Lcom/heytap/health/menstrual_period/viewmodel/PeriodSettingViewModel;", "viewModel", "Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper;", "j", "Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper;", "dialogHelper", "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "k", "pb", "()Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "alarmService", "Lcom/heytap/health/menstrual/inter/MenstrualService;", CmcdData.STREAM_TYPE_LIVE, "rb", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "menstrualService", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", CmcdData.OBJECT_TYPE_MANIFEST, "qb", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "deviceApi", "Lcom/oplus/aiunit/vision/esn;", "n", "Lcom/oplus/aiunit/vision/esn;", "trackUtil", "o", "J", "lastDialogClickTime", "Landroid/app/Dialog;", TtmlNode.TAG_P, "Landroid/app/Dialog;", "clearPeriodDataDialog", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "periodDays", "cycleDays", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeriodSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeriodSettingActivity.kt\ncom/heytap/health/menstrual_period/ui/PeriodSettingActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,562:1\n70#2,11:563\n154#3:574\n154#3:610\n154#3:611\n154#3:612\n154#3:613\n154#3:619\n154#3:620\n154#3:627\n154#3:667\n154#3:668\n154#3:775\n154#3:776\n154#3:844\n154#3:845\n154#3:846\n154#3:942\n154#3:984\n154#3:1052\n154#3:1063\n154#3:1070\n154#3:1138\n74#4,6:575\n80#4:609\n84#4:618\n74#4,6:740\n80#4:774\n84#4:781\n73#4,7:899\n80#4:934\n84#4:939\n74#4,6:943\n80#4:977\n73#4,7:1016\n80#4:1051\n84#4:1057\n73#4,7:1102\n80#4:1137\n84#4:1143\n84#4:1153\n78#5,11:581\n91#5:617\n78#5,11:633\n91#5:665\n78#5,11:675\n78#5,11:711\n78#5,11:746\n91#5:780\n78#5,11:788\n91#5:820\n91#5:825\n91#5:830\n78#5,11:865\n91#5:897\n78#5,11:906\n91#5:938\n78#5,11:949\n78#5,11:987\n78#5,11:1023\n91#5:1056\n91#5:1061\n78#5,11:1073\n78#5,11:1109\n91#5:1142\n91#5:1147\n91#5:1152\n456#6,8:592\n464#6,3:606\n467#6,3:614\n456#6,8:644\n464#6,3:658\n467#6,3:662\n456#6,8:686\n464#6,3:700\n456#6,8:722\n464#6,3:736\n456#6,8:757\n464#6,3:771\n467#6,3:777\n456#6,8:799\n464#6,3:813\n467#6,3:817\n467#6,3:822\n467#6,3:827\n456#6,8:876\n464#6,3:890\n467#6,3:894\n456#6,8:917\n464#6,3:931\n467#6,3:935\n456#6,8:960\n464#6,3:974\n456#6,8:998\n464#6,3:1012\n456#6,8:1034\n464#6,3:1048\n467#6,3:1053\n467#6,3:1058\n456#6,8:1084\n464#6,3:1098\n456#6,8:1120\n464#6,3:1134\n467#6,3:1139\n467#6,3:1144\n467#6,3:1149\n3737#7,6:600\n3737#7,6:652\n3737#7,6:694\n3737#7,6:730\n3737#7,6:765\n3737#7,6:807\n3737#7,6:884\n3737#7,6:925\n3737#7,6:968\n3737#7,6:1006\n3737#7,6:1042\n3737#7,6:1092\n3737#7,6:1128\n1225#8,6:621\n1225#8,6:832\n1225#8,6:838\n1225#8,6:847\n1225#8,6:853\n1225#8,6:978\n1225#8,6:1064\n69#9,5:628\n74#9:661\n78#9:666\n68#9,6:669\n74#9:703\n68#9,6:782\n74#9:816\n78#9:821\n78#9:831\n68#9,6:859\n74#9:893\n78#9:898\n86#10,7:704\n93#10:739\n97#10:826\n91#10,2:985\n93#10:1015\n97#10:1062\n91#10,2:1071\n93#10:1101\n97#10:1148\n81#11:940\n81#11:941\n*S KotlinDebug\n*F\n+ 1 PeriodSettingActivity.kt\ncom/heytap/health/menstrual_period/ui/PeriodSettingActivity\n*L\n95#1:563,11\n140#1:574\n142#1:610\n213#1:611\n215#1:612\n218#1:613\n230#1:619\n233#1:620\n236#1:627\n369#1:667\n371#1:668\n382#1:775\n385#1:776\n411#1:844\n412#1:845\n413#1:846\n145#1:942\n150#1:984\n162#1:1052\n178#1:1063\n183#1:1070\n195#1:1138\n140#1:575,6\n140#1:609\n140#1:618\n374#1:740,6\n374#1:774\n374#1:781\n118#1:899,7\n118#1:934\n118#1:939\n145#1:943,6\n145#1:977\n154#1:1016,7\n154#1:1051\n154#1:1057\n187#1:1102,7\n187#1:1137\n187#1:1143\n145#1:1153\n140#1:581,11\n140#1:617\n227#1:633,11\n227#1:665\n366#1:675,11\n373#1:711,11\n374#1:746,11\n374#1:780\n393#1:788,11\n393#1:820\n373#1:825\n366#1:830\n122#1:865,11\n122#1:897\n118#1:906,11\n118#1:938\n145#1:949,11\n146#1:987,11\n154#1:1023,11\n154#1:1056\n146#1:1061\n179#1:1073,11\n187#1:1109,11\n187#1:1142\n179#1:1147\n145#1:1152\n140#1:592,8\n140#1:606,3\n140#1:614,3\n227#1:644,8\n227#1:658,3\n227#1:662,3\n366#1:686,8\n366#1:700,3\n373#1:722,8\n373#1:736,3\n374#1:757,8\n374#1:771,3\n374#1:777,3\n393#1:799,8\n393#1:813,3\n393#1:817,3\n373#1:822,3\n366#1:827,3\n122#1:876,8\n122#1:890,3\n122#1:894,3\n118#1:917,8\n118#1:931,3\n118#1:935,3\n145#1:960,8\n145#1:974,3\n146#1:998,8\n146#1:1012,3\n154#1:1034,8\n154#1:1048,3\n154#1:1053,3\n146#1:1058,3\n179#1:1084,8\n179#1:1098,3\n187#1:1120,8\n187#1:1134,3\n187#1:1139,3\n179#1:1144,3\n145#1:1149,3\n140#1:600,6\n227#1:652,6\n366#1:694,6\n373#1:730,6\n374#1:765,6\n393#1:807,6\n122#1:884,6\n118#1:925,6\n145#1:968,6\n146#1:1006,6\n154#1:1042,6\n179#1:1092,6\n187#1:1128,6\n235#1:621,6\n403#1:832,6\n406#1:838,6\n413#1:847,6\n445#1:853,6\n149#1:978,6\n182#1:1064,6\n227#1:628,5\n227#1:661\n227#1:666\n366#1:669,6\n366#1:703\n393#1:782,6\n393#1:816\n393#1:821\n366#1:831\n122#1:859,6\n122#1:893\n122#1:898\n373#1:704,7\n373#1:739\n373#1:826\n146#1:985,2\n146#1:1015\n146#1:1062\n179#1:1071,2\n179#1:1101\n179#1:1148\n135#1:940\n137#1:941\n*E\n"})
/* loaded from: classes10.dex */
public final class PeriodSettingActivity extends BaseActivity {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MenstrualDialogHelper dialogHelper = new MenstrualDialogHelper();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy alarmService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pce
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PeriodSettingActivity.kb();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy menstrualService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uce
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PeriodSettingActivity.ub();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vce
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PeriodSettingActivity.mb();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final esn trackUtil = new esn();

    /* renamed from: o, reason: from kotlin metadata */
    public long lastDialogClickTime;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Dialog clearPeriodDataDialog;

    public PeriodSettingActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PeriodSettingViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.menstrual_period.ui.PeriodSettingActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.menstrual_period.ui.PeriodSettingActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.menstrual_period.ui.PeriodSettingActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final Unit Bb(PeriodSettingActivity periodSettingActivity, int i) {
        f2b.o("PeriodSettingActivity", "popUpCycleDaysDialog cycleDays=" + i);
        if (i > 0) {
            periodSettingActivity.sb().F(i);
            periodSettingActivity.trackUtil.d();
        } else {
            periodSettingActivity.trackUtil.c();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Db(PeriodSettingActivity periodSettingActivity, int i) {
        f2b.o("PeriodSettingActivity", "popUpPeriodDaysDialog periodDay=" + i);
        if (i > 0) {
            periodSettingActivity.sb().G(i);
            periodSettingActivity.trackUtil.f();
        } else {
            periodSettingActivity.trackUtil.e();
        }
        return Unit.INSTANCE;
    }

    public static final void Fb(PeriodSettingActivity periodSettingActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        periodSettingActivity.trackUtil.a();
    }

    public static final void Gb(PeriodSettingActivity periodSettingActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        periodSettingActivity.wb();
    }

    public static final void Hb(PeriodSettingActivity periodSettingActivity, DialogInterface dialogInterface) {
        periodSettingActivity.clearPeriodDataDialog = null;
    }

    public static final Unit Na(PeriodSettingActivity periodSettingActivity) throws Resources.NotFoundException {
        periodSettingActivity.vb();
        return Unit.INSTANCE;
    }

    public static final Unit Oa(PeriodSettingActivity periodSettingActivity, int i, Composer composer, int i2) {
        periodSettingActivity.Ma(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Qa(final PeriodSettingActivity periodSettingActivity, String str, String str2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(883804923, i, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.ContentView.<anonymous>.<anonymous> (PeriodSettingActivity.kt:144)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(20));
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            boolean zChangedInstance = composer.changedInstance(periodSettingActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ade
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PeriodSettingActivity.Ra(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            float f = 12;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(ede.c(modifierFillMaxWidth$default, (Function0) objRememberedValue), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null);
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_menstrual_period_period_days, composer, 0);
            int i2 = R$color.menstrual_85_D9000000;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(i2, composer, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            float f2 = 3;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
            int i3 = R$attr.couiColorPrimary;
            TextKt.m1514Text4IGK_g(str, modifierM558paddingqDBjuR0$default2, ColorKt.Color(zb2.a(periodSettingActivity, i3)), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 131056);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            int i4 = R$mipmap.lib_base_arrow_ic;
            ImageKt.Image(PainterResources_androidKt.painterResource(i4, composer, 0), "", hw0.b(SizeKt.wrapContentSize$default(companion, null, false, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, 120);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            float f3 = 0;
            mj4.b(Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), composer, 3510, 0);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            boolean zChangedInstance2 = composer.changedInstance(periodSettingActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.bde
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PeriodSettingActivity.Sa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(ede.c(modifierFillMaxWidth$default2, (Function0) objRememberedValue2), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = arrangement.getSpaceBetween();
            Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default3);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyColumnMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_cycle_days, composer, 0), (Modifier) null, ColorResources_androidKt.colorResource(i2, composer, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), ColorKt.Color(zb2.a(periodSettingActivity, i3)), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 131056);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            ImageKt.Image(PainterResources_androidKt.painterResource(i4, composer, 0), "", hw0.b(SizeKt.wrapContentSize$default(companion, null, false, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, 120);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(PeriodSettingActivity periodSettingActivity) {
        Integer value = periodSettingActivity.sb().A().getValue();
        Intrinsics.checkNotNull(value);
        periodSettingActivity.Cb(value.intValue());
        return Unit.INSTANCE;
    }

    public static final Unit Sa(PeriodSettingActivity periodSettingActivity) {
        Integer value = periodSettingActivity.sb().y().getValue();
        Intrinsics.checkNotNull(value);
        periodSettingActivity.Ab(value.intValue());
        return Unit.INSTANCE;
    }

    public static final Unit Ta(PeriodSettingActivity periodSettingActivity, int i, Composer composer, int i2) {
        periodSettingActivity.Pa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final int Ua(State<Integer> state) {
        return state.getValue().intValue();
    }

    public static final int Va(State<Integer> state) {
        return state.getValue().intValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void Wa(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2030311415);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2030311415, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.RemindAndroidSwitch (PeriodSettingActivity.kt:400)");
            }
            f2b.o("CycleSettingActivity", "RemindAndroidSwitch update");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(r0c.F()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            CycleDeviceApi cycleDeviceApiQb = qb();
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ice
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PeriodSettingActivity.Xa(mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            cycleDeviceApiQb.L((Function1) objRememberedValue2);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(24)), Dp.m4370constructorimpl(38)), 0.0f, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 11, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.jce
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PeriodSettingActivity.Ya(mutableState, this, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.kce
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PeriodSettingActivity.bb(mutableState, this, (COUISwitch) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM558paddingqDBjuR0$default, (Function1) objRememberedValue4, composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.cb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Xa(MutableState mutableState, boolean z) {
        f2b.o("PeriodSettingActivity", "obtain device switch status:" + z);
        mutableState.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static final COUISwitch Ya(final MutableState mutableState, final PeriodSettingActivity periodSettingActivity, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final COUISwitch cOUISwitch = new COUISwitch(context);
        cOUISwitch.setClickable(true);
        cOUISwitch.setChecked(((Boolean) mutableState.getValue()).booleanValue() && twc.a(context));
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.sce
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PeriodSettingActivity.Za(context, cOUISwitch, periodSettingActivity, mutableState, compoundButton, z);
            }
        });
        return cOUISwitch;
    }

    public static final void Za(final Context context, COUISwitch cOUISwitch, final PeriodSettingActivity periodSettingActivity, final MutableState mutableState, CompoundButton compoundButton, final boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        f2b.o("PeriodSettingActivity", "onCheckChange() isChecked=" + z + ";");
        if (twc.a(context)) {
            periodSettingActivity.qb().a0(z, mutableState, new Function1() { // from class: com.oplus.aiunit.vision.tce
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PeriodSettingActivity.ab(mutableState, context, periodSettingActivity, z, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            cOUISwitch.setChecked(false);
            twc.d(context);
        }
    }

    public static final Unit ab(MutableState mutableState, Context context, PeriodSettingActivity periodSettingActivity, boolean z, boolean z2) {
        f2b.o("PeriodSettingActivity", "saveRemindSwitchStatus success:" + z2 + ", stateValue:" + mutableState.getValue());
        if (!z2) {
            Toast.makeText(context, w0h.j(com.heytap.health.base.R$string.lib_base_webview_network_not_connected), 0).show();
            mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
            return Unit.INSTANCE;
        }
        periodSettingActivity.trackUtil.g(z);
        if (z) {
            r0c.r0(true);
            periodSettingActivity.pb().T();
        } else {
            r0c.r0(false);
            periodSettingActivity.pb().x3();
            new wyl().c();
        }
        return Unit.INSTANCE;
    }

    public static final Unit bb(MutableState mutableState, PeriodSettingActivity periodSettingActivity, COUISwitch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("PeriodSettingActivity", "RemindAndroidSwitch switch update");
        it.setChecked(((Boolean) mutableState.getValue()).booleanValue() && twc.a(periodSettingActivity));
        return Unit.INSTANCE;
    }

    public static final Unit cb(PeriodSettingActivity periodSettingActivity, int i, Composer composer, int i2) {
        periodSettingActivity.Wa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void db(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1643364736);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(this) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1643364736, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.RemindSwitch (PeriodSettingActivity.kt:364)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion, ColorKt.Color(w0h.e(R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(13));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, companion2.getTop(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 0.8f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(w0h.j(R$string.health_menstrual_period_period_remind), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(R$color.menstrual_90_E6000000)), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(w0h.j(R$string.menstrual_remind_period), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(R$color.menstrual_55_8C000000)), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, 48, 0, 65532);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierAlign = rowScopeInstance.align(companion, companion2.getCenterVertically());
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Wa(composerStartRestartGroup, i3 & 14);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.eb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eb(PeriodSettingActivity periodSettingActivity, int i, Composer composer, int i2) {
        periodSettingActivity.db(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final MenstrualAlarmService kb() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualAlarmService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualAlarmService");
        return (MenstrualAlarmService) objNavigation;
    }

    private final boolean lb() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastDialogClickTime < 500) {
            return false;
        }
        this.lastDialogClickTime = jElapsedRealtime;
        return true;
    }

    public static final CycleDeviceApi mb() {
        return new CycleDeviceApi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstrualAlarmService pb() {
        return (MenstrualAlarmService) this.alarmService.getValue();
    }

    private final CycleDeviceApi qb() {
        return (CycleDeviceApi) this.deviceApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstrualService rb() {
        return (MenstrualService) this.menstrualService.getValue();
    }

    public static final MenstrualService ub() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        return (MenstrualService) objNavigation;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit xb(final PeriodSettingActivity periodSettingActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1009788891, i, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.onCreate.<anonymous> (PeriodSettingActivity.kt:116)");
            }
            k9n.b(false, ComposableLambdaKt.rememberComposableLambda(-204301510, true, new Function2() { // from class: com.oplus.aiunit.vision.wce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.yb(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit yb(final PeriodSettingActivity periodSettingActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-204301510, i, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.onCreate.<anonymous>.<anonymous> (PeriodSettingActivity.kt:117)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = periodSettingActivity.getString(R$string.health_menstrual_period_menu_period_setting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(periodSettingActivity, string, composer, 0);
            eqc.e(periodSettingActivity, null, ComposableLambdaKt.rememberComposableLambda(958537368, true, new Function2() { // from class: com.oplus.aiunit.vision.xce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.zb(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit zb(PeriodSettingActivity periodSettingActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(958537368, i, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PeriodSettingActivity.kt:121)");
            }
            Modifier modifierC = dv0.c(Modifier.INSTANCE);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierC);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            periodSettingActivity.Pa(composer, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void Ab(int day) {
        if (lb()) {
            this.dialogHelper.g();
            this.dialogHelper.o(this, new CycleChooseDialog.DaysSelectData(CycleChooseDialog.CycleSettingStyle.CYCLE_SETTING, day, new Function1() { // from class: com.oplus.aiunit.vision.qce
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PeriodSettingActivity.Bb(this.i, ((Integer) obj).intValue());
                }
            }));
        }
    }

    public final void Cb(int day) {
        if (lb()) {
            this.dialogHelper.g();
            this.dialogHelper.o(this, new CycleChooseDialog.DaysSelectData(CycleChooseDialog.CycleSettingStyle.PERIOD_SETTING, day, new Function1() { // from class: com.oplus.aiunit.vision.rce
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PeriodSettingActivity.Db(this.i, ((Integer) obj).intValue());
                }
            }));
        }
    }

    public final void Eb() throws Resources.NotFoundException {
        AlertDialog alertDialogShow = new HealthAlertDialogBuilder(this).setTitle(w0h.j(R$string.health_menstrual_period_clear_period_data)).setMessage(w0h.j(R$string.health_menstrual_period_clear_period_data_message)).setNegativeButton(w0h.j(R$string.menstrual_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mce
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeriodSettingActivity.Fb(this.i, dialogInterface, i);
            }
        }).setNeutralButton(w0h.j(R$string.health_menstrual_period_clear_period_data_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.nce
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeriodSettingActivity.Gb(this.i, dialogInterface, i);
            }
        }).show();
        this.clearPeriodDataDialog = alertDialogShow;
        if (alertDialogShow != null) {
            alertDialogShow.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.oce
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    PeriodSettingActivity.Hb(this.i, dialogInterface);
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ma(Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-642055275);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-642055275, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.ClearPeriodDataButton (PeriodSettingActivity.kt:225)");
            }
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(52)), ColorKt.Color(w0h.e(R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12)));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.fce
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PeriodSettingActivity.Na(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ede.c(modifierM201backgroundbw27NRU, (Function0) objRememberedValue), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_clear_period_data, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(R$color.menstrual_F43738)), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.Oa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Pa(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(358719305);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(358719305, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodSettingActivity.ContentView (PeriodSettingActivity.kt:133)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(sb().A(), 0, composerStartRestartGroup, 48);
            int i3 = R$plurals.menstrual_days;
            final String strPluralStringResource = StringResources_androidKt.pluralStringResource(i3, Ua(stateObserveAsState), new Object[]{Integer.valueOf(Ua(stateObserveAsState))}, composerStartRestartGroup, 0);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(sb().y(), 0, composerStartRestartGroup, 48);
            final String strPluralStringResource2 = StringResources_androidKt.pluralStringResource(i3, Va(stateObserveAsState2), new Object[]{Integer.valueOf(Va(stateObserveAsState2))}, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f));
            long jColor = ColorKt.Color(w0h.e(R$color.menstrual_common_bg));
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(883804923, true, new Function2() { // from class: com.oplus.aiunit.vision.yce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.Qa(this.i, strPluralStringResource, strPluralStringResource2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            int i4 = i2;
            SurfaceKt.m1454SurfaceFjzlyU(null, roundedCornerShapeM823RoundedCornerShape0680j_4, jColor, 0L, null, 0.0f, composableLambdaRememberComposableLambda, composerStartRestartGroup, 1572864, 57);
            float f2 = 12;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
            int i5 = i4 & 14;
            db(composerStartRestartGroup, i5);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
            Ma(composerStartRestartGroup, i5);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(24)), composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodSettingActivity.Ta(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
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

    public final void nb() {
        Dialog dialog = this.clearPeriodDataDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.clearPeriodDataDialog = null;
    }

    public final Object ob(long j, Continuation<? super Unit> continuation) {
        Object objDelay;
        long jElapsedRealtime = 1000 - (SystemClock.elapsedRealtime() - j);
        return (jElapsedRealtime <= 0 || (objDelay = DelayKt.delay(jElapsedRealtime, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objDelay;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        f2b.o("PeriodSettingActivity", "onBackPressed");
        sb().u();
        super.onBackPressed();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1009788891, true, new Function2() { // from class: com.oplus.aiunit.vision.ece
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PeriodSettingActivity.xb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        sb().D();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        nb();
        closeDialogLoading();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        f2b.o("PeriodSettingActivity", "on click home");
        sb().u();
        finish();
        return true;
    }

    public final PeriodSettingViewModel sb() {
        return (PeriodSettingViewModel) this.viewModel.getValue();
    }

    public final void tb() {
        bt btVarJ = bt.j();
        btVarJ.h("MenstrualDetailActivity");
        btVarJ.h("MenstrualDetailActivityV2");
        u1.c().a("/app/MainActivity").withFlags(603979776).navigation(this);
        finish();
    }

    public final void vb() throws Resources.NotFoundException {
        Dialog dialog = this.clearPeriodDataDialog;
        if (dialog == null || !dialog.isShowing()) {
            f2b.o("PeriodSettingActivity", "onClearPeriodDataClick");
            Eb();
        }
    }

    public final void wb() {
        f2b.o("PeriodSettingActivity", "onConfirmClearPeriodData");
        this.trackUtil.b();
        if (!wrc.e()) {
            iin.e(w0h.j(R$string.health_menstrual_period_check_network));
        } else {
            if (qb().R()) {
                iin.e(w0h.j(R$string.health_menstrual_period_device_disconnect_retry));
                return;
            }
            showDialogLoading("");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.b("ClearPeriod"), null, new PeriodSettingActivity$onConfirmClearPeriodData$1(this, SystemClock.elapsedRealtime(), null), 2, null);
        }
    }
}

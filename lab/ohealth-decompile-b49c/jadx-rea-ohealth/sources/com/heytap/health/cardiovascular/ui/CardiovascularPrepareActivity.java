package com.heytap.health.cardiovascular.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity;
import com.heytap.health.cardiovascular.ui.JoinProjectDialog;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularPrepareViewModel;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/CardiovascularPrepareActivity")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J[\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000fH\u0007¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u000fH\u0007¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u0004R\u001a\u0010)\u001a\u00020$8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010(R\"\u0010;\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010\u001b\"\u0004\b@\u0010=R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006W²\u0006\f\u0010Q\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010R\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010S\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010T\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010U\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010V\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/CardiovascularPrepareActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/health/cardiovascular/ui/JoinProjectDialog$a;", "<init>", "()V", "", "step", "titleId", "contentId", "buttonStrId", "", XmlReader.VALUE_ENABLE, "isPrepare", "downloadState", "Lkotlin/Function0;", "", "clickBlock", "cb", "(IIIIZZLjava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "wb", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vb", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "allowViewSizeControl", "()Z", Constants.JS_ACTION_ON_RESUME, "Ha", "(Landroidx/compose/runtime/Composer;I)V", "fb", "Ta", "La", "h9", "Z1", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "pb", "()Ljava/lang/String;", "TAG", "Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularPrepareViewModel;", "j", "Lkotlin/Lazy;", "qb", "()Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularPrepareViewModel;", "viewModel", "Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "k", "Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "nb", "()Lcom/heytap/health/device_settings/setting/IDeviceSettingService;", "deviceSettingService", CmcdData.STREAM_TYPE_LIVE, "mb", "curDeviceMac", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "isShowSnoring", "setShowSnoring", "(Z)V", "n", "isSnoringEnable", "setSnoringEnable", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "o", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "getJoinProjectDialog", "()Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "setJoinProjectDialog", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "joinProjectDialog", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "ob", "()Landroidx/compose/runtime/MutableState;", "setDisablePwv", "(Landroidx/compose/runtime/MutableState;)V", "disablePwv", "allState", "userInfoState", "needActiveEcg", "ecgState", "joinProjectState", "snoringEnable", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularPrepareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularPrepareActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularPrepareActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 14 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 15 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,682:1\n70#2,11:683\n1#3:694\n1225#4,6:695\n1225#4,6:737\n1225#4,6:743\n1225#4,6:862\n1225#4,6:868\n1225#4,6:874\n1225#4,6:880\n1225#4,6:922\n1225#4,6:928\n1225#4,6:934\n1225#4,6:1099\n1225#4,3:1167\n1228#4,3:1173\n1225#4,6:1335\n1225#4,6:1344\n1225#4,6:1350\n1225#4,6:1364\n73#5,7:701\n80#5:736\n74#5,6:785\n80#5:819\n84#5:824\n84#5:834\n74#5,6:887\n80#5:921\n84#5:944\n74#5,6:946\n80#5:980\n74#5,6:1061\n80#5:1095\n84#5:1151\n84#5:1161\n73#5,7:1177\n80#5:1212\n74#5,6:1294\n80#5:1328\n84#5:1334\n84#5:1414\n78#6,11:708\n78#6,11:755\n78#6,11:791\n91#6:823\n91#6:828\n91#6:833\n78#6,11:893\n91#6:943\n78#6,11:952\n78#6,11:988\n91#6:1021\n78#6,11:1030\n78#6,11:1067\n78#6,11:1112\n91#6:1145\n91#6:1150\n91#6:1155\n91#6:1160\n78#6,11:1184\n78#6,11:1219\n91#6:1252\n78#6,11:1264\n78#6,11:1300\n91#6:1333\n91#6:1359\n78#6,11:1376\n91#6:1408\n91#6:1413\n456#7,8:719\n464#7,3:733\n456#7,8:766\n464#7,3:780\n456#7,8:802\n464#7,3:816\n467#7,3:820\n467#7,3:825\n467#7,3:830\n456#7,8:904\n464#7,3:918\n467#7,3:940\n456#7,8:963\n464#7,3:977\n456#7,8:999\n464#7,3:1013\n467#7,3:1018\n456#7,8:1041\n464#7,3:1055\n456#7,8:1078\n464#7,3:1092\n456#7,8:1123\n464#7,3:1137\n467#7,3:1142\n467#7,3:1147\n467#7,3:1152\n467#7,3:1157\n456#7,8:1195\n464#7,3:1209\n456#7,8:1230\n464#7,3:1244\n467#7,3:1249\n456#7,8:1275\n464#7,3:1289\n456#7,8:1311\n464#7,3:1325\n467#7,3:1330\n467#7,3:1356\n456#7,8:1387\n464#7,3:1401\n467#7,3:1405\n467#7,3:1410\n3737#8,6:727\n3737#8,6:774\n3737#8,6:810\n3737#8,6:912\n3737#8,6:971\n3737#8,6:1007\n3737#8,6:1049\n3737#8,6:1086\n3737#8,6:1131\n3737#8,6:1203\n3737#8,6:1238\n3737#8,6:1283\n3737#8,6:1319\n3737#8,6:1395\n68#9,6:749\n74#9:783\n78#9:829\n68#9,6:1106\n74#9:1140\n78#9:1146\n69#9,5:1214\n74#9:1247\n78#9:1253\n69#9,5:1371\n74#9:1404\n78#9:1409\n154#10:784\n154#10:861\n154#10:886\n154#10:945\n154#10:1017\n154#10:1023\n154#10:1059\n154#10:1060\n154#10:1096\n154#10:1097\n154#10:1098\n154#10:1105\n154#10:1141\n154#10:1213\n154#10:1248\n154#10:1254\n154#10:1255\n154#10:1256\n154#10:1257\n154#10:1293\n154#10:1329\n154#10:1341\n154#10:1342\n154#10:1343\n154#10:1361\n154#10:1362\n154#10:1363\n154#10:1370\n1099#11:835\n928#11,6:836\n928#11,6:842\n928#11,6:848\n1099#11:854\n928#11,6:855\n86#12,7:981\n93#12:1016\n97#12:1022\n87#12,6:1024\n93#12:1058\n97#12:1156\n87#12,6:1258\n93#12:1292\n97#12:1360\n481#13:1162\n480#13,4:1163\n484#13,2:1170\n488#13:1176\n480#14:1172\n351#15,11:1415\n81#16:1426\n81#16:1427\n107#16,2:1428\n81#16:1430\n107#16,2:1431\n81#16:1433\n107#16,2:1434\n81#16:1436\n107#16,2:1437\n81#16:1439\n107#16,2:1440\n*S KotlinDebug\n*F\n+ 1 CardiovascularPrepareActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularPrepareActivity\n*L\n93#1:683,11\n166#1:695,6\n176#1:737,6\n195#1:743,6\n282#1:862,6\n283#1:868,6\n284#1:874,6\n286#1:880,6\n303#1:922,6\n320#1:928,6\n341#1:934,6\n429#1:1099,6\n467#1:1167,3\n467#1:1173,3\n534#1:1335,6\n540#1:1344,6\n585#1:1350,6\n598#1:1364,6\n170#1:701,7\n170#1:736\n209#1:785,6\n209#1:819\n209#1:824\n170#1:834\n288#1:887,6\n288#1:921\n288#1:944\n370#1:946,6\n370#1:980\n398#1:1061,6\n398#1:1095\n398#1:1151\n370#1:1161\n469#1:1177,7\n469#1:1212\n515#1:1294,6\n515#1:1328\n515#1:1334\n469#1:1414\n170#1:708,11\n208#1:755,11\n209#1:791,11\n209#1:823\n208#1:828\n170#1:833\n288#1:893,11\n288#1:943\n370#1:952,11\n376#1:988,11\n376#1:1021\n388#1:1030,11\n398#1:1067,11\n422#1:1112,11\n422#1:1145\n398#1:1150\n388#1:1155\n370#1:1160\n469#1:1184,11\n471#1:1219,11\n471#1:1252\n506#1:1264,11\n515#1:1300,11\n515#1:1333\n506#1:1359\n593#1:1376,11\n593#1:1408\n469#1:1413\n170#1:719,8\n170#1:733,3\n208#1:766,8\n208#1:780,3\n209#1:802,8\n209#1:816,3\n209#1:820,3\n208#1:825,3\n170#1:830,3\n288#1:904,8\n288#1:918,3\n288#1:940,3\n370#1:963,8\n370#1:977,3\n376#1:999,8\n376#1:1013,3\n376#1:1018,3\n388#1:1041,8\n388#1:1055,3\n398#1:1078,8\n398#1:1092,3\n422#1:1123,8\n422#1:1137,3\n422#1:1142,3\n398#1:1147,3\n388#1:1152,3\n370#1:1157,3\n469#1:1195,8\n469#1:1209,3\n471#1:1230,8\n471#1:1244,3\n471#1:1249,3\n506#1:1275,8\n506#1:1289,3\n515#1:1311,8\n515#1:1325,3\n515#1:1330,3\n506#1:1356,3\n593#1:1387,8\n593#1:1401,3\n593#1:1405,3\n469#1:1410,3\n170#1:727,6\n208#1:774,6\n209#1:810,6\n288#1:912,6\n370#1:971,6\n376#1:1007,6\n388#1:1049,6\n398#1:1086,6\n422#1:1131,6\n469#1:1203,6\n471#1:1238,6\n506#1:1283,6\n515#1:1319,6\n593#1:1395,6\n208#1:749,6\n208#1:783\n208#1:829\n422#1:1106,6\n422#1:1140\n422#1:1146\n471#1:1214,5\n471#1:1247\n471#1:1253\n593#1:1371,5\n593#1:1404\n593#1:1409\n214#1:784\n271#1:861\n288#1:886\n373#1:945\n384#1:1017\n389#1:1023\n396#1:1059\n398#1:1060\n418#1:1096\n424#1:1097\n425#1:1098\n432#1:1105\n451#1:1141\n473#1:1213\n480#1:1248\n499#1:1254\n508#1:1255\n511#1:1256\n512#1:1257\n518#1:1293\n530#1:1329\n537#1:1341\n538#1:1342\n539#1:1343\n595#1:1361\n596#1:1362\n597#1:1363\n605#1:1370\n245#1:835\n247#1:836,6\n249#1:842,6\n251#1:848,6\n255#1:854\n256#1:855,6\n376#1:981,7\n376#1:1016\n376#1:1022\n388#1:1024,6\n388#1:1058\n388#1:1156\n506#1:1258,6\n506#1:1292\n506#1:1360\n467#1:1162\n467#1:1163,4\n467#1:1170,2\n467#1:1176\n467#1:1172\n622#1:1415,11\n176#1:1426\n282#1:1427\n282#1:1428,2\n283#1:1430\n283#1:1431,2\n284#1:1433\n284#1:1434,2\n286#1:1436\n286#1:1437,2\n534#1:1439\n534#1:1440,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CardiovascularPrepareActivity extends BaseActivity implements JoinProjectDialog.a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CardiovascularPrepareActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final IDeviceSettingService deviceSettingService;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDeviceMac;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isShowSnoring;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isSnoringEnable;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment joinProjectDialog;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public MutableState<Boolean> disablePwv;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            f2b.c(CardiovascularPrepareActivity.this.getTAG(), "dialog dismiss()");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ CancellableContinuation<Boolean> i;
        public final /* synthetic */ CardiovascularPrepareActivity j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CancellableContinuation<? super Boolean> cancellableContinuation, CardiovascularPrepareActivity cardiovascularPrepareActivity) {
            this.i = cancellableContinuation;
            this.j = cardiovascularPrepareActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialog, int i) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            if (this.i.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            }
            f2b.c(this.j.getTAG(), "dialog cancel()");
            dialog.dismiss();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements DialogInterface.OnClickListener {
        public final /* synthetic */ CancellableContinuation<Boolean> j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements ci3 {
            public final /* synthetic */ CancellableContinuation<Boolean> a;
            public final /* synthetic */ CardiovascularPrepareActivity b;
            public final /* synthetic */ DialogInterface c;

            /* JADX WARN: Multi-variable type inference failed */
            public a(CancellableContinuation<? super Boolean> cancellableContinuation, CardiovascularPrepareActivity cardiovascularPrepareActivity, DialogInterface dialogInterface) {
                this.a = cancellableContinuation;
                this.b = cardiovascularPrepareActivity;
                this.c = dialogInterface;
            }

            @Override // com.oplus.aiunit.vision.ci3
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onResult(Boolean bool) {
                if (this.a.isActive()) {
                    this.a.resumeWith(Result.m4889constructorimpl(bool));
                }
                f2b.c(this.b.getTAG(), "dialog enableOsa() result=" + bool);
                this.c.dismiss();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialog, int i) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            CardiovascularPrepareActivity.this.getDeviceSettingService().O(CardiovascularPrepareActivity.this.mb(), Boolean.TRUE, new a(this.j, CardiovascularPrepareActivity.this, dialog));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$onCreate$2", f = "CardiovascularPrepareActivity.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardiovascularPrepareActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableState<Boolean> mutableStateOb;
            MutableState<Boolean> mutableState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateOb = CardiovascularPrepareActivity.this.ob();
                if (gy2.b(CardiovascularPrepareActivity.this.mb()).t0()) {
                    ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
                    this.L$0 = mutableStateOb;
                    this.label = 1;
                    Object objR = companion.r(this);
                    if (objR == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objR;
                    mutableState = mutableStateOb;
                }
                z = false;
                mutableState = mutableStateOb;
                mutableState.setValue(Boxing.boxBoolean(z));
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                mutableStateOb = mutableState;
                z = false;
                mutableState = mutableStateOb;
            }
            mutableState.setValue(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CardiovascularPrepareActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CardiovascularPrepareViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$special$$inlined$viewModels$default$3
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
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        this.deviceSettingService = (IDeviceSettingService) objNavigation;
        this.curDeviceMac = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vy2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CardiovascularPrepareActivity.lb();
            }
        });
        this.disablePwv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    public static final boolean Ia(CardiovascularPrepareActivity cardiovascularPrepareActivity) {
        Boolean value = cardiovascularPrepareActivity.disablePwv.getValue();
        return Intrinsics.areEqual(value, Boolean.TRUE) ? cardiovascularPrepareActivity.qb().v().getValue().booleanValue() && (!cardiovascularPrepareActivity.qb().t().getValue().booleanValue() || cardiovascularPrepareActivity.qb().r().getValue().booleanValue()) : Intrinsics.areEqual(value, Boolean.FALSE) && cardiovascularPrepareActivity.qb().v().getValue().booleanValue() && (!cardiovascularPrepareActivity.qb().t().getValue().booleanValue() || cardiovascularPrepareActivity.qb().r().getValue().booleanValue()) && cardiovascularPrepareActivity.qb().s().getValue().booleanValue();
    }

    public static final boolean Ja(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    public static final Unit Ka(CardiovascularPrepareActivity cardiovascularPrepareActivity, int i, Composer composer, int i2) {
        cardiovascularPrepareActivity.Ha(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean Ma(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void Na(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final COUISwitch Oa(final MutableState mutableState, final CoroutineScope coroutineScope, final CardiovascularPrepareActivity cardiovascularPrepareActivity, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final COUISwitch cOUISwitch = new COUISwitch(it);
        cOUISwitch.setClickable(true);
        cOUISwitch.setChecked(Ma(mutableState));
        cOUISwitch.setLoadingStyle(true);
        cOUISwitch.setBarCheckedColor(Color.parseColor("#3D43EB"));
        cOUISwitch.setOnLoadingStateChangedListener(new COUISwitch.d() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1
            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void a() {
                CoroutineScope coroutineScope2 = coroutineScope;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1(cardiovascularPrepareActivity, cOUISwitch, mutableState, coroutineScope2, null), 3, null);
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void b() {
                f2b.o(cardiovascularPrepareActivity.getTAG(), "onStopLoading() " + CardiovascularPrepareActivity.Ma(mutableState) + ";");
            }
        });
        cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.cz2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CardiovascularPrepareActivity.Pa(this.i, compoundButton, z);
            }
        });
        return cOUISwitch;
    }

    public static final void Pa(CardiovascularPrepareActivity cardiovascularPrepareActivity, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        f2b.o(cardiovascularPrepareActivity.TAG, "onCheckChange() isChecked=" + z + ";");
        u03.a.B(4);
    }

    public static final Unit Qa(CardiovascularPrepareActivity cardiovascularPrepareActivity, MutableState mutableState, COUISwitch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setChecked(Ma(mutableState));
        it.H();
        f2b.o(cardiovascularPrepareActivity.TAG, "update() " + Ma(mutableState) + ";");
        return Unit.INSTANCE;
    }

    public static final Unit Ra(CardiovascularPrepareActivity cardiovascularPrepareActivity) {
        u03.a.D();
        CardiovascularUtil.a.m();
        iin.e(cardiovascularPrepareActivity.getString(R$string.health_cardiovascular_prepare_done_send_measure_toast));
        return Unit.INSTANCE;
    }

    public static final Unit Sa(CardiovascularPrepareActivity cardiovascularPrepareActivity, int i, Composer composer, int i2) {
        cardiovascularPrepareActivity.La(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean Ua(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final boolean Va(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final boolean Wa(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final boolean Xa(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final Unit Ya(CardiovascularPrepareActivity cardiovascularPrepareActivity) {
        u1.c().a("/settings/me/HeightWeightActivity").navigation(cardiovascularPrepareActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Za(CardiovascularPrepareActivity cardiovascularPrepareActivity) {
        u1.c().a("/operation/EcgActivationActivity").withBoolean("KEY_ECG_ACTIVE_ACTIVITY_NEED_BACK_TO_ECG", false).navigation(cardiovascularPrepareActivity);
        return Unit.INSTANCE;
    }

    public static final Unit ab(CardiovascularPrepareActivity cardiovascularPrepareActivity) {
        if (!cardiovascularPrepareActivity.qb().s().getValue().booleanValue()) {
            cardiovascularPrepareActivity.vb();
        }
        return Unit.INSTANCE;
    }

    public static final Unit bb(CardiovascularPrepareActivity cardiovascularPrepareActivity, int i, Composer composer, int i2) {
        cardiovascularPrepareActivity.Ta(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit db(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit eb(CardiovascularPrepareActivity cardiovascularPrepareActivity, int i, int i2, int i3, int i4, boolean z, boolean z2, Integer num, Function0 function0, int i5, int i6, Composer composer, int i7) {
        cardiovascularPrepareActivity.cb(i, i2, i3, i4, z, z2, num, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    public static final Unit gb(CardiovascularPrepareActivity cardiovascularPrepareActivity, int i, Composer composer, int i2) {
        cardiovascularPrepareActivity.fb(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String lb() {
        return lo4.managerApi.getCurrActiveMac();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit rb(CardiovascularPrepareActivity cardiovascularPrepareActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-221731171, i, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.onCreate.<anonymous> (CardiovascularPrepareActivity.kt:112)");
            }
            cardiovascularPrepareActivity.Ha(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit sb(final CardiovascularPrepareActivity cardiovascularPrepareActivity, Integer num) {
        new COUIAlertDialogBuilder(cardiovascularPrepareActivity).setTitle(R$string.health_cardiovascular_prepare_age_no_allow_title).setMessage(R$string.health_cardiovascular_prepare_age_no_allow_content).setCancelable(false).setPositiveButton(com.heytap.health.health_base.R$string.health_base_got_it, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.kz2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CardiovascularPrepareActivity.tb(this.i, dialogInterface, i);
            }
        }).show();
        return Unit.INSTANCE;
    }

    public static final void tb(CardiovascularPrepareActivity cardiovascularPrepareActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        cardiovascularPrepareActivity.finish();
    }

    public static final void ub(CardiovascularPrepareActivity cardiovascularPrepareActivity, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cardiovascularPrepareActivity.isSnoringEnable = bool.booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ha(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1825240440);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1825240440, i2, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.Page (CardiovascularPrepareActivity.kt:164)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.disablePwv);
            }
            if (this.disablePwv.getValue() != null) {
                composerStartRestartGroup.startReplaceGroup(1452170464);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                String string = getString(R$string.health_cardiovascular_prepare);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int i3 = i2 & 14;
                mqc.d(this, string, composerStartRestartGroup, i3);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.iz2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(CardiovascularPrepareActivity.Ia(this.i));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                State state = (State) objRememberedValue2;
                Boolean boolValueOf = Boolean.valueOf(Ja(state));
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new CardiovascularPrepareActivity$Page$2$1$1(this, state, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, 0);
                f2b.o(this.TAG, "Page() allstate=" + Ja(state));
                Modifier modifierC = dv0.c(companion2);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierC);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(OverScrollModifierKt.g(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), false, null, 0.0f, 0.0f, null, null, 63, null), Dp.m4370constructorimpl(24), 0.0f, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                if (Ja(state)) {
                    composerStartRestartGroup.startReplaceGroup(810792686);
                    La(composerStartRestartGroup, i3);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(810872418);
                    fb(composerStartRestartGroup, i3);
                    Ta(composerStartRestartGroup, i3);
                    composerStartRestartGroup.endReplaceGroup();
                }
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
            } else {
                composerStartRestartGroup.startReplaceGroup(1444961290);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jz2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularPrepareActivity.Ka(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void La(@Nullable Composer composer, final int i) {
        int i2;
        Modifier.Companion companion;
        int i3;
        int i4;
        String str;
        String str2;
        Boolean bool;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1970039589);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(this) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1970039589, i2, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.PrepareDonePage (CardiovascularPrepareActivity.kt:461)");
            }
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU() : androidx.compose.ui.graphics.Color.INSTANCE.m2085getBlack0d7_KjU();
            long jM2085getBlack0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? androidx.compose.ui.graphics.Color.INSTANCE.m2085getBlack0d7_KjU() : androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU();
            long jColor = ColorKt.Color(4282205163L);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion4);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE)), 0.0f, 1, null);
            Alignment center = companion3.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            long j = jM2085getBlack0d7_KjU;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_cardiovascular_watch, composerStartRestartGroup, 0), AbstractJsonLexerKt.NULL, SizeKt.m605sizeVpY3zN4(companion4, Dp.m4370constructorimpl(156), Dp.m4370constructorimpl(FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_done_title, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(24);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m4262getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744412, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            Composer composer3 = composerStartRestartGroup;
            f2b.o(this.TAG, "PrepareDonePage() showSnoring=" + this.isShowSnoring + ";");
            if (this.isShowSnoring) {
                composer3.startReplaceGroup(645704191);
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_done_snoring_tip, composer3, 0);
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(24), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                long sp2 = TextUnitKt.getSp(12);
                Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                i4 = 16;
                bool = null;
                TextKt.m1514Text4IGK_g(strStringResource2, modifierM558paddingqDBjuR0$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer3, 0, 0, 65532);
                Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20));
                Alignment.Vertical centerVertically = companion3.getCenterVertically();
                composer3.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composer3, 48);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(RowScopeInstance.INSTANCE, companion4, 1.0f, false, 2, null), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null);
                composer3.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer3, 0);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                String strStringResource3 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_done_snoring_title, composer3, 0);
                long sp3 = TextUnitKt.getSp(16);
                str = SysFontMode.SYS_OPPO_SANS_MEDIUM;
                Typeface typefaceCreate3 = Typeface.create(str, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                str2 = "create(...)";
                TextKt.m1514Text4IGK_g(strStringResource3, (Modifier) null, jM2096getWhite0d7_KjU, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                String strStringResource4 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_done_snoring_content, composer3, 0);
                long sp4 = TextUnitKt.getSp(12);
                Typeface typefaceCreate4 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate4, str2);
                TextKt.m1514Text4IGK_g(strStringResource4, PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(3), 0.0f, 0.0f, 13, null), androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3120, 0, 130992);
                composer3 = composer3;
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                Object objRememberedValue2 = composer3.rememberedValue();
                if (objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(this.isSnoringEnable), null, 2, null);
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState = (MutableState) objRememberedValue2;
                i3 = 22;
                companion = companion4;
                Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(22)), Dp.m4370constructorimpl(36)), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null);
                boolean zChangedInstance = composer3.changedInstance(coroutineScope) | composer3.changedInstance(this);
                Object objRememberedValue3 = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == companion2.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.lz2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CardiovascularPrepareActivity.Oa(mutableState, coroutineScope, this, (Context) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                Function1 function1 = (Function1) objRememberedValue3;
                boolean zChangedInstance2 = composer3.changedInstance(this);
                Object objRememberedValue4 = composer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == companion2.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.mz2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CardiovascularPrepareActivity.Qa(this.i, mutableState, (COUISwitch) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue4);
                }
                AndroidView_androidKt.AndroidView(function1, modifierM558paddingqDBjuR0$default3, (Function1) objRememberedValue4, composer3, 48, 0);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            } else {
                companion = companion4;
                i3 = 22;
                i4 = 16;
                str = SysFontMode.SYS_OPPO_SANS_MEDIUM;
                str2 = "create(...)";
                bool = null;
                composer3.startReplaceGroup(624787623);
            }
            composer3.endReplaceGroup();
            Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(40), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(44)), Dp.m4370constructorimpl(220));
            boolean zChangedInstance3 = composer3.changedInstance(this);
            Object objRememberedValue5 = composer3.rememberedValue();
            if (zChangedInstance3 || objRememberedValue5 == companion2.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.nz2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CardiovascularPrepareActivity.Ra(this.i);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM608width3ABfNKs, bool, (Function0) objRememberedValue5, 1, bool), jColor, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(i3)));
            Alignment center2 = companion3.getCenter();
            composer3.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer3, 6);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor5);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            String strStringResource5 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_done_send_measure_cmd, composer3, 0);
            long sp5 = TextUnitKt.getSp(i4);
            long jM2096getWhite0d7_KjU2 = androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU();
            Typeface typefaceCreate5 = Typeface.create(str, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate5, str2);
            composer2 = composer3;
            TextKt.m1514Text4IGK_g(strStringResource5, (Modifier) null, jM2096getWhite0d7_KjU2, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 130994);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wy2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularPrepareActivity.Sa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ta(@Nullable Composer composer, final int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(30015557);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(30015557, i2, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.PrepareItemList (CardiovascularPrepareActivity.kt:278)");
            }
            f2b.o(this.TAG, "PrepareItemList onRecompose() ");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = qb().v();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = qb().t();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = qb().r();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = qb().s();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            int i4 = i2;
            int i5 = R$string.health_cardiovascular_prepare_userinfo_title;
            int i6 = R$string.health_cardiovascular_prepare_userinfo_content;
            int i7 = Ua(mutableState) ? R$string.health_cardiovascular_prepare_userinfo_prepared : R$string.health_cardiovascular_prepare_userinfo_unprepare;
            boolean zUa = Ua(mutableState);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.yy2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CardiovascularPrepareActivity.Ya(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            int i8 = (i4 << 24) & 234881024;
            cb(1, i5, i6, i7, true, zUa, null, (Function0) objRememberedValue5, composerStartRestartGroup, i8 | 24582, 64);
            if (Va(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(-1530551973);
                int i9 = R$string.health_cardiovascular_prepare_ecg_title;
                int i10 = R$string.health_cardiovascular_prepare_step_1_content;
                int i11 = Wa(mutableState3) ? R$string.health_cardiovascular_prepare_ecg_on : R$string.health_cardiovascular_prepare_ecg_off;
                boolean zUa2 = Ua(mutableState);
                boolean zWa = Wa(mutableState3);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue6 == companion.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.zy2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CardiovascularPrepareActivity.Za(this.i);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                i3 = -1543164633;
                cb(2, i9, i10, i11, zUa2, zWa, null, (Function0) objRememberedValue6, composerStartRestartGroup, i8 | 6, 64);
            } else {
                i3 = -1543164633;
                composerStartRestartGroup.startReplaceGroup(-1543164633);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (Intrinsics.areEqual(this.disablePwv.getValue(), Boolean.FALSE)) {
                composerStartRestartGroup.startReplaceGroup(-1529545868);
                int i12 = Va(mutableState2) ? 3 : 2;
                int i13 = R$string.health_cardiovascular_prepare_join_project_title;
                int i14 = R$string.health_cardiovascular_prepare_step_3_content;
                int i15 = Xa(mutableState4) ? R$string.health_cardiovascular_prepare_join_project_on : R$string.health_cardiovascular_prepare_join_project_off;
                boolean zUa3 = Va(mutableState2) ? Ua(mutableState) && Wa(mutableState3) : Ua(mutableState);
                boolean zXa = Xa(mutableState4);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue7 == companion.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.az2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CardiovascularPrepareActivity.ab(this.i);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                cb(i12, i13, i14, i15, zUa3, zXa, null, (Function0) objRememberedValue7, composerStartRestartGroup, i8, 64);
            } else {
                composerStartRestartGroup.startReplaceGroup(i3);
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bz2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularPrepareActivity.bb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.cardiovascular.ui.JoinProjectDialog.a
    public void Z1() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.joinProjectDialog;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void cb(final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, Integer num, final Function0<Unit> function0, Composer composer, final int i5, final int i6) {
        int i7;
        Integer num2;
        long j;
        TextStyle textStyleM3884copyp1EtxEg$default;
        Composer composer2;
        final Integer num3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1449739583);
        if ((i5 & 6) == 0) {
            i7 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(i3) ? 256 : 128;
        }
        if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(i4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        }
        int i8 = i6 & 64;
        if (i8 != 0) {
            i7 |= 1572864;
            num2 = num;
        } else {
            num2 = num;
            if ((i5 & 1572864) == 0) {
                i7 |= composerStartRestartGroup.changed(num2) ? 1048576 : 524288;
            }
        }
        if ((i5 & 12582912) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(this) ? 67108864 : 33554432;
        }
        if ((i7 & 38347923) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            num3 = num2;
        } else {
            Integer num4 = i8 != 0 ? null : num2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1449739583, i7, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.StepItem (CardiovascularPrepareActivity.kt:356)");
            }
            f2b.o(this.TAG, "StepItem() step=" + i + "; enable=" + z + "; isPrepare=" + z2 + "; buttonStrId=" + i4);
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU() : androidx.compose.ui.graphics.Color.INSTANCE.m2085getBlack0d7_KjU();
            if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                androidx.compose.ui.graphics.Color.INSTANCE.m2085getBlack0d7_KjU();
            } else {
                androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU();
            }
            long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 4279900698L : 4293322470L);
            long jColor2 = ColorKt.Color(4282205163L);
            long sp = TextUnitKt.getSp(24);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextStyle textStyle = new TextStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
            Modifier.Companion companion = Modifier.INSTANCE;
            int i9 = i7;
            Modifier modifierHeight = IntrinsicKt.height(SizeKt.m588defaultMinSizeVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE), 1, null), IntrinsicSize.Min);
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierHeight);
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
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            String str = i + ".";
            if (z) {
                j = jM2096getWhite0d7_KjU;
                textStyleM3884copyp1EtxEg$default = textStyle;
            } else {
                j = jM2096getWhite0d7_KjU;
                textStyleM3884copyp1EtxEg$default = TextStyle.m3884copyp1EtxEg$default(textStyle, androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            TextKt.m1514Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM3884copyp1EtxEg$default, composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            float f = 4;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i9 >> 3) & 14), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, TextUnitKt.getSp(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), composerStartRestartGroup, 48, 0, 65532);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(5), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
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
            long j2 = j;
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(1)), z ? jColor2 : jColor, null, 2, null), composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(18), Dp.m4370constructorimpl(6), 0.0f, 0.0f, 12, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            String strStringResource = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, (i9 >> 6) & 14);
            long sp2 = TextUnitKt.getSp(14);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(j2, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            String string = getString(i4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            f2b.o(this.TAG, "StepItem() buttonStr=" + string + ";");
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(1597536012);
                long sp3 = TextUnitKt.getSp(14);
                Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(string, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(19), 0.0f, 0.0f, 13, null), jColor2, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3504, 0, 130992);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1598011552);
                Modifier modifierWidth = IntrinsicKt.width(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(17), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(26)), IntrinsicSize.Max);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion4 = Composer.INSTANCE;
                if (objRememberedValue == companion4.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                boolean z3 = (i9 & 29360128) == 8388608;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue2 == companion4.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.dz2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CardiovascularPrepareActivity.db(function0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(ClickableKt.m234clickableO2vRcR0$default(modifierWidth, mutableInteractionSource, null, z, null, null, (Function0) objRememberedValue2, 24, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(13))), jColor, null, 2, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(companion, num4 != null ? num4.intValue() / 100.0f : 1.0f), 0.0f, 1, null), z ? jColor2 : androidx.compose.ui.graphics.Color.INSTANCE.m2094getTransparent0d7_KjU(), null, 2, null), composerStartRestartGroup, 0);
                long sp4 = TextUnitKt.getSp(14);
                long jM2096getWhite0d7_KjU2 = androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU();
                Typeface typefaceCreate4 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(string, PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(3)), jM2096getWhite0d7_KjU2, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3504, 0, 130992);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
            num3 = num4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ez2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularPrepareActivity.eb(this.i, i, i2, i3, i4, z, z2, num3, function0, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void fb(@Nullable Composer composer, final int i) {
        int i2;
        String strStringResource;
        String strStringResource2;
        AnnotatedString annotatedString;
        Composer composer2;
        AnnotatedString.Builder builder;
        int iPushStyle;
        Composer composerStartRestartGroup = composer.startRestartGroup(1713627929);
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
                ComposerKt.traceEventStart(1713627929, i2, -1, "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity.TitleHintText (CardiovascularPrepareActivity.kt:228)");
            }
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? androidx.compose.ui.graphics.Color.INSTANCE.m2096getWhite0d7_KjU() : androidx.compose.ui.graphics.Color.INSTANCE.m2085getBlack0d7_KjU();
            if (qb().t().getValue().booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(708595005);
                strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_step_title, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_step_title_point, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(708803449);
                strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_step_title_2, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_step_title_point_2, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = strStringResource;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) strStringResource2, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{strStringResource2}, false, 0, 6, (Object) null);
                AnnotatedString.Builder builder2 = new AnnotatedString.Builder(0, 1, null);
                String str2 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
                if (str2 != null) {
                    builder = builder2;
                    iPushStyle = builder.pushStyle(new SpanStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                    try {
                        builder.append(str2);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                    }
                } else {
                    builder = builder2;
                }
                iPushStyle = builder.pushStyle(new SpanStyle(ColorKt.Color(4282205163L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    builder.append(strStringResource2);
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                    if (str3 != null) {
                        iPushStyle = builder.pushStyle(new SpanStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                        try {
                            builder.append(str3);
                        } finally {
                        }
                    }
                    annotatedString = builder.toAnnotatedString();
                } finally {
                }
            } else {
                AnnotatedString.Builder builder3 = new AnnotatedString.Builder(0, 1, null);
                int iPushStyle2 = builder3.pushStyle(new SpanStyle(androidx.compose.ui.graphics.Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    builder3.append(str);
                    Unit unit3 = Unit.INSTANCE;
                    builder3.pop(iPushStyle2);
                    annotatedString = builder3.toAnnotatedString();
                } catch (Throwable th) {
                    builder3.pop(iPushStyle2);
                    throw th;
                }
            }
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1515TextIbK3jfQ(annotatedString, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(26), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new TextStyle(0L, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), composer2, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xy2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularPrepareActivity.gb(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.cardiovascular.ui.JoinProjectDialog.a
    public void h9() {
        ResearchProjectUtils.Companion.E(ResearchProjectUtils.INSTANCE, DBAssessmentRecord.PWV, 1, 0L, 4, null);
        qb().s().setValue(Boolean.TRUE);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.joinProjectDialog;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @NotNull
    public final String mb() {
        return (String) this.curDeviceMac.getValue();
    }

    @NotNull
    /* renamed from: nb, reason: from getter */
    public final IDeviceSettingService getDeviceSettingService() {
        return this.deviceSettingService;
    }

    @NotNull
    public final MutableState<Boolean> ob() {
        return this.disablePwv;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-221731171, true, new Function2() { // from class: com.oplus.aiunit.vision.fz2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CardiovascularPrepareActivity.rb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(null), 3, null);
        qb().u().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.gz2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardiovascularPrepareActivity.sb(this.i, (Integer) obj);
            }
        }));
        ey2 ey2VarB = gy2.b(mb());
        boolean z = ey2VarB.M0() && !ey2VarB.r4();
        this.isShowSnoring = z;
        if (z) {
            this.deviceSettingService.f3(mb(), new ci3() { // from class: com.oplus.aiunit.vision.hz2
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    CardiovascularPrepareActivity.ub(this.a, (Boolean) obj);
                }
            });
        }
        u03.a.X();
        Iterator<Activity> it = bt.j().m().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Activity next = it.next();
            if (!Intrinsics.areEqual(next, this) && Intrinsics.areEqual(next.getClass(), CardiovascularPrepareActivity.class)) {
                f2b.n("removeExtraPrepareActivity activity:" + next);
                it.remove();
                next.finish();
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.o(this.TAG, "onResume()");
        qb().x();
    }

    @NotNull
    /* renamed from: pb, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final CardiovascularPrepareViewModel qb() {
        return (CardiovascularPrepareViewModel) this.viewModel.getValue();
    }

    public final void vb() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        this.joinProjectDialog = cOUIBottomSheetDialogFragment;
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new JoinProjectDialog());
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.joinProjectDialog;
        if (cOUIBottomSheetDialogFragment2 != null) {
            cOUIBottomSheetDialogFragment2.setDraggable(false);
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.joinProjectDialog;
        if (cOUIBottomSheetDialogFragment3 != null) {
            cOUIBottomSheetDialogFragment3.show(getSupportFragmentManager(), "joinProjectDialog");
        }
    }

    public final Object wb(Continuation<? super Boolean> continuation) throws Resources.NotFoundException {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this);
        builder.setTitle(R$string.health_cardiovascular_snoring_dialog_title);
        builder.setMessage(R$string.health_cardiovascular_snoring_dialog_content);
        builder.setNegativeButton(getString(com.heytap.health.health_base.R$string.health_base_cancel), new c(cancellableContinuationImpl, this));
        builder.setPositiveButton(getString(com.heytap.health.base.R$string.lib_base_open), new d(cancellableContinuationImpl));
        builder.setCancelable(false);
        builder.setOnDismissListener(new b());
        builder.show();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}

package com.heytap.health.watch.watchface.business.mine.sharecode;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.device_manager_base.ScreenType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeCardKt;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.ExtraInfo;
import com.oplus.aiunit.vision.ShareActionFlags;
import com.oplus.aiunit.vision.SharePreviewMetrics;
import com.oplus.aiunit.vision.aci;
import com.oplus.aiunit.vision.eai;
import com.oplus.aiunit.vision.gai;
import com.oplus.aiunit.vision.hai;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.rei;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.yci;
import com.oplus.aiunit.vision.zai;
import com.platform.account.webview.constant.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a{\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0018\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001f\u0010 \u001aO\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\"2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\"H\u0003¢\u0006\u0004\b#\u0010$\u001a7\u0010+\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\"2\b\b\u0002\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a!\u00100\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\f2\u0006\u0010/\u001a\u00020.H\u0003¢\u0006\u0004\b0\u00101\"\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104\"\u0014\u00109\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104\"\u0014\u0010;\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104¨\u0006?²\u0006\u000e\u0010<\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010=\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/aci$b;", "item", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "", "onCopyClick", "onPauseClick", "onResumeClick", "onGoShareClick", "onReshareClick", "u", "(Lcom/oplus/aiunit/vision/aci$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "startAt", "Q", "(JLandroidx/compose/runtime/Composer;I)V", "", "deviceModel", "Lcom/oplus/aiunit/vision/sei;", "Z", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/sei;", Constants.KEY_WEB_URL, "", "blurred", "H", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "B", "(Lcom/oplus/aiunit/vision/aci$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "L", "(Lcom/oplus/aiunit/vision/aci$b;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/t9i;", "Y", "(Lcom/oplus/aiunit/vision/aci$b;Landroidx/compose/runtime/Composer;I)Lcom/oplus/aiunit/vision/t9i;", DBWristTemperatureStat.ACTIONS, "Lkotlin/Function0;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/t9i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "text", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeButtonStyle;", "style", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "U", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeButtonStyle;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "time", "", "resId", "X", "(Ljava/lang/Long;ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "SHARE_PREVIEW_HEIGHT", "b", "SHARE_PREVIEW_ROUND_SIZE", "c", "SHARE_PREVIEW_SQUARE_WIDTH", "d", "SHARE_PREVIEW_SQUARE_CORNER_FALLBACK", "now", "needsTwoLines", "descThreeLines", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeCard.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeCardKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,596:1\n1#2:597\n154#3:598\n154#3:599\n154#3:600\n154#3:649\n154#3:650\n154#3:651\n154#3:684\n154#3:733\n154#3:734\n154#3:905\n154#3:941\n154#3:976\n154#3:1012\n154#3:1023\n154#3:1062\n154#3:1063\n154#3:1064\n154#3:1065\n1225#4,6:601\n1225#4,6:608\n1225#4,6:660\n1225#4,6:666\n1225#4,6:672\n1225#4,6:678\n1225#4,6:721\n1225#4,6:727\n1225#4,6:735\n1225#4,6:746\n1225#4,6:752\n1225#4,6:758\n1225#4,6:800\n1225#4,6:845\n1225#4,6:851\n1225#4,6:857\n1225#4,6:863\n1225#4,6:869\n1225#4,6:875\n1225#4,6:881\n1225#4,6:887\n1225#4,6:893\n1225#4,6:899\n1225#4,6:1024\n1225#4,6:1030\n1225#4,6:1036\n1225#4,6:1042\n77#5:607\n77#5:659\n74#6,6:614\n80#6:648\n84#6:656\n74#6,6:906\n80#6:940\n74#6,6:977\n80#6:1011\n84#6:1017\n84#6:1052\n78#7,11:620\n91#7:655\n78#7,11:692\n91#7:744\n78#7,11:766\n91#7:798\n78#7,11:811\n91#7:843\n78#7,11:912\n78#7,11:947\n78#7,11:983\n91#7:1016\n91#7:1021\n91#7:1051\n456#8,8:631\n464#8,3:645\n467#8,3:652\n456#8,8:703\n464#8,3:717\n467#8,3:741\n456#8,8:777\n464#8,3:791\n467#8,3:795\n456#8,8:822\n464#8,3:836\n467#8,3:840\n456#8,8:923\n464#8,3:937\n456#8,8:958\n464#8,3:972\n456#8,8:994\n464#8,3:1008\n467#8,3:1013\n467#8,3:1018\n467#8,3:1048\n3737#9,6:639\n3737#9,6:711\n3737#9,6:785\n3737#9,6:830\n3737#9,6:931\n3737#9,6:966\n3737#9,6:1002\n75#10:657\n88#10:658\n86#11,7:685\n93#11:720\n97#11:745\n91#11,2:764\n93#11:794\n97#11:799\n88#11,5:942\n93#11:975\n97#11:1022\n69#12,5:806\n74#12:839\n78#12:844\n81#13:1053\n107#13,2:1054\n81#13:1056\n107#13,2:1057\n81#13:1059\n107#13,2:1060\n*S KotlinDebug\n*F\n+ 1 ShareCodeCard.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeCardKt\n*L\n90#1:598\n92#1:599\n93#1:600\n161#1:649\n166#1:650\n167#1:651\n301#1:684\n334#1:733\n339#1:734\n98#1:905\n102#1:941\n109#1:976\n111#1:1012\n121#1:1023\n212#1:1062\n213#1:1063\n214#1:1064\n215#1:1065\n141#1:601,6\n145#1:608,6\n254#1:660,6\n255#1:666,6\n259#1:672,6\n271#1:678,6\n315#1:721,6\n323#1:727,6\n340#1:735,6\n391#1:746,6\n399#1:752,6\n422#1:758,6\n518#1:800,6\n571#1:845,6\n572#1:851,6\n573#1:857,6\n574#1:863,6\n575#1:869,6\n589#1:875,6\n590#1:881,6\n591#1:887,6\n592#1:893,6\n593#1:899,6\n124#1:1024,6\n125#1:1030,6\n126#1:1036,6\n127#1:1042,6\n144#1:607\n253#1:659\n154#1:614,6\n154#1:648\n154#1:656\n95#1:906,6\n95#1:940\n109#1:977,6\n109#1:1011\n109#1:1017\n95#1:1052\n154#1:620,11\n154#1:655\n313#1:692,11\n313#1:744\n443#1:766,11\n443#1:798\n511#1:811,11\n511#1:843\n95#1:912,11\n100#1:947,11\n109#1:983,11\n109#1:1016\n100#1:1021\n95#1:1051\n154#1:631,8\n154#1:645,3\n154#1:652,3\n313#1:703,8\n313#1:717,3\n313#1:741,3\n443#1:777,8\n443#1:791,3\n443#1:795,3\n511#1:822,8\n511#1:836,3\n511#1:840,3\n95#1:923,8\n95#1:937,3\n100#1:958,8\n100#1:972,3\n109#1:994,8\n109#1:1008,3\n109#1:1013,3\n100#1:1018,3\n95#1:1048,3\n154#1:639,6\n313#1:711,6\n443#1:785,6\n511#1:830,6\n95#1:931,6\n100#1:966,6\n109#1:1002,6\n188#1:657\n199#1:658\n313#1:685,7\n313#1:720\n313#1:745\n443#1:764,2\n443#1:794\n443#1:799\n100#1:942,5\n100#1:975\n100#1:1022\n511#1:806,5\n511#1:839\n511#1:844\n141#1:1053\n141#1:1054,2\n315#1:1056\n315#1:1057,2\n391#1:1059\n391#1:1060,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ShareCodeCardKt {
    public static final float a;
    public static final float b;
    public static final float c = Dp.m4370constructorimpl(96);
    public static final float d = Dp.m4370constructorimpl(20);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ScreenType.values().length];
            try {
                iArr[ScreenType.SCREEN_TYPE_ROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenType.SCREEN_TYPE_SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ShareCodeStatus.values().length];
            try {
                iArr2[ShareCodeStatus.SHARING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ShareCodeStatus.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ShareCodeStatus.EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ShareCodeStatus.OFFLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ShareCodeStatus.PENDING_REVIEW.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ShareCodeStatus.AUDIT_REJECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ShareCodeStatus.UPLOAD_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ShareCodeStatus.CREATE_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ShareCodeButtonStyle.values().length];
            try {
                iArr3[ShareCodeButtonStyle.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ShareCodeButtonStyle.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    static {
        float f = 110;
        a = Dp.m4370constructorimpl(f);
        b = Dp.m4370constructorimpl(f);
    }

    public static final Unit A(aci.ShareCard shareCard, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, Composer composer, int i2) {
        u(shareCard, function1, function12, function13, function14, function15, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0313  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(final aci.ShareCard shareCard, final Function1<? super ShareCodeDto, Unit> function1, Composer composer, final int i) {
        int i2;
        ?? r8;
        String shareCode;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(558244274);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(shareCard) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558244274, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeTitle (ShareCodeCard.kt:293)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R$string.watch_face_share_code, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(2332033023L);
            long sp = TextUnitKt.getSp(14);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColor, sp, (FontStyle) null, companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
            switch (a.$EnumSwitchMapping$1[shareCard.getStatus().ordinal()]) {
                case 1:
                    r8 = 0;
                    r8 = 0;
                    composerStartRestartGroup.startReplaceGroup(-398150789);
                    composerStartRestartGroup.endReplaceGroup();
                    shareCode = shareCard.getData().getShareCode();
                    if (shareCode == null) {
                        shareCode = "";
                        break;
                    }
                    break;
                case 2:
                    r8 = 0;
                    composerStartRestartGroup.startReplaceGroup(-398149325);
                    shareCode = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_paused, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 3:
                    r8 = 0;
                    composerStartRestartGroup.startReplaceGroup(-398146092);
                    shareCode = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_expired, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 4:
                    r8 = 0;
                    composerStartRestartGroup.startReplaceGroup(-398142828);
                    shareCode = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_offline, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 5:
                    r8 = 0;
                    composerStartRestartGroup.startReplaceGroup(542584365);
                    shareCode = shareCard.getData().getShareCode();
                    if (shareCode == null || StringsKt.isBlank(shareCode)) {
                        shareCode = null;
                    }
                    if (shareCode == null) {
                        composerStartRestartGroup.startReplaceGroup(-398137322);
                        shareCode = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_preparing, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-398139275);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 6:
                case 7:
                case 8:
                    composerStartRestartGroup.startReplaceGroup(-398131271);
                    r8 = 0;
                    shareCode = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_share_failed, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                default:
                    composerStartRestartGroup.startReplaceGroup(-398152469);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r8);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf((int) r8));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean zChanged = composerStartRestartGroup.changed(shareCode);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            long jColor2 = ColorKt.Color(3858759679L);
            long sp2 = C(mutableState) ? TextUnitKt.getSp(16) : TextUnitKt.getSp(24);
            FontWeight semiBold = companion.getSemiBold();
            int i4 = C(mutableState) ? 2 : 1;
            int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
            Modifier modifierWeight = rowScopeInstance.weight(companion2, 1.0f, r8);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                Object obj = objRememberedValue2;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.mai
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ShareCodeCardKt.E(mutableState, (TextLayoutResult) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    obj = function12;
                }
                TextKt.m1514Text4IGK_g(shareCode, modifierWeight, jColor2, sp2, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, i4, 0, (Function1<? super TextLayoutResult, Unit>) obj, (TextStyle) null, composerStartRestartGroup, 196992, 48, 88016);
                Composer composer3 = composerStartRestartGroup;
                if ((shareCard.getStatus() == ShareCodeStatus.SHARING || shareCard.getStatus() == ShareCodeStatus.PENDING_REVIEW) && zai.a(shareCard.getData().getShareCode())) {
                    composer3.startReplaceGroup(997209465);
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(4)), composer3, 6);
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.watch_face_icon_share_code_copy, composer3, 0);
                    Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(20));
                    boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
                    Object objRememberedValue3 = composer3.rememberedValue();
                    if (!z) {
                        Object obj2 = objRememberedValue3;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.nai
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ShareCodeCardKt.F(function1, shareCard);
                                }
                            };
                            composer3.updateRememberedValue(function0);
                            obj2 = function0;
                        }
                        ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m236clickableXHw0xAI$default(modifierM603size3ABfNKs, false, null, null, (Function0) obj2, 7, null), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer3, 24624, 104);
                    }
                } else {
                    composer3.startReplaceGroup(984319820);
                }
                composer3.endReplaceGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer2 = composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    composer2 = composer3;
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ShareCodeCardKt.G(shareCard, function1, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final boolean C(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void D(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit E(MutableState mutableState, TextLayoutResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!C(mutableState) && result.getHasVisualOverflow()) {
            D(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(Function1 function1, aci.ShareCard shareCard) {
        function1.invoke(shareCard.getData());
        return Unit.INSTANCE;
    }

    public static final Unit G(aci.ShareCard shareCard, Function1 function1, int i, Composer composer, int i2) {
        B(shareCard, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void H(final String str, final String str2, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1196155370);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1196155370, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareImage (ShareCodeCard.kt:251)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z2 = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = Z(str2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SharePreviewMetrics sharePreviewMetrics = (SharePreviewMetrics) objRememberedValue;
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                objRememberedValue2 = new rei(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final rei reiVar = (rei) objRememberedValue2;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.jai
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShareCodeCardKt.I(context, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            Modifier modifierClip = ClipKt.clip(SizeKt.m605sizeVpY3zN4(Modifier.INSTANCE, sharePreviewMetrics.getWidth(), sharePreviewMetrics.getHeight()), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(sharePreviewMetrics.getCornerRadius()));
            boolean zChangedInstance2 = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(context) | ((i2 & 14) == 4) | composerStartRestartGroup.changedInstance(reiVar);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.kai
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShareCodeCardKt.J(z, context, str, reiVar, (ImageView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            AndroidView_androidKt.AndroidView(function1, modifierClip, (Function1) objRememberedValue4, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.K(str, str2, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ImageView I(Context context, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return imageView;
    }

    public static final Unit J(boolean z, Context context, String str, rei reiVar, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (z) {
            hxg<Bitmap> hxgVarQ0 = com.bumptech.glide.a.t(context).e().Q0(str);
            int i = R$drawable.watch_face_share_code_list_empty_preview;
            hxgVarQ0.d0(i).j(i).f(ta6.d).a(xyg.w0(reiVar)).I0(imageView);
        } else {
            if8.e(context, str, R$drawable.watch_face_share_code_list_empty_preview, imageView);
        }
        return Unit.INSTANCE;
    }

    public static final Unit K(String str, String str2, boolean z, int i, Composer composer, int i2) {
        H(str, str2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void L(final aci.ShareCard shareCard, Composer composer, final int i) {
        int i2;
        int i3;
        String strX;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1248053626);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(shareCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1248053626, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareInfo (ShareCodeCard.kt:347)");
            }
            if (shareCard.getStatus() == ShareCodeStatus.OFFLINE || shareCard.getStatus() == ShareCodeStatus.PENDING_REVIEW || shareCard.getStatus() == ShareCodeStatus.AUDIT_REJECTED || shareCard.getStatus() == ShareCodeStatus.UPLOAD_FAILED || shareCard.getStatus() == ShareCodeStatus.CREATE_FAILED) {
                i3 = -779626904;
                composerStartRestartGroup.startReplaceGroup(-779626904);
            } else {
                composerStartRestartGroup.startReplaceGroup(-765899453);
                i3 = -779626904;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.watch_face_share_code_claimed_count, new Object[]{Integer.valueOf(shareCard.getData().getClaimedCount())}, composerStartRestartGroup, 0), (Modifier) null, Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            switch (a.$EnumSwitchMapping$1[shareCard.getStatus().ordinal()]) {
                case 1:
                    composerStartRestartGroup.startReplaceGroup(1083683762);
                    strX = X(shareCard.getData().getExpireTimeMillis(), R$string.watch_face_share_code_redeem_deadline, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 2:
                    composerStartRestartGroup.startReplaceGroup(1083688716);
                    strX = X(shareCard.getData().getUpdateTimemillis(), R$string.watch_face_share_code_stop_time, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 3:
                    composerStartRestartGroup.startReplaceGroup(1083693518);
                    strX = X(shareCard.getData().getExpireTimeMillis(), R$string.watch_face_share_code_expire_time, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 4:
                    composerStartRestartGroup.startReplaceGroup(1083698332);
                    strX = StringResources_androidKt.stringResource(R$string.watch_face_share_code_offline_reason, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 5:
                    composerStartRestartGroup.startReplaceGroup(1083702211);
                    strX = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_preparing_desc, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 6:
                    composerStartRestartGroup.startReplaceGroup(1083706310);
                    strX = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_share_failed_desc, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 7:
                    composerStartRestartGroup.startReplaceGroup(1083710471);
                    strX = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_upload_failed_desc, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 8:
                    composerStartRestartGroup.startReplaceGroup(1083714663);
                    strX = StringResources_androidKt.stringResource(R$string.watch_face_share_code_status_create_failed_desc, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                default:
                    composerStartRestartGroup.startReplaceGroup(1083682956);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (StringsKt.isBlank(strX)) {
                composerStartRestartGroup.startReplaceGroup(i3);
            } else {
                composerStartRestartGroup.startReplaceGroup(-764457581);
                boolean zChanged = composerStartRestartGroup.changed(strX);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    i4 = 2;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i4 = 2;
                }
                final MutableState mutableState = (MutableState) objRememberedValue;
                long jColor = ColorKt.Color(2332033023L);
                long sp = TextUnitKt.getSp(M(mutableState) ? 10 : 12);
                FontWeight w400 = FontWeight.INSTANCE.getW400();
                int i5 = M(mutableState) ? 5 : i4;
                int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.vai
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShareCodeCardKt.O(mutableState, (TextLayoutResult) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Composer composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strX, (Modifier) null, jColor, sp, (FontStyle) null, w400, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, i5, 0, (Function1<? super TextLayoutResult, Unit>) objRememberedValue2, (TextStyle) null, composer2, 196992, 48, 88018);
                composerStartRestartGroup = composer2;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.P(shareCard, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean M(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void N(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit O(MutableState mutableState, TextLayoutResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!M(mutableState) && result.getHasVisualOverflow()) {
            N(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(aci.ShareCard shareCard, int i, Composer composer, int i2) {
        L(shareCard, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Q(final long j, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-81100001);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81100001, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.SharePrepareProgress (ShareCodeCard.kt:139)");
            }
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Long lValueOf = Long.valueOf(j);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(lifecycleOwner) | composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new ShareCodeCardKt$SharePrepareProgress$1$1(lifecycleOwner, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(lValueOf, lifecycleOwner, (Function2) objRememberedValue2, composerStartRestartGroup, i3);
            int iB = yci.a.b(Long.valueOf(j), R(mutableState));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.watch_face_share_prepare_percent, new Object[]{Integer.valueOf(iB)}, composerStartRestartGroup, 0), (Modifier) null, ColorKt.Color(2332033023L), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 131026);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composer2, 6);
            Modifier modifierClip = ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(4)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2)));
            gai gaiVar = gai.a;
            ProgressIndicatorKt.m1404LinearProgressIndicator_5eSRE(iB / 100.0f, modifierClip, gaiVar.a(), gaiVar.c(), 0, composer2, 3456, 16);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.T(j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final long R(MutableState<Long> mutableState) {
        return mutableState.getValue().longValue();
    }

    public static final void S(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    public static final Unit T(long j, int i, Composer composer, int i2) {
        Q(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void U(final String str, final ShareCodeButtonStyle shareCodeButtonStyle, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        long jA;
        int i5;
        long jB;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2052673488);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(shareCodeButtonStyle.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2052673488, i3, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.SmallActionButton (ShareCodeCard.kt:501)");
                }
                int[] iArr = a.$EnumSwitchMapping$2;
                i4 = iArr[shareCodeButtonStyle.ordinal()];
                if (i4 != 1) {
                    jA = gai.a.a();
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jA = gai.a.c();
                }
                long j = jA;
                i5 = iArr[shareCodeButtonStyle.ordinal()];
                if (i5 != 1) {
                    jB = gai.a.b();
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jB = gai.a.d();
                }
                long j2 = jB;
                hai haiVar = hai.a;
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier4, haiVar.e()), haiVar.c()), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(haiVar.a())), j, null, 2, null);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierM202backgroundbw27NRU$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null), haiVar.d(), 0.0f, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifier5 = modifier4;
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer2, i3 & 14, 1575984, 54778);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShareCodeCardKt.V(str, shareCodeButtonStyle, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= ConfigPackage.FRAME_SIZE_4;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            int[] iArr2 = a.$EnumSwitchMapping$2;
            i4 = iArr2[shareCodeButtonStyle.ordinal()];
            if (i4 != 1) {
            }
            long j3 = jA;
            i5 = iArr2[shareCodeButtonStyle.ordinal()];
            if (i5 != 1) {
            }
            long j22 = jB;
            hai haiVar2 = hai.a;
            Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier4, haiVar2.e()), haiVar2.c()), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(haiVar2.a())), j3, null, 2, null);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            Modifier modifierM556paddingVpY3zN4$default2 = PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierM202backgroundbw27NRU$default2, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null), haiVar2.d(), 0.0f, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier modifier52 = modifier4;
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str, (Modifier) null, j22, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer2, i3 & 14, 1575984, 54778);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier52;
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit V(String str, ShareCodeButtonStyle shareCodeButtonStyle, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        U(str, shareCodeButtonStyle, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String X(Long l, int i, Composer composer, int i2) {
        composer.startReplaceGroup(758178936);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(758178936, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.formatTime (ShareCodeCard.kt:549)");
        }
        if (l == null || l.longValue() <= 0) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return "";
        }
        String strStringResource = StringResources_androidKt.stringResource(i, new Object[]{new Date(l.longValue() < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? l.longValue() * 1000 : l.longValue())}, composer, (i2 >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final ShareActionFlags Y(aci.ShareCard shareCard, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2123333934, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.rememberShareActions (ShareCodeCard.kt:418)");
        }
        ShareCodeDto data = shareCard.getData();
        ShareCodeStatus status = shareCard.getStatus();
        boolean zChanged = composer.changed(data) | composer.changed(status.ordinal());
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            eai eaiVar = eai.a;
            boolean zB = eaiVar.b(data, status);
            boolean zC = eaiVar.c(data, status);
            ShareActionFlags shareActionFlags = new ShareActionFlags(zB, eaiVar.d(data, status) && !zC, zC, eaiVar.a(data, status));
            composer.updateRememberedValue(shareActionFlags);
            objRememberedValue = shareActionFlags;
        }
        ShareActionFlags shareActionFlags2 = (ShareActionFlags) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shareActionFlags2;
    }

    public static final SharePreviewMetrics Z(String str) {
        ExtraInfo extraInfo;
        float f = b;
        SharePreviewMetrics sharePreviewMetrics = new SharePreviewMetrics(f, f, Dp.m4370constructorimpl(f / 2), null);
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0 && (extraInfo = (ExtraInfo) ur5.e(string).a(new Function1() { // from class: com.oplus.aiunit.vision.pai
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShareCodeCardKt.a0((DeviceModel) obj);
            }
        })) != null) {
            int i = a.$EnumSwitchMapping$0[extraInfo.getScreenType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return new SharePreviewMetrics(c, a, extraInfo.getHeightPixel() > 0 ? Dp.m4370constructorimpl(a * (extraInfo.getScreenRadius() / extraInfo.getHeightPixel())) : d, null);
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return sharePreviewMetrics;
    }

    public static final ExtraInfo a0(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.g7();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s(ShareActionFlags shareActionFlags, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, Composer composer, final int i) {
        final ShareActionFlags shareActionFlags2;
        int i2;
        Function0<Unit> function05;
        Function0<Unit> function06;
        Function0<Unit> function07;
        Composer composerStartRestartGroup = composer.startRestartGroup(1418217858);
        if ((i & 6) == 0) {
            shareActionFlags2 = shareActionFlags;
            i2 = (composerStartRestartGroup.changed(shareActionFlags2) ? 4 : 2) | i;
        } else {
            shareActionFlags2 = shareActionFlags;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            function05 = function02;
            i2 |= composerStartRestartGroup.changedInstance(function05) ? 256 : 128;
        } else {
            function05 = function02;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            function06 = function03;
            i2 |= composerStartRestartGroup.changedInstance(function06) ? 2048 : 1024;
        } else {
            function06 = function03;
        }
        if ((i & 24576) == 0) {
            function07 = function04;
            i2 |= composerStartRestartGroup.changedInstance(function07) ? 16384 : 8192;
        } else {
            function07 = function04;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1418217858, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareActions (ShareCodeCard.kt:441)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            float fB = hai.a.b();
            Alignment.Companion companion = Alignment.INSTANCE;
            Arrangement.Horizontal horizontalM464spacedByD5KLDUw = arrangement.m464spacedByD5KLDUw(fB, companion.getEnd());
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM464spacedByD5KLDUw, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (shareActionFlags2.getShowPause()) {
                composerStartRestartGroup.startReplaceGroup(1557806771);
                U(StringResources_androidKt.stringResource(R$string.watch_face_share_code_action_pause, composerStartRestartGroup, 0), ShareCodeButtonStyle.SECONDARY, function0, null, composerStartRestartGroup, ((i2 << 3) & 896) | 48, 8);
            } else {
                composerStartRestartGroup.startReplaceGroup(1540685316);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (shareActionFlags2.getShowResume()) {
                composerStartRestartGroup.startReplaceGroup(1558078641);
                U(StringResources_androidKt.stringResource(R$string.watch_face_share_code_action_resume, composerStartRestartGroup, 0), ShareCodeButtonStyle.SECONDARY, function05, null, composerStartRestartGroup, (i2 & 896) | 48, 8);
            } else {
                composerStartRestartGroup.startReplaceGroup(1540685316);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (shareActionFlags2.getShowReshare()) {
                composerStartRestartGroup.startReplaceGroup(1558353487);
                U(StringResources_androidKt.stringResource(R$string.watch_face_share_code_action_reshare, composerStartRestartGroup, 0), ShareCodeButtonStyle.SECONDARY, function07, null, composerStartRestartGroup, ((i2 >> 6) & 896) | 48, 8);
            } else {
                composerStartRestartGroup.startReplaceGroup(1540685316);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (shareActionFlags2.getShowGoShare()) {
                composerStartRestartGroup.startReplaceGroup(1558630224);
                U(StringResources_androidKt.stringResource(R$string.watch_face_share_code_action_go_share, composerStartRestartGroup, 0), ShareCodeButtonStyle.PRIMARY, function06, null, composerStartRestartGroup, ((i2 >> 3) & 896) | 48, 8);
            } else {
                composerStartRestartGroup.startReplaceGroup(1540685316);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.t(shareActionFlags2, function0, function02, function03, function04, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(ShareActionFlags shareActionFlags, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, Composer composer, int i2) {
        s(shareActionFlags, function0, function02, function03, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void u(@NotNull final aci.ShareCard item, @NotNull final Function1<? super ShareCodeDto, Unit> onCopyClick, @NotNull final Function1<? super ShareCodeDto, Unit> onPauseClick, @NotNull final Function1<? super ShareCodeDto, Unit> onResumeClick, @NotNull final Function1<? super ShareCodeDto, Unit> onGoShareClick, @NotNull final Function1<? super ShareCodeDto, Unit> onReshareClick, @Nullable Composer composer, final int i) {
        int i2;
        Long progressStartAt;
        Composer composer2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onCopyClick, "onCopyClick");
        Intrinsics.checkNotNullParameter(onPauseClick, "onPauseClick");
        Intrinsics.checkNotNullParameter(onResumeClick, "onResumeClick");
        Intrinsics.checkNotNullParameter(onGoShareClick, "onGoShareClick");
        Intrinsics.checkNotNullParameter(onReshareClick, "onReshareClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1768977462);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCopyClick) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPauseClick) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onResumeClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onGoShareClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onReshareClick) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1768977462, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeCard (ShareCodeCard.kt:77)");
            }
            final ShareCodeDto data = item.getData();
            final ShareActionFlags shareActionFlagsY = Y(item, composerStartRestartGroup, i2 & 14);
            final boolean z = item.getStatus() == ShareCodeStatus.PENDING_REVIEW;
            if (!z || (progressStartAt = item.getProgressStartAt()) == null || progressStartAt.longValue() <= 0) {
                progressStartAt = null;
            }
            final Long l = progressStartAt;
            composer2 = composerStartRestartGroup;
            CardKt.m1251CardFjzlyU(PaddingKt.m555paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(18), Dp.m4370constructorimpl(4)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(16)), ColorKt.Color(4279834905L), 0L, null, Dp.m4370constructorimpl(0), ComposableLambdaKt.rememberComposableLambda(-1418119865, true, new Function2() { // from class: com.oplus.aiunit.vision.iai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.v(shareActionFlagsY, onPauseClick, data, onResumeClick, onGoShareClick, onReshareClick, z, item, onCopyClick, l, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 1769862, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qai
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCodeCardKt.A(item, onCopyClick, onPauseClick, onResumeClick, onGoShareClick, onReshareClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v(ShareActionFlags shareActionFlags, final Function1 function1, final ShareCodeDto shareCodeDto, final Function1 function12, final Function1 function13, final Function1 function14, boolean z, aci.ShareCard shareCard, Function1 function15, Long l, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1418119865, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeCard.<anonymous> (ShareCodeCard.kt:94)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl(f));
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, companion2.getTop(), composer, 6);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            H(shareCodeDto.getThumbnailUrl(), shareCodeDto.getDeviceModel(), z, composer, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            B(shareCard, function15, composer, 0);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(12)), composer, 6);
            if (l != null) {
                composer.startReplaceGroup(561115083);
                Q(l.longValue(), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(561217135);
                L(shareCard, composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (shareActionFlags.a()) {
                composer.startReplaceGroup(-1154102789);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(18)), composer, 6);
                boolean zChanged = composer.changed(function1) | composer.changed(shareCodeDto);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.rai
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShareCodeCardKt.x(function1, shareCodeDto);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                boolean zChanged2 = composer.changed(function12) | composer.changed(shareCodeDto);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.sai
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShareCodeCardKt.y(function12, shareCodeDto);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function02 = (Function0) objRememberedValue2;
                boolean zChanged3 = composer.changed(function13) | composer.changed(shareCodeDto);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.tai
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShareCodeCardKt.z(function13, shareCodeDto);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function03 = (Function0) objRememberedValue3;
                boolean zChanged4 = composer.changed(function14) | composer.changed(shareCodeDto);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.uai
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShareCodeCardKt.w(function14, shareCodeDto);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                s(shareActionFlags, function0, function02, function03, (Function0) objRememberedValue4, composer, 0);
            } else {
                composer.startReplaceGroup(-1159233103);
            }
            composer.endReplaceGroup();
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

    public static final Unit w(Function1 function1, ShareCodeDto shareCodeDto) {
        function1.invoke(shareCodeDto);
        return Unit.INSTANCE;
    }

    public static final Unit x(Function1 function1, ShareCodeDto shareCodeDto) {
        function1.invoke(shareCodeDto);
        return Unit.INSTANCE;
    }

    public static final Unit y(Function1 function1, ShareCodeDto shareCodeDto) {
        function1.invoke(shareCodeDto);
        return Unit.INSTANCE;
    }

    public static final Unit z(Function1 function1, ShareCodeDto shareCodeDto) {
        function1.invoke(shareCodeDto);
        return Unit.INSTANCE;
    }
}

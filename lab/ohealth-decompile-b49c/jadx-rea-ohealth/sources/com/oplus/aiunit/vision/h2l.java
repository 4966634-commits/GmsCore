package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$font;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsHomeLastRecordComposeKt;
import com.heytap.sports.home.compose.ValueTabType;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.svc;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aG\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010#\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a+\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170(2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,¨\u00064²\u0006\u001a\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010(8\nX\u008a\u0084\u0002²\u0006\u001a\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010(8\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u00020/8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u0004\u0018\u0001018\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, d2 = {"", "Landroidx/compose/ui/graphics/Color;", ExifInterface.LONGITUDE_EAST, "(J)J", "", "tabKey", "Lcom/heytap/sports/home/SportsHomeViewModel;", "vm", "Landroidx/compose/runtime/MutableState;", "Landroid/graphics/Bitmap;", "bgBitmap", "", "q", "(ILcom/heytap/sports/home/SportsHomeViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", DBHealthReviewPlan.TITLE, "Lkotlin/Function0;", "clickBlock", CmcdData.STREAM_TYPE_LIVE, "(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/n1l;", "liveData", "Lkotlin/Function3;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "toDetail", "y", "(ILandroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "contentText", "contentColor", "Landroidx/compose/ui/unit/TextUnit;", "contentSize", "unitSize", "Landroidx/compose/ui/Modifier;", "modifier", "o", "(Ljava/lang/Integer;JJJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "originValue", "Lcom/heytap/sports/home/compose/ValueTabType;", "type", "Lkotlin/Pair;", UserInfo.SEX_FEMALE, "(Ljava/lang/Integer;Lcom/heytap/sports/home/compose/ValueTabType;)Lkotlin/Pair;", "G", "(I)I", "totalStat", "totalMonthStat", "Landroidx/compose/ui/unit/IntSize;", "imgSize", "", "unitChanged", "data", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsNormalHeadCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsNormalHeadCard.kt\ncom/heytap/sports/home/compose/SportsNormalHeadCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,526:1\n1225#2,6:527\n1225#2,6:536\n1225#2,6:577\n1225#2,6:634\n1225#2,6:683\n1225#2,6:767\n154#3:533\n154#3:534\n154#3:535\n154#3:619\n154#3:620\n154#3:640\n154#3:641\n154#3:655\n154#3:656\n154#3:657\n154#3:671\n154#3:682\n154#3:724\n154#3:730\n154#3:766\n154#3:808\n154#3:814\n154#3:815\n68#4,6:542\n74#4:576\n78#4:681\n78#5,11:548\n78#5,11:590\n91#5:675\n91#5:680\n78#5,11:695\n91#5:728\n78#5,11:737\n78#5,11:779\n91#5:812\n91#5:819\n78#5,11:827\n78#5,11:863\n91#5:895\n91#5:900\n456#6,8:559\n464#6,3:573\n456#6,8:601\n464#6,3:615\n467#6,3:672\n467#6,3:677\n456#6,8:706\n464#6,3:720\n467#6,3:725\n456#6,8:748\n464#6,3:762\n456#6,8:790\n464#6,3:804\n467#6,3:809\n467#6,3:816\n456#6,8:838\n464#6,3:852\n456#6,8:874\n464#6,3:888\n467#6,3:892\n467#6,3:897\n3737#7,6:567\n3737#7,6:609\n3737#7,6:714\n3737#7,6:756\n3737#7,6:798\n3737#7,6:846\n3737#7,6:882\n73#8,7:583\n80#8:618\n84#8:676\n74#8,6:731\n80#8:765\n84#8:820\n74#8,6:821\n80#8:855\n84#8:901\n1099#9:621\n928#9,6:622\n928#9,6:628\n1099#9:642\n928#9,6:643\n928#9,6:649\n1099#9:658\n928#9,6:659\n928#9,6:665\n87#10,6:689\n93#10:723\n97#10:729\n87#10,6:773\n93#10:807\n97#10:813\n86#10,7:856\n93#10:891\n97#10:896\n81#11:902\n81#11:903\n81#11:904\n107#11,2:905\n81#11:907\n81#11:908\n*S KotlinDebug\n*F\n+ 1 SportsNormalHeadCard.kt\ncom/heytap/sports/home/compose/SportsNormalHeadCardKt\n*L\n121#1:527,6\n131#1:536,6\n133#1:577,6\n189#1:634,6\n326#1:683,6\n362#1:767,6\n128#1:533\n129#1:534\n130#1:535\n152#1:619\n166#1:620\n227#1:640\n239#1:641\n260#1:655\n276#1:656\n290#1:657\n311#1:671\n325#1:682\n337#1:724\n357#1:730\n361#1:766\n393#1:808\n411#1:814\n413#1:815\n125#1:542,6\n125#1:576\n125#1:681\n125#1:548,11\n142#1:590,11\n142#1:675\n125#1:680\n323#1:695,11\n323#1:728\n353#1:737,11\n359#1:779,11\n359#1:812\n353#1:819\n429#1:827,11\n430#1:863,11\n430#1:895\n429#1:900\n125#1:559,8\n125#1:573,3\n142#1:601,8\n142#1:615,3\n142#1:672,3\n125#1:677,3\n323#1:706,8\n323#1:720,3\n323#1:725,3\n353#1:748,8\n353#1:762,3\n359#1:790,8\n359#1:804,3\n359#1:809,3\n353#1:816,3\n429#1:838,8\n429#1:852,3\n430#1:874,8\n430#1:888,3\n430#1:892,3\n429#1:897,3\n125#1:567,6\n142#1:609,6\n323#1:714,6\n353#1:756,6\n359#1:798,6\n429#1:846,6\n430#1:882,6\n142#1:583,7\n142#1:618\n142#1:676\n353#1:731,6\n353#1:765\n353#1:820\n429#1:821,6\n429#1:855\n429#1:901\n167#1:621\n168#1:622,6\n175#1:628,6\n240#1:642\n241#1:643,6\n248#1:649,6\n291#1:658\n292#1:659,6\n299#1:665,6\n323#1:689,6\n323#1:723\n323#1:729\n359#1:773,6\n359#1:807\n359#1:813\n430#1:856,7\n430#1:891\n430#1:896\n119#1:902\n120#1:903\n121#1:904\n121#1:905,2\n123#1:907\n352#1:908\n*E\n"})
/* loaded from: classes7.dex */
public final class h2l {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ValueTabType.values().length];
            try {
                iArr[ValueTabType.Calories.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ValueTabType.Distance.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ValueTabType.SwimDistance.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ValueTabType.Count.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final SportsHomeRecordData A(State<SportsHomeRecordData> state) {
        return state.getValue();
    }

    public static final Unit B(int i) {
        if (iln.b()) {
            pqc.a aVarA = pqc.a();
            SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(i));
            Intrinsics.checkNotNull(sportsTabEnumC);
            pqc.a aVarA2 = aVarA.a("moduleid", sportsTabEnumC.getMoreRecordsTrack()).a("position1", 1);
            Context contextD = w0h.d();
            SportsTabEnum sportsTabEnumC2 = d3l.c(Integer.valueOf(i));
            Intrinsics.checkNotNull(sportsTabEnumC2);
            Integer sportName = sportsTabEnumC2.getSportName();
            Intrinsics.checkNotNull(sportName);
            aVarA2.a("sport_card_name", contextD.getString(sportName.intValue())).b();
            u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, G(i)).navigation();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit C(long j, List list, Function3 function3, int i, Composer composer, int i2) throws Resources.NotFoundException {
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(i) ? 4 : 2;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2130196152, i2, -1, "com.heytap.sports.home.compose.SportsRecordCompose.<anonymous>.<anonymous> (SportsNormalHeadCard.kt:414)");
            }
            SportsHomeLastRecordComposeKt.o(j, (TrackMetadataStat) list.get(i), i, function3, composer, (i2 << 6) & 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit D(int i, LiveData liveData, Function3 function3, int i2, Composer composer, int i3) {
        y(i, liveData, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final long E(long j) {
        return ColorKt.Color(j);
    }

    @NotNull
    public static final Pair<String, String> F(@Nullable Integer num, @NotNull ValueTabType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = a.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return TuplesKt.to(c3d.h((int) fwk.d((num != null ? num.intValue() : 0) / 1000.0d)), cwk.INSTANCE.b(num != null ? num.intValue() : 0));
        }
        if (i == 2) {
            Double dC = fwk.c(Double.valueOf((num != null ? num.intValue() : 0) / 1000.0d));
            Intrinsics.checkNotNull(dC);
            return TuplesKt.to(d3d.a(2, dC.doubleValue()), cwk.INSTANCE.c());
        }
        if (i == 3) {
            return TuplesKt.to(c3d.h(fwk.j(num != null ? num.intValue() : 0)), cwk.INSTANCE.e(num != null ? num.intValue() : 0));
        }
        if (i == 4) {
            return TuplesKt.to(c3d.h(num != null ? num.intValue() : 0), w0h.d().getString(com.heytap.sports.R$string.sports_swing_num_unit));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int G(int i) {
        switch (i) {
            case 1:
                return 100;
            case 2:
                return 31;
            case 3:
                return 103;
            case 4:
                return 101;
            case 5:
                return 102;
            case 6:
                return 908;
            case 7:
                return 104;
            case 8:
                return 36;
            case 9:
                return 107;
            case 10:
                return 610;
            case 11:
                return 604;
            case 12:
                return 611;
            case 13:
                return 608;
            default:
                return -2;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final int i, @NotNull final Function0<Unit> clickBlock, @Nullable Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
        Composer composerStartRestartGroup = composer.startRestartGroup(95316324);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(clickBlock) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(95316324, i3, -1, "com.heytap.sports.home.compose.MoreLayout (SportsNormalHeadCard.kt:321)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(7), 0.0f, 0.0f, 12, null);
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.f2l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return h2l.m(clickBlock);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            String string = w0h.d().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextKt.m1514Text4IGK_g(string, (Modifier) null, E(2583691263L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composerStartRestartGroup = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.sports.R$drawable.sports_icon_index_statistics_white_arr, composerStartRestartGroup, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h2l.n(i, clickBlock, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit n(int i, Function0 function0, int i2, Composer composer, int i3) {
        l(i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(final Integer num, final long j, final long j2, final long j3, Modifier modifier, Composer composer, final int i) {
        int i2;
        long j4;
        final Modifier modifier2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-162590526);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            j4 = j3;
            i2 |= composerStartRestartGroup.changed(j4) ? 2048 : 1024;
        } else {
            j4 = j3;
        }
        if ((i & 24576) == 0) {
            modifier2 = modifier;
            i2 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162590526, i2, -1, "com.heytap.sports.home.compose.SportStatisticsTimeText (SportsNormalHeadCard.kt:427)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion3);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (num != null) {
                composerStartRestartGroup.startReplaceGroup(1674453627);
                if (num.intValue() >= 60) {
                    composerStartRestartGroup.startReplaceGroup(1674492594);
                    int i3 = i2 << 3;
                    int i4 = i3 & 896;
                    TextKt.m1514Text4IGK_g(c3d.h(num.intValue() / 60), rowScopeInstance.alignByBaseline(companion3), j, j2, (FontStyle) null, (FontWeight) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, i3 & 8064, 0, 130992);
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time_unit_hour, composer2, 0), rowScopeInstance.alignByBaseline(companion3), j, j4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, i4 | (i2 & 7168), 0, 131056);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(1656673670);
                    composer2.endReplaceGroup();
                }
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(1656673670);
            }
            composer2.endReplaceGroup();
            if (num != null) {
                composer2.startReplaceGroup(1675232688);
                if (num.intValue() % 60 != 0 || num.intValue() == 0) {
                    composer2.startReplaceGroup(1675294719);
                    int i5 = i2 << 3;
                    Composer composer3 = composer2;
                    TextKt.m1514Text4IGK_g(c3d.h(num.intValue() % 60), rowScopeInstance.alignByBaseline(companion3), j, j2, (FontStyle) null, (FontWeight) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, i5 & 8064, 0, 130992);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composer2, 0), rowScopeInstance.alignByBaseline(companion3), j, j3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, (i5 & 896) | (i2 & 7168), 0, 131056);
                } else {
                    composer2.startReplaceGroup(1656673670);
                }
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1656673670);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x1l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h2l.p(num, j, j2, j3, modifier2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(Integer num, long j, long j2, long j3, Modifier modifier, int i, Composer composer, int i2) {
        o(num, j, j2, j3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0855  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final int i, @NotNull final SportsHomeViewModel vm, @NotNull final MutableState<Bitmap> bgBitmap, @Nullable Composer composer, final int i2) {
        int i3;
        Pair pair;
        Modifier.Companion companion;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Composer composer2;
        Integer numValueOf;
        Modifier.Companion companion2;
        int i9;
        Composer composer3;
        int i10;
        Modifier.Companion companion3;
        Composer composer4;
        Modifier.Companion companion4;
        Integer num;
        Composer composer5;
        Composer composer6;
        AnnotatedString.Builder builder;
        int iPushStyle;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(bgBitmap, "bgBitmap");
        Composer composerStartRestartGroup = composer.startRestartGroup(1597367954);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(vm) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(bgBitmap) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1597367954, i3, -1, "com.heytap.sports.home.compose.SportsNormalHeadCard (SportsNormalHeadCard.kt:99)");
            }
            SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(i));
            Triple<Integer, Integer, Integer> tripleI = sportsTabEnumC != null ? sportsTabEnumC.i() : null;
            if (i != 3) {
                switch (i) {
                    case 6:
                        pair = new Pair(vm.t0(), vm.n0());
                        break;
                    case 7:
                        pair = new Pair(vm.u0(), vm.o0());
                        break;
                    case 8:
                        pair = new Pair(vm.r0(), vm.l0());
                        break;
                    case 9:
                        pair = new Pair(vm.w0(), vm.q0());
                        break;
                    case 10:
                        pair = new Pair(vm.v0(), vm.p0());
                        break;
                    case 11:
                        pair = new Pair(vm.f0(), vm.i0());
                        break;
                    case 12:
                        pair = new Pair(vm.h0(), vm.k0());
                        break;
                    case 13:
                        pair = new Pair(vm.s0(), vm.m0());
                        break;
                    default:
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            function2 = new Function2() { // from class: com.oplus.aiunit.vision.w1l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h2l.r(i, vm, bgBitmap, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                            scopeUpdateScopeEndRestartGroup.updateScope(function2);
                        }
                        return;
                }
            } else {
                pair = new Pair(vm.g0(), vm.j0());
            }
            MutableLiveData mutableLiveData = (MutableLiveData) pair.component1();
            MutableLiveData mutableLiveData2 = (MutableLiveData) pair.component2();
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(mutableLiveData, composerStartRestartGroup, 0);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(mutableLiveData2, composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion5 = Composer.INSTANCE;
            if (objRememberedValue == companion5.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m4532boximpl(IntSize.INSTANCE.m4545getZeroYbymL2g()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            LiveDataAdapterKt.observeAsState(vm.z0(), composerStartRestartGroup, 0);
            Modifier.Companion companion6 = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion6, 0.0f, 1, null), Dp.m4370constructorimpl(240)), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion5.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.y1l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return h2l.x(mutableState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierClip, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion7 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion7.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (composerStartRestartGroup.rememberedValue() == companion5.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(bgBitmap);
            }
            Bitmap value = bgBitmap.getValue();
            if (value == null) {
                composerStartRestartGroup.startReplaceGroup(496449931);
                composerStartRestartGroup.endReplaceGroup();
                i4 = i3;
                companion = companion6;
                i6 = -1323940314;
                i5 = 4;
            } else {
                composerStartRestartGroup.startReplaceGroup(496449932);
                companion = companion6;
                i4 = i3;
                i5 = 4;
                i6 = -1323940314;
                ImageKt.m258Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(value), "", SizeKt.fillMaxSize$default(companion6, 0.0f, 1, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, 25008, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion7.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(i6);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion8.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (i != 3) {
                switch (i) {
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        i7 = 8;
                        i8 = 36;
                        Modifier.Companion companion9 = companion;
                        composerStartRestartGroup.startReplaceGroup(-1726950083);
                        Pair<Integer, Integer> pairS = s(stateObserveAsState);
                        if (pairS != null) {
                            composer2 = composerStartRestartGroup;
                            numValueOf = Integer.valueOf(pairS.getFirst().intValue() / 60000);
                        } else {
                            composer2 = composerStartRestartGroup;
                            numValueOf = null;
                        }
                        companion2 = companion9;
                        i9 = 7;
                        Composer composer7 = composer2;
                        o(numValueOf, ColorKt.Color(4294967295L), TextUnitKt.getSp(36), TextUnitKt.getSp(14), PaddingKt.m558paddingqDBjuR0$default(companion9, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(24), 0.0f, 0.0f, 12, null), composer7, 28080);
                        composer3 = composer7;
                        composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    default:
                        composerStartRestartGroup.startReplaceGroup(-1726469552);
                        ValueTabType valueTabType = i != 7 ? i != 8 ? ValueTabType.Count : ValueTabType.Distance : ValueTabType.SwimDistance;
                        Pair<Integer, Integer> pairS2 = s(stateObserveAsState);
                        Pair<String, String> pairF = F(pairS2 != null ? pairS2.getFirst() : null, valueTabType);
                        String strComponent1 = pairF.component1();
                        String strComponent2 = pairF.component2();
                        Modifier.Companion companion10 = companion;
                        Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion10, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(24), 0.0f, 0.0f, 12, null);
                        builder = new AnnotatedString.Builder(0, 1, null);
                        long sp = TextUnitKt.getSp(36);
                        Color.Companion companion11 = Color.INSTANCE;
                        iPushStyle = builder.pushStyle(new SpanStyle(companion11.m2096getWhite0d7_KjU(), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                        try {
                            builder.append(strComponent1);
                            Unit unit3 = Unit.INSTANCE;
                            builder.pop(iPushStyle);
                            iPushStyle = builder.pushStyle(new SpanStyle(companion11.m2096getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                            try {
                                builder.append(strComponent2);
                                builder.pop(iPushStyle);
                                Composer composer8 = composerStartRestartGroup;
                                i8 = 36;
                                TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), modifierM558paddingqDBjuR0$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer8, 48, 0, 262140);
                                composer3 = composer8;
                                composer3.endReplaceGroup();
                                i7 = 8;
                                i9 = 7;
                                companion2 = companion10;
                                break;
                            } finally {
                            }
                        } finally {
                        }
                }
                Integer first = tripleI != null ? tripleI.getFirst() : null;
                if (first == null) {
                    composer3.startReplaceGroup(-1725121363);
                } else {
                    composer3.startReplaceGroup(-1725121362);
                    int iIntValue = first.intValue();
                    boolean z = (i4 & 14) == i5;
                    Object objRememberedValue3 = composer3.rememberedValue();
                    if (z || objRememberedValue3 == companion5.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.z1l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return h2l.u(i);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    l(iIntValue, (Function0) objRememberedValue3, composer3, 0);
                }
                composer3.endReplaceGroup();
                if (i == 6 || i == i9 || i == i7) {
                    Modifier.Companion companion12 = companion2;
                    int i11 = i8;
                    i10 = 22;
                    composer3.startReplaceGroup(-1723529636);
                    Pair<Integer, Integer> pairS3 = s(stateObserveAsState);
                    companion3 = companion12;
                    Composer composer9 = composer3;
                    o(pairS3 != null ? Integer.valueOf(pairS3.getSecond().intValue() / 60000) : null, ColorKt.Color(4294967295L), TextUnitKt.getSp(22), TextUnitKt.getSp(12), PaddingKt.m558paddingqDBjuR0$default(companion12, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(i11), 0.0f, 0.0f, 12, null), composer9, 28080);
                    composer4 = composer9;
                    composer4.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-1723055801);
                    Pair<Integer, Integer> pairS4 = s(stateObserveAsState);
                    Pair<String, String> pairF2 = F(pairS4 != null ? pairS4.getSecond() : null, ValueTabType.Calories);
                    String strComponent12 = pairF2.component1();
                    String strComponent22 = pairF2.component2();
                    Modifier.Companion companion13 = companion2;
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion13, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(i8), 0.0f, 0.0f, 12, null);
                    i10 = 22;
                    builder = new AnnotatedString.Builder(0, 1, null);
                    long sp2 = TextUnitKt.getSp(22);
                    Color.Companion companion14 = Color.INSTANCE;
                    iPushStyle = builder.pushStyle(new SpanStyle(companion14.m2096getWhite0d7_KjU(), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                    try {
                        builder.append(strComponent12);
                        builder.pop(iPushStyle);
                        iPushStyle = builder.pushStyle(new SpanStyle(companion14.m2096getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                        try {
                            builder.append(strComponent22);
                            builder.pop(iPushStyle);
                            Composer composer10 = composer3;
                            TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), modifierM558paddingqDBjuR0$default2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer10, 48, 0, 262140);
                            composer4 = composer10;
                            composer4.endReplaceGroup();
                            companion3 = companion13;
                        } finally {
                        }
                    } finally {
                    }
                }
                Integer second = tripleI != null ? tripleI.getSecond() : null;
                if (second == null) {
                    composer4.startReplaceGroup(-1721919838);
                    composer4.endReplaceGroup();
                    companion4 = companion3;
                } else {
                    composer4.startReplaceGroup(-1721919837);
                    int iIntValue2 = second.intValue();
                    Modifier.Companion companion15 = companion3;
                    Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(companion15, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
                    companion4 = companion15;
                    String string = w0h.d().getString(iIntValue2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Composer composer11 = composer4;
                    TextKt.m1514Text4IGK_g(string, modifierM558paddingqDBjuR0$default3, E(2583691263L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer11, 3120, 0, 131056);
                    composer4 = composer11;
                    composer4.endReplaceGroup();
                }
                if (i != 3) {
                    switch (i) {
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            num = null;
                            composer4.startReplaceGroup(-1721452264);
                            Pair<Integer, Integer> pairT = t(stateObserveAsState2);
                            Composer composer12 = composer4;
                            o(pairT != null ? Integer.valueOf(pairT.getFirst().intValue() / 60000) : null, ColorKt.Color(4294967295L), TextUnitKt.getSp(i10), TextUnitKt.getSp(12), PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null), composer12, 28080);
                            composer5 = composer12;
                            composer5.endReplaceGroup();
                            break;
                        default:
                            composer4.startReplaceGroup(-1720996347);
                            ValueTabType valueTabType2 = i != i9 ? i != 8 ? ValueTabType.Count : ValueTabType.Distance : ValueTabType.SwimDistance;
                            Pair<Integer, Integer> pairT2 = t(stateObserveAsState2);
                            Pair<String, String> pairF3 = F(pairT2 != null ? pairT2.getFirst() : null, valueTabType2);
                            String strComponent13 = pairF3.component1();
                            String strComponent23 = pairF3.component2();
                            Modifier modifierM558paddingqDBjuR0$default4 = PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null);
                            builder = new AnnotatedString.Builder(0, 1, null);
                            long sp3 = TextUnitKt.getSp(i10);
                            Color.Companion companion16 = Color.INSTANCE;
                            iPushStyle = builder.pushStyle(new SpanStyle(companion16.m2096getWhite0d7_KjU(), sp3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                            try {
                                builder.append(strComponent13);
                                builder.pop(iPushStyle);
                                iPushStyle = builder.pushStyle(new SpanStyle(companion16.m2096getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                                try {
                                    builder.append(strComponent23);
                                    builder.pop(iPushStyle);
                                    Composer composer13 = composer4;
                                    num = null;
                                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), modifierM558paddingqDBjuR0$default4, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer13, 48, 0, 262140);
                                    composer5 = composer13;
                                    composer5.endReplaceGroup();
                                    break;
                                } finally {
                                }
                            } finally {
                            }
                    }
                    Integer third = tripleI != null ? tripleI.getThird() : num;
                    if (third == null) {
                        composer5.startReplaceGroup(-1719644190);
                        composer5.endReplaceGroup();
                        composer6 = composer5;
                    } else {
                        composer5.startReplaceGroup(-1719644189);
                        int iIntValue3 = third.intValue();
                        Modifier modifierM558paddingqDBjuR0$default5 = PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
                        String string2 = w0h.d().getString(iIntValue3);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        Composer composer14 = composer5;
                        TextKt.m1514Text4IGK_g(string2, modifierM558paddingqDBjuR0$default5, E(2583691263L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer14, 3120, 0, 131056);
                        composer6 = composer14;
                        composer6.endReplaceGroup();
                    }
                    composer6.endReplaceableGroup();
                    composer6.endNode();
                    composer6.endReplaceableGroup();
                    composer6.endReplaceableGroup();
                    composer6.endReplaceableGroup();
                    composer6.endNode();
                    composer6.endReplaceableGroup();
                    composer6.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        composer6 = composerStartRestartGroup;
        scopeUpdateScopeEndRestartGroup = composer6.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.a2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h2l.v(i, vm, bgBitmap, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit r(int i, SportsHomeViewModel sportsHomeViewModel, MutableState mutableState, int i2, Composer composer, int i3) {
        q(i, sportsHomeViewModel, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Pair<Integer, Integer> s(State<Pair<Integer, Integer>> state) {
        return state.getValue();
    }

    public static final Pair<Integer, Integer> t(State<Pair<Integer, Integer>> state) {
        return state.getValue();
    }

    public static final Unit u(int i) {
        pqc.a aVarA = pqc.a().a("moduleid", 2);
        SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(i));
        Intrinsics.checkNotNull(sportsTabEnumC);
        pqc.a aVarA2 = aVarA.a("position1", sportsTabEnumC.getAllStatisticTrack()).a("position2", 1);
        Context contextD = w0h.d();
        SportsTabEnum sportsTabEnumC2 = d3l.c(Integer.valueOf(i));
        Intrinsics.checkNotNull(sportsTabEnumC2);
        Integer sportName = sportsTabEnumC2.getSportName();
        Intrinsics.checkNotNull(sportName);
        aVarA2.a("sport_card_name", contextD.getString(sportName.intValue())).b();
        if (iln.b()) {
            u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_SPORT_TYPE", G(i)).withInt("KEY_INTENT_DEFAULT_TAB", 3).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(int i, SportsHomeViewModel sportsHomeViewModel, MutableState mutableState, int i2, Composer composer, int i3) {
        q(i, sportsHomeViewModel, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void w(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m4532boximpl(j));
    }

    public static final Unit x(MutableState mutableState, IntSize intSize) {
        w(mutableState, intSize.getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void y(final int i, @Nullable final LiveData<SportsHomeRecordData> liveData, @NotNull final Function3<? super String, ? super Integer, ? super TrackMetadataStat, Unit> toDetail, @Nullable Composer composer, final int i2) {
        int i3;
        float f;
        Modifier.Companion companion;
        State state;
        ?? r5;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(toDetail, "toDetail");
        Composer composerStartRestartGroup = composer.startRestartGroup(1178524590);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(liveData) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(toDetail) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178524590, i3, -1, "com.heytap.sports.home.compose.SportsRecordCompose (SportsNormalHeadCard.kt:347)");
            }
            if (liveData == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.b2l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return h2l.z(i, liveData, toDetail, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, new SportsHomeRecordData(0L, null, 3, null), composerStartRestartGroup, (i3 >> 3) & 14);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(27), Dp.m4370constructorimpl(f2), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
            float f3 = 8;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 10, null);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.c2l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return h2l.B(i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default2, false, null, null, (Function0) objRememberedValue, 7, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(i));
            Integer sportRecordName = sportsTabEnumC != null ? sportsTabEnumC.getSportRecordName() : null;
            if (sportRecordName == null) {
                composerStartRestartGroup.startReplaceGroup(419829806);
                composerStartRestartGroup.endReplaceGroup();
                state = stateObserveAsState;
                f = f3;
                r5 = 0;
                companion = companion2;
            } else {
                composerStartRestartGroup.startReplaceGroup(419829807);
                String strStringResource = StringResources_androidKt.stringResource(sportRecordName.intValue(), composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(14);
                long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_85alpha, composerStartRestartGroup, 0);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
                f = f3;
                companion = companion2;
                state = stateObserveAsState;
                r5 = 0;
                TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), jColorResource, sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
            }
            Composer composer3 = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.sports.R$drawable.sports_icon_index_statistics_gray_arr, composerStartRestartGroup, r5), "", hw0.b(SizeKt.wrapContentWidth$default(companion, null, r5, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            if (A(state).b().isEmpty()) {
                composer3.startReplaceGroup(-1600225060);
                SportsHomeLastRecordComposeKt.m(composer3, r5);
                composer3.endReplaceGroup();
                composer2 = composer3;
            } else {
                composer3.startReplaceGroup(-1600171492);
                final List<TrackMetadataStat> listB = A(state).b();
                final long currentTime = A(state).getCurrentTime();
                zvc.f(new svc.a(Dp.m4370constructorimpl(321), null), listB.size(), Dp.m4370constructorimpl(f), null, false, ComposableLambdaKt.rememberComposableLambda(2130196152, true, new Function3() { // from class: com.oplus.aiunit.vision.d2l
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return h2l.C(currentTime, listB, toDetail, ((Integer) obj).intValue(), (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer3, svc.a.b | 196992, 24);
                composer2 = composer3;
                composer2.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.e2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h2l.D(i, liveData, toDetail, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit z(int i, LiveData liveData, Function3 function3, int i2, Composer composer, int i3) {
        y(i, liveData, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}

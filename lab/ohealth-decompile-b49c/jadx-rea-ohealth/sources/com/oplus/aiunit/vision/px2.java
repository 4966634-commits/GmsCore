package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.DividerKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.ButtonStateHelper;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u0012\u001a\u00020\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b!\u0010\"\u001aO\u0010+\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0006H\u0003¢\u0006\u0004\b-\u0010\u0018¨\u00064²\u0006\u0012\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r8\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u0004\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u0014\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u00103\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lkotlin/Function1;", "Ljava/time/LocalDate;", "", "onGoToSymptom", "Lkotlin/Function3;", "", "onCycleChange", TtmlNode.TAG_P, "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "curDateSymptom", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "curDate", "L", "(Ljava/util/List;Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "otherSymptoms", UserInfo.SEX_OTHER, "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "v", "(Landroidx/compose/runtime/Composer;I)V", "state", "x", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "btnState", "R", "(Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;)Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "Lcom/oplus/aiunit/vision/z7a;", "Q", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;)Lcom/oplus/aiunit/vision/z7a;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "symptomType", "", "descId", "hasDrawableId", "noneDrawableId", "", "padding", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;Ljava/util/List;Lcom/heytap/health/menstrual_period/data/SymptomType$Type;IIIFLandroidx/compose/runtime/Composer;I)V", "J", "Lcom/oplus/aiunit/vision/tzl;", "curDaySymptom", "curDateState", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "flowValue", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardQuickEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardQuickEntry.kt\ncom/heytap/health/menstrual_period/view/compose/CardQuickEntryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,442:1\n1225#2,6:443\n1225#2,6:498\n1225#2,3:692\n1228#2,3:697\n1225#2,6:773\n1225#2,6:928\n1225#2,6:935\n154#3:449\n154#3:450\n154#3:543\n154#3:590\n154#3:591\n154#3:592\n154#3:593\n154#3:594\n154#3:596\n154#3:597\n154#3:598\n154#3:639\n154#3:640\n154#3:641\n154#3:647\n164#3:648\n154#3:649\n174#3:779\n154#3:791\n154#3:862\n154#3:863\n154#3:916\n154#3:921\n154#3:934\n74#4,6:451\n80#4:485\n84#4:494\n74#4,6:827\n80#4:861\n84#4:868\n73#4,7:876\n80#4:911\n84#4:926\n78#5,11:457\n91#5:493\n78#5,11:509\n91#5:541\n78#5,11:550\n78#5,11:605\n91#5:637\n91#5:645\n78#5,11:657\n91#5:689\n78#5,11:707\n78#5,11:743\n91#5:784\n91#5:789\n78#5,11:798\n78#5,11:833\n91#5:867\n91#5:872\n78#5,11:883\n91#5:925\n456#6,8:468\n464#6,3:482\n467#6,3:490\n456#6,8:520\n464#6,3:534\n467#6,3:538\n456#6,8:561\n464#6,3:575\n456#6,8:616\n464#6,3:630\n467#6,3:634\n467#6,3:642\n456#6,8:668\n464#6,3:682\n467#6,3:686\n456#6,8:718\n464#6,3:732\n456#6,8:754\n464#6,3:768\n467#6,3:781\n467#6,3:786\n456#6,8:809\n464#6,3:823\n456#6,8:844\n464#6,3:858\n467#6,3:864\n467#6,3:869\n456#6,8:894\n464#6,3:908\n467#6,3:922\n3737#7,6:476\n3737#7,6:528\n3737#7,6:569\n3737#7,6:624\n3737#7,6:676\n3737#7,6:726\n3737#7,6:762\n3737#7,6:817\n3737#7,6:852\n3737#7,6:902\n1563#8:486\n1634#8,3:487\n774#8:495\n865#8,2:496\n1563#8:579\n1634#8,2:580\n1563#8:582\n1634#8,3:583\n1636#8:586\n1563#8:587\n1634#8,2:588\n1636#8:595\n295#8,2:695\n1869#8:772\n1870#8:780\n1563#8:912\n1634#8,3:913\n1563#8:917\n1634#8,3:918\n88#9,5:504\n93#9:537\n97#9:542\n87#9,6:544\n93#9:578\n97#9:646\n86#9,7:650\n93#9:685\n97#9:690\n86#9,7:700\n93#9:735\n86#9,7:736\n93#9:771\n97#9:785\n97#9:790\n68#10,6:599\n74#10:633\n78#10:638\n68#10,6:792\n74#10:826\n78#10:873\n1#11:691\n81#12:874\n81#12:875\n81#12:927\n81#12:941\n107#12,2:942\n*S KotlinDebug\n*F\n+ 1 CardQuickEntry.kt\ncom/heytap/health/menstrual_period/view/compose/CardQuickEntryKt\n*L\n84#1:443,6\n149#1:498,6\n365#1:692,3\n365#1:697,3\n386#1:773,6\n275#1:928,6\n298#1:935,6\n94#1:449\n96#1:450\n169#1:543\n178#1:590\n179#1:591\n185#1:592\n186#1:593\n190#1:594\n195#1:596\n196#1:597\n199#1:598\n212#1:639\n217#1:640\n218#1:641\n228#1:647\n230#1:648\n235#1:649\n408#1:779\n420#1:791\n426#1:862\n427#1:863\n117#1:916\n127#1:921\n297#1:934\n89#1:451,6\n89#1:485\n89#1:494\n423#1:827,6\n423#1:861\n423#1:868\n107#1:876,7\n107#1:911\n107#1:926\n89#1:457,11\n89#1:493\n149#1:509,11\n149#1:541\n169#1:550,11\n193#1:605,11\n193#1:637\n169#1:645\n260#1:657,11\n260#1:689\n371#1:707,11\n382#1:743,11\n382#1:784\n371#1:789\n418#1:798,11\n423#1:833,11\n423#1:867\n418#1:872\n107#1:883,11\n107#1:925\n89#1:468,8\n89#1:482,3\n89#1:490,3\n149#1:520,8\n149#1:534,3\n149#1:538,3\n169#1:561,8\n169#1:575,3\n193#1:616,8\n193#1:630,3\n193#1:634,3\n169#1:642,3\n260#1:668,8\n260#1:682,3\n260#1:686,3\n371#1:718,8\n371#1:732,3\n382#1:754,8\n382#1:768,3\n382#1:781,3\n371#1:786,3\n418#1:809,8\n418#1:823,3\n423#1:844,8\n423#1:858,3\n423#1:864,3\n418#1:869,3\n107#1:894,8\n107#1:908,3\n107#1:922,3\n89#1:476,6\n149#1:528,6\n169#1:569,6\n193#1:624,6\n260#1:676,6\n371#1:726,6\n382#1:762,6\n418#1:817,6\n423#1:852,6\n107#1:902,6\n131#1:486\n131#1:487,3\n145#1:495\n145#1:496,2\n171#1:579\n171#1:580,2\n172#1:582\n172#1:583,3\n171#1:586\n174#1:587\n174#1:588,2\n174#1:595\n367#1:695,2\n383#1:772\n383#1:780\n110#1:912\n110#1:913,3\n120#1:917\n120#1:918,3\n149#1:504,5\n149#1:537\n149#1:542\n169#1:544,6\n169#1:578\n169#1:646\n260#1:650,7\n260#1:685\n260#1:690\n371#1:700,7\n371#1:735\n382#1:736,7\n382#1:771\n382#1:785\n371#1:790\n193#1:599,6\n193#1:633\n193#1:638\n418#1:792,6\n418#1:826\n418#1:873\n84#1:874\n87#1:875\n254#1:927\n365#1:941\n365#1:942,2\n*E\n"})
/* loaded from: classes10.dex */
public final class px2 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonStateHelper.ButtonState.values().length];
            try {
                iArr[ButtonStateHelper.ButtonState.HIGHLIGHT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonStateHelper.ButtonState.HIGHLIGHT_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final COUIButton A(final ButtonStateHelper.ButtonState buttonState, final CycleViewModel cycleViewModel, final Function3 function3, final String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final COUIButton cOUIButton = new COUIButton(it, null, com.support.appcompat.R$attr.couiSmallButtonColorStyle);
        cOUIButton.setText(w0h.j(buttonState.getBtnText()));
        cOUIButton.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fx2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                px2.B(cycleViewModel, buttonState, cOUIButton, function3, str, view);
            }
        });
        return cOUIButton;
    }

    public static final void B(CycleViewModel cycleViewModel, ButtonStateHelper.ButtonState buttonState, COUIButton cOUIButton, Function3 function3, String str, View view) {
        InsertPeriod insertPeriodQ = Q(cycleViewModel);
        LocalDate startDate = insertPeriodQ.getStartDate();
        LocalDate endDate = insertPeriodQ.getEndDate();
        boolean isPeriod = insertPeriodQ.getIsPeriod();
        f2b.o("MenstrualQuickCard", "countStartEndDays " + startDate + "-" + endDate + ", changeToPeriod:" + isPeriod);
        ButtonStateHelper.ButtonState buttonStateR = R(buttonState);
        cOUIButton.setDrawableColor(w0h.e(buttonStateR.getBtnColor()));
        cOUIButton.setTextColor(w0h.e(buttonStateR.getTextColor()));
        function3.invoke(startDate, endDate, Boolean.valueOf(isPeriod));
        new dsn().h(str, buttonState);
    }

    public static final Unit C(ButtonStateHelper.ButtonState buttonState, String str, COUIButton it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("MenstrualQuickCard", "update btn:" + w0h.j(buttonState.getBtnText()));
        it.setText(w0h.j(buttonState.getBtnText()));
        it.setTextColor(w0h.e(buttonState.getTextColor()));
        it.setGravity(17);
        it.setDrawableColor(w0h.e(buttonState.getBtnColor()));
        new dsn().a(str);
        return Unit.INSTANCE;
    }

    public static final Unit D(CycleViewModel cycleViewModel, CycleViewModel.CycleDate cycleDate, Function3 function3, int i, Composer composer, int i2) {
        x(cycleViewModel, cycleDate, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void E(final SymptomViewModel symptomViewModel, final List<? extends SymptomType> list, final SymptomType.Type type, final int i, int i2, final int i3, final float f, Composer composer, final int i4) {
        int i5;
        int i6;
        int value;
        Object next;
        Composer composer2;
        final int i7;
        final MutableState mutableState;
        int i8;
        boolean z;
        int i9;
        final xyl xylVar;
        ImageVector imageVectorVectorResource;
        Object obj = symptomViewModel;
        int i10 = i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(937879783);
        if ((i4 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(type.ordinal()) ? 256 : 128;
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(i10) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 1048576 : 524288;
        }
        if ((599187 & i5) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(937879783, i5, -1, "com.heytap.health.menstrual_period.view.compose.FlowLine (CardQuickEntry.kt:363)");
            }
            boolean zChanged = composerStartRestartGroup.changed(list);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                f2b.o("MenstrualQuickCard", "FlowLine recount");
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i6 = 16;
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            i6 = 16;
                            if (((SymptomType) next).getTypeValue() == type) {
                                break;
                            }
                        }
                    }
                    SymptomType symptomType = (SymptomType) next;
                    if (symptomType != null) {
                        value = symptomType.getValue();
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(value), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i6 = 16;
                }
                value = 0;
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(value), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                i6 = 16;
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            f2b.o("MenstrualQuickCard", "FlowLine rebuild:" + F(mutableState2) + ", curDaySymptom:" + list);
            xyl xylVar2 = new xyl();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str = "MenstrualQuickCard";
            boolean z2 = false;
            TextKt.m1514Text4IGK_g(w0h.j(i), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_90_E6000000)), TextUnitKt.getSp(i6), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            composer2 = composerStartRestartGroup;
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer2, 0);
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            composer2.startReplaceGroup(-293972809);
            int i11 = 3;
            Iterator<Integer> it2 = RangesKt.until(0, 3).iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                String str2 = str;
                f2b.o(str2, "FlowLine " + F(mutableState2) + ", gen:" + iNextInt + Consistents.SPLIT_DOS + i11);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                boolean zChanged2 = composer2.changed(iNextInt) | composer2.changed(mutableState2) | composer2.changedInstance(obj) | composer2.changed(xylVar2) | ((i5 & 896) == 256 ? true : z2);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    i7 = iNextInt;
                    mutableState = mutableState2;
                    i8 = 2;
                    z = z2;
                    i9 = i5;
                    xylVar = xylVar2;
                    Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.nx2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return px2.H(i7, symptomViewModel, xylVar, type, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(function0);
                    objRememberedValue2 = function0;
                } else {
                    z = z2;
                    i9 = i5;
                    xylVar = xylVar2;
                    i7 = iNextInt;
                    i8 = 2;
                    mutableState = mutableState2;
                }
                Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(companion4, false, null, null, (Function0) objRememberedValue2, 7, null);
                if (MathKt.log(F(mutableState), 2.0d) >= i7) {
                    composer2.startReplaceGroup(810692733);
                    i10 = i2;
                    imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i10, composer2, ((i9 >> 9) & 112) | 6);
                    composer2.endReplaceGroup();
                } else {
                    i10 = i2;
                    composer2.startReplaceGroup(810791964);
                    imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i3, composer2, ((i9 >> 12) & 112) | 6);
                    composer2.endReplaceGroup();
                }
                Composer composer3 = composer2;
                str = str2;
                ImageVector imageVector = imageVectorVectorResource;
                boolean z3 = z;
                int i12 = i8;
                ImageKt.Image(imageVector, "", modifierM236clickableXHw0xAI$default, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
                composer2 = composer3;
                if (i7 != i12) {
                    composer2.startReplaceGroup(810969470);
                    SpacerKt.Spacer(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null), composer2, z3 ? 1 : 0);
                } else {
                    composer2.startReplaceGroup(794079771);
                }
                composer2.endReplaceGroup();
                obj = symptomViewModel;
                z2 = z3 ? 1 : 0;
                mutableState2 = mutableState;
                i11 = 3;
                xylVar2 = xylVar;
                i5 = i9;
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
            final int i13 = i10;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ox2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return px2.I(symptomViewModel, list, type, i, i13, i3, f, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final int F(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void G(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final Unit H(int i, SymptomViewModel symptomViewModel, xyl xylVar, SymptomType.Type type, MutableState mutableState) {
        int iPow = (int) Math.pow(2.0f, i);
        if (F(mutableState) == iPow) {
            iPow = 0;
        }
        G(mutableState, iPow);
        symptomViewModel.N(xyl.h(xylVar, type.getType(), F(mutableState), System.currentTimeMillis(), 0L, 8, null));
        if (type == SymptomType.Type.Flow) {
            new dsn().o();
        } else if (type == SymptomType.Type.Dysmenorrhea) {
            new dsn().n();
        }
        f2b.o("MenstrualQuickCard", "FlowLine value:" + i + Consistents.SPLIT_DOS + F(mutableState));
        return Unit.INSTANCE;
    }

    public static final Unit I(SymptomViewModel symptomViewModel, List list, SymptomType.Type type, int i, int i2, int i3, float f, int i4, Composer composer, int i5) {
        E(symptomViewModel, list, type, i, i2, i3, f, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview
    public static final void J(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1709875770);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1709875770, i, -1, "com.heytap.health.menstrual_period.view.compose.FutureCard (CardQuickEntry.kt:416)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(203)), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierAlign = BoxScopeInstance.INSTANCE.align(companion, companion2.getCenter());
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 120;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.menstrual_period.R$drawable.ic_menstrual_future, composerStartRestartGroup, 0), "", columnScopeInstance.align(SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion2.getCenterHorizontally()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_future_day_no_support), columnScopeInstance.align(companion, companion2.getCenterHorizontally()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_55_8C000000)), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.kx2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return px2.K(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit K(int i, Composer composer, int i2) {
        J(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void L(final List<? extends SymptomType> list, final CycleViewModel.CycleDate cycleDate, final Function1<? super LocalDate, Unit> function1, Composer composer, final int i) {
        ArrayList arrayList;
        Composer composerStartRestartGroup = composer.startRestartGroup(1548571664);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(cycleDate) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1548571664, i2, -1, "com.heytap.health.menstrual_period.view.compose.RecordSymptom (CardQuickEntry.kt:143)");
            }
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    SymptomType symptomType = (SymptomType) obj;
                    if (symptomType.getTypeValue() != SymptomType.Type.Dysmenorrhea && symptomType.getTypeValue() != SymptomType.Type.Flow) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            f2b.o("MenstrualQuickCard", "RecordSymptom " + arrayList2 + Consistents.SPLIT_DOS + list + Consistents.SPLIT_DOS + cycleDate);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(cycleDate);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ix2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return px2.M(function1, cycleDate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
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
            TextKt.m1514Text4IGK_g(w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_add_symptom), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_90_E6000000)), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            O(arrayList2, composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jx2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return px2.N(list, cycleDate, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit M(Function1 function1, CycleViewModel.CycleDate cycleDate) {
        LocalDate localDateNow;
        if (cycleDate == null || (localDateNow = cycleDate.getLocalDate()) == null) {
            localDateNow = LocalDate.now();
        }
        Intrinsics.checkNotNull(localDateNow);
        function1.invoke(localDateNow);
        new dsn().m();
        return Unit.INSTANCE;
    }

    public static final Unit N(List list, CycleViewModel.CycleDate cycleDate, Function1 function1, int i, Composer composer, int i2) {
        L(list, cycleDate, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void O(final List<? extends SymptomType> list, Composer composer, final int i) {
        RowScopeInstance rowScopeInstance;
        int i2;
        RowScopeInstance rowScopeInstance2;
        int i3;
        int i4;
        float f;
        ArrayList arrayList;
        Composer composerStartRestartGroup = composer.startRestartGroup(1939208359);
        int i5 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1939208359, i5, -1, "com.heytap.health.menstrual_period.view.compose.SymptomImageList (CardQuickEntry.kt:166)");
            }
            float f2 = 24;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            int i6 = 0;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            List<? extends SymptomType> list2 = list;
            char c = 11543;
            if (list2 == null || list2.isEmpty()) {
                rowScopeInstance = rowScopeInstance3;
                composerStartRestartGroup.startReplaceGroup(-516018921);
            } else {
                composerStartRestartGroup.startReplaceGroup(-509265075);
                List<? extends SymptomType> list3 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (SymptomType symptomType : list3) {
                    List<SymptomType.SymptomValueBase> listTransBitToSymptomValue = symptomType.transBitToSymptomValue(symptomType.getValue());
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTransBitToSymptomValue, 10));
                    Iterator<T> it = listTransBitToSymptomValue.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Integer.valueOf(((SymptomType.SymptomValueBase) it.next()).getDrawableId()));
                    }
                    arrayList2.add(arrayList3);
                }
                List listFlatten = CollectionsKt.flatten(arrayList2);
                composerStartRestartGroup.startReplaceGroup(-1401895233);
                int i7 = 3;
                List listTake = CollectionsKt.take(listFlatten, 3);
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                Iterator it2 = listTake.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    if (iIntValue == com.heytap.health.menstrual_period.R$drawable.menstrual_skin_sensitive) {
                        composerStartRestartGroup.startReplaceGroup(-422202024);
                        Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2));
                        f = f2;
                        rowScopeInstance2 = rowScopeInstance3;
                        i3 = i7;
                        arrayList = arrayList4;
                        i4 = 6;
                        ImageKt.Image(PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, i6), "", modifierM589height3ABfNKs2, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        rowScopeInstance2 = rowScopeInstance3;
                        i3 = i7;
                        i4 = 6;
                        f = f2;
                        arrayList = arrayList4;
                        composerStartRestartGroup.startReplaceGroup(-421915863);
                        ImageKt.Image(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, iIntValue, composerStartRestartGroup, 6), "", SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(4)), composerStartRestartGroup, i4);
                    arrayList.add(Unit.INSTANCE);
                    i7 = i3;
                    arrayList4 = arrayList;
                    f2 = f;
                    rowScopeInstance3 = rowScopeInstance2;
                    i6 = 0;
                    c = 11543;
                }
                rowScopeInstance = rowScopeInstance3;
                int i8 = i7;
                float f3 = f2;
                composerStartRestartGroup.endReplaceGroup();
                if (listFlatten.size() > i8) {
                    composerStartRestartGroup.startReplaceGroup(-508311794);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m588defaultMinSizeVpY3zN4$default(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl(f3), 0.0f, 2, null), ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_8_14000000)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(30)));
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
                    Modifier modifierAlign = BoxScopeInstance.INSTANCE.align(companion2, companion3.getCenter());
                    int size = listFlatten.size() - i8;
                    i2 = 12;
                    TextKt.m1514Text4IGK_g("+" + size, modifierAlign, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_90_E6000000)), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, 65532);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    i2 = 12;
                    composerStartRestartGroup.startReplaceGroup(-516018921);
                }
                composerStartRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(i2)), composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0), "", hw0.b(PaddingKt.m554padding3ABfNKs(SizeKt.m605sizeVpY3zN4(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(14)), Dp.m4370constructorimpl(0))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ex2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return px2.P(list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit P(List list, int i, Composer composer, int i2) {
        O(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final InsertPeriod Q(CycleViewModel cycleViewModel) {
        CycleDataHandler cycleDataHandler = new CycleDataHandler();
        LocalDate localDateG = y45.g(cycleViewModel.U());
        List<DateType> listS = cycleDataHandler.s(localDateG, cycleViewModel.a0().getValue());
        int iS = fl4.INSTANCE.s();
        f2b.o("MenstrualQuickCard", "onClickBtn:" + localDateG + Consistents.SPLIT_DOS + listS);
        LocalDate localDateB = y45.b(localDateG, iS);
        LocalDate localDateNow = LocalDate.now(y45.O());
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDate = (LocalDate) RangesKt.coerceAtMost(localDateB, localDateNow);
        Period periodR = cycleDataHandler.r(cycleDataHandler.u(cycleViewModel.a0().getValue(), localDateG), localDateG);
        PeriodCloseStatus closeStatus = periodR != null ? periodR.getCloseStatus() : null;
        PeriodCloseStatus periodCloseStatus = PeriodCloseStatus.PREDICT;
        if (closeStatus == periodCloseStatus) {
            periodR = null;
        }
        List<Cycle> value = cycleViewModel.a0().getValue();
        Intrinsics.checkNotNull(localDate);
        Period periodR2 = cycleDataHandler.r(cycleDataHandler.u(value, localDate), localDate);
        if ((periodR2 != null ? periodR2.getCloseStatus() : null) == periodCloseStatus) {
            periodR2 = null;
        }
        bk4.INSTANCE.b("MenstrualQuickCard", "countStartEndDays " + periodR + Consistents.SPLIT_DOS + periodR2);
        if (periodR == null && periodR2 == null) {
            return new InsertPeriod(localDateG, localDate, true);
        }
        if (periodR != null) {
            return Intrinsics.areEqual(localDateG, y45.A(periodR.getStartDate(), null, 1, null)) ? new InsertPeriod(localDateG, y45.A(periodR.getEndDate(), null, 1, null), false) : new InsertPeriod(y45.A(periodR.getStartDate(), null, 1, null), localDateG, true);
        }
        Intrinsics.checkNotNull(periodR2);
        LocalDate localDateR = y45.r(periodR2.getStartDate(), 1);
        Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
        return new InsertPeriod(localDateG, localDateR, true);
    }

    public static final ButtonStateHelper.ButtonState R(ButtonStateHelper.ButtonState buttonState) {
        int i = a.$EnumSwitchMapping$0[buttonState.ordinal()];
        return i != 1 ? i != 2 ? ButtonStateHelper.ButtonState.UNHIGHLIGHT_END : ButtonStateHelper.ButtonState.UNHIGHLIGHT_END : ButtonStateHelper.ButtonState.UNHIGHLIGHT_START;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(@NotNull final CycleViewModel cycleViewModel, @NotNull final SymptomViewModel symptomViewModel, @NotNull final Function1<? super LocalDate, Unit> onGoToSymptom, @NotNull final Function3<? super LocalDate, ? super LocalDate, ? super Boolean, Unit> onCycleChange, @Nullable Composer composer, final int i) {
        int i2;
        List<DateType> listC;
        LocalDate localDate;
        Intrinsics.checkNotNullParameter(cycleViewModel, "cycleViewModel");
        Intrinsics.checkNotNullParameter(symptomViewModel, "symptomViewModel");
        Intrinsics.checkNotNullParameter(onGoToSymptom, "onGoToSymptom");
        Intrinsics.checkNotNullParameter(onCycleChange, "onCycleChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(2113138623);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycleViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(symptomViewModel) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onGoToSymptom) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCycleChange) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2113138623, i2, -1, "com.heytap.health.menstrual_period.view.compose.CardQuickEntry (CardQuickEntry.kt:82)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.ax2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return px2.q(symptomViewModel);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final State state = (State) objRememberedValue;
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(cycleViewModel.Y(), composerStartRestartGroup, 0);
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), Dp.m4370constructorimpl(16));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i3 = i2;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            f2b.o("MenstrualQuickCard", "CardQuickEntry rebuild:" + t(stateObserveAsState));
            CycleViewModel.CycleDate cycleDateT = t(stateObserveAsState);
            if (cycleDateT == null || (localDate = cycleDateT.getLocalDate()) == null || !localDate.isAfter(LocalDate.now())) {
                composerStartRestartGroup.startReplaceGroup(-225262434);
                x(cycleViewModel, t(stateObserveAsState), onCycleChange, composerStartRestartGroup, (i3 & 14) | ((i3 >> 3) & 896));
                v(composerStartRestartGroup, 0);
                CycleViewModel.CycleDate cycleDateT2 = t(stateObserveAsState);
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, (cycleDateT2 == null || (listC = cycleDateT2.c()) == null) ? false : listC.contains(DateType.PERIOD), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-21063155, true, new Function3() { // from class: com.oplus.aiunit.vision.gx2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return px2.u(symptomViewModel, state, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
                List<SymptomWithTime> listS = s(state);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listS, 10));
                Iterator<T> it = listS.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SymptomWithTime) it.next()).getSymptomType());
                }
                L(arrayList, t(stateObserveAsState), onGoToSymptom, composerStartRestartGroup, i3 & 896);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-225348459);
                J(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hx2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return px2.r(cycleViewModel, symptomViewModel, onGoToSymptom, onCycleChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List q(SymptomViewModel symptomViewModel) {
        return symptomViewModel.H().getValue();
    }

    public static final Unit r(CycleViewModel cycleViewModel, SymptomViewModel symptomViewModel, Function1 function1, Function3 function3, int i, Composer composer, int i2) {
        p(cycleViewModel, symptomViewModel, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<SymptomWithTime> s(State<? extends List<SymptomWithTime>> state) {
        return state.getValue();
    }

    public static final CycleViewModel.CycleDate t(State<CycleViewModel.CycleDate> state) {
        return state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(SymptomViewModel symptomViewModel, State state, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-21063155, i, -1, "com.heytap.health.menstrual_period.view.compose.CardQuickEntry.<anonymous>.<anonymous> (CardQuickEntry.kt:106)");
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
        List<SymptomWithTime> listS = s(state);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listS, 10));
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(((SymptomWithTime) it.next()).getSymptomType());
        }
        E(symptomViewModel, arrayList, SymptomType.Type.Flow, com.heytap.health.menstrual_period.R$string.menstrual_flow, com.heytap.health.menstrual_period.R$drawable.menstrual_period_flow_has, com.heytap.health.menstrual_period.R$drawable.menstrual_period_flow_none, 27.74f, composer, 1573248);
        float f = 0;
        mj4.b(Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, composer, TemplateImageItem.DEFAULT_WIDTH, 10);
        List<SymptomWithTime> listS2 = s(state);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listS2, 10));
        Iterator<T> it2 = listS2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((SymptomWithTime) it2.next()).getSymptomType());
        }
        E(symptomViewModel, arrayList2, SymptomType.Type.Dysmenorrhea, com.heytap.health.menstrual_period.R$string.menstrual_dysmenorrhea, com.heytap.health.menstrual_period.R$drawable.menstrual_dysmenorrea, com.heytap.health.menstrual_period.R$drawable.menstrual_dysmenorrea_none, 22.9f, composer, 1573248);
        mj4.b(Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, composer, TemplateImageItem.DEFAULT_WIDTH, 10);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void v(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1588383731);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588383731, i, -1, "com.heytap.health.menstrual_period.view.compose.CommonDividerLine (CardQuickEntry.kt:226)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 13;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            DividerKt.m1316DivideroMI9zvI(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_10_1A000000)), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH, 8);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bx2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return px2.w(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit w(int i, Composer composer, int i2) {
        v(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(@NotNull CycleViewModel cycleViewModel, @Nullable final CycleViewModel.CycleDate cycleDate, @NotNull final Function3<? super LocalDate, ? super LocalDate, ? super Boolean, Unit> onCycleChange, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        LocalDate localDate;
        LocalDate localDate2;
        LocalDate localDate3;
        final CycleViewModel cycleViewModel2 = cycleViewModel;
        Intrinsics.checkNotNullParameter(cycleViewModel2, "cycleViewModel");
        Intrinsics.checkNotNullParameter(onCycleChange, "onCycleChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(-342782534);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycleViewModel2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(cycleDate) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCycleChange) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-342782534, i2, -1, "com.heytap.health.menstrual_period.view.compose.EditCycleLine (CardQuickEntry.kt:243)");
            }
            f2b.o("MenstrualQuickCard", "EditCycleLine rebuild:" + cycleDate);
            nj4 nj4Var = new nj4();
            ButtonStateHelper buttonStateHelper = new ButtonStateHelper();
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(cycleViewModel2.a0(), composerStartRestartGroup, 0);
            final String strE = nj4.e(nj4Var, (cycleDate == null || (localDate3 = cycleDate.getLocalDate()) == null) ? null : y45.g(localDate3), y(stateObserveAsState), false, 4, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(strE, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_90_E6000000)), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            final ButtonStateHelper.ButtonState buttonStateC = buttonStateHelper.c(y(stateObserveAsState), (cycleDate == null || (localDate2 = cycleDate.getLocalDate()) == null) ? null : y45.g(localDate2));
            f2b.o("MenstrualQuickCard", "btnState " + (cycleDate != null ? cycleDate.getLocalDate() : null) + ", state:" + buttonStateC);
            cycleViewModel2 = cycleViewModel;
            AnimatedVisibilityKt.AnimatedVisibility(rowScopeInstance, !((cycleDate == null || (localDate = cycleDate.getLocalDate()) == null) ? false : localDate.isAfter(LocalDate.now())), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(859780350, true, new Function3() { // from class: com.oplus.aiunit.vision.lx2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return px2.z(buttonStateC, cycleViewModel2, onCycleChange, strE, rowScopeInstance, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mx2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return px2.D(cycleViewModel2, cycleDate, onCycleChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<Cycle> y(State<? extends List<Cycle>> state) {
        return state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit z(final ButtonStateHelper.ButtonState buttonState, final CycleViewModel cycleViewModel, final Function3 function3, final String str, RowScope rowScope, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(859780350, i, -1, "com.heytap.health.menstrual_period.view.compose.EditCycleLine.<anonymous>.<anonymous> (CardQuickEntry.kt:273)");
        }
        boolean zChanged = composer.changed(buttonState.ordinal()) | composer.changedInstance(cycleViewModel) | composer.changed(function3) | composer.changed(str);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.cx2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return px2.A(buttonState, cycleViewModel, function3, str, (Context) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function1 function1 = (Function1) objRememberedValue;
        Modifier modifierWeight$default = RowScope.weight$default(rowScope, SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(28)), 1.0f, false, 2, null);
        boolean zChanged2 = composer.changed(buttonState.ordinal()) | composer.changed(str);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.dx2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return px2.C(buttonState, str, (COUIButton) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        AndroidView_androidKt.AndroidView(function1, modifierWeight$default, (Function1) objRememberedValue2, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}

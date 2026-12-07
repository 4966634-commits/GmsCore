package com.heytap.sports.record.details.cards.widget;

import android.content.Context;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.record.details.cards.widget.SportRecordSummaryComposeKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SportSummaryBean;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.wyk;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aU\u0010\f\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\n*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\n*\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u00020\n*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\f\u0010\u001b\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"", "Lcom/oplus/aiunit/vision/eqk;", "data", "Landroidx/compose/runtime/MutableState;", "", "moreState", "", "sourceStr", "isFold", "Lkotlin/Function0;", "", "onClick", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "value", TtmlNode.TAG_P, "(Landroidx/compose/foundation/layout/RowScope;Lcom/oplus/aiunit/vision/eqk;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "n", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/runtime/Composer;I)V", CmcdData.STREAMING_FORMAT_SS, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "text", "isValue", "u", "(Landroidx/compose/ui/text/AnnotatedString$Builder;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "foldState", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordSummaryCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordSummaryCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordSummaryComposeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 12 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,357:1\n77#2:358\n77#2:507\n1225#3,6:359\n1225#3,6:365\n1225#3,6:371\n1225#3,6:494\n1225#3,6:508\n1225#3,6:514\n955#3,6:560\n1225#3,6:639\n1225#3,6:691\n1225#3,6:697\n1225#3,6:703\n1225#3,6:709\n1225#3,6:715\n1225#3,6:721\n1225#3,6:727\n1225#3,6:733\n74#4,6:377\n80#4:411\n84#4:506\n74#4,6:520\n80#4:554\n84#4:636\n73#4,7:739\n80#4:774\n74#4,6:778\n80#4:812\n84#4:817\n74#4,6:821\n80#4:855\n84#4:860\n84#4:865\n78#5,11:383\n78#5,11:418\n78#5,11:454\n91#5:486\n91#5:492\n91#5:505\n78#5,11:526\n78#5,11:593\n91#5:630\n91#5:635\n78#5,11:650\n91#5:683\n78#5,11:746\n78#5,11:784\n91#5:816\n78#5,11:827\n91#5:859\n91#5:864\n456#6,8:394\n464#6,3:408\n456#6,8:429\n464#6,3:443\n456#6,8:465\n464#6,3:479\n467#6,3:483\n467#6,3:489\n467#6,3:502\n456#6,8:537\n464#6,3:551\n25#6:559\n456#6,8:604\n464#6,3:618\n467#6,3:627\n467#6,3:632\n456#6,8:661\n464#6,3:675\n467#6,3:680\n456#6,8:757\n464#6,3:771\n456#6,8:795\n464#6,3:809\n467#6,3:813\n456#6,8:838\n464#6,3:852\n467#6,3:856\n467#6,3:861\n3737#7,6:402\n3737#7,6:437\n3737#7,6:473\n3737#7,6:545\n3737#7,6:612\n3737#7,6:669\n3737#7,6:765\n3737#7,6:803\n3737#7,6:846\n68#8,6:412\n74#8:446\n78#8:493\n69#8,5:645\n74#8:678\n78#8:684\n154#9:447\n154#9:488\n154#9:500\n154#9:501\n154#9:586\n154#9:622\n154#9:623\n154#9:624\n154#9:625\n154#9:626\n154#9:637\n154#9:638\n154#9:679\n154#9:775\n154#9:776\n154#9:777\n154#9:818\n154#9:819\n154#9:820\n87#10,6:448\n93#10:482\n97#10:487\n87#10,6:587\n93#10:621\n97#10:631\n73#11,4:555\n77#11,20:566\n928#12,6:685\n81#13:866\n*S KotlinDebug\n*F\n+ 1 SportRecordSummaryCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordSummaryComposeKt\n*L\n69#1:358\n148#1:507\n70#1:359,6\n79#1:365,6\n82#1:371,6\n126#1:494,6\n155#1:508,6\n156#1:514,6\n164#1:560,6\n276#1:639,6\n309#1:691,6\n312#1:697,6\n313#1:703,6\n318#1:709,6\n323#1:715,6\n324#1:721,6\n326#1:727,6\n330#1:733,6\n86#1:377,6\n86#1:411\n86#1:506\n149#1:520,6\n149#1:554\n149#1:636\n334#1:739,7\n334#1:774\n335#1:778,6\n335#1:812\n335#1:817\n344#1:821,6\n344#1:855\n344#1:860\n334#1:865\n86#1:383,11\n94#1:418,11\n99#1:454,11\n99#1:486\n94#1:492\n86#1:505\n149#1:526,11\n223#1:593,11\n223#1:630\n149#1:635\n270#1:650,11\n270#1:683\n334#1:746,11\n335#1:784,11\n335#1:816\n344#1:827,11\n344#1:859\n334#1:864\n86#1:394,8\n86#1:408,3\n94#1:429,8\n94#1:443,3\n99#1:465,8\n99#1:479,3\n99#1:483,3\n94#1:489,3\n86#1:502,3\n149#1:537,8\n149#1:551,3\n164#1:559\n223#1:604,8\n223#1:618,3\n223#1:627,3\n149#1:632,3\n270#1:661,8\n270#1:675,3\n270#1:680,3\n334#1:757,8\n334#1:771,3\n335#1:795,8\n335#1:809,3\n335#1:813,3\n344#1:838,8\n344#1:852,3\n344#1:856,3\n334#1:861,3\n86#1:402,6\n94#1:437,6\n99#1:473,6\n149#1:545,6\n223#1:612,6\n270#1:669,6\n334#1:765,6\n335#1:803,6\n344#1:846,6\n94#1:412,6\n94#1:446\n94#1:493\n270#1:645,5\n270#1:678\n270#1:684\n103#1:447\n118#1:488\n133#1:500\n141#1:501\n227#1:586\n233#1:622\n234#1:623\n251#1:624\n252#1:625\n253#1:626\n264#1:637\n273#1:638\n284#1:679\n338#1:775\n339#1:776\n340#1:777\n347#1:818\n348#1:819\n349#1:820\n99#1:448,6\n99#1:482\n99#1:487\n223#1:587,6\n223#1:621\n223#1:631\n164#1:555,4\n164#1:566,20\n290#1:685,6\n70#1:866\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordSummaryComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ SportSummaryBean j;
        public final /* synthetic */ Context k;

        public b(ConstrainedLayoutReference constrainedLayoutReference, SportSummaryBean sportSummaryBean, Context context) {
            this.i = constrainedLayoutReference;
            this.j = sportSummaryBean;
            this.k = context;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.i.getEnd(), 0.0f, 0.0f, 6, null);
            if (this.j.p().invoke(this.k, Integer.valueOf(this.j.getQuantity())).length() == 0) {
                HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            }
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017c  */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean, int] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@NotNull final List<SportSummaryBean> data, @NotNull final MutableState<Boolean> moreState, @Nullable String str, @Nullable Boolean bool, @Nullable Function0<Unit> function0, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        Boolean bool2;
        int i5;
        Function0<Unit> function02;
        String str3;
        Function0<Unit> function03;
        Object objRememberedValue;
        Composer.Companion companion;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int step;
        String str4;
        int i6;
        Function0<Unit> function04;
        int i7;
        int i8;
        String str5;
        final String str6;
        final Boolean bool3;
        final Function0<Unit> function05;
        int i9;
        Function0<Unit> function06;
        int i10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(moreState, "moreState");
        Composer composerStartRestartGroup = composer.startRestartGroup(642767188);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(moreState) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                    bool2 = bool;
                    i3 |= composerStartRestartGroup.changed(bool2) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        function02 = function0;
                        i3 |= composerStartRestartGroup.changedInstance(function02) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        Alignment.Vertical vertical = null;
                        str3 = i11 == 0 ? null : str2;
                        Boolean bool4 = i4 == 0 ? null : bool2;
                        function03 = i5 == 0 ? null : function02;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(642767188, i3, -1, "com.heytap.sports.record.details.cards.widget.ComposeSummaryList (SportRecordSummaryCompose.kt:67)");
                        }
                        final LiveData<NearUIConfig.Status> liveDataP = com.heytap.health.base.resposiveui.config.a.m((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).p();
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                            objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.pnk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(SportRecordSummaryComposeKt.j(liveDataP));
                                }
                            });
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        boolean zBooleanValue = bool4 == null ? bool4.booleanValue() : m((State) objRememberedValue);
                        int i12 = !zBooleanValue ? 2 : 3;
                        int i13 = !zBooleanValue ? 8 : 9;
                        int i14 = 6;
                        if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                            composerStartRestartGroup.updateRememberedValue(moreState);
                        }
                        if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                            composerStartRestartGroup.updateRememberedValue(data);
                        }
                        ?? r14 = 0;
                        Object[] objArr = !moreState.getValue().booleanValue() && data.size() <= i13;
                        Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
                        composerStartRestartGroup.startReplaceGroup(-1064398104);
                        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, data.size()), i12);
                        int first = intProgressionStep.getFirst();
                        int last = intProgressionStep.getLast();
                        step = intProgressionStep.getStep();
                        if ((step > 0 || first > last) && (step >= 0 || last > first)) {
                            str4 = str3;
                            i6 = i3;
                            function04 = function03;
                        } else {
                            while (true) {
                                boolean z = (!moreState.getValue().booleanValue() || first + i12 < i13 || i13 >= data.size()) ? r14 : true;
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                int i15 = i13;
                                int i16 = step;
                                Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, vertical), vertical, r14, 3, vertical);
                                composerStartRestartGroup.startReplaceableGroup(733328855);
                                Alignment.Companion companion4 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), r14, composerStartRestartGroup, r14);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r14);
                                boolean z2 = r14;
                                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default2);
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
                                str4 = str3;
                                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(z2 ? 1 : 0));
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), null, z2, 3, null), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null);
                                composerStartRestartGroup.startReplaceableGroup(693286680);
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion4.getTop(), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
                                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                i6 = i3;
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                composerStartRestartGroup.startReplaceGroup(-2012871657);
                                int i17 = 0;
                                while (i17 < i12) {
                                    int i18 = first + i17;
                                    if (i18 < data.size()) {
                                        composerStartRestartGroup.startReplaceGroup(2025562661);
                                        i10 = i12;
                                        i9 = last;
                                        p(rowScopeInstance, data.get(i18), function03, composerStartRestartGroup, i14 | ((i6 >> 6) & 896), 0);
                                        function06 = function03;
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        i9 = last;
                                        function06 = function03;
                                        i10 = i12;
                                        composerStartRestartGroup.startReplaceGroup(-2012866103);
                                        n(rowScopeInstance, composerStartRestartGroup, i14);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                    i17++;
                                    last = i9;
                                    i12 = i10;
                                    function03 = function06;
                                    i14 = 6;
                                }
                                int i19 = last;
                                function04 = function03;
                                int i20 = i12;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (z) {
                                    composerStartRestartGroup.startReplaceGroup(-56677661);
                                    long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_record_detail_card, composerStartRestartGroup, 0);
                                    BoxKt.Box(BackgroundKt.background$default(boxScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(18)), Alignment.INSTANCE.getBottomCenter()), Brush.Companion.m2016verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(Color.m2058copywmQWz5c$default(jColorResource, 0.0f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m2049boximpl(jColorResource)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(-60993760);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (!z) {
                                    i7 = 1359918264;
                                    composerStartRestartGroup.startReplaceGroup(1359918264);
                                    composerStartRestartGroup.endReplaceGroup();
                                    if (first == i19) {
                                        break;
                                    }
                                    first += i16;
                                    i3 = i6;
                                    last = i19;
                                    i12 = i20;
                                    i13 = i15;
                                    step = i16;
                                    str3 = str4;
                                    function03 = function04;
                                    i14 = 6;
                                    r14 = 0;
                                    vertical = null;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1364848752);
                                    boolean z3 = (i6 & 112) == 32;
                                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.qnk
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SportRecordSummaryComposeKt.k(moreState);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    s((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            if ((moreState.getValue().booleanValue() || objArr == true) && str4 != null) {
                                composerStartRestartGroup.startReplaceGroup(1365101526);
                                BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
                                i8 = 6;
                                str5 = str4;
                                TextKt.m1514Text4IGK_g(str5, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_summary_label_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i6 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130994);
                                composerStartRestartGroup = composerStartRestartGroup;
                            } else {
                                str5 = str4;
                                i8 = 6;
                                composerStartRestartGroup.startReplaceGroup(i7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(20)), composerStartRestartGroup, i8);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Unit unit = Unit.INSTANCE;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            str6 = str5;
                            bool3 = bool4;
                            function05 = function04;
                        }
                        i7 = 1359918264;
                        composerStartRestartGroup.endReplaceGroup();
                        if (moreState.getValue().booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(1365101526);
                            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
                            i8 = 6;
                            str5 = str4;
                            TextKt.m1514Text4IGK_g(str5, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_summary_label_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i6 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130994);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(20)), composerStartRestartGroup, i8);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Unit unit2 = Unit.INSTANCE;
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            str6 = str5;
                            bool3 = bool4;
                            function05 = function04;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1365101526);
                            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
                            i8 = 6;
                            str5 = str4;
                            TextKt.m1514Text4IGK_g(str5, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_summary_label_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i6 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130994);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(20)), composerStartRestartGroup, i8);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Unit unit22 = Unit.INSTANCE;
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            str6 = str5;
                            bool3 = bool4;
                            function05 = function04;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function05 = function02;
                        str6 = str2;
                        bool3 = bool2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rnk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SportRecordSummaryComposeKt.l(data, moreState, str6, bool3, function05, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                function02 = function0;
                if ((i3 & 9363) == 9362) {
                    Alignment.Vertical vertical2 = null;
                    if (i11 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    final LiveData liveDataP2 = com.heytap.health.base.resposiveui.config.a.m((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).p();
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                    }
                    if (bool4 == null) {
                    }
                    if (!zBooleanValue) {
                    }
                    if (!zBooleanValue) {
                    }
                    int i142 = 6;
                    if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                    }
                    if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                    }
                    ?? r142 = 0;
                    if (moreState.getValue().booleanValue()) {
                        Modifier modifierWrapContentHeight$default3 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor4 = companion22.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default3);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion22.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion22.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-1064398104);
                            IntProgression intProgressionStep2 = RangesKt.step(RangesKt.until(0, data.size()), i12);
                            int first2 = intProgressionStep2.getFirst();
                            int last2 = intProgressionStep2.getLast();
                            step = intProgressionStep2.getStep();
                            if (step > 0) {
                                str4 = str3;
                                i6 = i3;
                                function04 = function03;
                                i7 = 1359918264;
                                composerStartRestartGroup.endReplaceGroup();
                                if (moreState.getValue().booleanValue()) {
                                }
                            } else {
                                str4 = str3;
                                i6 = i3;
                                function04 = function03;
                                i7 = 1359918264;
                                composerStartRestartGroup.endReplaceGroup();
                                if (moreState.getValue().booleanValue()) {
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            bool2 = bool;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            function02 = function0;
            if ((i3 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        str2 = str;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        bool2 = bool;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        function02 = function0;
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final boolean j(LiveData liveData) {
        return liveData.getValue() == NearUIConfig.Status.FOLD;
    }

    public static final Unit k(MutableState mutableState) {
        mutableState.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final Unit l(List list, MutableState mutableState, String str, Boolean bool, Function0 function0, int i, int i2, Composer composer, int i3) {
        i(list, mutableState, str, bool, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean m(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n(RowScope rowScope, Composer composer, final int i) {
        int i2;
        final RowScope rowScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(57962298);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            rowScope2 = rowScope;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(57962298, i2, -1, "com.heytap.sports.record.details.cards.widget.EmptyItem (SportRecordSummaryCompose.kt:261)");
            }
            rowScope2 = rowScope;
            BoxKt.Box(RowScope.weight$default(rowScope2, SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(1)), 1.0f, false, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.tnk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordSummaryComposeKt.o(rowScope2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o(RowScope rowScope, int i, Composer composer, int i2) {
        n(rowScope, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03f8  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(final RowScope rowScope, final SportSummaryBean sportSummaryBean, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function02;
        final Function0<Unit> function03;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean zChangedInstance;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Object objRememberedValue5;
        char c;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Composer composer2;
        final Function0<Unit> function04;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(337496213);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(sportSummaryBean) ? 32 : 16;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                function02 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                function03 = i4 == 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(337496213, i3, -1, "com.heytap.sports.record.details.cards.widget.LayoutItem (SportRecordSummaryCompose.kt:146)");
                }
                final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(RowScope.weight$default(rowScope, companion2, 1.0f, false, 2, null), null, false, 3, null);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                zChangedInstance = ((i3 & 896) != 256) | composerStartRestartGroup.changedInstance(sportSummaryBean);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.unk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportRecordSummaryComposeKt.q(sportSummaryBean, function03);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentHeight$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
                Alignment.Companion companion3 = Alignment.INSTANCE;
                Alignment.Horizontal start = companion3.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), start, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion2, null, false, 3, null), null, false, 3, null);
                composerStartRestartGroup.startReplaceableGroup(-270267587);
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Measurer();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final Measurer measurer = (Measurer) objRememberedValue3;
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue4;
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 != companion.getEmpty()) {
                    c = 2;
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    c = 2;
                }
                composerStartRestartGroup.endReplaceableGroup();
                Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue5, measurer, composerStartRestartGroup, 4544);
                MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                final int i5 = 6;
                Function0<Unit> function05 = function03;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierWrapContentHeight$default2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                    }
                }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Composable
                    public final void invoke(@Nullable Composer composer3, int i6) {
                        if (((i6 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer3.startReplaceGroup(-1730659405);
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        Object objRememberedValue6 = composer3.rememberedValue();
                        Composer.Companion companion6 = Composer.INSTANCE;
                        if (objRememberedValue6 == companion6.getEmpty()) {
                            objRememberedValue6 = SportRecordSummaryComposeKt.a.i;
                            composer3.updateRememberedValue(objRememberedValue6);
                        }
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(companion5, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                        composer3.startReplaceableGroup(693286680);
                        Arrangement.Horizontal start2 = Arrangement.INSTANCE.getStart();
                        Alignment.Companion companion7 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start2, companion7.getTop(), composer3, 0);
                        composer3.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion8.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
                        if (composer3.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion8.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap2, companion8.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion8.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                        composer3.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        composer3.startReplaceGroup(-1747354886);
                        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                        String strInvoke = sportSummaryBean.q().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity()));
                        int i7 = AnnotatedString.Builder.$stable;
                        SportRecordSummaryComposeKt.u(builder, strInvoke, true, composer3, i7 | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                        AnnotatedString annotatedString = builder.toAnnotatedString();
                        composer3.endReplaceGroup();
                        TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                        composer3.startReplaceGroup(-1747344917);
                        AnnotatedString.Builder builder2 = new AnnotatedString.Builder(0, 1, null);
                        SportRecordSummaryComposeKt.u(builder2, sportSummaryBean.p().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity())), false, composer3, i7, 2);
                        AnnotatedString annotatedString2 = builder2.toAnnotatedString();
                        composer3.endReplaceGroup();
                        float f = 2;
                        SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 sportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 = this;
                        TextKt.m1515TextIbK3jfQ(annotatedString2, rowScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 6, null), companion7.getBottom()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253948);
                        Composer composer4 = composer3;
                        if (sportSummaryBean.getSubValue().length() > 0) {
                            composer4.startReplaceGroup(1667223051);
                            composer4.startReplaceGroup(-1747332534);
                            AnnotatedString.Builder builder3 = new AnnotatedString.Builder(0, 1, null);
                            SportRecordSummaryComposeKt.u(builder3, sportSummaryBean.l().invoke(composer4.consume(AndroidCompositionLocals_androidKt.getLocalContext())) + sportSummaryBean.getSubValue(), true, composer4, i7 | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                            AnnotatedString annotatedString3 = builder3.toAnnotatedString();
                            composer3.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                            composer3.startReplaceGroup(-1747323538);
                            AnnotatedString.Builder builder4 = new AnnotatedString.Builder(0, 1, null);
                            sportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 = this;
                            SportRecordSummaryComposeKt.u(builder4, sportSummaryBean.m().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity())), false, composer3, i7, 2);
                            AnnotatedString annotatedString4 = builder4.toAnnotatedString();
                            composer3.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString4, rowScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 6, null), companion7.getBottom()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253948);
                            composer4 = composer3;
                        } else {
                            composer4.startReplaceGroup(1660002686);
                        }
                        composer4.endReplaceGroup();
                        composer4.endReplaceableGroup();
                        composer4.endNode();
                        composer4.endReplaceableGroup();
                        composer4.endReplaceableGroup();
                        if (sportSummaryBean.getIsBest() && rfa.a().r()) {
                            composer4.startReplaceGroup(-1729033394);
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sport_data_arrow, composer4, 0);
                            Modifier modifierB = hw0.b(companion5);
                            boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changedInstance(sportSummaryBean) | composer4.changedInstance(context);
                            Object objRememberedValue7 = composer4.rememberedValue();
                            if (zChanged || objRememberedValue7 == companion6.getEmpty()) {
                                objRememberedValue7 = new SportRecordSummaryComposeKt.b(constrainedLayoutReferenceComponent1, sportSummaryBean, context);
                                composer4.updateRememberedValue(objRememberedValue7);
                            }
                            float f2 = 16;
                            ImageKt.Image(painterPainterResource, "", PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(constraintLayoutScope2.constrainAs(modifierB, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue7), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(4), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
                            composer4 = composer3;
                        } else {
                            composer4.startReplaceGroup(-1737005726);
                        }
                        composer4.endReplaceGroup();
                        composer4.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            function0Component2.invoke();
                        }
                    }
                }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion2, null, false, 3, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f = 16;
                ImageKt.Image(PainterResources_androidKt.painterResource(sportSummaryBean.getIcon(), composerStartRestartGroup, 0), "", rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion3.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                TextKt.m1514Text4IGK_g(sportSummaryBean.o().invoke(context, Integer.valueOf(sportSummaryBean.getQuantity())), rowScopeInstance.align(companion2, companion3.getCenterVertically()), ColorResources_androidKt.colorResource(R$color.sports_summary_label_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                composer2 = composerStartRestartGroup;
                if (sportSummaryBean.getIsBest()) {
                    composer2.startReplaceGroup(1784009171);
                } else {
                    composer2.startReplaceGroup(1793535068);
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_best_record, composer2, 0), "", rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion3.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                    composer2 = composer2;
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
                function04 = function05;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function04 = function02;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vnk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordSummaryComposeKt.r(rowScope, sportSummaryBean, function04, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        function02 = function0;
        if ((i3 & 147) == 146) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            final Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion22 = Modifier.INSTANCE;
            Modifier modifierWrapContentHeight$default3 = SizeKt.wrapContentHeight$default(RowScope.weight$default(rowScope, companion22, 1.0f, false, 2, null), null, false, 3, null);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
            zChangedInstance = ((i3 & 896) != 256) | composerStartRestartGroup.changedInstance(sportSummaryBean);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.unk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordSummaryComposeKt.q(sportSummaryBean, function03);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentHeight$default3, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue2, 28, null);
                Alignment.Companion companion32 = Alignment.INSTANCE;
                Alignment.Horizontal start2 = companion32.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), start2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor3 = companion42.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion42.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion42.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion42.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierWrapContentHeight$default22 = SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion22, null, false, 3, null), null, false, 3, null);
                    composerStartRestartGroup.startReplaceableGroup(-270267587);
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final Measurer measurer2 = (Measurer) objRememberedValue3;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == companion.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objRememberedValue4;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 != companion.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy2 = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope2, (MutableState<Boolean>) objRememberedValue5, measurer2, composerStartRestartGroup, 4544);
                    MeasurePolicy measurePolicyComponent12 = pairRememberConstraintLayoutMeasurePolicy2.component1();
                    final Function0 function0Component22 = pairRememberConstraintLayoutMeasurePolicy2.component2();
                    final int i52 = 6;
                    Function0<Unit> function052 = function03;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierWrapContentHeight$default22, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                            ToolingUtilsKt.setDesignInfoProvider(semantics, measurer2);
                        }
                    }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.record.details.cards.widget.SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Composable
                        public final void invoke(@Nullable Composer composer3, int i6) {
                            if (((i6 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                            constraintLayoutScope2.reset();
                            ConstraintLayoutScope constraintLayoutScope22 = constraintLayoutScope2;
                            composer3.startReplaceGroup(-1730659405);
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope22.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier.Companion companion5 = Modifier.INSTANCE;
                            Object objRememberedValue6 = composer3.rememberedValue();
                            Composer.Companion companion6 = Composer.INSTANCE;
                            if (objRememberedValue6 == companion6.getEmpty()) {
                                objRememberedValue6 = SportRecordSummaryComposeKt.a.i;
                                composer3.updateRememberedValue(objRememberedValue6);
                            }
                            Modifier modifierConstrainAs = constraintLayoutScope22.constrainAs(companion5, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                            composer3.startReplaceableGroup(693286680);
                            Arrangement.Horizontal start22 = Arrangement.INSTANCE.getStart();
                            Alignment.Companion companion7 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(start22, companion7.getTop(), composer3, 0);
                            composer3.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap22 = composer3.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor22 = companion8.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
                            if (composer3.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor22);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
                            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion8.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap22, companion8.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion8.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                            composer3.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composer3.startReplaceGroup(-1747354886);
                            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                            String strInvoke = sportSummaryBean.q().invoke(context2, Integer.valueOf(sportSummaryBean.getQuantity()));
                            int i7 = AnnotatedString.Builder.$stable;
                            SportRecordSummaryComposeKt.u(builder, strInvoke, true, composer3, i7 | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                            AnnotatedString annotatedString = builder.toAnnotatedString();
                            composer3.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                            composer3.startReplaceGroup(-1747344917);
                            AnnotatedString.Builder builder2 = new AnnotatedString.Builder(0, 1, null);
                            SportRecordSummaryComposeKt.u(builder2, sportSummaryBean.p().invoke(context2, Integer.valueOf(sportSummaryBean.getQuantity())), false, composer3, i7, 2);
                            AnnotatedString annotatedString2 = builder2.toAnnotatedString();
                            composer3.endReplaceGroup();
                            float f2 = 2;
                            SportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 sportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 = this;
                            TextKt.m1515TextIbK3jfQ(annotatedString2, rowScopeInstance2.align(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 6, null), companion7.getBottom()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253948);
                            Composer composer4 = composer3;
                            if (sportSummaryBean.getSubValue().length() > 0) {
                                composer4.startReplaceGroup(1667223051);
                                composer4.startReplaceGroup(-1747332534);
                                AnnotatedString.Builder builder3 = new AnnotatedString.Builder(0, 1, null);
                                SportRecordSummaryComposeKt.u(builder3, sportSummaryBean.l().invoke(composer4.consume(AndroidCompositionLocals_androidKt.getLocalContext())) + sportSummaryBean.getSubValue(), true, composer4, i7 | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                                AnnotatedString annotatedString3 = builder3.toAnnotatedString();
                                composer3.endReplaceGroup();
                                TextKt.m1515TextIbK3jfQ(annotatedString3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253950);
                                composer3.startReplaceGroup(-1747323538);
                                AnnotatedString.Builder builder4 = new AnnotatedString.Builder(0, 1, null);
                                sportRecordSummaryComposeKt$LayoutItem$lambda$25$$inlined$ConstraintLayout$2 = this;
                                SportRecordSummaryComposeKt.u(builder4, sportSummaryBean.m().invoke(context2, Integer.valueOf(sportSummaryBean.getQuantity())), false, composer3, i7, 2);
                                AnnotatedString annotatedString4 = builder4.toAnnotatedString();
                                composer3.endReplaceGroup();
                                TextKt.m1515TextIbK3jfQ(annotatedString4, rowScopeInstance2.align(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 6, null), companion7.getBottom()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, null, composer3, 0, ConfigPackage.FRAME_SIZE_4, 253948);
                                composer4 = composer3;
                            } else {
                                composer4.startReplaceGroup(1660002686);
                            }
                            composer4.endReplaceGroup();
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            if (sportSummaryBean.getIsBest() && rfa.a().r()) {
                                composer4.startReplaceGroup(-1729033394);
                                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sport_data_arrow, composer4, 0);
                                Modifier modifierB = hw0.b(companion5);
                                boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changedInstance(sportSummaryBean) | composer4.changedInstance(context2);
                                Object objRememberedValue7 = composer4.rememberedValue();
                                if (zChanged || objRememberedValue7 == companion6.getEmpty()) {
                                    objRememberedValue7 = new SportRecordSummaryComposeKt.b(constrainedLayoutReferenceComponent1, sportSummaryBean, context2);
                                    composer4.updateRememberedValue(objRememberedValue7);
                                }
                                float f22 = 16;
                                ImageKt.Image(painterPainterResource, "", PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(constraintLayoutScope22.constrainAs(modifierB, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue7), Dp.m4370constructorimpl(f22)), Dp.m4370constructorimpl(f22)), Dp.m4370constructorimpl(4), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
                                composer4 = composer3;
                            } else {
                                composer4.startReplaceGroup(-1737005726);
                            }
                            composer4.endReplaceGroup();
                            composer4.endReplaceGroup();
                            if (constraintLayoutScope2.getHelpersHashCode() != helpersHashCode) {
                                function0Component22.invoke();
                            }
                        }
                    }), measurePolicyComponent12, composerStartRestartGroup, 48, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion22, null, false, 3, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion32.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion42.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        float f2 = 16;
                        ImageKt.Image(PainterResources_androidKt.painterResource(sportSummaryBean.getIcon(), composerStartRestartGroup, 0), "", rowScopeInstance2.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion22, Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), companion32.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                        TextKt.m1514Text4IGK_g(sportSummaryBean.o().invoke(context2, Integer.valueOf(sportSummaryBean.getQuantity())), rowScopeInstance2.align(companion22, companion32.getCenterVertically()), ColorResources_androidKt.colorResource(R$color.sports_summary_label_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                        composer2 = composerStartRestartGroup;
                        if (sportSummaryBean.getIsBest()) {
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
                        }
                        function04 = function052;
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit q(SportSummaryBean sportSummaryBean, Function0 function0) {
        if (sportSummaryBean.getIsBest() && function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(RowScope rowScope, SportSummaryBean sportSummaryBean, Function0 function0, int i, int i2, Composer composer, int i3) {
        p(rowScope, sportSummaryBean, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2072860643);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072860643, i2, -1, "com.heytap.sports.record.details.cards.widget.MoreButton (SportRecordSummaryCompose.kt:268)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(30));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM589height3ABfNKs, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null);
            Alignment topCenter = Alignment.INSTANCE.getTopCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_bt_summary_list_more, composerStartRestartGroup, 0), "", SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(24)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 432, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.snk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordSummaryComposeKt.t(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(Function0 function0, int i, Composer composer, int i2) {
        s(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(final AnnotatedString.Builder builder, String str, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        boolean z2;
        SpanStyle spanStyle;
        int iPushStyle;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(958451190);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(builder) : composerStartRestartGroup.changedInstance(builder) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(958451190, i3, -1, "com.heytap.sports.record.details.cards.widget.TextStyle (SportRecordSummaryCompose.kt:289)");
                }
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(277116882);
                    spanStyle = new SpanStyle(ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.e(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(276957201);
                    spanStyle = new SpanStyle(ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(24), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null);
                    composerStartRestartGroup.endReplaceGroup();
                }
                iPushStyle = builder.pushStyle(spanStyle);
                try {
                    builder.append(str);
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } catch (Throwable th) {
                    builder.pop(iPushStyle);
                    throw th;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final String str3 = str2;
                final boolean z3 = z2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.onk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordSummaryComposeKt.v(builder, str3, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        z2 = z;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (z2) {
            }
            iPushStyle = builder.pushStyle(spanStyle);
            builder.append(str);
            Unit unit2 = Unit.INSTANCE;
            builder.pop(iPushStyle);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit v(AnnotatedString.Builder builder, String str, boolean z, int i, int i2, Composer composer, int i3) {
        u(builder, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}

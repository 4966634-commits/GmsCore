package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R=\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/k7n;", "Lcom/oplus/aiunit/vision/qc9;", "<init>", "()V", "", TtmlNode.TAG_P, "()I", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/compose/runtime/Composer;I)V", "b", "Ljava/lang/Integer;", "getTitleRes", "()Ljava/lang/Integer;", "y", "(Ljava/lang/Integer;)V", "titleRes", "", "c", "[Ljava/lang/Integer;", "getContent", "()[Ljava/lang/Integer;", "w", "([Ljava/lang/Integer;)V", DataCollection.CONTENT, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "d", "Lkotlin/jvm/functions/Function1;", "isTitle", "()Lkotlin/jvm/functions/Function1;", "x", "(Lkotlin/jvm/functions/Function1;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextOnlyHelpPageCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextOnlyHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/TextOnlyHelpPageCompose\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,45:1\n154#2:46\n154#2:53\n1225#3,6:47\n*S KotlinDebug\n*F\n+ 1 TextOnlyHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/TextOnlyHelpPageCompose\n*L\n29#1:46\n39#1:53\n31#1:47,6\n*E\n"})
/* loaded from: classes7.dex */
public class k7n extends qc9 {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Integer titleRes;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Integer[] content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Integer, Boolean> isTitle = new Function1() { // from class: com.oplus.aiunit.vision.h7n
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(k7n.v(((Integer) obj).intValue()));
        }
    };

    public static final Unit t(final Integer[] numArr, final k7n k7nVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, numArr.length, null, null, ComposableLambdaKt.composableLambdaInstance(-1128650372, true, new Function4() { // from class: com.oplus.aiunit.vision.j7n
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return k7n.u(this.i, numArr, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(k7n k7nVar, Integer[] numArr, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if ((i2 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1128650372, i2, -1, "com.heytap.sports.record.details.widget.TextOnlyHelpPageCompose.LayoutContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextOnlyHelpPageCompose.kt:32)");
            }
            boolean zBooleanValue = k7nVar.isTitle.invoke(Integer.valueOf(i)).booleanValue();
            k7nVar.i(zBooleanValue, StringResources_androidKt.stringResource(numArr[i].intValue(), composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(zBooleanValue ? 30 : 8), 0.0f, 0.0f, 13, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean v(int i) {
        return i % 2 == 0;
    }

    @Override // com.oplus.aiunit.vision.qc9
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void h(@Nullable Composer composer, int i) {
        composer.startReplaceGroup(386634275);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(386634275, i, -1, "com.heytap.sports.record.details.widget.TextOnlyHelpPageCompose.LayoutContent (TextOnlyHelpPageCompose.kt:23)");
        }
        final Integer[] numArr = this.content;
        if (numArr == null) {
            composer.startReplaceGroup(-880516623);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-880516622);
            float f = 24;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(34), 2, null), 0.0f, 1, null);
            boolean zChangedInstance = composer.changedInstance(numArr) | composer.changedInstance(this);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.i7n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return k7n.t(numArr, this, (LazyListScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            LazyDslKt.LazyColumn(modifierFillMaxHeight$default, null, null, false, null, null, null, false, (Function1) objRememberedValue, composer, 6, 254);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.oplus.aiunit.vision.qc9
    public int p() {
        Integer num = this.titleRes;
        return num != null ? num.intValue() : com.heytap.sports.R$string.sports_running_posture_card_help_page_title;
    }

    public final void w(@Nullable Integer[] numArr) {
        this.content = numArr;
    }

    public final void x(@NotNull Function1<? super Integer, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.isTitle = function1;
    }

    public final void y(@Nullable Integer num) {
        this.titleRes = num;
    }
}

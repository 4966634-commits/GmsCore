package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.view.BounceNestedScrollView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a:\u0010\u000f\u001a\u00020\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "", "isHomeAsUpEnabled", "", "titleStr", "", "n", "(Landroidx/appcompat/app/AppCompatActivity;ZLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/MutableState;", "", "scrollY", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/compose/runtime/MutableState;Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lcom/oplus/aiunit/vision/b5c;", "messageItem", "r", "(Lcom/oplus/aiunit/vision/b5c;Landroidx/compose/runtime/Composer;I)V", "health_base_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthComposeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthComposeView.kt\ncom/heytap/health/healthbase/view/HealthComposeViewKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,166:1\n154#2:167\n154#2:198\n1225#3,6:168\n1225#3,6:174\n1225#3,6:180\n1225#3,6:186\n1225#3,6:192\n1225#3,6:200\n1099#4:199\n*S KotlinDebug\n*F\n+ 1 HealthComposeView.kt\ncom/heytap/health/healthbase/view/HealthComposeViewKt\n*L\n36#1:167\n100#1:198\n38#1:168,6\n46#1:174,6\n68#1:180,6\n73#1:186,6\n81#1:192,6\n154#1:200,6\n131#1:199\n*E\n"})
/* loaded from: classes10.dex */
public final class pt8 {
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010b  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@Nullable final MutableState<Integer> mutableState, @NotNull final AppCompatActivity attachedActivity, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean zChangedInstance;
        Object objRememberedValue2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(92854704);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && composerStartRestartGroup.changed(mutableState)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(attachedActivity) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    mutableState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    i3 &= -15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(92854704, i3, -1, "com.heytap.health.healthbase.view.BounceNestedScrollView (HealthComposeView.kt:66)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(mutableState);
                }
                Modifier modifierClipToBounds = ClipKt.clipToBounds(Modifier.INSTANCE);
                zChangedInstance = composerStartRestartGroup.changedInstance(attachedActivity);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ht8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return pt8.m(attachedActivity, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                zChangedInstance2 = composerStartRestartGroup.changedInstance(attachedActivity) | ((i3 & 896) != 256) | ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(mutableState)) || (i3 & 6) == 4);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.it8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return pt8.j(attachedActivity, mutableState, content, (BounceNestedScrollView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                AndroidView_androidKt.AndroidView(function1, modifierClipToBounds, (Function1) objRememberedValue3, composerStartRestartGroup, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                Modifier modifierClipToBounds2 = ClipKt.clipToBounds(Modifier.INSTANCE);
                zChangedInstance = composerStartRestartGroup.changedInstance(attachedActivity);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ht8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return pt8.m(attachedActivity, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    Function1 function12 = (Function1) objRememberedValue2;
                    if (((i3 & 14) ^ 6) <= 4) {
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(attachedActivity) | ((i3 & 896) != 256) | ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(mutableState)) || (i3 & 6) == 4);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.it8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return pt8.j(attachedActivity, mutableState, content, (BounceNestedScrollView) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            AndroidView_androidKt.AndroidView(function12, modifierClipToBounds2, (Function1) objRememberedValue3, composerStartRestartGroup, 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                    } else {
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(attachedActivity) | ((i3 & 896) != 256) | ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(mutableState)) || (i3 & 6) == 4);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                        }
                    }
                }
            }
        }
        final MutableState<Integer> mutableState2 = mutableState;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jt8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pt8.l(mutableState2, attachedActivity, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j(AppCompatActivity appCompatActivity, MutableState mutableState, final Function2 function2, BounceNestedScrollView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getChildCount() <= 0) {
            ComposeView composeView = new ComposeView(appCompatActivity, null, 0, 6, null);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-823331771, true, new Function2() { // from class: com.oplus.aiunit.vision.ot8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pt8.k(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
            it.addView(composeView, 0);
        }
        if (((Number) mutableState.getValue()).intValue() != 0) {
            it.scrollTo(0, ((Number) mutableState.getValue()).intValue());
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit k(Function2 function2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-823331771, i, -1, "com.heytap.health.healthbase.view.BounceNestedScrollView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HealthComposeView.kt:84)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(MutableState mutableState, AppCompatActivity appCompatActivity, Function2 function2, int i, int i2, Composer composer, int i3) {
        i(mutableState, appCompatActivity, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final BounceNestedScrollView m(AppCompatActivity appCompatActivity, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BounceNestedScrollView bounceNestedScrollView = new BounceNestedScrollView(appCompatActivity);
        bounceNestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return bounceNestedScrollView;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n(@NotNull final AppCompatActivity attachedActivity, final boolean z, @NotNull final String titleStr, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1235865859);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(titleStr) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235865859, i2, -1, "com.heytap.health.healthbase.view.COUIToolbarTitle (HealthComposeView.kt:34)");
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(attachedActivity);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.kt8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pt8.o(attachedActivity, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(attachedActivity) | ((i2 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.lt8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pt8.p(titleStr, attachedActivity, z, (COUIToolbar) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, null, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mt8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pt8.q(attachedActivity, z, titleStr, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIToolbar o(AppCompatActivity appCompatActivity, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIToolbar cOUIToolbar = new COUIToolbar(appCompatActivity);
        cOUIToolbar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return cOUIToolbar;
    }

    public static final Unit p(String str, AppCompatActivity appCompatActivity, boolean z, COUIToolbar it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setTitle(str);
        appCompatActivity.setSupportActionBar(it);
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(z);
        }
        return Unit.INSTANCE;
    }

    public static final Unit q(AppCompatActivity appCompatActivity, boolean z, String str, int i, Composer composer, int i2) {
        n(appCompatActivity, z, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(@NotNull final b5c messageItem, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(messageItem, "messageItem");
        Composer composerStartRestartGroup = composer.startRestartGroup(155463659);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(messageItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(155463659, i2, -1, "com.heytap.health.healthbase.view.ColumnMessageItem (HealthComposeView.kt:98)");
            }
            if (Dp.m4375equalsimpl0(messageItem.getMarginTop(), Dp.m4370constructorimpl(0))) {
                composerStartRestartGroup.startReplaceGroup(1440130295);
            } else {
                composerStartRestartGroup.startReplaceGroup(1443228590);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, messageItem.getMarginTop()), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(messageItem.getText(), (Modifier) null, messageItem.getColor(), messageItem.getAndroidx.media3.extractor.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String(), (FontStyle) null, (FontWeight) null, messageItem.getAndroidx.media3.extractor.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 130994);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nt8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pt8.s(messageItem, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit s(b5c b5cVar, int i, Composer composer, int i2) {
        r(b5cVar, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}

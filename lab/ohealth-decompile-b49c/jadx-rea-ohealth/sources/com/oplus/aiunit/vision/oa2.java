package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aX\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0019\b\u0002\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "text", "Landroidx/compose/ui/Modifier;", "modifier", "", "attr", "", "enabled", "Lkotlin/Function1;", "Lcom/coui/appcompat/button/COUIButton;", "", "Lkotlin/ExtensionFunctionType;", "more", "Landroid/view/View$OnClickListener;", "click", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;IZLkotlin/jvm/functions/Function1;Landroid/view/View$OnClickListener;Landroidx/compose/runtime/Composer;II)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIButton.kt\ncom/heytap/sporthealth/blib/compose/composable/COUIButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n154#2:34\n154#2:35\n1116#3,6:36\n1116#3,6:42\n1116#3,6:48\n*S KotlinDebug\n*F\n+ 1 COUIButton.kt\ncom/heytap/sporthealth/blib/compose/composable/COUIButtonKt\n*L\n16#1:34\n17#1:35\n20#1:36,6\n25#1:42,6\n26#1:48,6\n*E\n"})
/* loaded from: classes10.dex */
public final class oa2 {
    /* JADX WARN: Removed duplicated region for block: B:105:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull final String text, @Nullable Modifier modifier, int i, boolean z, @Nullable Function1<? super COUIButton, Unit> function1, @NotNull final View.OnClickListener click, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        boolean z2;
        int i7;
        final Function1<? super COUIButton, Unit> function12;
        Modifier modifierM589height3ABfNKs;
        int i8;
        final int i9;
        final boolean z3;
        boolean z4;
        Object objRememberedValue;
        boolean zChangedInstance;
        Object objRememberedValue2;
        final int i10;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(click, "click");
        Composer composerStartRestartGroup = composer.startRestartGroup(1155714205);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) != 0) {
                if ((i3 & 4) == 0) {
                    i5 = i;
                    int i12 = composerStartRestartGroup.changed(i5) ? 256 : 128;
                    i4 |= i12;
                } else {
                    i5 = i;
                }
                i4 |= i12;
            } else {
                i5 = i;
            }
            i6 = i3 & 8;
            if (i6 == 0) {
                i4 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    z2 = z;
                    i4 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
                }
                i7 = i3 & 16;
                if (i7 == 0) {
                    if ((i2 & 24576) == 0) {
                        function12 = function1;
                        i4 |= composerStartRestartGroup.changedInstance(function12) ? 16384 : 8192;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(click) ? 131072 : 65536;
                    }
                    if ((i4 & 74899) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            modifierM589height3ABfNKs = i11 == 0 ? SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(220)), Dp.m4370constructorimpl(44)) : modifier2;
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                i5 = com.support.appcompat.R$attr.couiSmallButtonColorStyle;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            }
                            if (i7 == 0) {
                                composerStartRestartGroup.startReplaceableGroup(1849434622);
                                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ka2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return oa2.f((COUIButton) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i8 = i4;
                                function12 = (Function1) objRememberedValue3;
                            } else {
                                i8 = i4;
                            }
                            i9 = i5;
                            z3 = z2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            modifierM589height3ABfNKs = modifier2;
                            z3 = z2;
                            i8 = i4;
                            i9 = i5;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1155714205, i8, -1, "com.heytap.sporthealth.blib.compose.composable.COUIButton (COUIButton.kt:21)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        z4 = (((i8 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) <= 256 && composerStartRestartGroup.changed(i9)) || (i8 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.la2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return oa2.g(i9, (Context) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function13 = (Function1) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1224400529);
                        zChangedInstance = ((i8 & 14) != 4) | ((i8 & 7168) != 2048) | ((57344 & i8) == 16384) | composerStartRestartGroup.changedInstance(click);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ma2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return oa2.h(text, z3, function12, click, (COUIButton) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifier4 = modifierM589height3ABfNKs;
                        AndroidView_androidKt.AndroidView(function13, modifier4, (Function1) objRememberedValue2, composerStartRestartGroup, i8 & 112, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i10 = i9;
                        modifier3 = modifier4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        i10 = i5;
                        z3 = z2;
                    }
                    final Function1<? super COUIButton, Unit> function14 = function12;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.na2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return oa2.i(text, modifier3, i10, z3, function14, click, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                function12 = function1;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i4 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i11 == 0) {
                        }
                        if ((i3 & 4) != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        i9 = i5;
                        z3 = z2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        if (((i8 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) <= 256) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (z4) {
                                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.la2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return oa2.g(i9, (Context) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                Function1 function132 = (Function1) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                zChangedInstance = ((i8 & 14) != 4) | ((i8 & 7168) != 2048) | ((57344 & i8) == 16384) | composerStartRestartGroup.changedInstance(click);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChangedInstance) {
                                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ma2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return oa2.h(text, z3, function12, click, (COUIButton) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    Modifier modifier42 = modifierM589height3ABfNKs;
                                    AndroidView_androidKt.AndroidView(function132, modifier42, (Function1) objRememberedValue2, composerStartRestartGroup, i8 & 112, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    i10 = i9;
                                    modifier3 = modifier42;
                                }
                            }
                        } else {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (z4) {
                            }
                        }
                    }
                }
                final Function1 function142 = function12;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            z2 = z;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            function12 = function1;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i4 & 74899) == 74898) {
            }
            final Function1 function1422 = function12;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) != 0) {
        }
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        z2 = z;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        function12 = function1;
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i4 & 74899) == 74898) {
        }
        final Function1 function14222 = function12;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit f(COUIButton cOUIButton) {
        Intrinsics.checkNotNullParameter(cOUIButton, "<this>");
        return Unit.INSTANCE;
    }

    public static final COUIButton g(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new COUIButton(context, null, i);
    }

    public static final Unit h(String str, boolean z, Function1 function1, View.OnClickListener onClickListener, COUIButton it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(str);
        it.setEnabled(z);
        function1.invoke(it);
        it.setOnClickListener(onClickListener);
        return Unit.INSTANCE;
    }

    public static final Unit i(String str, Modifier modifier, int i, boolean z, Function1 function1, View.OnClickListener onClickListener, int i2, int i3, Composer composer, int i4) {
        e(str, modifier, i, z, function1, onClickListener, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}

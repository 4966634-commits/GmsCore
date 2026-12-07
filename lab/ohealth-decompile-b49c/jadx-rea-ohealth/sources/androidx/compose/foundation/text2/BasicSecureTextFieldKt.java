package androidx.compose.foundation.text2;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.CodepointTransformationKt;
import androidx.compose.foundation.text2.input.ImeActionHandler;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.InputTransformationKt;
import androidx.compose.foundation.text2.input.TextFieldLineLimits;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.TextObfuscationMode;
import androidx.compose.foundation.text2.input.internal.StateSyncingModifierKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Density;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001aÔ\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u001928\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u001c\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001b¢\u0006\u0002\b\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aè\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00030,2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u001928\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u001c\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001b¢\u0006\u0002\b\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a \u0010/\u001a\u00020\u00032\u0011\u00100\u001a\r\u0012\u0004\u0012\u00020\u00030\u001d¢\u0006\u0002\b1H\u0003¢\u0006\u0002\u00102\u001a\u0010\u00103\u001a\u0002042\u0006\u0010\b\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065²\u0006\n\u00106\u001a\u000207X\u008a\u008e\u0002"}, d2 = {"LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS", "", "BasicSecureTextField", "", "state", "Landroidx/compose/foundation/text2/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "onSubmit", "Landroidx/compose/foundation/text2/input/ImeActionHandler;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "textObfuscationMode", "Landroidx/compose/foundation/text2/input/TextObfuscationMode;", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "enabled", "", "inputTransformation", "Landroidx/compose/foundation/text2/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "Lkotlin/ExtensionFunctionType;", "decorator", "Landroidx/compose/foundation/text2/TextFieldDecorator;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "BasicSecureTextField-mMrxcSU", "(Landroidx/compose/foundation/text2/input/TextFieldState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text2/input/ImeActionHandler;IIIZLandroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text2/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "value", "", "onValueChange", "Lkotlin/Function1;", "BasicSecureTextField-TLP4tmw", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text2/input/ImeActionHandler;IIIZLandroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text2/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "DisableCutCopy", DataCollection.CONTENT, "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "KeyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "foundation_release", "valueWithSelection", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text2/BasicSecureTextFieldKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,523:1\n25#2:524\n25#2:531\n25#2:548\n36#2:559\n36#2:567\n1116#3,6:525\n1116#3,6:532\n1116#3,6:538\n1116#3,3:549\n1119#3,3:555\n1116#3,6:560\n1116#3,6:568\n487#4,4:544\n491#4,2:552\n495#4:558\n487#5:554\n74#6:566\n81#7:574\n107#7,2:575\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text2/BasicSecureTextFieldKt\n*L\n159#1:524\n169#1:531\n282#1:548\n283#1:559\n493#1:567\n159#1:525,6\n169#1:532,6\n184#1:538,6\n282#1:549,3\n282#1:555,3\n283#1:560,6\n493#1:568,6\n282#1:544,4\n282#1:552,2\n282#1:558\n282#1:554\n492#1:566\n169#1:574\n169#1:575,2\n*E\n"})
/* loaded from: classes.dex */
public final class BasicSecureTextFieldKt {
    private static final long LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS = 1500;

    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
    /* renamed from: BasicSecureTextField-TLP4tmw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1060BasicSecureTextFieldTLP4tmw(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable Modifier modifier, @Nullable ImeActionHandler imeActionHandler, int i, int i2, int i3, boolean z, @Nullable InputTransformation inputTransformation, @Nullable TextStyle textStyle, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, @Nullable TextFieldDecorator textFieldDecorator, @Nullable ScrollState scrollState, @Nullable Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        ImeActionHandler imeActionHandler2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iM4100getPasswordPjHm6EE;
        int i14;
        boolean z2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iM1090getRevealLastTypedpyid5Pk;
        TextStyle textStyle2;
        ImeActionHandler imeActionHandler3;
        boolean z3;
        Brush solidColor;
        TextFieldDecorator textFieldDecorator2;
        ScrollState scrollStateRememberScrollState;
        int i27;
        Modifier modifier3;
        MutableInteractionSource mutableInteractionSource2;
        int i28;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function22;
        Brush brush2;
        int i29;
        InputTransformation inputTransformation2;
        boolean z4;
        TextFieldDecorator textFieldDecorator3;
        Object objRememberedValue;
        Composer.Companion companion;
        int i30;
        ImeActionHandler imeActionHandler4;
        Object objRememberedValue2;
        final MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue3;
        Composer composer2;
        final Modifier modifier4;
        final ImeActionHandler imeActionHandler5;
        final int i31;
        final int i32;
        final int i33;
        final boolean z5;
        final InputTransformation inputTransformation3;
        final TextStyle textStyle3;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush3;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function23;
        final TextFieldDecorator textFieldDecorator4;
        final ScrollState scrollState2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(917546540);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i7 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i6 & 2) != 0) {
            i7 |= 48;
        } else if ((i4 & 112) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i34 = i6 & 4;
        if (i34 != 0) {
            i7 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i4 & 896) == 0) {
                modifier2 = modifier;
                i7 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i8 = i6 & 8;
            if (i8 == 0) {
                i7 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i4 & 7168) == 0) {
                    imeActionHandler2 = imeActionHandler;
                    i7 |= composerStartRestartGroup.changed(imeActionHandler2) ? 2048 : 1024;
                }
                i9 = i6 & 16;
                int i35 = 8192;
                if (i9 != 0) {
                    i7 |= 24576;
                    i10 = i;
                } else {
                    i10 = i;
                    if ((i4 & 57344) == 0) {
                        i7 |= composerStartRestartGroup.changed(i10) ? 16384 : 8192;
                    }
                }
                i11 = i6 & 32;
                if (i11 != 0) {
                    i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i12 = i2;
                } else {
                    i12 = i2;
                    if ((i4 & 458752) == 0) {
                        i7 |= composerStartRestartGroup.changed(i12) ? 131072 : 65536;
                    }
                }
                i13 = i6 & 64;
                if (i13 != 0) {
                    i7 |= 1572864;
                    iM4100getPasswordPjHm6EE = i3;
                } else {
                    iM4100getPasswordPjHm6EE = i3;
                    if ((i4 & 3670016) == 0) {
                        i7 |= composerStartRestartGroup.changed(iM4100getPasswordPjHm6EE) ? 1048576 : 524288;
                    }
                }
                i14 = i6 & 128;
                if (i14 != 0) {
                    i7 |= 12582912;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 29360128) == 0) {
                        i7 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
                    }
                }
                i15 = i6 & 256;
                if (i15 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 234881024) == 0) {
                    i7 |= composerStartRestartGroup.changed(inputTransformation) ? 67108864 : 33554432;
                }
                i16 = i6 & 512;
                if (i16 == 0) {
                    if ((i4 & 1879048192) == 0) {
                        i17 = i16;
                        i7 |= composerStartRestartGroup.changed(textStyle) ? 536870912 : 268435456;
                    }
                    i18 = i6 & 1024;
                    if (i18 == 0) {
                        i20 = i5 | 6;
                        i19 = i18;
                    } else if ((i5 & 14) == 0) {
                        i19 = i18;
                        i20 = i5 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2);
                    } else {
                        i19 = i18;
                        i20 = i5;
                    }
                    i21 = i6 & 2048;
                    if (i21 == 0) {
                        i20 |= 48;
                        i22 = i21;
                    } else if ((i5 & 112) == 0) {
                        i22 = i21;
                        i20 |= composerStartRestartGroup.changed(brush) ? 32 : 16;
                    } else {
                        i22 = i21;
                    }
                    int i36 = i20;
                    i23 = i6 & 4096;
                    if (i23 == 0) {
                        i24 = i36 | RendererCapabilities.DECODER_SUPPORT_MASK;
                    } else {
                        int i37 = i36;
                        if ((i5 & 896) == 0) {
                            i37 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
                        }
                        i24 = i37;
                    }
                    i25 = i6 & 8192;
                    if (i25 == 0) {
                        i26 = i24 | ConfigPackage.FRAME_SIZE_4;
                    } else {
                        int i38 = i24;
                        if ((i5 & 7168) == 0) {
                            i26 = i38 | (composerStartRestartGroup.changed(textFieldDecorator) ? 2048 : 1024);
                        } else {
                            i26 = i38;
                        }
                    }
                    if ((i5 & 57344) == 0) {
                        if ((i6 & 16384) == 0 && composerStartRestartGroup.changed(scrollState)) {
                            i35 = 16384;
                        }
                        i26 |= i35;
                    }
                    if ((i7 & 1533916891) != 306783378 && (i26 & 46811) == 9362 && composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        textStyle3 = textStyle;
                        textFieldDecorator4 = textFieldDecorator;
                        composer2 = composerStartRestartGroup;
                        imeActionHandler5 = imeActionHandler2;
                        z5 = z2;
                        i31 = i10;
                        i32 = i12;
                        i33 = iM4100getPasswordPjHm6EE;
                        modifier4 = modifier2;
                        inputTransformation3 = inputTransformation;
                        mutableInteractionSource3 = mutableInteractionSource;
                        brush3 = brush;
                        function23 = function2;
                        scrollState2 = scrollState;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i34 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                imeActionHandler2 = null;
                            }
                            int iM4047getDefaulteUduSuo = i9 == 0 ? ImeAction.INSTANCE.m4047getDefaulteUduSuo() : i10;
                            iM1090getRevealLastTypedpyid5Pk = i11 == 0 ? TextObfuscationMode.INSTANCE.m1090getRevealLastTypedpyid5Pk() : i12;
                            if (i13 != 0) {
                                iM4100getPasswordPjHm6EE = KeyboardType.INSTANCE.m4100getPasswordPjHm6EE();
                            }
                            if (i14 != 0) {
                                z2 = true;
                            }
                            InputTransformation inputTransformation4 = i15 == 0 ? null : inputTransformation;
                            textStyle2 = i17 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                            MutableInteractionSource mutableInteractionSource4 = i19 == 0 ? null : mutableInteractionSource;
                            if (i22 == 0) {
                                imeActionHandler3 = imeActionHandler2;
                                z3 = z2;
                                solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                            } else {
                                imeActionHandler3 = imeActionHandler2;
                                z3 = z2;
                                solidColor = brush;
                            }
                            Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function24 = i23 == 0 ? null : function2;
                            textFieldDecorator2 = i25 == 0 ? null : textFieldDecorator;
                            if ((i6 & 16384) == 0) {
                                i26 &= -57345;
                                i27 = iM4047getDefaulteUduSuo;
                                scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                            } else {
                                scrollStateRememberScrollState = scrollState;
                                i27 = iM4047getDefaulteUduSuo;
                            }
                            modifier3 = modifier2;
                            mutableInteractionSource2 = mutableInteractionSource4;
                            i28 = i26;
                            function22 = function24;
                            brush2 = solidColor;
                            i29 = iM4100getPasswordPjHm6EE;
                            imeActionHandler2 = imeActionHandler3;
                            inputTransformation2 = inputTransformation4;
                            z4 = z3;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i6 & 16384) != 0) {
                                i26 &= -57345;
                            }
                            textStyle2 = textStyle;
                            brush2 = brush;
                            textFieldDecorator2 = textFieldDecorator;
                            scrollStateRememberScrollState = scrollState;
                            iM1090getRevealLastTypedpyid5Pk = i12;
                            modifier3 = modifier2;
                            i28 = i26;
                            mutableInteractionSource2 = mutableInteractionSource;
                            function22 = function2;
                            z4 = z2;
                            i27 = i10;
                            i29 = iM4100getPasswordPjHm6EE;
                            inputTransformation2 = inputTransformation;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            textFieldDecorator3 = textFieldDecorator2;
                        } else {
                            textFieldDecorator3 = textFieldDecorator2;
                            ComposerKt.traceEventStart(917546540, i7, i28, "androidx.compose.foundation.text2.BasicSecureTextField (BasicSecureTextField.kt:157)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        int i39 = i28;
                        if (objRememberedValue != companion.getEmpty()) {
                            i30 = i7;
                            imeActionHandler4 = imeActionHandler2;
                            objRememberedValue = new TextFieldState(str, TextRangeKt.TextRange(str.length()), (DefaultConstructorMarker) null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            i30 = i7;
                            imeActionHandler4 = imeActionHandler2;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        TextFieldState textFieldState = (TextFieldState) objRememberedValue;
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableState = (MutableState) objRememberedValue2;
                        mutableState.setValue(TextFieldValue.m4105copy3r_uNRQ$default(BasicSecureTextField_TLP4tmw$lambda$2(mutableState), str, 0L, (TextRange) null, 6, (Object) null));
                        TextFieldValue textFieldValueBasicSecureTextField_TLP4tmw$lambda$2 = BasicSecureTextField_TLP4tmw$lambda$2(mutableState);
                        composerStartRestartGroup.startReplaceableGroup(2147337007);
                        zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextFieldValue textFieldValue) {
                                    if (!Intrinsics.areEqual(textFieldValue.getText(), BasicSecureTextFieldKt.BasicSecureTextField_TLP4tmw$lambda$2(mutableState).getText())) {
                                        function1.invoke(textFieldValue.getText());
                                    }
                                    mutableState.setValue(textFieldValue);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifierSyncTextFieldState = StateSyncingModifierKt.syncTextFieldState(modifier3, textFieldState, textFieldValueBasicSecureTextField_TLP4tmw$lambda$2, (Function1) objRememberedValue3, false);
                        int i40 = i30 >> 3;
                        int i41 = (i40 & 234881024) | (i40 & 896) | 6 | (i40 & 7168) | (i40 & 57344) | (458752 & i40) | (3670016 & i40) | (29360128 & i40) | ((i39 << 27) & 1879048192);
                        int i42 = (i39 >> 3) & 8190;
                        TextFieldDecorator textFieldDecorator5 = textFieldDecorator3;
                        ImeActionHandler imeActionHandler6 = imeActionHandler4;
                        composer2 = composerStartRestartGroup;
                        m1061BasicSecureTextFieldmMrxcSU(textFieldState, modifierSyncTextFieldState, imeActionHandler6, i27, iM1090getRevealLastTypedpyid5Pk, i29, z4, inputTransformation2, textStyle2, mutableInteractionSource2, brush2, function22, textFieldDecorator5, scrollStateRememberScrollState, composer2, i41, i42, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier4 = modifier3;
                        imeActionHandler5 = imeActionHandler6;
                        i31 = i27;
                        i32 = iM1090getRevealLastTypedpyid5Pk;
                        i33 = i29;
                        z5 = z4;
                        inputTransformation3 = inputTransformation2;
                        textStyle3 = textStyle2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        brush3 = brush2;
                        function23 = function22;
                        textFieldDecorator4 = textFieldDecorator5;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@Nullable Composer composer3, int i43) {
                                BasicSecureTextFieldKt.m1060BasicSecureTextFieldTLP4tmw(str, function1, modifier4, imeActionHandler5, i31, i32, i33, z5, inputTransformation3, textStyle3, mutableInteractionSource3, brush3, function23, textFieldDecorator4, scrollState2, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                            }
                        });
                        return;
                    }
                    return;
                }
                i7 |= 805306368;
                i17 = i16;
                i18 = i6 & 1024;
                if (i18 == 0) {
                }
                i21 = i6 & 2048;
                if (i21 == 0) {
                }
                int i362 = i20;
                i23 = i6 & 4096;
                if (i23 == 0) {
                }
                i25 = i6 & 8192;
                if (i25 == 0) {
                }
                if ((i5 & 57344) == 0) {
                }
                if ((i7 & 1533916891) != 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i4 & 1) != 0) {
                        if (i34 != 0) {
                        }
                        if (i8 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        if (i19 == 0) {
                        }
                        if (i22 == 0) {
                        }
                        if (i23 == 0) {
                        }
                        if (i25 == 0) {
                        }
                        if ((i6 & 16384) == 0) {
                        }
                        modifier3 = modifier2;
                        mutableInteractionSource2 = mutableInteractionSource4;
                        i28 = i26;
                        function22 = function24;
                        brush2 = solidColor;
                        i29 = iM4100getPasswordPjHm6EE;
                        imeActionHandler2 = imeActionHandler3;
                        inputTransformation2 = inputTransformation4;
                        z4 = z3;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        int i392 = i28;
                        if (objRememberedValue != companion.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        TextFieldState textFieldState2 = (TextFieldState) objRememberedValue;
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == companion.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableState = (MutableState) objRememberedValue2;
                        mutableState.setValue(TextFieldValue.m4105copy3r_uNRQ$default(BasicSecureTextField_TLP4tmw$lambda$2(mutableState), str, 0L, (TextRange) null, 6, (Object) null));
                        TextFieldValue textFieldValueBasicSecureTextField_TLP4tmw$lambda$22 = BasicSecureTextField_TLP4tmw$lambda$2(mutableState);
                        composerStartRestartGroup.startReplaceableGroup(2147337007);
                        zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(function1);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull TextFieldValue textFieldValue) {
                                    if (!Intrinsics.areEqual(textFieldValue.getText(), BasicSecureTextFieldKt.BasicSecureTextField_TLP4tmw$lambda$2(mutableState).getText())) {
                                        function1.invoke(textFieldValue.getText());
                                    }
                                    mutableState.setValue(textFieldValue);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            composerStartRestartGroup.endReplaceableGroup();
                            Modifier modifierSyncTextFieldState2 = StateSyncingModifierKt.syncTextFieldState(modifier3, textFieldState2, textFieldValueBasicSecureTextField_TLP4tmw$lambda$22, (Function1) objRememberedValue3, false);
                            int i402 = i30 >> 3;
                            int i412 = (i402 & 234881024) | (i402 & 896) | 6 | (i402 & 7168) | (i402 & 57344) | (458752 & i402) | (3670016 & i402) | (29360128 & i402) | ((i392 << 27) & 1879048192);
                            int i422 = (i392 >> 3) & 8190;
                            TextFieldDecorator textFieldDecorator52 = textFieldDecorator3;
                            ImeActionHandler imeActionHandler62 = imeActionHandler4;
                            composer2 = composerStartRestartGroup;
                            m1061BasicSecureTextFieldmMrxcSU(textFieldState2, modifierSyncTextFieldState2, imeActionHandler62, i27, iM1090getRevealLastTypedpyid5Pk, i29, z4, inputTransformation2, textStyle2, mutableInteractionSource2, brush2, function22, textFieldDecorator52, scrollStateRememberScrollState, composer2, i412, i422, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            modifier4 = modifier3;
                            imeActionHandler5 = imeActionHandler62;
                            i31 = i27;
                            i32 = iM1090getRevealLastTypedpyid5Pk;
                            i33 = i29;
                            z5 = z4;
                            inputTransformation3 = inputTransformation2;
                            textStyle3 = textStyle2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            brush3 = brush2;
                            function23 = function22;
                            textFieldDecorator4 = textFieldDecorator52;
                            scrollState2 = scrollStateRememberScrollState;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            imeActionHandler2 = imeActionHandler;
            i9 = i6 & 16;
            int i352 = 8192;
            if (i9 != 0) {
            }
            i11 = i6 & 32;
            if (i11 != 0) {
            }
            i13 = i6 & 64;
            if (i13 != 0) {
            }
            i14 = i6 & 128;
            if (i14 != 0) {
            }
            i15 = i6 & 256;
            if (i15 != 0) {
            }
            i16 = i6 & 512;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i6 & 1024;
            if (i18 == 0) {
            }
            i21 = i6 & 2048;
            if (i21 == 0) {
            }
            int i3622 = i20;
            i23 = i6 & 4096;
            if (i23 == 0) {
            }
            i25 = i6 & 8192;
            if (i25 == 0) {
            }
            if ((i5 & 57344) == 0) {
            }
            if ((i7 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i8 = i6 & 8;
        if (i8 == 0) {
        }
        imeActionHandler2 = imeActionHandler;
        i9 = i6 & 16;
        int i3522 = 8192;
        if (i9 != 0) {
        }
        i11 = i6 & 32;
        if (i11 != 0) {
        }
        i13 = i6 & 64;
        if (i13 != 0) {
        }
        i14 = i6 & 128;
        if (i14 != 0) {
        }
        i15 = i6 & 256;
        if (i15 != 0) {
        }
        i16 = i6 & 512;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i6 & 1024;
        if (i18 == 0) {
        }
        i21 = i6 & 2048;
        if (i21 == 0) {
        }
        int i36222 = i20;
        i23 = i6 & 4096;
        if (i23 == 0) {
        }
        i25 = i6 & 8192;
        if (i25 == 0) {
        }
        if ((i5 & 57344) == 0) {
        }
        if ((i7 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6, types: [androidx.compose.foundation.text2.TextFieldDecorator] */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r46v0, types: [androidx.compose.foundation.text2.TextFieldDecorator, java.lang.Object] */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
    /* renamed from: BasicSecureTextField-mMrxcSU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1061BasicSecureTextFieldmMrxcSU(@NotNull final TextFieldState textFieldState, @Nullable Modifier modifier, @Nullable ImeActionHandler imeActionHandler, int i, int i2, int i3, boolean z, @Nullable InputTransformation inputTransformation, @Nullable TextStyle textStyle, @Nullable MutableInteractionSource mutableInteractionSource, @Nullable Brush brush, @Nullable Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, @Nullable TextFieldDecorator textFieldDecorator, @Nullable ScrollState scrollState, @Nullable Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        ImeActionHandler imeActionHandler2;
        int i9;
        int iM4047getDefaulteUduSuo;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iM1090getRevealLastTypedpyid5Pk;
        Modifier modifier3;
        ImeActionHandler imeActionHandler3;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function22;
        Brush solidColor;
        final ImeActionHandler imeActionHandler4;
        final ScrollState scrollStateRememberScrollState;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function23;
        final ?? r31;
        final int i27;
        final int i28;
        final InputTransformation inputTransformation2;
        final TextStyle textStyle2;
        final MutableInteractionSource mutableInteractionSource2;
        final boolean z3;
        final Brush brush2;
        Object objRememberedValue;
        Composer.Companion companion;
        CoroutineScope coroutineScope;
        boolean zChanged;
        Object objRememberedValue2;
        final boolean zM1085equalsimpl0;
        final CodepointTransformation codepointTransformation;
        CodepointTransformation codepointTransformationMask;
        Composer composer2;
        final int i29;
        final Modifier modifier4;
        final InputTransformation inputTransformation3;
        final int i30;
        final int i31;
        final ImeActionHandler imeActionHandler5;
        final boolean z4;
        final TextStyle textStyle3;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function24;
        final MutableInteractionSource mutableInteractionSource3;
        final Brush brush3;
        final TextFieldDecorator textFieldDecorator2;
        final ScrollState scrollState2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1073441926);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i7 = (composerStartRestartGroup.changed(textFieldState) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i32 = i6 & 2;
        if (i32 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                modifier2 = modifier;
                i7 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i4 & 896) == 0) {
                    imeActionHandler2 = imeActionHandler;
                    i7 |= composerStartRestartGroup.changed(imeActionHandler2) ? 256 : 128;
                }
                i9 = i6 & 8;
                int i33 = 1024;
                if (i9 != 0) {
                    i7 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i4 & 7168) == 0) {
                        iM4047getDefaulteUduSuo = i;
                        i7 |= composerStartRestartGroup.changed(iM4047getDefaulteUduSuo) ? 2048 : 1024;
                    }
                    i10 = i6 & 16;
                    if (i10 == 0) {
                        i7 |= 24576;
                        i11 = i2;
                    } else {
                        i11 = i2;
                        if ((i4 & 57344) == 0) {
                            i7 |= composerStartRestartGroup.changed(i11) ? 16384 : 8192;
                        }
                    }
                    i12 = i6 & 32;
                    if (i12 == 0) {
                        i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        i13 = i3;
                    } else {
                        i13 = i3;
                        if ((i4 & 458752) == 0) {
                            i7 |= composerStartRestartGroup.changed(i13) ? 131072 : 65536;
                        }
                    }
                    i14 = i6 & 64;
                    if (i14 == 0) {
                        i7 |= 1572864;
                        z2 = z;
                    } else {
                        z2 = z;
                        if ((i4 & 3670016) == 0) {
                            i7 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
                        }
                    }
                    i15 = i6 & 128;
                    if (i15 == 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 29360128) == 0) {
                        i7 |= composerStartRestartGroup.changed(inputTransformation) ? 8388608 : 4194304;
                    }
                    i16 = i6 & 256;
                    if (i16 == 0) {
                        i7 |= 100663296;
                    } else {
                        if ((i4 & 234881024) == 0) {
                            i17 = i16;
                            i7 |= composerStartRestartGroup.changed(textStyle) ? 67108864 : 33554432;
                        }
                        i18 = i6 & 512;
                        if (i18 != 0) {
                            i7 |= 805306368;
                        } else {
                            if ((i4 & 1879048192) == 0) {
                                i19 = i18;
                                i7 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 536870912 : 268435456;
                            }
                            i20 = i6 & 1024;
                            if (i20 == 0) {
                                i22 = i5 | 6;
                                i21 = i20;
                            } else if ((i5 & 14) == 0) {
                                i21 = i20;
                                i22 = i5 | (composerStartRestartGroup.changed(brush) ? 4 : 2);
                            } else {
                                i21 = i20;
                                i22 = i5;
                            }
                            i23 = i6 & 2048;
                            if (i23 == 0) {
                                i22 |= 48;
                                i24 = i23;
                            } else if ((i5 & 112) == 0) {
                                i24 = i23;
                                i22 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
                            } else {
                                i24 = i23;
                            }
                            int i34 = i22;
                            i25 = i6 & 4096;
                            if (i25 != 0) {
                                i26 = i34;
                                if ((i5 & 896) == 0) {
                                    i26 |= composerStartRestartGroup.changed((Object) textFieldDecorator) ? 256 : 128;
                                }
                                if ((i5 & 7168) == 0) {
                                    if ((i6 & 8192) == 0 && composerStartRestartGroup.changed(scrollState)) {
                                        i33 = 2048;
                                    }
                                    i26 |= i33;
                                }
                                int i35 = i26;
                                if ((i7 & 1533916891) == 306783378 && (i35 & 5851) == 1170 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    inputTransformation3 = inputTransformation;
                                    function24 = function2;
                                    scrollState2 = scrollState;
                                    composer2 = composerStartRestartGroup;
                                    imeActionHandler5 = imeActionHandler2;
                                    i31 = iM4047getDefaulteUduSuo;
                                    i29 = i11;
                                    i30 = i13;
                                    modifier4 = modifier2;
                                    z4 = z2;
                                    textStyle3 = textStyle;
                                    mutableInteractionSource3 = mutableInteractionSource;
                                    brush3 = brush;
                                    textFieldDecorator2 = textFieldDecorator;
                                } else {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                        Modifier modifier5 = i32 == 0 ? Modifier.INSTANCE : modifier2;
                                        if (i8 != 0) {
                                            imeActionHandler2 = null;
                                        }
                                        if (i9 != 0) {
                                            iM4047getDefaulteUduSuo = ImeAction.INSTANCE.m4047getDefaulteUduSuo();
                                        }
                                        iM1090getRevealLastTypedpyid5Pk = i10 == 0 ? TextObfuscationMode.INSTANCE.m1090getRevealLastTypedpyid5Pk() : i11;
                                        int iM4100getPasswordPjHm6EE = i12 == 0 ? KeyboardType.INSTANCE.m4100getPasswordPjHm6EE() : i13;
                                        if (i14 != 0) {
                                            z2 = true;
                                        }
                                        InputTransformation inputTransformation4 = i15 == 0 ? null : inputTransformation;
                                        TextStyle textStyle4 = i17 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                                        MutableInteractionSource mutableInteractionSource4 = i19 == 0 ? null : mutableInteractionSource;
                                        if (i21 == 0) {
                                            imeActionHandler3 = imeActionHandler2;
                                            modifier3 = modifier5;
                                            function22 = null;
                                            solidColor = new SolidColor(Color.INSTANCE.m2085getBlack0d7_KjU(), null);
                                        } else {
                                            modifier3 = modifier5;
                                            imeActionHandler3 = imeActionHandler2;
                                            function22 = null;
                                            solidColor = brush;
                                        }
                                        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function25 = i24 == 0 ? function22 : function2;
                                        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function26 = i25 == 0 ? function22 : textFieldDecorator;
                                        if ((i6 & 8192) == 0) {
                                            i35 &= -7169;
                                            imeActionHandler4 = imeActionHandler3;
                                            scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                                        } else {
                                            imeActionHandler4 = imeActionHandler3;
                                            scrollStateRememberScrollState = scrollState;
                                        }
                                        function23 = function25;
                                        r31 = function26;
                                        i27 = iM4047getDefaulteUduSuo;
                                        i28 = iM4100getPasswordPjHm6EE;
                                        inputTransformation2 = inputTransformation4;
                                        textStyle2 = textStyle4;
                                        mutableInteractionSource2 = mutableInteractionSource4;
                                        z3 = z2;
                                        brush2 = solidColor;
                                        modifier2 = modifier3;
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        if ((i6 & 8192) != 0) {
                                            i35 &= -7169;
                                        }
                                        inputTransformation2 = inputTransformation;
                                        textStyle2 = textStyle;
                                        mutableInteractionSource2 = mutableInteractionSource;
                                        brush2 = brush;
                                        function23 = function2;
                                        r31 = textFieldDecorator;
                                        scrollStateRememberScrollState = scrollState;
                                        imeActionHandler4 = imeActionHandler2;
                                        i27 = iM4047getDefaulteUduSuo;
                                        iM1090getRevealLastTypedpyid5Pk = i11;
                                        i28 = i13;
                                        z3 = z2;
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1073441926, i7, i35, "androidx.compose.foundation.text2.BasicSecureTextField (BasicSecureTextField.kt:280)");
                                    }
                                    composerStartRestartGroup.startReplaceableGroup(773894976);
                                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    companion = Composer.INSTANCE;
                                    if (objRememberedValue == companion.getEmpty()) {
                                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                        objRememberedValue = compositionScopedCoroutineScopeCanceller;
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    zChanged = composerStartRestartGroup.changed(coroutineScope);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue2 == companion.getEmpty()) {
                                        objRememberedValue2 = new SecureTextFieldController(coroutineScope);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    final SecureTextFieldController secureTextFieldController = (SecureTextFieldController) objRememberedValue2;
                                    TextObfuscationMode.Companion companion2 = TextObfuscationMode.INSTANCE;
                                    zM1085equalsimpl0 = TextObfuscationMode.m1085equalsimpl0(iM1090getRevealLastTypedpyid5Pk, companion2.m1090getRevealLastTypedpyid5Pk());
                                    if (!zM1085equalsimpl0) {
                                        secureTextFieldController.getPasswordRevealFilter().hide();
                                    }
                                    if (!zM1085equalsimpl0) {
                                        codepointTransformationMask = secureTextFieldController.getCodepointTransformation();
                                    } else if (TextObfuscationMode.m1085equalsimpl0(iM1090getRevealLastTypedpyid5Pk, companion2.m1089getHiddenpyid5Pk())) {
                                        codepointTransformationMask = CodepointTransformationKt.mask(CodepointTransformation.INSTANCE, Typography.bullet);
                                    } else {
                                        codepointTransformation = null;
                                        final Modifier modifierThen = SemanticsModifierKt.semantics(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                invoke2(semanticsPropertyReceiver);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                SemanticsPropertiesKt.password(semanticsPropertyReceiver);
                                                SemanticsPropertiesKt.copyText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        return Boolean.FALSE;
                                                    }
                                                }, 1, null);
                                                SemanticsPropertiesKt.cutText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        return Boolean.FALSE;
                                                    }
                                                }, 1, null);
                                            }
                                        }).then(zM1085equalsimpl0 ? secureTextFieldController.getFocusChangeModifier() : Modifier.INSTANCE);
                                        DisableCutCopy(ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1415093334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer3, int i36) {
                                                KeyboardActions KeyboardActions;
                                                if ((i36 & 11) == 2 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1415093334, i36, -1, "androidx.compose.foundation.text2.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:323)");
                                                }
                                                InputTransformation inputTransformationThenOrNull = zM1085equalsimpl0 ? InputTransformationKt.thenOrNull(inputTransformation2, secureTextFieldController.getPasswordRevealFilter()) : inputTransformation2;
                                                TextFieldLineLimits.SingleLine singleLine = TextFieldLineLimits.SingleLine.INSTANCE;
                                                KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, i28, i27, null, 17, null);
                                                ImeActionHandler imeActionHandler6 = imeActionHandler4;
                                                if (imeActionHandler6 == null || (KeyboardActions = BasicSecureTextFieldKt.KeyboardActions(new BasicSecureTextFieldKt$BasicSecureTextField$3$1$1(imeActionHandler6))) == null) {
                                                    KeyboardActions = KeyboardActions.INSTANCE.getDefault();
                                                }
                                                BasicTextField2Kt.BasicTextField2(textFieldState, modifierThen, z3, false, inputTransformationThenOrNull, textStyle2, keyboardOptions, KeyboardActions, singleLine, function23, mutableInteractionSource2, brush2, codepointTransformation, r31, scrollStateRememberScrollState, composer3, 100666368, 0, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composerStartRestartGroup, 6);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        composer2 = composerStartRestartGroup;
                                        i29 = iM1090getRevealLastTypedpyid5Pk;
                                        modifier4 = modifier2;
                                        inputTransformation3 = inputTransformation2;
                                        i30 = i28;
                                        i31 = i27;
                                        imeActionHandler5 = imeActionHandler4;
                                        z4 = z3;
                                        textStyle3 = textStyle2;
                                        function24 = function23;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        brush3 = brush2;
                                        textFieldDecorator2 = r31;
                                        scrollState2 = scrollStateRememberScrollState;
                                    }
                                    codepointTransformation = codepointTransformationMask;
                                    final Modifier modifierThen2 = SemanticsModifierKt.semantics(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            invoke2(semanticsPropertyReceiver);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.password(semanticsPropertyReceiver);
                                            SemanticsPropertiesKt.copyText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                @NotNull
                                                public final Boolean invoke() {
                                                    return Boolean.FALSE;
                                                }
                                            }, 1, null);
                                            SemanticsPropertiesKt.cutText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                @NotNull
                                                public final Boolean invoke() {
                                                    return Boolean.FALSE;
                                                }
                                            }, 1, null);
                                        }
                                    }).then(zM1085equalsimpl0 ? secureTextFieldController.getFocusChangeModifier() : Modifier.INSTANCE);
                                    DisableCutCopy(ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1415093334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@Nullable Composer composer3, int i36) {
                                            KeyboardActions KeyboardActions;
                                            if ((i36 & 11) == 2 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1415093334, i36, -1, "androidx.compose.foundation.text2.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:323)");
                                            }
                                            InputTransformation inputTransformationThenOrNull = zM1085equalsimpl0 ? InputTransformationKt.thenOrNull(inputTransformation2, secureTextFieldController.getPasswordRevealFilter()) : inputTransformation2;
                                            TextFieldLineLimits.SingleLine singleLine = TextFieldLineLimits.SingleLine.INSTANCE;
                                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, i28, i27, null, 17, null);
                                            ImeActionHandler imeActionHandler6 = imeActionHandler4;
                                            if (imeActionHandler6 == null || (KeyboardActions = BasicSecureTextFieldKt.KeyboardActions(new BasicSecureTextFieldKt$BasicSecureTextField$3$1$1(imeActionHandler6))) == null) {
                                                KeyboardActions = KeyboardActions.INSTANCE.getDefault();
                                            }
                                            BasicTextField2Kt.BasicTextField2(textFieldState, modifierThen2, z3, false, inputTransformationThenOrNull, textStyle2, keyboardOptions, KeyboardActions, singleLine, function23, mutableInteractionSource2, brush2, codepointTransformation, r31, scrollStateRememberScrollState, composer3, 100666368, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), composerStartRestartGroup, 6);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    composer2 = composerStartRestartGroup;
                                    i29 = iM1090getRevealLastTypedpyid5Pk;
                                    modifier4 = modifier2;
                                    inputTransformation3 = inputTransformation2;
                                    i30 = i28;
                                    i31 = i27;
                                    imeActionHandler5 = imeActionHandler4;
                                    z4 = z3;
                                    textStyle3 = textStyle2;
                                    function24 = function23;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    brush3 = brush2;
                                    textFieldDecorator2 = r31;
                                    scrollState2 = scrollStateRememberScrollState;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$4
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(@Nullable Composer composer3, int i36) {
                                            BasicSecureTextFieldKt.m1061BasicSecureTextFieldmMrxcSU(textFieldState, modifier4, imeActionHandler5, i31, i29, i30, z4, inputTransformation3, textStyle3, mutableInteractionSource3, brush3, function24, textFieldDecorator2, scrollState2, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i26 = i34 | RendererCapabilities.DECODER_SUPPORT_MASK;
                            if ((i5 & 7168) == 0) {
                            }
                            int i352 = i26;
                            if ((i7 & 1533916891) == 306783378) {
                                composerStartRestartGroup.startDefaults();
                                if ((i4 & 1) != 0) {
                                    if (i32 == 0) {
                                    }
                                    if (i8 != 0) {
                                    }
                                    if (i9 != 0) {
                                    }
                                    if (i10 == 0) {
                                    }
                                    if (i12 == 0) {
                                    }
                                    if (i14 != 0) {
                                    }
                                    if (i15 == 0) {
                                    }
                                    if (i17 == 0) {
                                    }
                                    if (i19 == 0) {
                                    }
                                    if (i21 == 0) {
                                    }
                                    if (i24 == 0) {
                                    }
                                    if (i25 == 0) {
                                    }
                                    if ((i6 & 8192) == 0) {
                                    }
                                    function23 = function25;
                                    r31 = function26;
                                    i27 = iM4047getDefaulteUduSuo;
                                    i28 = iM4100getPasswordPjHm6EE;
                                    inputTransformation2 = inputTransformation4;
                                    textStyle2 = textStyle4;
                                    mutableInteractionSource2 = mutableInteractionSource4;
                                    z3 = z2;
                                    brush2 = solidColor;
                                    modifier2 = modifier3;
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    composerStartRestartGroup.startReplaceableGroup(773894976);
                                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    companion = Composer.INSTANCE;
                                    if (objRememberedValue == companion.getEmpty()) {
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    zChanged = composerStartRestartGroup.changed(coroutineScope);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged) {
                                        objRememberedValue2 = new SecureTextFieldController(coroutineScope);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        final SecureTextFieldController secureTextFieldController2 = (SecureTextFieldController) objRememberedValue2;
                                        TextObfuscationMode.Companion companion22 = TextObfuscationMode.INSTANCE;
                                        zM1085equalsimpl0 = TextObfuscationMode.m1085equalsimpl0(iM1090getRevealLastTypedpyid5Pk, companion22.m1090getRevealLastTypedpyid5Pk());
                                        if (!zM1085equalsimpl0) {
                                        }
                                        if (!zM1085equalsimpl0) {
                                        }
                                        codepointTransformation = codepointTransformationMask;
                                        final Modifier modifierThen22 = SemanticsModifierKt.semantics(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                invoke2(semanticsPropertyReceiver);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                SemanticsPropertiesKt.password(semanticsPropertyReceiver);
                                                SemanticsPropertiesKt.copyText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.1
                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        return Boolean.FALSE;
                                                    }
                                                }, 1, null);
                                                SemanticsPropertiesKt.cutText$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.2
                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        return Boolean.FALSE;
                                                    }
                                                }, 1, null);
                                            }
                                        }).then(zM1085equalsimpl0 ? secureTextFieldController2.getFocusChangeModifier() : Modifier.INSTANCE);
                                        DisableCutCopy(ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1415093334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer3, int i36) {
                                                KeyboardActions KeyboardActions;
                                                if ((i36 & 11) == 2 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1415093334, i36, -1, "androidx.compose.foundation.text2.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:323)");
                                                }
                                                InputTransformation inputTransformationThenOrNull = zM1085equalsimpl0 ? InputTransformationKt.thenOrNull(inputTransformation2, secureTextFieldController2.getPasswordRevealFilter()) : inputTransformation2;
                                                TextFieldLineLimits.SingleLine singleLine = TextFieldLineLimits.SingleLine.INSTANCE;
                                                KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, i28, i27, null, 17, null);
                                                ImeActionHandler imeActionHandler6 = imeActionHandler4;
                                                if (imeActionHandler6 == null || (KeyboardActions = BasicSecureTextFieldKt.KeyboardActions(new BasicSecureTextFieldKt$BasicSecureTextField$3$1$1(imeActionHandler6))) == null) {
                                                    KeyboardActions = KeyboardActions.INSTANCE.getDefault();
                                                }
                                                BasicTextField2Kt.BasicTextField2(textFieldState, modifierThen22, z3, false, inputTransformationThenOrNull, textStyle2, keyboardOptions, KeyboardActions, singleLine, function23, mutableInteractionSource2, brush2, codepointTransformation, r31, scrollStateRememberScrollState, composer3, 100666368, 0, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composerStartRestartGroup, 6);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composer2 = composerStartRestartGroup;
                                        i29 = iM1090getRevealLastTypedpyid5Pk;
                                        modifier4 = modifier2;
                                        inputTransformation3 = inputTransformation2;
                                        i30 = i28;
                                        i31 = i27;
                                        imeActionHandler5 = imeActionHandler4;
                                        z4 = z3;
                                        textStyle3 = textStyle2;
                                        function24 = function23;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        brush3 = brush2;
                                        textFieldDecorator2 = r31;
                                        scrollState2 = scrollStateRememberScrollState;
                                    }
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i19 = i18;
                        i20 = i6 & 1024;
                        if (i20 == 0) {
                        }
                        i23 = i6 & 2048;
                        if (i23 == 0) {
                        }
                        int i342 = i22;
                        i25 = i6 & 4096;
                        if (i25 != 0) {
                        }
                        if ((i5 & 7168) == 0) {
                        }
                        int i3522 = i26;
                        if ((i7 & 1533916891) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i17 = i16;
                    i18 = i6 & 512;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i6 & 1024;
                    if (i20 == 0) {
                    }
                    i23 = i6 & 2048;
                    if (i23 == 0) {
                    }
                    int i3422 = i22;
                    i25 = i6 & 4096;
                    if (i25 != 0) {
                    }
                    if ((i5 & 7168) == 0) {
                    }
                    int i35222 = i26;
                    if ((i7 & 1533916891) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                iM4047getDefaulteUduSuo = i;
                i10 = i6 & 16;
                if (i10 == 0) {
                }
                i12 = i6 & 32;
                if (i12 == 0) {
                }
                i14 = i6 & 64;
                if (i14 == 0) {
                }
                i15 = i6 & 128;
                if (i15 == 0) {
                }
                i16 = i6 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                i18 = i6 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i6 & 1024;
                if (i20 == 0) {
                }
                i23 = i6 & 2048;
                if (i23 == 0) {
                }
                int i34222 = i22;
                i25 = i6 & 4096;
                if (i25 != 0) {
                }
                if ((i5 & 7168) == 0) {
                }
                int i352222 = i26;
                if ((i7 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            imeActionHandler2 = imeActionHandler;
            i9 = i6 & 8;
            int i332 = 1024;
            if (i9 != 0) {
            }
            iM4047getDefaulteUduSuo = i;
            i10 = i6 & 16;
            if (i10 == 0) {
            }
            i12 = i6 & 32;
            if (i12 == 0) {
            }
            i14 = i6 & 64;
            if (i14 == 0) {
            }
            i15 = i6 & 128;
            if (i15 == 0) {
            }
            i16 = i6 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i6 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i6 & 1024;
            if (i20 == 0) {
            }
            i23 = i6 & 2048;
            if (i23 == 0) {
            }
            int i342222 = i22;
            i25 = i6 & 4096;
            if (i25 != 0) {
            }
            if ((i5 & 7168) == 0) {
            }
            int i3522222 = i26;
            if ((i7 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        imeActionHandler2 = imeActionHandler;
        i9 = i6 & 8;
        int i3322 = 1024;
        if (i9 != 0) {
        }
        iM4047getDefaulteUduSuo = i;
        i10 = i6 & 16;
        if (i10 == 0) {
        }
        i12 = i6 & 32;
        if (i12 == 0) {
        }
        i14 = i6 & 64;
        if (i14 == 0) {
        }
        i15 = i6 & 128;
        if (i15 == 0) {
        }
        i16 = i6 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i6 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i6 & 1024;
        if (i20 == 0) {
        }
        i23 = i6 & 2048;
        if (i23 == 0) {
        }
        int i3422222 = i22;
        i25 = i6 & 4096;
        if (i25 != 0) {
        }
        if ((i5 & 7168) == 0) {
        }
        int i35222222 = i26;
        if ((i7 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue BasicSecureTextField_TLP4tmw$lambda$2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void DisableCutCopy(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(930154034);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(930154034, i2, -1, "androidx.compose.foundation.text2.DisableCutCopy (BasicSecureTextField.kt:490)");
            }
            final TextToolbar textToolbar = (TextToolbar) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalTextToolbar());
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged = composerStartRestartGroup.changed(textToolbar);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new TextToolbar() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1
                    private final /* synthetic */ TextToolbar $$delegate_0;

                    {
                        this.$$delegate_0 = this.$currentToolbar;
                    }

                    @Override // androidx.compose.ui.platform.TextToolbar
                    @NotNull
                    public TextToolbarStatus getStatus() {
                        return this.$$delegate_0.getStatus();
                    }

                    @Override // androidx.compose.ui.platform.TextToolbar
                    public void hide() {
                        this.$$delegate_0.hide();
                    }

                    @Override // androidx.compose.ui.platform.TextToolbar
                    public void showMenu(@NotNull Rect rect, @Nullable Function0<Unit> onCopyRequested, @Nullable Function0<Unit> onPasteRequested, @Nullable Function0<Unit> onCutRequested, @Nullable Function0<Unit> onSelectAllRequested) {
                        this.$currentToolbar.showMenu(rect, null, onPasteRequested, null, onSelectAllRequested);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalTextToolbar().provides((BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1) objRememberedValue), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1741121166, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.DisableCutCopy.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void invoke(@Nullable Composer composer2, int i3) {
                    if ((i3 & 11) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1741121166, i3, -1, "androidx.compose.foundation.text2.DisableCutCopy.<anonymous> (BasicSecureTextField.kt:512)");
                    }
                    Modifier modifierOnPreviewKeyEvent = KeyInputModifierKt.onPreviewKeyEvent(Modifier.INSTANCE, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.DisableCutCopy.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                            return m1063invokeZmokQxo(keyEvent.m3050unboximpl());
                        }

                        @NotNull
                        /* renamed from: invoke-ZmokQxo, reason: not valid java name */
                        public final Boolean m1063invokeZmokQxo(@NotNull android.view.KeyEvent keyEvent) {
                            KeyCommand keyCommandMo851mapZmokQxo = KeyMapping_androidKt.getPlatformDefaultKeyMapping().mo851mapZmokQxo(keyEvent);
                            return Boolean.valueOf(keyCommandMo851mapZmokQxo == KeyCommand.COPY || keyCommandMo851mapZmokQxo == KeyCommand.CUT);
                        }
                    });
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnPreviewKeyEvent);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer2, 0);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.DisableCutCopy.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i3) {
                    BasicSecureTextFieldKt.DisableCutCopy(function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeyboardActions KeyboardActions(final ImeActionHandler imeActionHandler) {
        return new KeyboardActions(new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4048getDoneeUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4048getDoneeUduSuo());
            }
        }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4049getGoeUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4049getGoeUduSuo());
            }
        }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4050getNexteUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4050getNexteUduSuo());
            }
        }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4052getPreviouseUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4052getPreviouseUduSuo());
            }
        }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4053getSearcheUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4053getSearcheUduSuo());
            }
        }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt.KeyboardActions.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KeyboardActionScope keyboardActionScope) {
                ImeActionHandler imeActionHandler2 = imeActionHandler;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                if (imeActionHandler2.mo1062onImeActionKlQnJC8(companion.m4054getSendeUduSuo())) {
                    return;
                }
                keyboardActionScope.mo852defaultKeyboardActionKlQnJC8(companion.m4054getSendeUduSuo());
            }
        });
    }
}

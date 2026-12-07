package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001az\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001ad\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010 \u001az\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010!\u001a\u001e\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0#2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002\u001a¬\u0001\u0010'\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\u0014\u0010*\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,\u0018\u00010+2\u001c\u0010.\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010/0+\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u0001012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"BasicText", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "inlineContent", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "BasicText-VhcvRP8", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "BasicText-RWo7tUw", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "BasicText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "BasicText-BpD7jsM", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/Composer;II)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/Composer;II)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "selectionIdSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "textModifier", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "textModifier-RWo7tUw", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,447:1\n74#2:448\n74#2:449\n74#2:460\n74#2:461\n74#2:490\n74#2:491\n74#2:502\n74#2:538\n67#3,3:450\n66#3:453\n286#3,8:467\n294#3,2:487\n67#3,3:492\n66#3:495\n286#3,8:508\n294#3,2:528\n25#3:531\n456#3,8:562\n464#3,6:576\n1116#4,6:454\n1116#4,6:496\n1116#4,6:532\n1116#4,6:539\n1116#4,6:545\n123#5,5:462\n129#5,5:475\n134#5:486\n136#5:489\n123#5,5:503\n129#5,5:516\n134#5:527\n136#5:530\n78#5,11:551\n91#5:582\n3737#6,6:480\n3737#6,6:521\n3737#6,6:570\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n*L\n96#1:448\n98#1:449\n125#1:460\n137#1:461\n190#1:490\n192#1:491\n221#1:502\n250#1:538\n103#1:450,3\n103#1:453\n145#1:467,8\n145#1:487,2\n197#1:492,3\n197#1:495\n209#1:508,8\n209#1:528,2\n234#1:531\n237#1:562,8\n237#1:576,6\n103#1:454,6\n197#1:496,6\n234#1:532,6\n252#1:539,6\n256#1:545,6\n145#1:462,5\n145#1:475,5\n145#1:486\n145#1:489\n209#1:503,5\n209#1:516,5\n209#1:527\n209#1:530\n237#1:551,11\n237#1:582\n145#1:480,6\n209#1:521,6\n237#1:570,6\n*E\n"})
/* loaded from: classes.dex */
public final class BasicTextKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @Composable
    /* renamed from: BasicText-4YKlhWE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m828BasicText4YKlhWE(final AnnotatedString annotatedString, Modifier modifier, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, Map map, Composer composer, final int i3, final int i4) {
        AnnotatedString annotatedString2;
        int i5;
        Modifier modifier2;
        int i6;
        TextStyle textStyle2;
        int i7;
        Function1 function12;
        int i8;
        int iM4311getClipgIe3tQ8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        Composer composer2;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final Function1 function13;
        final boolean z3;
        final int i13;
        final Map map2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-648605928);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
            annotatedString2 = annotatedString;
        } else {
            annotatedString2 = annotatedString;
            if ((i3 & 14) == 0) {
                i5 = (composerStartRestartGroup.changed(annotatedString2) ? 4 : 2) | i3;
            } else {
                i5 = i3;
            }
        }
        int i14 = i4 & 2;
        if (i14 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & 896) == 0) {
                    textStyle2 = textStyle;
                    i5 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i3 & 7168) == 0) {
                        function12 = function1;
                        i5 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                    } else {
                        if ((i3 & 57344) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i5 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i9 = i4 & 32;
                        if (i9 != 0) {
                            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            i10 = 57344;
                            z2 = z;
                        } else {
                            i10 = 57344;
                            z2 = z;
                            if ((i3 & 458752) == 0) {
                                i5 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                            }
                        }
                        i11 = i4 & 64;
                        if (i11 != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                        }
                        i12 = i4 & 128;
                        if (i12 != 0) {
                            i5 |= 4194304;
                        }
                        if (i12 == 128) {
                            composer2 = composerStartRestartGroup;
                            if ((23967451 & i5) == 4793490 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                map2 = map;
                                modifier3 = modifier2;
                                textStyle3 = textStyle2;
                                function13 = function12;
                                z3 = z2;
                                i13 = i2;
                            }
                            final int i15 = iM4311getClipgIe3tQ8;
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$7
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

                                    public final void invoke(@Nullable Composer composer3, int i16) {
                                        BasicTextKt.m828BasicText4YKlhWE(annotatedString, modifier3, textStyle3, function13, i15, z3, i13, map2, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        composer2 = composerStartRestartGroup;
                        Modifier modifier4 = i14 != 0 ? Modifier.INSTANCE : modifier2;
                        if (i6 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i7 != 0) {
                            function12 = null;
                        }
                        if (i8 != 0) {
                            iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                        }
                        boolean z4 = i9 != 0 ? true : z2;
                        int i16 = i11 != 0 ? Integer.MAX_VALUE : i2;
                        Map mapEmptyMap = i12 != 0 ? MapsKt.emptyMap() : map;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-648605928, i5, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:294)");
                        }
                        int i17 = i16;
                        Map map3 = mapEmptyMap;
                        TextStyle textStyle4 = textStyle2;
                        Function1 function14 = function12;
                        Modifier modifier5 = modifier4;
                        m831BasicTextRWo7tUw(annotatedString2, modifier5, textStyle4, function14, iM4311getClipgIe3tQ8, z4, i17, 1, map3, null, composer2, 146800640 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & 458752) | (i5 & 3670016), 512);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier5;
                        textStyle3 = textStyle4;
                        function13 = function14;
                        z3 = z4;
                        i13 = i17;
                        map2 = map3;
                        final int i152 = iM4311getClipgIe3tQ8;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i9 = i4 & 32;
                    if (i9 != 0) {
                    }
                    i11 = i4 & 64;
                    if (i11 != 0) {
                    }
                    i12 = i4 & 128;
                    if (i12 != 0) {
                    }
                    if (i12 == 128) {
                    }
                    if (i14 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    int i172 = i16;
                    Map map32 = mapEmptyMap;
                    TextStyle textStyle42 = textStyle2;
                    Function1 function142 = function12;
                    Modifier modifier52 = modifier4;
                    m831BasicTextRWo7tUw(annotatedString2, modifier52, textStyle42, function142, iM4311getClipgIe3tQ8, z4, i172, 1, map32, null, composer2, 146800640 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & 458752) | (i5 & 3670016), 512);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier52;
                    textStyle3 = textStyle42;
                    function13 = function142;
                    z3 = z4;
                    i13 = i172;
                    map2 = map32;
                    final int i1522 = iM4311getClipgIe3tQ8;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function12 = function1;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i9 = i4 & 32;
                if (i9 != 0) {
                }
                i11 = i4 & 64;
                if (i11 != 0) {
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                }
                if (i12 == 128) {
                }
                if (i14 != 0) {
                }
                if (i6 != 0) {
                }
                if (i7 != 0) {
                }
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                int i1722 = i16;
                Map map322 = mapEmptyMap;
                TextStyle textStyle422 = textStyle2;
                Function1 function1422 = function12;
                Modifier modifier522 = modifier4;
                m831BasicTextRWo7tUw(annotatedString2, modifier522, textStyle422, function1422, iM4311getClipgIe3tQ8, z4, i1722, 1, map322, null, composer2, 146800640 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & 458752) | (i5 & 3670016), 512);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier522;
                textStyle3 = textStyle422;
                function13 = function1422;
                z3 = z4;
                i13 = i1722;
                map2 = map322;
                final int i15222 = iM4311getClipgIe3tQ8;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            textStyle2 = textStyle;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            function12 = function1;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i9 = i4 & 32;
            if (i9 != 0) {
            }
            i11 = i4 & 64;
            if (i11 != 0) {
            }
            i12 = i4 & 128;
            if (i12 != 0) {
            }
            if (i12 == 128) {
            }
            if (i14 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            int i17222 = i16;
            Map map3222 = mapEmptyMap;
            TextStyle textStyle4222 = textStyle2;
            Function1 function14222 = function12;
            Modifier modifier5222 = modifier4;
            m831BasicTextRWo7tUw(annotatedString2, modifier5222, textStyle4222, function14222, iM4311getClipgIe3tQ8, z4, i17222, 1, map3222, null, composer2, 146800640 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & 458752) | (i5 & 3670016), 512);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier5222;
            textStyle3 = textStyle4222;
            function13 = function14222;
            z3 = z4;
            i13 = i17222;
            map2 = map3222;
            final int i152222 = iM4311getClipgIe3tQ8;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        textStyle2 = textStyle;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        function12 = function1;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i9 = i4 & 32;
        if (i9 != 0) {
        }
        i11 = i4 & 64;
        if (i11 != 0) {
        }
        i12 = i4 & 128;
        if (i12 != 0) {
        }
        if (i12 == 128) {
        }
        if (i14 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (ComposerKt.isTraceInProgress()) {
        }
        int i172222 = i16;
        Map map32222 = mapEmptyMap;
        TextStyle textStyle42222 = textStyle2;
        Function1 function142222 = function12;
        Modifier modifier52222 = modifier4;
        m831BasicTextRWo7tUw(annotatedString2, modifier52222, textStyle42222, function142222, iM4311getClipgIe3tQ8, z4, i172222, 1, map32222, null, composer2, 146800640 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & 458752) | (i5 & 3670016), 512);
        if (ComposerKt.isTraceInProgress()) {
        }
        modifier3 = modifier52222;
        textStyle3 = textStyle42222;
        function13 = function142222;
        z3 = z4;
        i13 = i172222;
        map2 = map32222;
        final int i1522222 = iM4311getClipgIe3tQ8;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @Composable
    /* renamed from: BasicText-BpD7jsM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m830BasicTextBpD7jsM(final String str, Modifier modifier, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, Composer composer, final int i3, final int i4) {
        String str2;
        int i5;
        Modifier modifier2;
        int i6;
        TextStyle textStyle2;
        int i7;
        Function1 function12;
        int i8;
        int iM4311getClipgIe3tQ8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        Composer composer2;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final Function1 function13;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1022429478);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i3 & 14) == 0) {
                i5 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i3;
            } else {
                i5 = i3;
            }
        }
        int i14 = i4 & 2;
        if (i14 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & 896) == 0) {
                    textStyle2 = textStyle;
                    i5 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i3 & 7168) == 0) {
                        function12 = function1;
                        i5 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                    } else {
                        if ((i3 & 57344) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i5 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i9 = i4 & 32;
                        if (i9 != 0) {
                            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            i10 = 57344;
                            z2 = z;
                        } else {
                            i10 = 57344;
                            z2 = z;
                            if ((i3 & 458752) == 0) {
                                i5 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                            }
                        }
                        i11 = i4 & 64;
                        if (i11 == 0) {
                            if ((i3 & 3670016) == 0) {
                                i12 = 458752;
                                i13 = i2;
                                i5 |= composerStartRestartGroup.changed(i13) ? 1048576 : 524288;
                            }
                            if ((i5 & 2995931) == 599186 || !composerStartRestartGroup.getSkipping()) {
                                Modifier modifier4 = i14 == 0 ? Modifier.INSTANCE : modifier2;
                                if (i6 != 0) {
                                    textStyle2 = TextStyle.INSTANCE.getDefault();
                                }
                                if (i7 != 0) {
                                    function12 = null;
                                }
                                if (i8 != 0) {
                                    iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                                }
                                boolean z4 = i9 == 0 ? true : z2;
                                if (i11 != 0) {
                                    i13 = Integer.MAX_VALUE;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1022429478, i5, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:270)");
                                }
                                int i15 = 12582912 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & i12) | (i5 & 3670016);
                                TextStyle textStyle4 = textStyle2;
                                Function1 function14 = function12;
                                composer2 = composerStartRestartGroup;
                                Modifier modifier5 = modifier4;
                                m833BasicTextVhcvRP8(str2, modifier5, textStyle4, (Function1<? super TextLayoutResult, Unit>) function14, iM4311getClipgIe3tQ8, z4, i13, 1, (ColorProducer) null, composer2, i15, 256);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = modifier5;
                                textStyle3 = textStyle4;
                                function13 = function14;
                                z3 = z4;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier3 = modifier2;
                                textStyle3 = textStyle2;
                                function13 = function12;
                                z3 = z2;
                                composer2 = composerStartRestartGroup;
                            }
                            final int i16 = iM4311getClipgIe3tQ8;
                            final int i17 = i13;
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$6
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

                                    public final void invoke(@Nullable Composer composer3, int i18) {
                                        BasicTextKt.m830BasicTextBpD7jsM(str, modifier3, textStyle3, function13, i16, z3, i17, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i5 |= 1572864;
                        i12 = 458752;
                        i13 = i2;
                        if ((i5 & 2995931) == 599186) {
                            if (i14 == 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i152 = 12582912 | (i5 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (i5 & i10) | (i5 & i12) | (i5 & 3670016);
                            TextStyle textStyle42 = textStyle2;
                            Function1 function142 = function12;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier52 = modifier4;
                            m833BasicTextVhcvRP8(str2, modifier52, textStyle42, (Function1<? super TextLayoutResult, Unit>) function142, iM4311getClipgIe3tQ8, z4, i13, 1, (ColorProducer) null, composer2, i152, 256);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            modifier3 = modifier52;
                            textStyle3 = textStyle42;
                            function13 = function142;
                            z3 = z4;
                        }
                        final int i162 = iM4311getClipgIe3tQ8;
                        final int i172 = i13;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i9 = i4 & 32;
                    if (i9 != 0) {
                    }
                    i11 = i4 & 64;
                    if (i11 == 0) {
                    }
                    i12 = 458752;
                    i13 = i2;
                    if ((i5 & 2995931) == 599186) {
                    }
                    final int i1622 = iM4311getClipgIe3tQ8;
                    final int i1722 = i13;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function12 = function1;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i9 = i4 & 32;
                if (i9 != 0) {
                }
                i11 = i4 & 64;
                if (i11 == 0) {
                }
                i12 = 458752;
                i13 = i2;
                if ((i5 & 2995931) == 599186) {
                }
                final int i16222 = iM4311getClipgIe3tQ8;
                final int i17222 = i13;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            textStyle2 = textStyle;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            function12 = function1;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i9 = i4 & 32;
            if (i9 != 0) {
            }
            i11 = i4 & 64;
            if (i11 == 0) {
            }
            i12 = 458752;
            i13 = i2;
            if ((i5 & 2995931) == 599186) {
            }
            final int i162222 = iM4311getClipgIe3tQ8;
            final int i172222 = i13;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        textStyle2 = textStyle;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        function12 = function1;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i9 = i4 & 32;
        if (i9 != 0) {
        }
        i11 = i4 & 64;
        if (i11 == 0) {
        }
        i12 = 458752;
        i13 = i2;
        if ((i5 & 2995931) == 599186) {
        }
        final int i1622222 = iM4311getClipgIe3tQ8;
        final int i1722222 = i13;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* renamed from: BasicText-RWo7tUw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m831BasicTextRWo7tUw(@NotNull AnnotatedString annotatedString, @Nullable Modifier modifier, @Nullable TextStyle textStyle, @Nullable Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, @Nullable Map<String, InlineTextContent> map, @Nullable ColorProducer colorProducer, @Nullable Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        TextStyle textStyle2;
        int i8;
        Function1<? super TextLayoutResult, Unit> function12;
        int i9;
        int iM4311getClipgIe3tQ8;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        final SelectionRegistrar selectionRegistrar;
        SelectionController selectionController;
        Composer composer2;
        int i16;
        ColorProducer colorProducer2;
        final AnnotatedString annotatedString2;
        Function1<? super TextLayoutResult, Unit> function13;
        Map<String, InlineTextContent> map2;
        TextStyle textStyle3;
        final int i17;
        final ColorProducer colorProducer3;
        final Map<String, InlineTextContent> map3;
        final Modifier modifier3;
        final int i18;
        final boolean z3;
        final int i19;
        final Function1<? super TextLayoutResult, Unit> function14;
        final TextStyle textStyle4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1064305212);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(annotatedString) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i20 = i5 & 2;
        if (i20 != 0) {
            i6 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i4 & 896) == 0) {
                    textStyle2 = textStyle;
                    i6 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i4 & 7168) == 0) {
                        function12 = function1;
                        i6 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((57344 & i4) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i6 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i10 = i5 & 32;
                        if (i10 != 0) {
                            i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            z2 = z;
                        } else {
                            z2 = z;
                            if ((i4 & 458752) == 0) {
                                i6 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                            }
                        }
                        i11 = i5 & 64;
                        if (i11 != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 3670016) == 0) {
                            i6 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                        }
                        i12 = i5 & 128;
                        if (i12 == 0) {
                            if ((i4 & 29360128) == 0) {
                                i13 = i12;
                                i6 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
                            }
                            i14 = i5 & 256;
                            if (i14 != 0) {
                                i6 |= 33554432;
                            }
                            i15 = i5 & 512;
                            if (i15 != 0) {
                                i6 |= 268435456;
                            }
                            if ((i5 & 768) != 768 && (1533916891 & i6) == 306783378 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                annotatedString2 = annotatedString;
                                i18 = i2;
                                map3 = map;
                                composer2 = composerStartRestartGroup;
                                modifier3 = modifier2;
                                textStyle4 = textStyle2;
                                i19 = iM4311getClipgIe3tQ8;
                                i17 = i3;
                                z3 = z2;
                                function14 = function12;
                                colorProducer3 = colorProducer;
                            } else {
                                Modifier modifier4 = i20 == 0 ? Modifier.INSTANCE : modifier2;
                                if (i7 != 0) {
                                    textStyle2 = TextStyle.INSTANCE.getDefault();
                                }
                                if (i8 != 0) {
                                    function12 = null;
                                }
                                if (i9 != 0) {
                                    iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                                }
                                boolean z4 = i10 == 0 ? true : z2;
                                int i21 = i11 == 0 ? Integer.MAX_VALUE : i2;
                                int i22 = i13 == 0 ? 1 : i3;
                                Map<String, InlineTextContent> mapEmptyMap = i14 == 0 ? MapsKt.emptyMap() : map;
                                ColorProducer colorProducer4 = i15 == 0 ? null : colorProducer;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1064305212, i6, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:184)");
                                }
                                HeightInLinesModifierKt.validateMinMaxLines(i22, i21);
                                selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                                composerStartRestartGroup.startReplaceableGroup(959242739);
                                if (selectionRegistrar == null) {
                                    long selectionBackgroundColor = ((SelectionColors) composerStartRestartGroup.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).getSelectionBackgroundColor();
                                    long jLongValue = ((Number) RememberSaveableKt.m1676rememberSaveable(new Object[]{selectionRegistrar}, (Saver) selectionIdSaver(selectionRegistrar), (String) null, (Function0) new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        @NotNull
                                        public final Long invoke() {
                                            return Long.valueOf(selectionRegistrar.nextSelectableId());
                                        }
                                    }, composerStartRestartGroup, 72, 4)).longValue();
                                    Long lValueOf = Long.valueOf(jLongValue);
                                    Color colorM2049boximpl = Color.m2049boximpl(selectionBackgroundColor);
                                    composerStartRestartGroup.startReplaceableGroup(1618982084);
                                    boolean zChanged = composerStartRestartGroup.changed(lValueOf) | composerStartRestartGroup.changed(selectionRegistrar) | composerStartRestartGroup.changed(colorM2049boximpl);
                                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new SelectionController(jLongValue, selectionRegistrar, selectionBackgroundColor, null, 8, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    selectionController = (SelectionController) objRememberedValue;
                                } else {
                                    selectionController = null;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                if (AnnotatedStringResolveInlineContentKt.hasInlineContent(annotatedString)) {
                                    composerStartRestartGroup.startReplaceableGroup(959243362);
                                    Modifier modifierM2219graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(modifier4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null);
                                    FontFamily.Resolver resolver = (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                                    TextStyle textStyle5 = textStyle2;
                                    Function1<? super TextLayoutResult, Unit> function15 = function12;
                                    i16 = iM4311getClipgIe3tQ8;
                                    composer2 = composerStartRestartGroup;
                                    colorProducer2 = colorProducer4;
                                    annotatedString2 = annotatedString;
                                    Modifier modifierM834textModifierRWo7tUw = m834textModifierRWo7tUw(modifierM2219graphicsLayerAp8cVGQ$default, annotatedString2, textStyle5, function15, i16, z4, i21, i22, resolver, null, null, selectionController, colorProducer2);
                                    EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.INSTANCE;
                                    composer2.startReplaceableGroup(544976794);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM834textModifierRWo7tUw);
                                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    final Function0<ComposeUiNode> constructor = companion.getConstructor();
                                    textStyle3 = textStyle5;
                                    composer2.startReplaceableGroup(1405779621);
                                    if (composer2.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.ComposeUiNode, java.lang.Object] */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final ComposeUiNode invoke() {
                                                return constructor.invoke();
                                            }
                                        });
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                                    Updater.m1590setimpl(composerM1583constructorimpl, emptyMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Updater.m1590setimpl(composerM1583constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    function13 = function15;
                                    map2 = mapEmptyMap;
                                } else {
                                    composer2 = composerStartRestartGroup;
                                    TextStyle textStyle6 = textStyle2;
                                    i16 = iM4311getClipgIe3tQ8;
                                    colorProducer2 = colorProducer4;
                                    composer2.startReplaceableGroup(959244221);
                                    Pair<List<AnnotatedString.Range<Placeholder>>, List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>>> pairResolveInlineContent = AnnotatedStringResolveInlineContentKt.resolveInlineContent(annotatedString, mapEmptyMap);
                                    List<AnnotatedString.Range<Placeholder>> listComponent1 = pairResolveInlineContent.component1();
                                    List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>> listComponent2 = pairResolveInlineContent.component2();
                                    composer2.startReplaceableGroup(-492369756);
                                    Object objRememberedValue2 = composer2.rememberedValue();
                                    Composer.Companion companion2 = Composer.INSTANCE;
                                    if (objRememberedValue2 == companion2.getEmpty()) {
                                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                        composer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer2.endReplaceableGroup();
                                    final MutableState mutableState = (MutableState) objRememberedValue2;
                                    Modifier modifierM2219graphicsLayerAp8cVGQ$default2 = GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(modifier4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null);
                                    FontFamily.Resolver resolver2 = (FontFamily.Resolver) composer2.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                                    composer2.startReplaceableGroup(-1870483601);
                                    boolean zChanged2 = composer2.changed(mutableState);
                                    Object objRememberedValue3 = composer2.rememberedValue();
                                    if (zChanged2 || objRememberedValue3 == companion2.getEmpty()) {
                                        objRememberedValue3 = new Function1<List<? extends Rect>, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$3$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
                                                invoke2((List<Rect>) list);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull List<Rect> list) {
                                                mutableState.setValue(list);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer2.endReplaceableGroup();
                                    annotatedString2 = annotatedString;
                                    int i23 = i6;
                                    function13 = function12;
                                    map2 = mapEmptyMap;
                                    Modifier modifierM834textModifierRWo7tUw2 = m834textModifierRWo7tUw(modifierM2219graphicsLayerAp8cVGQ$default2, annotatedString2, textStyle6, function13, i16, z4, i21, i22, resolver2, listComponent1, (Function1) objRememberedValue3, selectionController, colorProducer2);
                                    composer2.startReplaceableGroup(-1870483406);
                                    boolean zChanged3 = composer2.changed(mutableState);
                                    Object objRememberedValue4 = composer2.rememberedValue();
                                    if (zChanged3 || objRememberedValue4 == companion2.getEmpty()) {
                                        objRememberedValue4 = new Function0<List<? extends Rect>>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$4$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            @Nullable
                                            public final List<? extends Rect> invoke() {
                                                return mutableState.getValue();
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue4);
                                    }
                                    composer2.endReplaceableGroup();
                                    TextMeasurePolicy textMeasurePolicy = new TextMeasurePolicy((Function0) objRememberedValue4);
                                    composer2.startReplaceableGroup(-1323940314);
                                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM834textModifierRWo7tUw2);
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
                                    textStyle3 = textStyle6;
                                    Updater.m1590setimpl(composerM1583constructorimpl2, textMeasurePolicy, companion3.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    AnnotatedStringResolveInlineContentKt.InlineChildren(annotatedString2, listComponent2, composer2, (i23 & 14) | 64);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                i17 = i22;
                                colorProducer3 = colorProducer2;
                                map3 = map2;
                                modifier3 = modifier4;
                                i18 = i21;
                                z3 = z4;
                                i19 = i16;
                                function14 = function13;
                                textStyle4 = textStyle3;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$5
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

                                    public final void invoke(@Nullable Composer composer3, int i24) {
                                        BasicTextKt.m831BasicTextRWo7tUw(annotatedString2, modifier3, textStyle4, function14, i19, z3, i18, i17, map3, colorProducer3, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i6 |= 12582912;
                        i13 = i12;
                        i14 = i5 & 256;
                        if (i14 != 0) {
                        }
                        i15 = i5 & 512;
                        if (i15 != 0) {
                        }
                        if ((i5 & 768) != 768) {
                            if (i20 == 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i11 == 0) {
                            }
                            if (i13 == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i15 == 0) {
                            }
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            HeightInLinesModifierKt.validateMinMaxLines(i22, i21);
                            selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                            composerStartRestartGroup.startReplaceableGroup(959242739);
                            if (selectionRegistrar == null) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            if (AnnotatedStringResolveInlineContentKt.hasInlineContent(annotatedString)) {
                            }
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            i17 = i22;
                            colorProducer3 = colorProducer2;
                            map3 = map2;
                            modifier3 = modifier4;
                            i18 = i21;
                            z3 = z4;
                            i19 = i16;
                            function14 = function13;
                            textStyle4 = textStyle3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i10 = i5 & 32;
                    if (i10 != 0) {
                    }
                    i11 = i5 & 64;
                    if (i11 != 0) {
                    }
                    i12 = i5 & 128;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    i14 = i5 & 256;
                    if (i14 != 0) {
                    }
                    i15 = i5 & 512;
                    if (i15 != 0) {
                    }
                    if ((i5 & 768) != 768) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function12 = function1;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i10 = i5 & 32;
                if (i10 != 0) {
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                }
                i12 = i5 & 128;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i5 & 256;
                if (i14 != 0) {
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                }
                if ((i5 & 768) != 768) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            textStyle2 = textStyle;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            function12 = function1;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            i11 = i5 & 64;
            if (i11 != 0) {
            }
            i12 = i5 & 128;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i5 & 256;
            if (i14 != 0) {
            }
            i15 = i5 & 512;
            if (i15 != 0) {
            }
            if ((i5 & 768) != 768) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        textStyle2 = textStyle;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        function12 = function1;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        i11 = i5 & 64;
        if (i11 != 0) {
        }
        i12 = i5 & 128;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i5 & 256;
        if (i14 != 0) {
        }
        i15 = i5 & 512;
        if (i15 != 0) {
        }
        if ((i5 & 768) != 768) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* renamed from: BasicText-VhcvRP8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m833BasicTextVhcvRP8(@NotNull final String str, @Nullable Modifier modifier, @Nullable TextStyle textStyle, @Nullable Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, @Nullable ColorProducer colorProducer, @Nullable Composer composer, final int i4, final int i5) {
        String str2;
        int i6;
        Modifier modifier2;
        int i7;
        TextStyle textStyle2;
        int i8;
        Function1<? super TextLayoutResult, Unit> function12;
        int i9;
        int iM4311getClipgIe3tQ8;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Modifier modifier3;
        SelectionController selectionController;
        boolean z2;
        int i17;
        int i18;
        ColorProducer colorProducer2;
        final SelectionRegistrar selectionRegistrar;
        int i19;
        boolean z3;
        int i20;
        int i21;
        TextStyle textStyle3;
        Modifier modifier4;
        ColorProducer colorProducer3;
        Function1<? super TextLayoutResult, Unit> function13;
        Modifier modifierM834textModifierRWo7tUw;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final TextStyle textStyle4;
        final int i22;
        final boolean z4;
        final int i23;
        final int i24;
        final Modifier modifier5;
        final Function1<? super TextLayoutResult, Unit> function14;
        final ColorProducer colorProducer4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1186827822);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i4 & 14) == 0) {
                i6 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i4;
            } else {
                i6 = i4;
            }
        }
        int i25 = i5 & 2;
        if (i25 != 0) {
            i6 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i4 & 896) == 0) {
                    textStyle2 = textStyle;
                    i6 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i4 & 7168) == 0) {
                        function12 = function1;
                        i6 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((57344 & i4) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i6 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i10 = i5 & 32;
                        if (i10 != 0) {
                            i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i4 & 458752) == 0) {
                            i6 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
                        }
                        i11 = i5 & 64;
                        if (i11 != 0) {
                            i6 |= 1572864;
                            i12 = i2;
                        } else {
                            i12 = i2;
                            if ((i4 & 3670016) == 0) {
                                i6 |= composerStartRestartGroup.changed(i12) ? 1048576 : 524288;
                            }
                        }
                        i13 = i5 & 128;
                        if (i13 != 0) {
                            i6 |= 12582912;
                        } else {
                            if ((i4 & 29360128) == 0) {
                                i14 = i13;
                                i6 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
                            }
                            i15 = i5 & 256;
                            if (i15 != 0) {
                                i6 |= 33554432;
                            }
                            if (i15 != 256) {
                                i16 = i15;
                                if ((191739611 & i6) == 38347922 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    i24 = i3;
                                    modifier5 = modifier2;
                                    textStyle4 = textStyle2;
                                    function14 = function12;
                                    i22 = iM4311getClipgIe3tQ8;
                                    colorProducer4 = colorProducer;
                                    i23 = i12;
                                    z4 = z;
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$1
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

                                        public final void invoke(@Nullable Composer composer2, int i26) {
                                            BasicTextKt.m833BasicTextVhcvRP8(str, modifier5, textStyle4, function14, i22, z4, i23, i24, colorProducer4, composer2, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i16 = i15;
                            modifier3 = i25 == 0 ? Modifier.INSTANCE : modifier2;
                            if (i7 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            selectionController = null;
                            if (i8 != 0) {
                                function12 = null;
                            }
                            if (i9 != 0) {
                                iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                            }
                            z2 = i10 == 0 ? true : z;
                            i17 = i11 == 0 ? Integer.MAX_VALUE : i12;
                            i18 = i14 == 0 ? i3 : 1;
                            colorProducer2 = i16 == 0 ? null : colorProducer;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1186827822, i6, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:90)");
                            }
                            HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
                            selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                            composerStartRestartGroup.startReplaceableGroup(959238528);
                            if (selectionRegistrar != null) {
                                long selectionBackgroundColor = ((SelectionColors) composerStartRestartGroup.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).getSelectionBackgroundColor();
                                long jLongValue = ((Number) RememberSaveableKt.m1676rememberSaveable(new Object[]{selectionRegistrar}, (Saver) selectionIdSaver(selectionRegistrar), (String) null, (Function0) new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    @NotNull
                                    public final Long invoke() {
                                        return Long.valueOf(selectionRegistrar.nextSelectableId());
                                    }
                                }, composerStartRestartGroup, 72, 4)).longValue();
                                Long lValueOf = Long.valueOf(jLongValue);
                                Color colorM2049boximpl = Color.m2049boximpl(selectionBackgroundColor);
                                composerStartRestartGroup.startReplaceableGroup(1618982084);
                                boolean zChanged = composerStartRestartGroup.changed(lValueOf) | composerStartRestartGroup.changed(selectionRegistrar) | composerStartRestartGroup.changed(colorM2049boximpl);
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    Object obj = objRememberedValue;
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        Object selectionController2 = new SelectionController(jLongValue, selectionRegistrar, selectionBackgroundColor, null, 8, null);
                                        composerStartRestartGroup.updateRememberedValue(selectionController2);
                                        obj = selectionController2;
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    selectionController = (SelectionController) obj;
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            if (selectionController == null || function12 != null) {
                                i19 = i18;
                                z3 = z2;
                                i20 = i17;
                                ColorProducer colorProducer5 = colorProducer2;
                                i21 = iM4311getClipgIe3tQ8;
                                Modifier modifier6 = modifier3;
                                textStyle3 = textStyle2;
                                composerStartRestartGroup.startReplaceableGroup(959239198);
                                modifier4 = modifier6;
                                colorProducer3 = colorProducer5;
                                function13 = function12;
                                modifierM834textModifierRWo7tUw = m834textModifierRWo7tUw(GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(modifier4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null), new AnnotatedString(str, null, null, 6, null), textStyle3, function13, i21, z3, i20, i19, (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver()), null, null, selectionController, colorProducer3);
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                composerStartRestartGroup.startReplaceableGroup(959239868);
                                Modifier modifierM2219graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(modifier3, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null);
                                Modifier modifier7 = modifier3;
                                i19 = i18;
                                z3 = z2;
                                i20 = i17;
                                ColorProducer colorProducer6 = colorProducer2;
                                i21 = iM4311getClipgIe3tQ8;
                                textStyle3 = textStyle2;
                                modifierM834textModifierRWo7tUw = modifierM2219graphicsLayerAp8cVGQ$default.then(new TextStringSimpleElement(str2, textStyle3, (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver()), i21, z3, i20, i19, colorProducer6, null));
                                composerStartRestartGroup.endReplaceableGroup();
                                modifier4 = modifier7;
                                colorProducer3 = colorProducer6;
                                function13 = function12;
                            }
                            EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.INSTANCE;
                            composerStartRestartGroup.startReplaceableGroup(544976794);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM834textModifierRWo7tUw);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            final Function0<ComposeUiNode> constructor = companion.getConstructor();
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            if (composerStartRestartGroup.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.useNode();
                            } else {
                                composerStartRestartGroup.createNode(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-VhcvRP8$$inlined$Layout$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.ComposeUiNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    @NotNull
                                    public final ComposeUiNode invoke() {
                                        return constructor.invoke();
                                    }
                                });
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl, emptyMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Updater.m1590setimpl(composerM1583constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            textStyle4 = textStyle3;
                            i22 = i21;
                            z4 = z3;
                            i23 = i20;
                            i24 = i19;
                            modifier5 = modifier4;
                            function14 = function13;
                            colorProducer4 = colorProducer3;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i14 = i13;
                        i15 = i5 & 256;
                        if (i15 != 0) {
                        }
                        if (i15 != 256) {
                        }
                        if (i25 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        selectionController = null;
                        if (i8 != 0) {
                        }
                        if (i9 != 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i16 == 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
                        selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                        composerStartRestartGroup.startReplaceableGroup(959238528);
                        if (selectionRegistrar != null) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        if (selectionController == null) {
                            i19 = i18;
                            z3 = z2;
                            i20 = i17;
                            ColorProducer colorProducer52 = colorProducer2;
                            i21 = iM4311getClipgIe3tQ8;
                            Modifier modifier62 = modifier3;
                            textStyle3 = textStyle2;
                            composerStartRestartGroup.startReplaceableGroup(959239198);
                            modifier4 = modifier62;
                            colorProducer3 = colorProducer52;
                            function13 = function12;
                            modifierM834textModifierRWo7tUw = m834textModifierRWo7tUw(GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(modifier4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null), new AnnotatedString(str, null, null, 6, null), textStyle3, function13, i21, z3, i20, i19, (FontFamily.Resolver) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFontFamilyResolver()), null, null, selectionController, colorProducer3);
                            composerStartRestartGroup.endReplaceableGroup();
                            EmptyMeasurePolicy emptyMeasurePolicy2 = EmptyMeasurePolicy.INSTANCE;
                            composerStartRestartGroup.startReplaceableGroup(544976794);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM834textModifierRWo7tUw);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            final Function0 constructor2 = companion2.getConstructor();
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl, emptyMeasurePolicy2, companion2.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                            Updater.m1590setimpl(composerM1583constructorimpl, modifierMaterializeModifier2, companion2.getSetModifier());
                            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl.getInserting()) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                textStyle4 = textStyle3;
                                i22 = i21;
                                z4 = z3;
                                i23 = i20;
                                i24 = i19;
                                modifier5 = modifier4;
                                function14 = function13;
                                colorProducer4 = colorProducer3;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i10 = i5 & 32;
                    if (i10 != 0) {
                    }
                    i11 = i5 & 64;
                    if (i11 != 0) {
                    }
                    i13 = i5 & 128;
                    if (i13 != 0) {
                    }
                    i14 = i13;
                    i15 = i5 & 256;
                    if (i15 != 0) {
                    }
                    if (i15 != 256) {
                    }
                    if (i25 == 0) {
                    }
                    if (i7 != 0) {
                    }
                    selectionController = null;
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i11 == 0) {
                    }
                    if (i14 == 0) {
                    }
                    if (i16 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
                    selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                    composerStartRestartGroup.startReplaceableGroup(959238528);
                    if (selectionRegistrar != null) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (selectionController == null) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function12 = function1;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i10 = i5 & 32;
                if (i10 != 0) {
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i5 & 256;
                if (i15 != 0) {
                }
                if (i15 != 256) {
                }
                if (i25 == 0) {
                }
                if (i7 != 0) {
                }
                selectionController = null;
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                if (i14 == 0) {
                }
                if (i16 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
                selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
                composerStartRestartGroup.startReplaceableGroup(959238528);
                if (selectionRegistrar != null) {
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (selectionController == null) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            textStyle2 = textStyle;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            function12 = function1;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            i11 = i5 & 64;
            if (i11 != 0) {
            }
            i13 = i5 & 128;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i5 & 256;
            if (i15 != 0) {
            }
            if (i15 != 256) {
            }
            if (i25 == 0) {
            }
            if (i7 != 0) {
            }
            selectionController = null;
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 == 0) {
            }
            if (i11 == 0) {
            }
            if (i14 == 0) {
            }
            if (i16 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
            selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
            composerStartRestartGroup.startReplaceableGroup(959238528);
            if (selectionRegistrar != null) {
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (selectionController == null) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        textStyle2 = textStyle;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        function12 = function1;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        i11 = i5 & 64;
        if (i11 != 0) {
        }
        i13 = i5 & 128;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i5 & 256;
        if (i15 != 0) {
        }
        if (i15 != 256) {
        }
        if (i25 == 0) {
        }
        if (i7 != 0) {
        }
        selectionController = null;
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 == 0) {
        }
        if (i11 == 0) {
        }
        if (i14 == 0) {
        }
        if (i16 == 0) {
        }
        if (ComposerKt.isTraceInProgress()) {
        }
        HeightInLinesModifierKt.validateMinMaxLines(i18, i17);
        selectionRegistrar = (SelectionRegistrar) composerStartRestartGroup.consume(SelectionRegistrarKt.getLocalSelectionRegistrar());
        composerStartRestartGroup.startReplaceableGroup(959238528);
        if (selectionRegistrar != null) {
        }
        composerStartRestartGroup.endReplaceableGroup();
        if (selectionController == null) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final Saver<Long, Long> selectionIdSaver(final SelectionRegistrar selectionRegistrar) {
        return SaverKt.Saver(new Function2<SaverScope, Long, Long>() { // from class: androidx.compose.foundation.text.BasicTextKt.selectionIdSaver.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Long invoke(SaverScope saverScope, Long l) {
                return invoke(saverScope, l.longValue());
            }

            @Nullable
            public final Long invoke(@NotNull SaverScope saverScope, long j) {
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar, j)) {
                    return Long.valueOf(j);
                }
                return null;
            }
        }, new Function1<Long, Long>() { // from class: androidx.compose.foundation.text.BasicTextKt.selectionIdSaver.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Long invoke(Long l) {
                return invoke(l.longValue());
            }

            @Nullable
            public final Long invoke(long j) {
                return Long.valueOf(j);
            }
        });
    }

    /* renamed from: textModifier-RWo7tUw, reason: not valid java name */
    private static final Modifier m834textModifierRWo7tUw(Modifier modifier, AnnotatedString annotatedString, TextStyle textStyle, Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, FontFamily.Resolver resolver, List<AnnotatedString.Range<Placeholder>> list, Function1<? super List<Rect>, Unit> function12, SelectionController selectionController, ColorProducer colorProducer) {
        if (selectionController == null) {
            return modifier.then(Modifier.INSTANCE).then(new TextAnnotatedStringElement(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, null, colorProducer, null));
        }
        return modifier.then(selectionController.getModifier()).then(new SelectableTextAnnotatedStringElement(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, selectionController, colorProducer, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    @Composable
    /* renamed from: BasicText-4YKlhWE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m829BasicText4YKlhWE(final String str, Modifier modifier, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, int i3, Composer composer, final int i4, final int i5) {
        String str2;
        int i6;
        Modifier modifier2;
        int i7;
        TextStyle textStyle2;
        int i8;
        Function1 function12;
        int i9;
        int iM4311getClipgIe3tQ8;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final Function1 function13;
        final int i14;
        final boolean z3;
        final int i15;
        final int i16;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1542716361);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i4 & 14) == 0) {
                i6 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i4;
            } else {
                i6 = i4;
            }
        }
        int i17 = i5 & 2;
        if (i17 != 0) {
            i6 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i4 & 896) == 0) {
                    textStyle2 = textStyle;
                    i6 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i4 & 7168) == 0) {
                        function12 = function1;
                        i6 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((57344 & i4) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i6 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i10 = i5 & 32;
                        if (i10 != 0) {
                            i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else {
                            if ((458752 & i4) == 0) {
                                z2 = z;
                                i6 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                            }
                            i11 = i5 & 64;
                            if (i11 == 0) {
                                i6 |= 1572864;
                            } else if ((i4 & 3670016) == 0) {
                                i6 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                            }
                            i12 = i5 & 128;
                            if (i12 != 0) {
                                if ((i4 & 29360128) == 0) {
                                    i13 = i12;
                                    i6 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
                                }
                                if ((i6 & 23967451) == 4793490 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    i15 = i2;
                                    modifier3 = modifier2;
                                    textStyle3 = textStyle2;
                                    function13 = function12;
                                    i14 = iM4311getClipgIe3tQ8;
                                    z3 = z2;
                                    i16 = i3;
                                } else {
                                    Modifier modifier4 = i17 == 0 ? Modifier.INSTANCE : modifier2;
                                    if (i7 != 0) {
                                        textStyle2 = TextStyle.INSTANCE.getDefault();
                                    }
                                    if (i8 != 0) {
                                        function12 = null;
                                    }
                                    if (i9 != 0) {
                                        iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                                    }
                                    if (i10 != 0) {
                                        z2 = true;
                                    }
                                    int i18 = i11 == 0 ? Integer.MAX_VALUE : i2;
                                    int i19 = i13 == 0 ? 1 : i3;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1542716361, i6, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:319)");
                                    }
                                    Modifier modifier5 = modifier4;
                                    int i20 = i18;
                                    Function1 function14 = function12;
                                    boolean z4 = z2;
                                    int i21 = iM4311getClipgIe3tQ8;
                                    TextStyle textStyle4 = textStyle2;
                                    m833BasicTextVhcvRP8(str2, modifier5, textStyle4, (Function1<? super TextLayoutResult, Unit>) function14, i21, z4, i20, i19, (ColorProducer) null, composerStartRestartGroup, i6 & 33554430, 256);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    modifier3 = modifier5;
                                    textStyle3 = textStyle4;
                                    function13 = function14;
                                    i14 = i21;
                                    z3 = z4;
                                    i15 = i20;
                                    i16 = i19;
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$8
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

                                        public final void invoke(@Nullable Composer composer2, int i22) {
                                            BasicTextKt.m829BasicText4YKlhWE(str, modifier3, textStyle3, function13, i14, z3, i15, i16, composer2, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i6 |= 12582912;
                            i13 = i12;
                            if ((i6 & 23967451) == 4793490) {
                                if (i17 == 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i9 != 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i11 == 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                Modifier modifier52 = modifier4;
                                int i202 = i18;
                                Function1 function142 = function12;
                                boolean z42 = z2;
                                int i212 = iM4311getClipgIe3tQ8;
                                TextStyle textStyle42 = textStyle2;
                                m833BasicTextVhcvRP8(str2, modifier52, textStyle42, (Function1<? super TextLayoutResult, Unit>) function142, i212, z42, i202, i19, (ColorProducer) null, composerStartRestartGroup, i6 & 33554430, 256);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier3 = modifier52;
                                textStyle3 = textStyle42;
                                function13 = function142;
                                i14 = i212;
                                z3 = z42;
                                i15 = i202;
                                i16 = i19;
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        z2 = z;
                        i11 = i5 & 64;
                        if (i11 == 0) {
                        }
                        i12 = i5 & 128;
                        if (i12 != 0) {
                        }
                        i13 = i12;
                        if ((i6 & 23967451) == 4793490) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i10 = i5 & 32;
                    if (i10 != 0) {
                    }
                    z2 = z;
                    i11 = i5 & 64;
                    if (i11 == 0) {
                    }
                    i12 = i5 & 128;
                    if (i12 != 0) {
                    }
                    i13 = i12;
                    if ((i6 & 23967451) == 4793490) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                function12 = function1;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i10 = i5 & 32;
                if (i10 != 0) {
                }
                z2 = z;
                i11 = i5 & 64;
                if (i11 == 0) {
                }
                i12 = i5 & 128;
                if (i12 != 0) {
                }
                i13 = i12;
                if ((i6 & 23967451) == 4793490) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            textStyle2 = textStyle;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            function12 = function1;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            z2 = z;
            i11 = i5 & 64;
            if (i11 == 0) {
            }
            i12 = i5 & 128;
            if (i12 != 0) {
            }
            i13 = i12;
            if ((i6 & 23967451) == 4793490) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        textStyle2 = textStyle;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        function12 = function1;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        z2 = z;
        i11 = i5 & 64;
        if (i11 == 0) {
        }
        i12 = i5 & 128;
        if (i12 != 0) {
        }
        i13 = i12;
        if ((i6 & 23967451) == 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    @Composable
    /* renamed from: BasicText-VhcvRP8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m832BasicTextVhcvRP8(final AnnotatedString annotatedString, Modifier modifier, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, int i3, Map map, Composer composer, final int i4, final int i5) {
        AnnotatedString annotatedString2;
        int i6;
        Modifier modifier2;
        int i7;
        TextStyle textStyle2;
        int i8;
        Function1 function12;
        int i9;
        int iM4311getClipgIe3tQ8;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        int i15;
        Composer composer2;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final Function1 function13;
        final int i16;
        final boolean z3;
        final int i17;
        final int i18;
        final Map map2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(851408699);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
            annotatedString2 = annotatedString;
        } else {
            annotatedString2 = annotatedString;
            if ((i4 & 14) == 0) {
                i6 = (composerStartRestartGroup.changed(annotatedString2) ? 4 : 2) | i4;
            } else {
                i6 = i4;
            }
        }
        int i19 = i5 & 2;
        if (i19 != 0) {
            i6 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i4 & 896) == 0) {
                    textStyle2 = textStyle;
                    i6 |= composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i4 & 7168) == 0) {
                        function12 = function1;
                        i6 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((i4 & 57344) == 0) {
                            iM4311getClipgIe3tQ8 = i;
                            i6 |= composerStartRestartGroup.changed(iM4311getClipgIe3tQ8) ? 16384 : 8192;
                        }
                        i10 = i5 & 32;
                        if (i10 != 0) {
                            i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            i11 = 57344;
                            z2 = z;
                        } else {
                            i11 = 57344;
                            z2 = z;
                            if ((i4 & 458752) == 0) {
                                i6 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                            }
                        }
                        i12 = i5 & 64;
                        if (i12 != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 3670016) == 0) {
                            i6 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                        }
                        i13 = i5 & 128;
                        if (i13 != 0) {
                            i6 |= 12582912;
                        } else if ((i4 & 29360128) == 0) {
                            i6 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
                        }
                        i14 = i5 & 256;
                        if (i14 != 0) {
                            i6 |= 33554432;
                        }
                        if (i14 == 256) {
                            i15 = i14;
                            if ((191739611 & i6) == 38347922 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                i18 = i3;
                                modifier3 = modifier2;
                                textStyle3 = textStyle2;
                                function13 = function12;
                                z3 = z2;
                                i16 = iM4311getClipgIe3tQ8;
                                composer2 = composerStartRestartGroup;
                                i17 = i2;
                                map2 = map;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$9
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

                                    public final void invoke(@Nullable Composer composer3, int i20) {
                                        BasicTextKt.m832BasicTextVhcvRP8(annotatedString, modifier3, textStyle3, function13, i16, z3, i17, i18, map2, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i15 = i14;
                        if (i19 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i8 != 0) {
                            function12 = null;
                        }
                        if (i9 != 0) {
                            iM4311getClipgIe3tQ8 = TextOverflow.INSTANCE.m4311getClipgIe3tQ8();
                        }
                        if (i10 != 0) {
                            z2 = true;
                        }
                        int i20 = i12 != 0 ? Integer.MAX_VALUE : i2;
                        int i21 = i13 == 0 ? i3 : 1;
                        Map mapEmptyMap = i15 != 0 ? MapsKt.emptyMap() : map;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(851408699, i6, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:333)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i22 = i21;
                        Map map3 = mapEmptyMap;
                        Modifier modifier4 = modifier2;
                        boolean z4 = z2;
                        int i23 = iM4311getClipgIe3tQ8;
                        TextStyle textStyle4 = textStyle2;
                        Function1 function14 = function12;
                        m831BasicTextRWo7tUw(annotatedString2, modifier4, textStyle4, function14, i23, z4, i20, i22, map3, null, composer2, 134217728 | (i6 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & i11) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128), 512);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        textStyle3 = textStyle4;
                        function13 = function14;
                        i16 = i23;
                        z3 = z4;
                        i17 = i20;
                        i18 = i22;
                        map2 = map3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    iM4311getClipgIe3tQ8 = i;
                    i10 = i5 & 32;
                    if (i10 != 0) {
                    }
                    i12 = i5 & 64;
                    if (i12 != 0) {
                    }
                    i13 = i5 & 128;
                    if (i13 != 0) {
                    }
                    i14 = i5 & 256;
                    if (i14 != 0) {
                    }
                    if (i14 == 256) {
                    }
                    if (i19 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i15 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    composer2 = composerStartRestartGroup;
                    int i222 = i21;
                    Map map32 = mapEmptyMap;
                    Modifier modifier42 = modifier2;
                    boolean z42 = z2;
                    int i232 = iM4311getClipgIe3tQ8;
                    TextStyle textStyle42 = textStyle2;
                    Function1 function142 = function12;
                    m831BasicTextRWo7tUw(annotatedString2, modifier42, textStyle42, function142, i232, z42, i20, i222, map32, null, composer2, 134217728 | (i6 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & i11) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128), 512);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier42;
                    textStyle3 = textStyle42;
                    function13 = function142;
                    i16 = i232;
                    z3 = z42;
                    i17 = i20;
                    i18 = i222;
                    map2 = map32;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function12 = function1;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                iM4311getClipgIe3tQ8 = i;
                i10 = i5 & 32;
                if (i10 != 0) {
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                }
                i14 = i5 & 256;
                if (i14 != 0) {
                }
                if (i14 == 256) {
                }
                if (i19 != 0) {
                }
                if (i7 != 0) {
                }
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                if (i10 != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 == 0) {
                }
                if (i15 != 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                composer2 = composerStartRestartGroup;
                int i2222 = i21;
                Map map322 = mapEmptyMap;
                Modifier modifier422 = modifier2;
                boolean z422 = z2;
                int i2322 = iM4311getClipgIe3tQ8;
                TextStyle textStyle422 = textStyle2;
                Function1 function1422 = function12;
                m831BasicTextRWo7tUw(annotatedString2, modifier422, textStyle422, function1422, i2322, z422, i20, i2222, map322, null, composer2, 134217728 | (i6 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & i11) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128), 512);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier422;
                textStyle3 = textStyle422;
                function13 = function1422;
                i16 = i2322;
                z3 = z422;
                i17 = i20;
                i18 = i2222;
                map2 = map322;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            textStyle2 = textStyle;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            function12 = function1;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            iM4311getClipgIe3tQ8 = i;
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            i12 = i5 & 64;
            if (i12 != 0) {
            }
            i13 = i5 & 128;
            if (i13 != 0) {
            }
            i14 = i5 & 256;
            if (i14 != 0) {
            }
            if (i14 == 256) {
            }
            if (i19 != 0) {
            }
            if (i7 != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 == 0) {
            }
            if (i15 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composer2 = composerStartRestartGroup;
            int i22222 = i21;
            Map map3222 = mapEmptyMap;
            Modifier modifier4222 = modifier2;
            boolean z4222 = z2;
            int i23222 = iM4311getClipgIe3tQ8;
            TextStyle textStyle4222 = textStyle2;
            Function1 function14222 = function12;
            m831BasicTextRWo7tUw(annotatedString2, modifier4222, textStyle4222, function14222, i23222, z4222, i20, i22222, map3222, null, composer2, 134217728 | (i6 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & i11) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128), 512);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier4222;
            textStyle3 = textStyle4222;
            function13 = function14222;
            i16 = i23222;
            z3 = z4222;
            i17 = i20;
            i18 = i22222;
            map2 = map3222;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        textStyle2 = textStyle;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        function12 = function1;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        iM4311getClipgIe3tQ8 = i;
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        i12 = i5 & 64;
        if (i12 != 0) {
        }
        i13 = i5 & 128;
        if (i13 != 0) {
        }
        i14 = i5 & 256;
        if (i14 != 0) {
        }
        if (i14 == 256) {
        }
        if (i19 != 0) {
        }
        if (i7 != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 == 0) {
        }
        if (i15 != 0) {
        }
        if (ComposerKt.isTraceInProgress()) {
        }
        composer2 = composerStartRestartGroup;
        int i222222 = i21;
        Map map32222 = mapEmptyMap;
        Modifier modifier42222 = modifier2;
        boolean z42222 = z2;
        int i232222 = iM4311getClipgIe3tQ8;
        TextStyle textStyle42222 = textStyle2;
        Function1 function142222 = function12;
        m831BasicTextRWo7tUw(annotatedString2, modifier42222, textStyle42222, function142222, i232222, z42222, i20, i222222, map32222, null, composer2, 134217728 | (i6 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & i11) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128), 512);
        if (ComposerKt.isTraceInProgress()) {
        }
        modifier3 = modifier42222;
        textStyle3 = textStyle42222;
        function13 = function142222;
        i16 = i232222;
        z3 = z42222;
        i17 = i20;
        i18 = i222222;
        map2 = map32222;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}

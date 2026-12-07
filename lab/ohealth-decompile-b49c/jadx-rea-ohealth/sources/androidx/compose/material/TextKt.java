package androidx.compose.material;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001aæ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001aÜ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aÆ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aÒ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0006\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00106\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00067"}, d2 = {"LocalTextStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/text/TextStyle;", "getLocalTextStyle", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ProvideTextStyle", "", "value", DataCollection.CONTENT, "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Text", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroidx/compose/ui/unit/TextUnit;", TtmlNode.ATTR_TTS_FONT_STYLE, "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_FAMILY, "Landroidx/compose/ui/text/font/FontFamily;", "letterSpacing", TtmlNode.ATTR_TTS_TEXT_DECORATION, "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "Landroidx/compose/ui/text/style/TextAlign;", "lineHeight", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "inlineContent", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "style", "Text-IbK3jfQ", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text--4IGK_g", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text-fLXpl1I", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Text.kt\nandroidx/compose/material/TextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n74#2:399\n74#2:400\n74#2:401\n74#2:410\n74#2:411\n74#2:412\n74#2:413\n74#2:422\n74#2:423\n646#3:402\n646#3:403\n646#3:414\n646#3:415\n1116#4,6:404\n1116#4,6:416\n*S KotlinDebug\n*F\n+ 1 Text.kt\nandroidx/compose/material/TextKt\n*L\n110#1:399\n129#1:400\n130#1:401\n182#1:410\n278#1:411\n297#1:412\n298#1:413\n352#1:422\n395#1:423\n131#1:402\n133#1:403\n299#1:414\n301#1:415\n157#1:404,6\n326#1:416,6\n*E\n"})
/* loaded from: classes.dex */
public final class TextKt {

    @NotNull
    private static final ProvidableCompositionLocal<TextStyle> LocalTextStyle = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0<TextStyle>() { // from class: androidx.compose.material.TextKt$LocalTextStyle$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextStyle invoke() {
            return TypographyKt.getDefaultTextStyle();
        }
    });

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void ProvideTextStyle(@NotNull final TextStyle textStyle, @NotNull final Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1772272796);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changed(textStyle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772272796, i2, -1, "androidx.compose.material.ProvideTextStyle (Text.kt:393)");
            }
            ProvidableCompositionLocal<TextStyle> providableCompositionLocal = LocalTextStyle;
            CompositionLocalKt.CompositionLocalProvider(providableCompositionLocal.provides(((TextStyle) composerStartRestartGroup.consume(providableCompositionLocal)).merge(textStyle)), function2, composerStartRestartGroup, (i2 & 112) | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt.ProvideTextStyle.1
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
                    TextKt.ProvideTextStyle(textStyle, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* renamed from: Text--4IGK_g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1514Text4IGK_g(@NotNull final String str, @Nullable Modifier modifier, long j, long j2, @Nullable FontStyle fontStyle, @Nullable FontWeight fontWeight, @Nullable FontFamily fontFamily, long j3, @Nullable TextDecoration textDecoration, @Nullable TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, @Nullable Function1<? super TextLayoutResult, Unit> function1, @Nullable TextStyle textStyle, @Nullable Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        long jM2095getUnspecified0d7_KjU;
        int i9;
        int i10;
        long jM4572getUnspecifiedXSAIIZE;
        int i11;
        FontStyle fontStyle2;
        int i12;
        FontWeight fontWeight2;
        int i13;
        FontFamily fontFamily2;
        int i14;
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
        boolean z2;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Modifier modifier2;
        final TextAlign textAlign2;
        final int iM4311getClipgIe3tQ8;
        int i31;
        int i32;
        Function1<? super TextLayoutResult, Unit> function12;
        TextStyle textStyle2;
        TextDecoration textDecoration2;
        FontStyle fontStyle3;
        long j5;
        FontWeight fontWeight3;
        FontFamily fontFamily3;
        int i33;
        long j6;
        long j7;
        final long jM3901getColor0d7_KjU;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer2;
        final Function1<? super TextLayoutResult, Unit> function13;
        final int i34;
        final boolean z3;
        final long j8;
        final int i35;
        final TextStyle textStyle3;
        final long j9;
        final FontWeight fontWeight4;
        final FontStyle fontStyle4;
        final FontFamily fontFamily4;
        final long j10;
        final TextDecoration textDecoration3;
        final long j11;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1028090691);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i7 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i36 = i6 & 2;
        if (i36 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                i7 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i9 = i7 | RendererCapabilities.DECODER_SUPPORT_MASK;
                jM2095getUnspecified0d7_KjU = j;
            } else {
                int i37 = i7;
                jM2095getUnspecified0d7_KjU = j;
                if ((i4 & 896) == 0) {
                    i37 |= composerStartRestartGroup.changed(jM2095getUnspecified0d7_KjU) ? 256 : 128;
                }
                i9 = i37;
            }
            i10 = i6 & 8;
            if (i10 == 0) {
                i9 |= ConfigPackage.FRAME_SIZE_4;
                jM4572getUnspecifiedXSAIIZE = j2;
            } else {
                jM4572getUnspecifiedXSAIIZE = j2;
                if ((i4 & 7168) == 0) {
                    i9 |= composerStartRestartGroup.changed(jM4572getUnspecifiedXSAIIZE) ? 2048 : 1024;
                }
            }
            i11 = i6 & 16;
            if (i11 == 0) {
                i9 |= 24576;
                fontStyle2 = fontStyle;
            } else {
                fontStyle2 = fontStyle;
                if ((i4 & 57344) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontStyle2) ? 16384 : 8192;
                }
            }
            i12 = i6 & 32;
            if (i12 == 0) {
                i9 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i4 & 458752) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontWeight2) ? 131072 : 65536;
                }
            }
            i13 = i6 & 64;
            if (i13 == 0) {
                i9 |= 1572864;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i4 & 3670016) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontFamily2) ? 1048576 : 524288;
                }
            }
            i14 = i6 & 128;
            if (i14 == 0) {
                i9 |= 12582912;
            } else {
                if ((i4 & 29360128) == 0) {
                    i15 = i9 | (composerStartRestartGroup.changed(j3) ? 8388608 : 4194304);
                }
                i16 = i6 & 256;
                if (i16 != 0) {
                    i15 |= 100663296;
                } else {
                    if ((i4 & 234881024) == 0) {
                        i17 = i16;
                        i15 |= composerStartRestartGroup.changed(textDecoration) ? 67108864 : 33554432;
                    }
                    i18 = i6 & 512;
                    if (i18 == 0) {
                        i15 |= 805306368;
                        i19 = i18;
                    } else if ((i4 & 1879048192) == 0) {
                        i19 = i18;
                        i15 |= composerStartRestartGroup.changed(textAlign) ? 536870912 : 268435456;
                    } else {
                        i19 = i18;
                    }
                    i20 = i15;
                    i21 = i6 & 1024;
                    if (i21 == 0) {
                        i22 = i5 | 6;
                    } else if ((i5 & 14) == 0) {
                        i22 = i5 | (composerStartRestartGroup.changed(j4) ? 4 : 2);
                    } else {
                        i22 = i5;
                    }
                    i23 = i6 & 2048;
                    if (i23 == 0) {
                        i22 |= 48;
                        i24 = i23;
                    } else if ((i5 & 112) == 0) {
                        i24 = i23;
                        i22 |= composerStartRestartGroup.changed(i) ? 32 : 16;
                    } else {
                        i24 = i23;
                    }
                    int i38 = i22;
                    i25 = i6 & 4096;
                    if (i25 == 0) {
                        i38 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                    } else {
                        if ((i5 & 896) == 0) {
                            z2 = z;
                            i38 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                        }
                        i26 = i6 & 8192;
                        if (i26 != 0) {
                            i27 = i38 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i39 = i38;
                            if ((i5 & 7168) == 0) {
                                i27 = i39 | (composerStartRestartGroup.changed(i2) ? 2048 : 1024);
                            } else {
                                i27 = i39;
                            }
                        }
                        i28 = i6 & 16384;
                        if (i28 == 0) {
                            if ((i5 & 57344) == 0) {
                                i29 = i27 | (composerStartRestartGroup.changed(i3) ? 16384 : 8192);
                            }
                            i30 = i6 & 32768;
                            if (i30 == 0) {
                                i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            } else if ((i5 & 458752) == 0) {
                                i29 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
                            }
                            if ((i5 & 3670016) == 0) {
                                i29 |= ((i6 & 65536) == 0 && composerStartRestartGroup.changed(textStyle)) ? 1048576 : 524288;
                            }
                            if ((i20 & 1533916891) != 306783378 && (i29 & 2995931) == 599186 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier3 = modifier;
                                textAlign2 = textAlign;
                                iM4311getClipgIe3tQ8 = i;
                                i34 = i2;
                                i35 = i3;
                                function13 = function1;
                                textStyle3 = textStyle;
                                composer2 = composerStartRestartGroup;
                                z3 = z2;
                                j8 = jM2095getUnspecified0d7_KjU;
                                fontStyle4 = fontStyle2;
                                j9 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight4 = fontWeight2;
                                fontFamily4 = fontFamily2;
                                j10 = j3;
                                textDecoration3 = textDecoration;
                                j11 = j4;
                            } else {
                                composerStartRestartGroup.startDefaults();
                                if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    modifier2 = i36 == 0 ? Modifier.INSTANCE : modifier;
                                    if (i8 != 0) {
                                        jM2095getUnspecified0d7_KjU = Color.INSTANCE.m2095getUnspecified0d7_KjU();
                                    }
                                    if (i10 != 0) {
                                        jM4572getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE();
                                    }
                                    if (i11 != 0) {
                                        fontStyle2 = null;
                                    }
                                    if (i12 != 0) {
                                        fontWeight2 = null;
                                    }
                                    if (i13 != 0) {
                                        fontFamily2 = null;
                                    }
                                    long jM4572getUnspecifiedXSAIIZE2 = i14 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j3;
                                    TextDecoration textDecoration4 = i17 == 0 ? null : textDecoration;
                                    textAlign2 = i19 == 0 ? null : textAlign;
                                    long jM4572getUnspecifiedXSAIIZE3 = i21 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j4;
                                    iM4311getClipgIe3tQ8 = i24 == 0 ? TextOverflow.INSTANCE.m4311getClipgIe3tQ8() : i;
                                    if (i25 != 0) {
                                        z2 = true;
                                    }
                                    i31 = i26 == 0 ? Integer.MAX_VALUE : i2;
                                    i32 = i28 == 0 ? i3 : 1;
                                    function12 = i30 == 0 ? function1 : null;
                                    if ((i6 & 65536) == 0) {
                                        i29 &= -3670017;
                                        textStyle2 = (TextStyle) composerStartRestartGroup.consume(LocalTextStyle);
                                    } else {
                                        textStyle2 = textStyle;
                                    }
                                    textDecoration2 = textDecoration4;
                                    fontStyle3 = fontStyle2;
                                    j5 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily2;
                                    i33 = i29;
                                    j6 = jM4572getUnspecifiedXSAIIZE2;
                                    j7 = jM4572getUnspecifiedXSAIIZE3;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i6 & 65536) != 0) {
                                        i29 &= -3670017;
                                    }
                                    modifier2 = modifier;
                                    j6 = j3;
                                    textDecoration2 = textDecoration;
                                    textAlign2 = textAlign;
                                    j7 = j4;
                                    iM4311getClipgIe3tQ8 = i;
                                    i31 = i2;
                                    i32 = i3;
                                    function12 = function1;
                                    textStyle2 = textStyle;
                                    fontStyle3 = fontStyle2;
                                    j5 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily2;
                                    i33 = i29;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1028090691, i20, i33, "androidx.compose.material.Text (Text.kt:110)");
                                }
                                long jM2069unboximpl = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).m2069unboximpl();
                                float fFloatValue = ((Number) composerStartRestartGroup.consume(ContentAlphaKt.getLocalContentAlpha())).floatValue();
                                Color.Companion companion = Color.INSTANCE;
                                jM3901getColor0d7_KjU = jM2095getUnspecified0d7_KjU == companion.m2095getUnspecified0d7_KjU() ? jM2095getUnspecified0d7_KjU : textStyle2.m3901getColor0d7_KjU() != companion.m2095getUnspecified0d7_KjU() ? textStyle2.m3901getColor0d7_KjU() : Color.m2058copywmQWz5c$default(jM2069unboximpl, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
                                TextStyle textStyleM3916mergedA7vx0o = textStyle2.m3916mergedA7vx0o((16609105 & 1) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 2) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j5, (16609105 & 4) != 0 ? null : fontWeight3, (16609105 & 8) != 0 ? null : fontStyle3, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : fontFamily3, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j6, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 4096) != 0 ? null : textDecoration2, (16609105 & 8192) != 0 ? null : null, (16609105 & 16384) != 0 ? null : null, (16609105 & 32768) != 0 ? TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk() : textAlign2 == null ? textAlign2.getValue() : TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk(), (16609105 & 65536) != 0 ? TextDirection.INSTANCE.m4281getUnspecifieds_7Xco() : 0, (16609105 & 131072) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j7, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & 1048576) != 0 ? LineBreak.INSTANCE.m4195getUnspecifiedrAG3T2k() : 0, (16609105 & 2097152) != 0 ? Hyphens.INSTANCE.m4174getUnspecifiedvmbZdU8() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null);
                                composerStartRestartGroup.startReplaceableGroup(-1723333857);
                                zChanged = composerStartRestartGroup.changed(jM3901getColor0d7_KjU);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$1$1
                                        @Override // androidx.compose.ui.graphics.ColorProducer
                                        /* renamed from: invoke-0d7_KjU, reason: not valid java name */
                                        public final long mo1517invoke0d7_KjU() {
                                            return jM3901getColor0d7_KjU;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                int i40 = (i20 & 112) | 134217728 | (i20 & 14) | ((i33 >> 6) & 7168);
                                int i41 = i33 << 9;
                                BasicTextKt.m833BasicTextVhcvRP8(str, modifier2, textStyleM3916mergedA7vx0o, function12, iM4311getClipgIe3tQ8, z2, i31, i32, (ColorProducer) objRememberedValue, composerStartRestartGroup, i40 | (i41 & 57344) | (i41 & 458752) | (i41 & 3670016) | (i41 & 29360128), 0);
                                composer2 = composerStartRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                function13 = function12;
                                i34 = i31;
                                z3 = z2;
                                j8 = jM2095getUnspecified0d7_KjU;
                                i35 = i32;
                                textStyle3 = textStyle2;
                                j9 = j5;
                                fontWeight4 = fontWeight3;
                                fontStyle4 = fontStyle3;
                                fontFamily4 = fontFamily3;
                                j10 = j6;
                                textDecoration3 = textDecoration2;
                                j11 = j7;
                                modifier3 = modifier2;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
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

                                    public final void invoke(@Nullable Composer composer3, int i42) {
                                        TextKt.m1514Text4IGK_g(str, modifier3, j8, j9, fontStyle4, fontWeight4, fontFamily4, j10, textDecoration3, textAlign2, j11, iM4311getClipgIe3tQ8, z3, i34, i35, function13, textStyle3, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i27 |= 24576;
                        i29 = i27;
                        i30 = i6 & 32768;
                        if (i30 == 0) {
                        }
                        if ((i5 & 3670016) == 0) {
                        }
                        if ((i20 & 1533916891) != 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i4 & 1) != 0) {
                                if (i36 == 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i12 != 0) {
                                }
                                if (i13 != 0) {
                                }
                                if (i14 == 0) {
                                }
                                if (i17 == 0) {
                                }
                                if (i19 == 0) {
                                }
                                if (i21 == 0) {
                                }
                                if (i24 == 0) {
                                }
                                if (i25 != 0) {
                                }
                                if (i26 == 0) {
                                }
                                if (i28 == 0) {
                                }
                                if (i30 == 0) {
                                }
                                if ((i6 & 65536) == 0) {
                                }
                                textDecoration2 = textDecoration4;
                                fontStyle3 = fontStyle2;
                                j5 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight3 = fontWeight2;
                                fontFamily3 = fontFamily2;
                                i33 = i29;
                                j6 = jM4572getUnspecifiedXSAIIZE2;
                                j7 = jM4572getUnspecifiedXSAIIZE3;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                long jM2069unboximpl2 = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).m2069unboximpl();
                                float fFloatValue2 = ((Number) composerStartRestartGroup.consume(ContentAlphaKt.getLocalContentAlpha())).floatValue();
                                Color.Companion companion2 = Color.INSTANCE;
                                if (jM2095getUnspecified0d7_KjU == companion2.m2095getUnspecified0d7_KjU()) {
                                }
                                TextStyle textStyleM3916mergedA7vx0o2 = textStyle2.m3916mergedA7vx0o((16609105 & 1) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 2) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j5, (16609105 & 4) != 0 ? null : fontWeight3, (16609105 & 8) != 0 ? null : fontStyle3, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : fontFamily3, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j6, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 4096) != 0 ? null : textDecoration2, (16609105 & 8192) != 0 ? null : null, (16609105 & 16384) != 0 ? null : null, (16609105 & 32768) != 0 ? TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk() : textAlign2 == null ? textAlign2.getValue() : TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk(), (16609105 & 65536) != 0 ? TextDirection.INSTANCE.m4281getUnspecifieds_7Xco() : 0, (16609105 & 131072) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j7, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & 1048576) != 0 ? LineBreak.INSTANCE.m4195getUnspecifiedrAG3T2k() : 0, (16609105 & 2097152) != 0 ? Hyphens.INSTANCE.m4174getUnspecifiedvmbZdU8() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null);
                                composerStartRestartGroup.startReplaceableGroup(-1723333857);
                                zChanged = composerStartRestartGroup.changed(jM3901getColor0d7_KjU);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$1$1
                                        @Override // androidx.compose.ui.graphics.ColorProducer
                                        /* renamed from: invoke-0d7_KjU, reason: not valid java name */
                                        public final long mo1517invoke0d7_KjU() {
                                            return jM3901getColor0d7_KjU;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    int i402 = (i20 & 112) | 134217728 | (i20 & 14) | ((i33 >> 6) & 7168);
                                    int i412 = i33 << 9;
                                    BasicTextKt.m833BasicTextVhcvRP8(str, modifier2, textStyleM3916mergedA7vx0o2, function12, iM4311getClipgIe3tQ8, z2, i31, i32, (ColorProducer) objRememberedValue, composerStartRestartGroup, i402 | (i412 & 57344) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128), 0);
                                    composer2 = composerStartRestartGroup;
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    function13 = function12;
                                    i34 = i31;
                                    z3 = z2;
                                    j8 = jM2095getUnspecified0d7_KjU;
                                    i35 = i32;
                                    textStyle3 = textStyle2;
                                    j9 = j5;
                                    fontWeight4 = fontWeight3;
                                    fontStyle4 = fontStyle3;
                                    fontFamily4 = fontFamily3;
                                    j10 = j6;
                                    textDecoration3 = textDecoration2;
                                    j11 = j7;
                                    modifier3 = modifier2;
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    z2 = z;
                    i26 = i6 & 8192;
                    if (i26 != 0) {
                    }
                    i28 = i6 & 16384;
                    if (i28 == 0) {
                    }
                    i29 = i27;
                    i30 = i6 & 32768;
                    if (i30 == 0) {
                    }
                    if ((i5 & 3670016) == 0) {
                    }
                    if ((i20 & 1533916891) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i17 = i16;
                i18 = i6 & 512;
                if (i18 == 0) {
                }
                i20 = i15;
                i21 = i6 & 1024;
                if (i21 == 0) {
                }
                i23 = i6 & 2048;
                if (i23 == 0) {
                }
                int i382 = i22;
                i25 = i6 & 4096;
                if (i25 == 0) {
                }
                z2 = z;
                i26 = i6 & 8192;
                if (i26 != 0) {
                }
                i28 = i6 & 16384;
                if (i28 == 0) {
                }
                i29 = i27;
                i30 = i6 & 32768;
                if (i30 == 0) {
                }
                if ((i5 & 3670016) == 0) {
                }
                if ((i20 & 1533916891) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i15 = i9;
            i16 = i6 & 256;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i6 & 512;
            if (i18 == 0) {
            }
            i20 = i15;
            i21 = i6 & 1024;
            if (i21 == 0) {
            }
            i23 = i6 & 2048;
            if (i23 == 0) {
            }
            int i3822 = i22;
            i25 = i6 & 4096;
            if (i25 == 0) {
            }
            z2 = z;
            i26 = i6 & 8192;
            if (i26 != 0) {
            }
            i28 = i6 & 16384;
            if (i28 == 0) {
            }
            i29 = i27;
            i30 = i6 & 32768;
            if (i30 == 0) {
            }
            if ((i5 & 3670016) == 0) {
            }
            if ((i20 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        i10 = i6 & 8;
        if (i10 == 0) {
        }
        i11 = i6 & 16;
        if (i11 == 0) {
        }
        i12 = i6 & 32;
        if (i12 == 0) {
        }
        i13 = i6 & 64;
        if (i13 == 0) {
        }
        i14 = i6 & 128;
        if (i14 == 0) {
        }
        i15 = i9;
        i16 = i6 & 256;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i6 & 512;
        if (i18 == 0) {
        }
        i20 = i15;
        i21 = i6 & 1024;
        if (i21 == 0) {
        }
        i23 = i6 & 2048;
        if (i23 == 0) {
        }
        int i38222 = i22;
        i25 = i6 & 4096;
        if (i25 == 0) {
        }
        z2 = z;
        i26 = i6 & 8192;
        if (i26 != 0) {
        }
        i28 = i6 & 16384;
        if (i28 == 0) {
        }
        i29 = i27;
        i30 = i6 & 32768;
        if (i30 == 0) {
        }
        if ((i5 & 3670016) == 0) {
        }
        if ((i20 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013c  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* renamed from: Text-IbK3jfQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1515TextIbK3jfQ(@NotNull final AnnotatedString annotatedString, @Nullable Modifier modifier, long j, long j2, @Nullable FontStyle fontStyle, @Nullable FontWeight fontWeight, @Nullable FontFamily fontFamily, long j3, @Nullable TextDecoration textDecoration, @Nullable TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, @Nullable Map<String, InlineTextContent> map, @Nullable Function1<? super TextLayoutResult, Unit> function1, @Nullable TextStyle textStyle, @Nullable Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        long jM2095getUnspecified0d7_KjU;
        int i9;
        int i10;
        long jM4572getUnspecifiedXSAIIZE;
        int i11;
        FontStyle fontStyle2;
        int i12;
        FontWeight fontWeight2;
        int i13;
        FontFamily fontFamily2;
        int i14;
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
        boolean z2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        Modifier modifier2;
        TextAlign textAlign2;
        int iM4311getClipgIe3tQ8;
        int i32;
        int i33;
        Map<String, InlineTextContent> mapEmptyMap;
        Function1<? super TextLayoutResult, Unit> function12;
        TextStyle textStyle2;
        TextDecoration textDecoration2;
        FontStyle fontStyle3;
        long j5;
        FontWeight fontWeight3;
        FontFamily fontFamily3;
        int i34;
        long j6;
        long j7;
        final long jM3901getColor0d7_KjU;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer2;
        final Map<String, InlineTextContent> map2;
        final int i35;
        final long j8;
        final int i36;
        final Function1<? super TextLayoutResult, Unit> function13;
        final TextStyle textStyle3;
        final FontWeight fontWeight4;
        final FontStyle fontStyle4;
        final FontFamily fontFamily4;
        final long j9;
        final TextDecoration textDecoration3;
        final long j10;
        final boolean z3;
        final int i37;
        final long j11;
        final TextAlign textAlign3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(744129681);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i7 = (composerStartRestartGroup.changed(annotatedString) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i38 = i6 & 2;
        if (i38 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 112) == 0) {
                i7 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i9 = i7 | RendererCapabilities.DECODER_SUPPORT_MASK;
                jM2095getUnspecified0d7_KjU = j;
            } else {
                int i39 = i7;
                jM2095getUnspecified0d7_KjU = j;
                if ((i4 & 896) == 0) {
                    i39 |= composerStartRestartGroup.changed(jM2095getUnspecified0d7_KjU) ? 256 : 128;
                }
                i9 = i39;
            }
            i10 = i6 & 8;
            if (i10 == 0) {
                i9 |= ConfigPackage.FRAME_SIZE_4;
                jM4572getUnspecifiedXSAIIZE = j2;
            } else {
                jM4572getUnspecifiedXSAIIZE = j2;
                if ((i4 & 7168) == 0) {
                    i9 |= composerStartRestartGroup.changed(jM4572getUnspecifiedXSAIIZE) ? 2048 : 1024;
                }
            }
            i11 = i6 & 16;
            if (i11 == 0) {
                i9 |= 24576;
                fontStyle2 = fontStyle;
            } else {
                fontStyle2 = fontStyle;
                if ((i4 & 57344) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontStyle2) ? 16384 : 8192;
                }
            }
            i12 = i6 & 32;
            if (i12 == 0) {
                i9 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i4 & 458752) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontWeight2) ? 131072 : 65536;
                }
            }
            i13 = i6 & 64;
            if (i13 == 0) {
                i9 |= 1572864;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i4 & 3670016) == 0) {
                    i9 |= composerStartRestartGroup.changed(fontFamily2) ? 1048576 : 524288;
                }
            }
            i14 = i6 & 128;
            if (i14 == 0) {
                i9 |= 12582912;
            } else {
                if ((i4 & 29360128) == 0) {
                    i15 = i9 | (composerStartRestartGroup.changed(j3) ? 8388608 : 4194304);
                }
                i16 = i6 & 256;
                if (i16 != 0) {
                    i15 |= 100663296;
                } else {
                    if ((i4 & 234881024) == 0) {
                        i17 = i16;
                        i15 |= composerStartRestartGroup.changed(textDecoration) ? 67108864 : 33554432;
                    }
                    i18 = i6 & 512;
                    if (i18 == 0) {
                        i15 |= 805306368;
                        i19 = i18;
                    } else if ((i4 & 1879048192) == 0) {
                        i19 = i18;
                        i15 |= composerStartRestartGroup.changed(textAlign) ? 536870912 : 268435456;
                    } else {
                        i19 = i18;
                    }
                    int i40 = i15;
                    i20 = i6 & 1024;
                    if (i20 == 0) {
                        i21 = i5 | 6;
                    } else if ((i5 & 14) == 0) {
                        i21 = i5 | (composerStartRestartGroup.changed(j4) ? 4 : 2);
                    } else {
                        i21 = i5;
                    }
                    i22 = i6 & 2048;
                    if (i22 == 0) {
                        i21 |= 48;
                        i23 = i22;
                    } else if ((i5 & 112) == 0) {
                        i23 = i22;
                        i21 |= composerStartRestartGroup.changed(i) ? 32 : 16;
                    } else {
                        i23 = i22;
                    }
                    int i41 = i21;
                    i24 = i6 & 4096;
                    if (i24 == 0) {
                        i41 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                    } else {
                        if ((i5 & 896) == 0) {
                            z2 = z;
                            i41 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                        }
                        i25 = i6 & 8192;
                        if (i25 != 0) {
                            i26 = i41 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i42 = i41;
                            if ((i5 & 7168) == 0) {
                                i26 = i42 | (composerStartRestartGroup.changed(i2) ? 2048 : 1024);
                            } else {
                                i26 = i42;
                            }
                        }
                        i27 = i6 & 16384;
                        if (i27 != 0) {
                            i26 |= 24576;
                        } else {
                            if ((i5 & 57344) == 0) {
                                i28 = i26 | (composerStartRestartGroup.changed(i3) ? 16384 : 8192);
                            }
                            i29 = i6 & 32768;
                            if (i29 != 0) {
                                i28 |= 65536;
                            }
                            i30 = i6 & 65536;
                            if (i30 == 0) {
                                i28 |= 1572864;
                            } else if ((i5 & 3670016) == 0) {
                                i28 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
                            }
                            if ((i5 & 29360128) == 0) {
                                i28 |= ((i6 & 131072) == 0 && composerStartRestartGroup.changed(textStyle)) ? 8388608 : 4194304;
                            }
                            if (i29 != 32768) {
                                i31 = i29;
                                if ((1533916891 & i40) == 306783378 && (i28 & 23967451) == 4793490 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    modifier3 = modifier;
                                    textAlign3 = textAlign;
                                    i37 = i;
                                    i35 = i2;
                                    i36 = i3;
                                    map2 = map;
                                    function13 = function1;
                                    textStyle3 = textStyle;
                                    composer2 = composerStartRestartGroup;
                                    z3 = z2;
                                    j8 = jM2095getUnspecified0d7_KjU;
                                    fontStyle4 = fontStyle2;
                                    j11 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight4 = fontWeight2;
                                    fontFamily4 = fontFamily2;
                                    j9 = j3;
                                    textDecoration3 = textDecoration;
                                    j10 = j4;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$7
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
                                            TextKt.m1515TextIbK3jfQ(annotatedString, modifier3, j8, j11, fontStyle4, fontWeight4, fontFamily4, j9, textDecoration3, textAlign3, j10, i37, z3, i35, i36, map2, function13, textStyle3, composer3, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i31 = i29;
                            composerStartRestartGroup.startDefaults();
                            if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                modifier2 = i38 == 0 ? Modifier.INSTANCE : modifier;
                                if (i8 != 0) {
                                    jM2095getUnspecified0d7_KjU = Color.INSTANCE.m2095getUnspecified0d7_KjU();
                                }
                                if (i10 != 0) {
                                    jM4572getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE();
                                }
                                if (i11 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i12 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i13 != 0) {
                                    fontFamily2 = null;
                                }
                                long jM4572getUnspecifiedXSAIIZE2 = i14 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j3;
                                TextDecoration textDecoration4 = i17 == 0 ? null : textDecoration;
                                textAlign2 = i19 == 0 ? textAlign : null;
                                long jM4572getUnspecifiedXSAIIZE3 = i20 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j4;
                                iM4311getClipgIe3tQ8 = i23 == 0 ? TextOverflow.INSTANCE.m4311getClipgIe3tQ8() : i;
                                if (i24 != 0) {
                                    z2 = true;
                                }
                                i32 = i25 == 0 ? Integer.MAX_VALUE : i2;
                                i33 = i27 == 0 ? i3 : 1;
                                mapEmptyMap = i31 == 0 ? MapsKt.emptyMap() : map;
                                function12 = i30 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.material.TextKt$Text$5
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                        invoke2(textLayoutResult);
                                        return Unit.INSTANCE;
                                    }
                                } : function1;
                                Modifier modifier4 = modifier2;
                                if ((i6 & 131072) == 0) {
                                    textStyle2 = (TextStyle) composerStartRestartGroup.consume(LocalTextStyle);
                                    textDecoration2 = textDecoration4;
                                    fontStyle3 = fontStyle2;
                                    j5 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily2;
                                    i34 = i28 & (-29360129);
                                    j6 = jM4572getUnspecifiedXSAIIZE2;
                                    j7 = jM4572getUnspecifiedXSAIIZE3;
                                    modifier2 = modifier4;
                                } else {
                                    textStyle2 = textStyle;
                                    textDecoration2 = textDecoration4;
                                    fontStyle3 = fontStyle2;
                                    j5 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily2;
                                    i34 = i28;
                                    j6 = jM4572getUnspecifiedXSAIIZE2;
                                    j7 = jM4572getUnspecifiedXSAIIZE3;
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i6 & 131072) != 0) {
                                    i28 &= -29360129;
                                }
                                modifier2 = modifier;
                                j6 = j3;
                                textDecoration2 = textDecoration;
                                textAlign2 = textAlign;
                                j7 = j4;
                                iM4311getClipgIe3tQ8 = i;
                                i32 = i2;
                                i33 = i3;
                                mapEmptyMap = map;
                                function12 = function1;
                                textStyle2 = textStyle;
                                fontStyle3 = fontStyle2;
                                j5 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight3 = fontWeight2;
                                fontFamily3 = fontFamily2;
                                i34 = i28;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(744129681, i40, i34, "androidx.compose.material.Text (Text.kt:278)");
                            }
                            long jM2069unboximpl = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).m2069unboximpl();
                            float fFloatValue = ((Number) composerStartRestartGroup.consume(ContentAlphaKt.getLocalContentAlpha())).floatValue();
                            Color.Companion companion = Color.INSTANCE;
                            jM3901getColor0d7_KjU = jM2095getUnspecified0d7_KjU == companion.m2095getUnspecified0d7_KjU() ? jM2095getUnspecified0d7_KjU : textStyle2.m3901getColor0d7_KjU() != companion.m2095getUnspecified0d7_KjU() ? textStyle2.m3901getColor0d7_KjU() : Color.m2058copywmQWz5c$default(jM2069unboximpl, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
                            TextStyle textStyleM3916mergedA7vx0o = textStyle2.m3916mergedA7vx0o((16609105 & 1) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 2) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j5, (16609105 & 4) != 0 ? null : fontWeight3, (16609105 & 8) != 0 ? null : fontStyle3, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : fontFamily3, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j6, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 4096) != 0 ? null : textDecoration2, (16609105 & 8192) != 0 ? null : null, (16609105 & 16384) != 0 ? null : null, (16609105 & 32768) != 0 ? TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk() : textAlign2 == null ? textAlign2.getValue() : TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk(), (16609105 & 65536) != 0 ? TextDirection.INSTANCE.m4281getUnspecifieds_7Xco() : 0, (16609105 & 131072) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j7, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & 1048576) != 0 ? LineBreak.INSTANCE.m4195getUnspecifiedrAG3T2k() : 0, (16609105 & 2097152) != 0 ? Hyphens.INSTANCE.m4174getUnspecifiedvmbZdU8() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null);
                            composerStartRestartGroup.startReplaceableGroup(-1723326223);
                            zChanged = composerStartRestartGroup.changed(jM3901getColor0d7_KjU);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$6$1
                                    @Override // androidx.compose.ui.graphics.ColorProducer
                                    /* renamed from: invoke-0d7_KjU */
                                    public final long mo1517invoke0d7_KjU() {
                                        return jM3901getColor0d7_KjU;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            int i43 = (i40 & 112) | 1207959552 | (i40 & 14) | ((i34 >> 9) & 7168);
                            int i44 = i34 << 9;
                            BasicTextKt.m831BasicTextRWo7tUw(annotatedString, modifier2, textStyleM3916mergedA7vx0o, function12, iM4311getClipgIe3tQ8, z2, i32, i33, mapEmptyMap, (ColorProducer) objRememberedValue, composerStartRestartGroup, i43 | (i44 & 57344) | (458752 & i44) | (i44 & 3670016) | (i44 & 29360128), 0);
                            composer2 = composerStartRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            map2 = mapEmptyMap;
                            i35 = i32;
                            j8 = jM2095getUnspecified0d7_KjU;
                            i36 = i33;
                            function13 = function12;
                            textStyle3 = textStyle2;
                            fontWeight4 = fontWeight3;
                            fontStyle4 = fontStyle3;
                            fontFamily4 = fontFamily3;
                            j9 = j6;
                            textDecoration3 = textDecoration2;
                            j10 = j7;
                            z3 = z2;
                            i37 = iM4311getClipgIe3tQ8;
                            j11 = j5;
                            textAlign3 = textAlign2;
                            modifier3 = modifier2;
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i28 = i26;
                        i29 = i6 & 32768;
                        if (i29 != 0) {
                        }
                        i30 = i6 & 65536;
                        if (i30 == 0) {
                        }
                        if ((i5 & 29360128) == 0) {
                        }
                        if (i29 != 32768) {
                        }
                        composerStartRestartGroup.startDefaults();
                        if ((i4 & 1) != 0) {
                            if (i38 == 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i12 != 0) {
                            }
                            if (i13 != 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            if (i19 == 0) {
                            }
                            if (i20 == 0) {
                            }
                            if (i23 == 0) {
                            }
                            if (i24 != 0) {
                            }
                            if (i25 == 0) {
                            }
                            if (i27 == 0) {
                            }
                            if (i31 == 0) {
                            }
                            if (i30 == 0) {
                            }
                            Modifier modifier42 = modifier2;
                            if ((i6 & 131072) == 0) {
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            long jM2069unboximpl2 = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).m2069unboximpl();
                            float fFloatValue2 = ((Number) composerStartRestartGroup.consume(ContentAlphaKt.getLocalContentAlpha())).floatValue();
                            Color.Companion companion2 = Color.INSTANCE;
                            if (jM2095getUnspecified0d7_KjU == companion2.m2095getUnspecified0d7_KjU()) {
                            }
                            TextStyle textStyleM3916mergedA7vx0o2 = textStyle2.m3916mergedA7vx0o((16609105 & 1) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 2) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j5, (16609105 & 4) != 0 ? null : fontWeight3, (16609105 & 8) != 0 ? null : fontStyle3, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : fontFamily3, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j6, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : 0L, (16609105 & 4096) != 0 ? null : textDecoration2, (16609105 & 8192) != 0 ? null : null, (16609105 & 16384) != 0 ? null : null, (16609105 & 32768) != 0 ? TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk() : textAlign2 == null ? textAlign2.getValue() : TextAlign.INSTANCE.m4268getUnspecifiede0LSkKk(), (16609105 & 65536) != 0 ? TextDirection.INSTANCE.m4281getUnspecifieds_7Xco() : 0, (16609105 & 131072) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j7, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & 1048576) != 0 ? LineBreak.INSTANCE.m4195getUnspecifiedrAG3T2k() : 0, (16609105 & 2097152) != 0 ? Hyphens.INSTANCE.m4174getUnspecifiedvmbZdU8() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null);
                            composerStartRestartGroup.startReplaceableGroup(-1723326223);
                            zChanged = composerStartRestartGroup.changed(jM3901getColor0d7_KjU);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$6$1
                                    @Override // androidx.compose.ui.graphics.ColorProducer
                                    /* renamed from: invoke-0d7_KjU */
                                    public final long mo1517invoke0d7_KjU() {
                                        return jM3901getColor0d7_KjU;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                composerStartRestartGroup.endReplaceableGroup();
                                int i432 = (i40 & 112) | 1207959552 | (i40 & 14) | ((i34 >> 9) & 7168);
                                int i442 = i34 << 9;
                                BasicTextKt.m831BasicTextRWo7tUw(annotatedString, modifier2, textStyleM3916mergedA7vx0o2, function12, iM4311getClipgIe3tQ8, z2, i32, i33, mapEmptyMap, (ColorProducer) objRememberedValue, composerStartRestartGroup, i432 | (i442 & 57344) | (458752 & i442) | (i442 & 3670016) | (i442 & 29360128), 0);
                                composer2 = composerStartRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                map2 = mapEmptyMap;
                                i35 = i32;
                                j8 = jM2095getUnspecified0d7_KjU;
                                i36 = i33;
                                function13 = function12;
                                textStyle3 = textStyle2;
                                fontWeight4 = fontWeight3;
                                fontStyle4 = fontStyle3;
                                fontFamily4 = fontFamily3;
                                j9 = j6;
                                textDecoration3 = textDecoration2;
                                j10 = j7;
                                z3 = z2;
                                i37 = iM4311getClipgIe3tQ8;
                                j11 = j5;
                                textAlign3 = textAlign2;
                                modifier3 = modifier2;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    z2 = z;
                    i25 = i6 & 8192;
                    if (i25 != 0) {
                    }
                    i27 = i6 & 16384;
                    if (i27 != 0) {
                    }
                    i28 = i26;
                    i29 = i6 & 32768;
                    if (i29 != 0) {
                    }
                    i30 = i6 & 65536;
                    if (i30 == 0) {
                    }
                    if ((i5 & 29360128) == 0) {
                    }
                    if (i29 != 32768) {
                    }
                    composerStartRestartGroup.startDefaults();
                    if ((i4 & 1) != 0) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i17 = i16;
                i18 = i6 & 512;
                if (i18 == 0) {
                }
                int i402 = i15;
                i20 = i6 & 1024;
                if (i20 == 0) {
                }
                i22 = i6 & 2048;
                if (i22 == 0) {
                }
                int i412 = i21;
                i24 = i6 & 4096;
                if (i24 == 0) {
                }
                z2 = z;
                i25 = i6 & 8192;
                if (i25 != 0) {
                }
                i27 = i6 & 16384;
                if (i27 != 0) {
                }
                i28 = i26;
                i29 = i6 & 32768;
                if (i29 != 0) {
                }
                i30 = i6 & 65536;
                if (i30 == 0) {
                }
                if ((i5 & 29360128) == 0) {
                }
                if (i29 != 32768) {
                }
                composerStartRestartGroup.startDefaults();
                if ((i4 & 1) != 0) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i15 = i9;
            i16 = i6 & 256;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i6 & 512;
            if (i18 == 0) {
            }
            int i4022 = i15;
            i20 = i6 & 1024;
            if (i20 == 0) {
            }
            i22 = i6 & 2048;
            if (i22 == 0) {
            }
            int i4122 = i21;
            i24 = i6 & 4096;
            if (i24 == 0) {
            }
            z2 = z;
            i25 = i6 & 8192;
            if (i25 != 0) {
            }
            i27 = i6 & 16384;
            if (i27 != 0) {
            }
            i28 = i26;
            i29 = i6 & 32768;
            if (i29 != 0) {
            }
            i30 = i6 & 65536;
            if (i30 == 0) {
            }
            if ((i5 & 29360128) == 0) {
            }
            if (i29 != 32768) {
            }
            composerStartRestartGroup.startDefaults();
            if ((i4 & 1) != 0) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        i10 = i6 & 8;
        if (i10 == 0) {
        }
        i11 = i6 & 16;
        if (i11 == 0) {
        }
        i12 = i6 & 32;
        if (i12 == 0) {
        }
        i13 = i6 & 64;
        if (i13 == 0) {
        }
        i14 = i6 & 128;
        if (i14 == 0) {
        }
        i15 = i9;
        i16 = i6 & 256;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i6 & 512;
        if (i18 == 0) {
        }
        int i40222 = i15;
        i20 = i6 & 1024;
        if (i20 == 0) {
        }
        i22 = i6 & 2048;
        if (i22 == 0) {
        }
        int i41222 = i21;
        i24 = i6 & 4096;
        if (i24 == 0) {
        }
        z2 = z;
        i25 = i6 & 8192;
        if (i25 != 0) {
        }
        i27 = i6 & 16384;
        if (i27 != 0) {
        }
        i28 = i26;
        i29 = i6 & 32768;
        if (i29 != 0) {
        }
        i30 = i6 & 65536;
        if (i30 == 0) {
        }
        if ((i5 & 29360128) == 0) {
        }
        if (i29 != 32768) {
        }
        composerStartRestartGroup.startDefaults();
        if ((i4 & 1) != 0) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0138  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @Composable
    /* renamed from: Text-fLXpl1I, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m1516TextfLXpl1I(final String str, Modifier modifier, long j, long j2, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long j3, TextDecoration textDecoration, TextAlign textAlign, long j4, int i, boolean z, int i2, Function1 function1, TextStyle textStyle, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        long jM2095getUnspecified0d7_KjU;
        int i8;
        int i9;
        long jM4572getUnspecifiedXSAIIZE;
        int i10;
        FontStyle fontStyle2;
        int i11;
        FontWeight fontWeight2;
        int i12;
        FontFamily fontFamily2;
        int i13;
        int i14;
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
        boolean z2;
        int i25;
        int i26;
        int i27;
        int i28;
        TextAlign textAlign2;
        boolean z3;
        long j5;
        int i29;
        int i30;
        long j6;
        TextStyle textStyle2;
        Function1 function12;
        Modifier modifier2;
        int i31;
        TextDecoration textDecoration2;
        long j7;
        FontWeight fontWeight3;
        FontFamily fontFamily3;
        long j8;
        Composer composer2;
        final Modifier modifier3;
        final long j9;
        final long j10;
        final FontStyle fontStyle3;
        final FontWeight fontWeight4;
        final FontFamily fontFamily4;
        final long j11;
        final TextDecoration textDecoration3;
        final TextAlign textAlign3;
        final long j12;
        final int i32;
        final boolean z4;
        final int i33;
        final Function1 function13;
        final TextStyle textStyle3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-366126944);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i34 = i5 & 2;
        if (i34 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                i6 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i8 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
                jM2095getUnspecified0d7_KjU = j;
            } else {
                int i35 = i6;
                jM2095getUnspecified0d7_KjU = j;
                if ((i3 & 896) == 0) {
                    i35 |= composerStartRestartGroup.changed(jM2095getUnspecified0d7_KjU) ? 256 : 128;
                }
                i8 = i35;
            }
            i9 = i5 & 8;
            if (i9 == 0) {
                i8 |= ConfigPackage.FRAME_SIZE_4;
                jM4572getUnspecifiedXSAIIZE = j2;
            } else {
                jM4572getUnspecifiedXSAIIZE = j2;
                if ((i3 & 7168) == 0) {
                    i8 |= composerStartRestartGroup.changed(jM4572getUnspecifiedXSAIIZE) ? 2048 : 1024;
                }
            }
            i10 = i5 & 16;
            if (i10 == 0) {
                i8 |= 24576;
                fontStyle2 = fontStyle;
            } else {
                fontStyle2 = fontStyle;
                if ((i3 & 57344) == 0) {
                    i8 |= composerStartRestartGroup.changed(fontStyle2) ? 16384 : 8192;
                }
            }
            i11 = i5 & 32;
            if (i11 == 0) {
                i8 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i3 & 458752) == 0) {
                    i8 |= composerStartRestartGroup.changed(fontWeight2) ? 131072 : 65536;
                }
            }
            i12 = i5 & 64;
            if (i12 == 0) {
                i8 |= 1572864;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i3 & 3670016) == 0) {
                    i8 |= composerStartRestartGroup.changed(fontFamily2) ? 1048576 : 524288;
                }
            }
            i13 = i5 & 128;
            if (i13 == 0) {
                i8 |= 12582912;
            } else {
                if ((i3 & 29360128) == 0) {
                    i14 = i8 | (composerStartRestartGroup.changed(j3) ? 8388608 : 4194304);
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else {
                    if ((i3 & 234881024) == 0) {
                        i16 = i15;
                        i14 |= composerStartRestartGroup.changed(textDecoration) ? 67108864 : 33554432;
                    }
                    i17 = i5 & 512;
                    if (i17 == 0) {
                        i14 |= 805306368;
                        i18 = i17;
                    } else if ((i3 & 1879048192) == 0) {
                        i18 = i17;
                        i14 |= composerStartRestartGroup.changed(textAlign) ? 536870912 : 268435456;
                    } else {
                        i18 = i17;
                    }
                    i19 = i14;
                    i20 = i5 & 1024;
                    if (i20 == 0) {
                        i21 = i4 | 6;
                    } else if ((i4 & 14) == 0) {
                        i21 = i4 | (composerStartRestartGroup.changed(j4) ? 4 : 2);
                    } else {
                        i21 = i4;
                    }
                    i22 = i5 & 2048;
                    if (i22 == 0) {
                        i21 |= 48;
                        i23 = i22;
                    } else if ((i4 & 112) == 0) {
                        i23 = i22;
                        i21 |= composerStartRestartGroup.changed(i) ? 32 : 16;
                    } else {
                        i23 = i22;
                    }
                    int i36 = i21;
                    i24 = i5 & 4096;
                    if (i24 == 0) {
                        i36 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                    } else {
                        if ((i4 & 896) == 0) {
                            z2 = z;
                            i36 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                        }
                        i25 = i5 & 8192;
                        if (i25 != 0) {
                            i26 = i36 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i37 = i36;
                            if ((i4 & 7168) == 0) {
                                i26 = i37 | (composerStartRestartGroup.changed(i2) ? 2048 : 1024);
                            } else {
                                i26 = i37;
                            }
                        }
                        i27 = i5 & 16384;
                        if (i27 == 0) {
                            if ((i4 & 57344) == 0) {
                                i28 = i26 | (composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192);
                            }
                            if ((i4 & 458752) == 0) {
                                i28 |= ((i5 & 32768) == 0 && composerStartRestartGroup.changed(textStyle)) ? 131072 : 65536;
                            }
                            if ((i19 & 1533916891) != 306783378 && (i28 & 374491) == 74898 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier3 = modifier;
                                textAlign3 = textAlign;
                                i32 = i;
                                i33 = i2;
                                function13 = function1;
                                textStyle3 = textStyle;
                                composer2 = composerStartRestartGroup;
                                z4 = z2;
                                j9 = jM2095getUnspecified0d7_KjU;
                                fontStyle3 = fontStyle2;
                                j10 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight4 = fontWeight2;
                                fontFamily4 = fontFamily2;
                                j11 = j3;
                                textDecoration3 = textDecoration;
                                j12 = j4;
                            } else {
                                composerStartRestartGroup.startDefaults();
                                if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    Modifier modifier4 = i34 == 0 ? Modifier.INSTANCE : modifier;
                                    if (i7 != 0) {
                                        jM2095getUnspecified0d7_KjU = Color.INSTANCE.m2095getUnspecified0d7_KjU();
                                    }
                                    if (i9 != 0) {
                                        jM4572getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE();
                                    }
                                    if (i10 != 0) {
                                        fontStyle2 = null;
                                    }
                                    if (i11 != 0) {
                                        fontWeight2 = null;
                                    }
                                    if (i12 != 0) {
                                        fontFamily2 = null;
                                    }
                                    long jM4572getUnspecifiedXSAIIZE2 = i13 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j3;
                                    TextDecoration textDecoration4 = i16 == 0 ? null : textDecoration;
                                    TextAlign textAlign4 = i18 == 0 ? textAlign : null;
                                    long jM4572getUnspecifiedXSAIIZE3 = i20 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j4;
                                    int iM4311getClipgIe3tQ8 = i23 == 0 ? TextOverflow.INSTANCE.m4311getClipgIe3tQ8() : i;
                                    if (i24 != 0) {
                                        z2 = true;
                                    }
                                    int i38 = i25 == 0 ? Integer.MAX_VALUE : i2;
                                    Function1 function14 = i27 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.material.TextKt$Text$3
                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                            invoke2(textLayoutResult);
                                            return Unit.INSTANCE;
                                        }
                                    } : function1;
                                    Modifier modifier5 = modifier4;
                                    if ((i5 & 32768) == 0) {
                                        textStyle2 = (TextStyle) composerStartRestartGroup.consume(LocalTextStyle);
                                        i30 = i28 & (-458753);
                                        j6 = jM4572getUnspecifiedXSAIIZE3;
                                        textAlign2 = textAlign4;
                                        function12 = function14;
                                        z3 = z2;
                                        j5 = jM2095getUnspecified0d7_KjU;
                                        i29 = iM4311getClipgIe3tQ8;
                                    } else {
                                        textAlign2 = textAlign4;
                                        z3 = z2;
                                        j5 = jM2095getUnspecified0d7_KjU;
                                        i29 = iM4311getClipgIe3tQ8;
                                        i30 = i28;
                                        j6 = jM4572getUnspecifiedXSAIIZE3;
                                        textStyle2 = textStyle;
                                        function12 = function14;
                                    }
                                    int i39 = i38;
                                    modifier2 = modifier5;
                                    long j13 = jM4572getUnspecifiedXSAIIZE2;
                                    i31 = i39;
                                    FontFamily fontFamily5 = fontFamily2;
                                    textDecoration2 = textDecoration4;
                                    j7 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily5;
                                    j8 = j13;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i5 & 32768) != 0) {
                                        i28 &= -458753;
                                    }
                                    modifier2 = modifier;
                                    textAlign2 = textAlign;
                                    i29 = i;
                                    i31 = i2;
                                    function12 = function1;
                                    textStyle2 = textStyle;
                                    z3 = z2;
                                    j5 = jM2095getUnspecified0d7_KjU;
                                    j7 = jM4572getUnspecifiedXSAIIZE;
                                    fontWeight3 = fontWeight2;
                                    fontFamily3 = fontFamily2;
                                    i30 = i28;
                                    j8 = j3;
                                    textDecoration2 = textDecoration;
                                    j6 = j4;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-366126944, i19, i30, "androidx.compose.material.Text (Text.kt:182)");
                                }
                                int i40 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                                int i41 = i30 << 3;
                                composer2 = composerStartRestartGroup;
                                m1514Text4IGK_g(str, modifier2, j5, j7, fontStyle2, fontWeight3, fontFamily3, j8, textDecoration2, textAlign2, j6, i29, z3, i31, 1, (Function1<? super TextLayoutResult, Unit>) function12, textStyle2, composer2, i19 & 2147483646, i40 | (i41 & 458752) | (i41 & 3670016), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = modifier2;
                                j9 = j5;
                                j10 = j7;
                                fontStyle3 = fontStyle2;
                                fontWeight4 = fontWeight3;
                                fontFamily4 = fontFamily3;
                                j11 = j8;
                                textDecoration3 = textDecoration2;
                                textAlign3 = textAlign2;
                                j12 = j6;
                                i32 = i29;
                                z4 = z3;
                                i33 = i31;
                                function13 = function12;
                                textStyle3 = textStyle2;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$4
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

                                    public final void invoke(@Nullable Composer composer3, int i42) {
                                        TextKt.m1516TextfLXpl1I(str, modifier3, j9, j10, fontStyle3, fontWeight4, fontFamily4, j11, textDecoration3, textAlign3, j12, i32, z4, i33, function13, textStyle3, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i26 |= 24576;
                        i28 = i26;
                        if ((i4 & 458752) == 0) {
                        }
                        if ((i19 & 1533916891) != 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) != 0) {
                                if (i34 == 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i9 != 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i12 != 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i16 == 0) {
                                }
                                if (i18 == 0) {
                                }
                                if (i20 == 0) {
                                }
                                if (i23 == 0) {
                                }
                                if (i24 != 0) {
                                }
                                if (i25 == 0) {
                                }
                                if (i27 == 0) {
                                }
                                Modifier modifier52 = modifier4;
                                if ((i5 & 32768) == 0) {
                                }
                                int i392 = i38;
                                modifier2 = modifier52;
                                long j132 = jM4572getUnspecifiedXSAIIZE2;
                                i31 = i392;
                                FontFamily fontFamily52 = fontFamily2;
                                textDecoration2 = textDecoration4;
                                j7 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight3 = fontWeight2;
                                fontFamily3 = fontFamily52;
                                j8 = j132;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                int i402 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                                int i412 = i30 << 3;
                                composer2 = composerStartRestartGroup;
                                m1514Text4IGK_g(str, modifier2, j5, j7, fontStyle2, fontWeight3, fontFamily3, j8, textDecoration2, textAlign2, j6, i29, z3, i31, 1, (Function1<? super TextLayoutResult, Unit>) function12, textStyle2, composer2, i19 & 2147483646, i402 | (i412 & 458752) | (i412 & 3670016), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier3 = modifier2;
                                j9 = j5;
                                j10 = j7;
                                fontStyle3 = fontStyle2;
                                fontWeight4 = fontWeight3;
                                fontFamily4 = fontFamily3;
                                j11 = j8;
                                textDecoration3 = textDecoration2;
                                textAlign3 = textAlign2;
                                j12 = j6;
                                i32 = i29;
                                z4 = z3;
                                i33 = i31;
                                function13 = function12;
                                textStyle3 = textStyle2;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    z2 = z;
                    i25 = i5 & 8192;
                    if (i25 != 0) {
                    }
                    i27 = i5 & 16384;
                    if (i27 == 0) {
                    }
                    i28 = i26;
                    if ((i4 & 458752) == 0) {
                    }
                    if ((i19 & 1533916891) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i16 = i15;
                i17 = i5 & 512;
                if (i17 == 0) {
                }
                i19 = i14;
                i20 = i5 & 1024;
                if (i20 == 0) {
                }
                i22 = i5 & 2048;
                if (i22 == 0) {
                }
                int i362 = i21;
                i24 = i5 & 4096;
                if (i24 == 0) {
                }
                z2 = z;
                i25 = i5 & 8192;
                if (i25 != 0) {
                }
                i27 = i5 & 16384;
                if (i27 == 0) {
                }
                i28 = i26;
                if ((i4 & 458752) == 0) {
                }
                if ((i19 & 1533916891) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i14 = i8;
            i15 = i5 & 256;
            if (i15 != 0) {
            }
            i16 = i15;
            i17 = i5 & 512;
            if (i17 == 0) {
            }
            i19 = i14;
            i20 = i5 & 1024;
            if (i20 == 0) {
            }
            i22 = i5 & 2048;
            if (i22 == 0) {
            }
            int i3622 = i21;
            i24 = i5 & 4096;
            if (i24 == 0) {
            }
            z2 = z;
            i25 = i5 & 8192;
            if (i25 != 0) {
            }
            i27 = i5 & 16384;
            if (i27 == 0) {
            }
            i28 = i26;
            if ((i4 & 458752) == 0) {
            }
            if ((i19 & 1533916891) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        i9 = i5 & 8;
        if (i9 == 0) {
        }
        i10 = i5 & 16;
        if (i10 == 0) {
        }
        i11 = i5 & 32;
        if (i11 == 0) {
        }
        i12 = i5 & 64;
        if (i12 == 0) {
        }
        i13 = i5 & 128;
        if (i13 == 0) {
        }
        i14 = i8;
        i15 = i5 & 256;
        if (i15 != 0) {
        }
        i16 = i15;
        i17 = i5 & 512;
        if (i17 == 0) {
        }
        i19 = i14;
        i20 = i5 & 1024;
        if (i20 == 0) {
        }
        i22 = i5 & 2048;
        if (i22 == 0) {
        }
        int i36222 = i21;
        i24 = i5 & 4096;
        if (i24 == 0) {
        }
        z2 = z;
        i25 = i5 & 8192;
        if (i25 != 0) {
        }
        i27 = i5 & 16384;
        if (i27 == 0) {
        }
        i28 = i26;
        if ((i4 & 458752) == 0) {
        }
        if ((i19 & 1533916891) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @NotNull
    public static final ProvidableCompositionLocal<TextStyle> getLocalTextStyle() {
        return LocalTextStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @Composable
    /* renamed from: Text--4IGK_g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void m1513Text4IGK_g(final AnnotatedString annotatedString, Modifier modifier, long j, long j2, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long j3, TextDecoration textDecoration, TextAlign textAlign, long j4, int i, boolean z, int i2, Map map, Function1 function1, TextStyle textStyle, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        long jM2095getUnspecified0d7_KjU;
        int i8;
        int i9;
        long jM4572getUnspecifiedXSAIIZE;
        int i10;
        FontStyle fontStyle2;
        int i11;
        FontWeight fontWeight2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        TextStyle textStyle2;
        Function1 function12;
        int i29;
        long j5;
        TextAlign textAlign2;
        Map map2;
        int i30;
        Modifier modifier2;
        int i31;
        boolean z3;
        long j6;
        FontFamily fontFamily2;
        long j7;
        FontWeight fontWeight3;
        TextDecoration textDecoration2;
        FontStyle fontStyle3;
        long j8;
        Composer composer2;
        final Modifier modifier3;
        final long j9;
        final long j10;
        final FontStyle fontStyle4;
        final FontWeight fontWeight4;
        final FontFamily fontFamily3;
        final long j11;
        final TextDecoration textDecoration3;
        final TextAlign textAlign3;
        final long j12;
        final int i32;
        final boolean z4;
        final int i33;
        final Map map3;
        final Function1 function13;
        final TextStyle textStyle3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-422393234);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i6 = (composerStartRestartGroup.changed(annotatedString) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i34 = i5 & 2;
        if (i34 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 112) == 0) {
                i6 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i8 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
                jM2095getUnspecified0d7_KjU = j;
            } else {
                int i35 = i6;
                jM2095getUnspecified0d7_KjU = j;
                if ((i3 & 896) == 0) {
                    i35 |= composerStartRestartGroup.changed(jM2095getUnspecified0d7_KjU) ? 256 : 128;
                }
                i8 = i35;
            }
            i9 = i5 & 8;
            if (i9 == 0) {
                i8 |= ConfigPackage.FRAME_SIZE_4;
                jM4572getUnspecifiedXSAIIZE = j2;
            } else {
                jM4572getUnspecifiedXSAIIZE = j2;
                if ((i3 & 7168) == 0) {
                    i8 |= composerStartRestartGroup.changed(jM4572getUnspecifiedXSAIIZE) ? 2048 : 1024;
                }
            }
            i10 = i5 & 16;
            if (i10 == 0) {
                i8 |= 24576;
                fontStyle2 = fontStyle;
            } else {
                fontStyle2 = fontStyle;
                if ((i3 & 57344) == 0) {
                    i8 |= composerStartRestartGroup.changed(fontStyle2) ? 16384 : 8192;
                }
            }
            i11 = i5 & 32;
            if (i11 == 0) {
                i8 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i3 & 458752) == 0) {
                    i8 |= composerStartRestartGroup.changed(fontWeight2) ? 131072 : 65536;
                }
            }
            i12 = i5 & 64;
            if (i12 == 0) {
                i8 |= 1572864;
            } else if ((i3 & 3670016) == 0) {
                i8 |= composerStartRestartGroup.changed(fontFamily) ? 1048576 : 524288;
            }
            i13 = i5 & 128;
            if (i13 == 0) {
                i8 |= 12582912;
            } else {
                if ((i3 & 29360128) == 0) {
                    i14 = i8 | (composerStartRestartGroup.changed(j3) ? 8388608 : 4194304);
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else {
                    if ((i3 & 234881024) == 0) {
                        i16 = i15;
                        i14 |= composerStartRestartGroup.changed(textDecoration) ? 67108864 : 33554432;
                    }
                    i17 = i5 & 512;
                    if (i17 == 0) {
                        i14 |= 805306368;
                        i18 = i17;
                    } else if ((i3 & 1879048192) == 0) {
                        i18 = i17;
                        i14 |= composerStartRestartGroup.changed(textAlign) ? 536870912 : 268435456;
                    } else {
                        i18 = i17;
                    }
                    int i36 = i14;
                    i19 = i5 & 1024;
                    if (i19 == 0) {
                        i20 = i4 | 6;
                    } else if ((i4 & 14) == 0) {
                        i20 = i4 | (composerStartRestartGroup.changed(j4) ? 4 : 2);
                    } else {
                        i20 = i4;
                    }
                    i21 = i5 & 2048;
                    if (i21 == 0) {
                        i20 |= 48;
                        i22 = i21;
                    } else if ((i4 & 112) == 0) {
                        i22 = i21;
                        i20 |= composerStartRestartGroup.changed(i) ? 32 : 16;
                    } else {
                        i22 = i21;
                    }
                    int i37 = i20;
                    i23 = i5 & 4096;
                    if (i23 != 0) {
                        if ((i4 & 896) == 0) {
                            z2 = z;
                            i37 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                        }
                        i24 = i5 & 8192;
                        if (i24 != 0) {
                            i25 = i37 | ConfigPackage.FRAME_SIZE_4;
                        } else {
                            int i38 = i37;
                            if ((i4 & 7168) == 0) {
                                i25 = i38 | (composerStartRestartGroup.changed(i2) ? 2048 : 1024);
                            } else {
                                i25 = i38;
                            }
                        }
                        i26 = i5 & 16384;
                        if (i26 != 0) {
                            i25 |= 8192;
                        }
                        i27 = i5 & 32768;
                        if (i27 != 0) {
                            i28 = i25 | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else {
                            int i39 = i25;
                            if ((i4 & 458752) == 0) {
                                i28 = i39 | (composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536);
                            } else {
                                i28 = i39;
                            }
                        }
                        if ((i4 & 3670016) == 0) {
                            i28 |= ((i5 & 65536) == 0 && composerStartRestartGroup.changed(textStyle)) ? 1048576 : 524288;
                        }
                        if (i26 == 16384 && (1533916891 & i36) == 306783378 && (i28 & 2995931) == 599186 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier;
                            fontFamily3 = fontFamily;
                            textAlign3 = textAlign;
                            i32 = i;
                            i33 = i2;
                            map3 = map;
                            function13 = function1;
                            textStyle3 = textStyle;
                            composer2 = composerStartRestartGroup;
                            z4 = z2;
                            j9 = jM2095getUnspecified0d7_KjU;
                            j10 = jM4572getUnspecifiedXSAIIZE;
                            fontStyle4 = fontStyle2;
                            fontWeight4 = fontWeight2;
                            j11 = j3;
                            textDecoration3 = textDecoration;
                            j12 = j4;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i5 & 65536) != 0) {
                                    i28 &= -3670017;
                                }
                                modifier2 = modifier;
                                textAlign2 = textAlign;
                                j5 = j4;
                                i31 = i2;
                                map2 = map;
                                function12 = function1;
                                textStyle2 = textStyle;
                                z3 = z2;
                                j6 = jM2095getUnspecified0d7_KjU;
                                j7 = jM4572getUnspecifiedXSAIIZE;
                                fontStyle3 = fontStyle2;
                                fontWeight3 = fontWeight2;
                                i29 = i28;
                                fontFamily2 = fontFamily;
                                j8 = j3;
                                textDecoration2 = textDecoration;
                                i30 = i;
                            } else {
                                Modifier modifier4 = i34 == 0 ? Modifier.INSTANCE : modifier;
                                if (i7 != 0) {
                                    jM2095getUnspecified0d7_KjU = Color.INSTANCE.m2095getUnspecified0d7_KjU();
                                }
                                if (i9 != 0) {
                                    jM4572getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE();
                                }
                                if (i10 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i11 != 0) {
                                    fontWeight2 = null;
                                }
                                FontFamily fontFamily4 = i12 == 0 ? null : fontFamily;
                                long jM4572getUnspecifiedXSAIIZE2 = i13 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j3;
                                TextDecoration textDecoration4 = i16 == 0 ? null : textDecoration;
                                TextAlign textAlign4 = i18 == 0 ? textAlign : null;
                                long jM4572getUnspecifiedXSAIIZE3 = i19 == 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j4;
                                int iM4311getClipgIe3tQ8 = i22 == 0 ? TextOverflow.INSTANCE.m4311getClipgIe3tQ8() : i;
                                if (i23 != 0) {
                                    z2 = true;
                                }
                                int i40 = i24 == 0 ? Integer.MAX_VALUE : i2;
                                Map mapEmptyMap = i26 == 0 ? MapsKt.emptyMap() : map;
                                Function1 function14 = i27 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.material.TextKt$Text$8
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull TextLayoutResult textLayoutResult) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                        invoke2(textLayoutResult);
                                        return Unit.INSTANCE;
                                    }
                                } : function1;
                                Modifier modifier5 = modifier4;
                                if ((i5 & 65536) == 0) {
                                    i28 &= -3670017;
                                    textStyle2 = (TextStyle) composerStartRestartGroup.consume(LocalTextStyle);
                                } else {
                                    textStyle2 = textStyle;
                                }
                                function12 = function14;
                                i29 = i28;
                                j5 = jM4572getUnspecifiedXSAIIZE3;
                                textAlign2 = textAlign4;
                                map2 = mapEmptyMap;
                                i30 = iM4311getClipgIe3tQ8;
                                int i41 = i40;
                                modifier2 = modifier5;
                                long j13 = jM4572getUnspecifiedXSAIIZE2;
                                i31 = i41;
                                z3 = z2;
                                j6 = jM2095getUnspecified0d7_KjU;
                                fontFamily2 = fontFamily4;
                                j7 = jM4572getUnspecifiedXSAIIZE;
                                fontWeight3 = fontWeight2;
                                textDecoration2 = textDecoration4;
                                fontStyle3 = fontStyle2;
                                j8 = j13;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-422393234, i36, i29, "androidx.compose.material.Text (Text.kt:352)");
                            }
                            int i42 = i36 & 2147483646;
                            int i43 = 286720 | (i29 & 14) | (i29 & 112) | (i29 & 896) | (i29 & 7168);
                            int i44 = i29 << 3;
                            composer2 = composerStartRestartGroup;
                            m1515TextIbK3jfQ(annotatedString, modifier2, j6, j7, fontStyle3, fontWeight3, fontFamily2, j8, textDecoration2, textAlign2, j5, i30, z3, i31, 1, map2, function12, textStyle2, composer2, i42, i43 | (i44 & 3670016) | (i44 & 29360128), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            j9 = j6;
                            j10 = j7;
                            fontStyle4 = fontStyle3;
                            fontWeight4 = fontWeight3;
                            fontFamily3 = fontFamily2;
                            j11 = j8;
                            textDecoration3 = textDecoration2;
                            textAlign3 = textAlign2;
                            j12 = j5;
                            i32 = i30;
                            z4 = z3;
                            i33 = i31;
                            map3 = map2;
                            function13 = function12;
                            textStyle3 = textStyle2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$9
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

                                public final void invoke(@Nullable Composer composer3, int i45) {
                                    TextKt.m1513Text4IGK_g(annotatedString, modifier3, j9, j10, fontStyle4, fontWeight4, fontFamily3, j11, textDecoration3, textAlign3, j12, i32, z4, i33, map3, function13, textStyle3, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i37 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                    z2 = z;
                    i24 = i5 & 8192;
                    if (i24 != 0) {
                    }
                    i26 = i5 & 16384;
                    if (i26 != 0) {
                    }
                    i27 = i5 & 32768;
                    if (i27 != 0) {
                    }
                    if ((i4 & 3670016) == 0) {
                    }
                    if (i26 == 16384) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) == 0) {
                            if (i34 == 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i12 == 0) {
                            }
                            if (i13 == 0) {
                            }
                            if (i16 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            if (i19 == 0) {
                            }
                            if (i22 == 0) {
                            }
                            if (i23 != 0) {
                            }
                            if (i24 == 0) {
                            }
                            if (i26 == 0) {
                            }
                            if (i27 == 0) {
                            }
                            Modifier modifier52 = modifier4;
                            if ((i5 & 65536) == 0) {
                            }
                            function12 = function14;
                            i29 = i28;
                            j5 = jM4572getUnspecifiedXSAIIZE3;
                            textAlign2 = textAlign4;
                            map2 = mapEmptyMap;
                            i30 = iM4311getClipgIe3tQ8;
                            int i412 = i40;
                            modifier2 = modifier52;
                            long j132 = jM4572getUnspecifiedXSAIIZE2;
                            i31 = i412;
                            z3 = z2;
                            j6 = jM2095getUnspecified0d7_KjU;
                            fontFamily2 = fontFamily4;
                            j7 = jM4572getUnspecifiedXSAIIZE;
                            fontWeight3 = fontWeight2;
                            textDecoration2 = textDecoration4;
                            fontStyle3 = fontStyle2;
                            j8 = j132;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i422 = i36 & 2147483646;
                            int i432 = 286720 | (i29 & 14) | (i29 & 112) | (i29 & 896) | (i29 & 7168);
                            int i442 = i29 << 3;
                            composer2 = composerStartRestartGroup;
                            m1515TextIbK3jfQ(annotatedString, modifier2, j6, j7, fontStyle3, fontWeight3, fontFamily2, j8, textDecoration2, textAlign2, j5, i30, z3, i31, 1, map2, function12, textStyle2, composer2, i422, i432 | (i442 & 3670016) | (i442 & 29360128), 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            modifier3 = modifier2;
                            j9 = j6;
                            j10 = j7;
                            fontStyle4 = fontStyle3;
                            fontWeight4 = fontWeight3;
                            fontFamily3 = fontFamily2;
                            j11 = j8;
                            textDecoration3 = textDecoration2;
                            textAlign3 = textAlign2;
                            j12 = j5;
                            i32 = i30;
                            z4 = z3;
                            i33 = i31;
                            map3 = map2;
                            function13 = function12;
                            textStyle3 = textStyle2;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i16 = i15;
                i17 = i5 & 512;
                if (i17 == 0) {
                }
                int i362 = i14;
                i19 = i5 & 1024;
                if (i19 == 0) {
                }
                i21 = i5 & 2048;
                if (i21 == 0) {
                }
                int i372 = i20;
                i23 = i5 & 4096;
                if (i23 != 0) {
                }
                z2 = z;
                i24 = i5 & 8192;
                if (i24 != 0) {
                }
                i26 = i5 & 16384;
                if (i26 != 0) {
                }
                i27 = i5 & 32768;
                if (i27 != 0) {
                }
                if ((i4 & 3670016) == 0) {
                }
                if (i26 == 16384) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i14 = i8;
            i15 = i5 & 256;
            if (i15 != 0) {
            }
            i16 = i15;
            i17 = i5 & 512;
            if (i17 == 0) {
            }
            int i3622 = i14;
            i19 = i5 & 1024;
            if (i19 == 0) {
            }
            i21 = i5 & 2048;
            if (i21 == 0) {
            }
            int i3722 = i20;
            i23 = i5 & 4096;
            if (i23 != 0) {
            }
            z2 = z;
            i24 = i5 & 8192;
            if (i24 != 0) {
            }
            i26 = i5 & 16384;
            if (i26 != 0) {
            }
            i27 = i5 & 32768;
            if (i27 != 0) {
            }
            if ((i4 & 3670016) == 0) {
            }
            if (i26 == 16384) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        i9 = i5 & 8;
        if (i9 == 0) {
        }
        i10 = i5 & 16;
        if (i10 == 0) {
        }
        i11 = i5 & 32;
        if (i11 == 0) {
        }
        i12 = i5 & 64;
        if (i12 == 0) {
        }
        i13 = i5 & 128;
        if (i13 == 0) {
        }
        i14 = i8;
        i15 = i5 & 256;
        if (i15 != 0) {
        }
        i16 = i15;
        i17 = i5 & 512;
        if (i17 == 0) {
        }
        int i36222 = i14;
        i19 = i5 & 1024;
        if (i19 == 0) {
        }
        i21 = i5 & 2048;
        if (i21 == 0) {
        }
        int i37222 = i20;
        i23 = i5 & 4096;
        if (i23 != 0) {
        }
        z2 = z;
        i24 = i5 & 8192;
        if (i24 != 0) {
        }
        i26 = i5 & 16384;
        if (i26 != 0) {
        }
        i27 = i5 & 32768;
        if (i27 != 0) {
        }
        if ((i4 & 3670016) == 0) {
        }
        if (i26 == 16384) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }
}

package androidx.compose.material;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ReadOnlyComposable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0088\u0001\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0088\u0001\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u001c\u0010\t\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0014\u0010 \u001a\u00020!*\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"LocalColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/Colors;", "getLocalColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "primarySurface", "Landroidx/compose/ui/graphics/Color;", "getPrimarySurface", "(Landroidx/compose/material/Colors;)J", "contentColorFor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColorFor-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)J", "darkColors", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", StravaActivity.ERROR, "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "darkColors-2qZNXz8", "(JJJJJJJJJJJJ)Landroidx/compose/material/Colors;", "lightColors", "lightColors-2qZNXz8", "contentColorFor-4WTKRHQ", "(Landroidx/compose/material/Colors;J)J", "updateColorsFrom", "", Vo2MaxRecord.MeasurementMethod.OTHER, "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Colors.kt\nandroidx/compose/material/ColorsKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,337:1\n658#2:338\n646#2:339\n74#3:340\n*S KotlinDebug\n*F\n+ 1 Colors.kt\nandroidx/compose/material/ColorsKt\n*L\n297#1:338\n297#1:339\n297#1:340\n*E\n"})
/* loaded from: classes.dex */
public final class ColorsKt {

    @NotNull
    private static final ProvidableCompositionLocal<Colors> LocalColors = CompositionLocalKt.staticCompositionLocalOf(new Function0<Colors>() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Colors invoke() {
            return ColorsKt.m1297lightColors2qZNXz8$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
        }
    });

    /* renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m1292contentColorFor4WTKRHQ(@NotNull Colors colors, long j) {
        if (!Color.m2060equalsimpl0(j, colors.m1275getPrimary0d7_KjU()) && !Color.m2060equalsimpl0(j, colors.m1276getPrimaryVariant0d7_KjU())) {
            if (!Color.m2060equalsimpl0(j, colors.m1277getSecondary0d7_KjU()) && !Color.m2060equalsimpl0(j, colors.m1278getSecondaryVariant0d7_KjU())) {
                return Color.m2060equalsimpl0(j, colors.m1268getBackground0d7_KjU()) ? colors.m1270getOnBackground0d7_KjU() : Color.m2060equalsimpl0(j, colors.m1279getSurface0d7_KjU()) ? colors.m1274getOnSurface0d7_KjU() : Color.m2060equalsimpl0(j, colors.m1269getError0d7_KjU()) ? colors.m1271getOnError0d7_KjU() : Color.INSTANCE.m2095getUnspecified0d7_KjU();
            }
            return colors.m1273getOnSecondary0d7_KjU();
        }
        return colors.m1272getOnPrimary0d7_KjU();
    }

    @Composable
    @ReadOnlyComposable
    /* renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m1293contentColorForek8zF_U(long j, @Nullable Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(441849991, i, -1, "androidx.compose.material.contentColorFor (Colors.kt:296)");
        }
        long jM1292contentColorFor4WTKRHQ = m1292contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColors(composer, 6), j);
        if (jM1292contentColorFor4WTKRHQ == Color.INSTANCE.m2095getUnspecified0d7_KjU()) {
            jM1292contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).m2069unboximpl();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1292contentColorFor4WTKRHQ;
    }

    @NotNull
    /* renamed from: darkColors-2qZNXz8, reason: not valid java name */
    public static final Colors m1294darkColors2qZNXz8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        return new Colors(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, false, null);
    }

    /* renamed from: darkColors-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ Colors m1295darkColors2qZNXz8$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, int i, Object obj) {
        long jColor = (i & 1) != 0 ? ColorKt.Color(4290479868L) : j;
        long jColor2 = (i & 2) != 0 ? ColorKt.Color(4281794739L) : j2;
        long jColor3 = (i & 4) != 0 ? ColorKt.Color(4278442694L) : j3;
        long j13 = (i & 8) != 0 ? jColor3 : j4;
        long jColor4 = (i & 16) != 0 ? ColorKt.Color(4279374354L) : j5;
        long jColor5 = (i & 32) != 0 ? ColorKt.Color(4279374354L) : j6;
        long jColor6 = (i & 64) != 0 ? ColorKt.Color(4291782265L) : j7;
        long jM2085getBlack0d7_KjU = (i & 128) != 0 ? Color.INSTANCE.m2085getBlack0d7_KjU() : j8;
        long jM2085getBlack0d7_KjU2 = (i & 256) != 0 ? Color.INSTANCE.m2085getBlack0d7_KjU() : j9;
        long jM2096getWhite0d7_KjU = (i & 512) != 0 ? Color.INSTANCE.m2096getWhite0d7_KjU() : j10;
        long jM2096getWhite0d7_KjU2 = (i & 1024) != 0 ? Color.INSTANCE.m2096getWhite0d7_KjU() : j11;
        if ((i & 2048) != 0) {
            j12 = Color.INSTANCE.m2085getBlack0d7_KjU();
        }
        return m1294darkColors2qZNXz8(jColor, jColor2, jColor3, j13, jColor4, jColor5, jColor6, jM2085getBlack0d7_KjU, jM2085getBlack0d7_KjU2, jM2096getWhite0d7_KjU, jM2096getWhite0d7_KjU2, j12);
    }

    @NotNull
    public static final ProvidableCompositionLocal<Colors> getLocalColors() {
        return LocalColors;
    }

    public static final long getPrimarySurface(@NotNull Colors colors) {
        return colors.isLight() ? colors.m1275getPrimary0d7_KjU() : colors.m1279getSurface0d7_KjU();
    }

    @NotNull
    /* renamed from: lightColors-2qZNXz8, reason: not valid java name */
    public static final Colors m1296lightColors2qZNXz8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        return new Colors(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, true, null);
    }

    /* renamed from: lightColors-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ Colors m1297lightColors2qZNXz8$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, int i, Object obj) {
        long jColor = (i & 1) != 0 ? ColorKt.Color(4284612846L) : j;
        long jColor2 = (i & 2) != 0 ? ColorKt.Color(4281794739L) : j2;
        long jColor3 = (i & 4) != 0 ? ColorKt.Color(4278442694L) : j3;
        long jColor4 = (i & 8) != 0 ? ColorKt.Color(4278290310L) : j4;
        long jM2096getWhite0d7_KjU = (i & 16) != 0 ? Color.INSTANCE.m2096getWhite0d7_KjU() : j5;
        long jM2096getWhite0d7_KjU2 = (i & 32) != 0 ? Color.INSTANCE.m2096getWhite0d7_KjU() : j6;
        long jColor5 = (i & 64) != 0 ? ColorKt.Color(4289724448L) : j7;
        long jM2096getWhite0d7_KjU3 = (i & 128) != 0 ? Color.INSTANCE.m2096getWhite0d7_KjU() : j8;
        long j13 = jColor;
        long jM2085getBlack0d7_KjU = (i & 256) != 0 ? Color.INSTANCE.m2085getBlack0d7_KjU() : j9;
        long jM2085getBlack0d7_KjU2 = (i & 512) != 0 ? Color.INSTANCE.m2085getBlack0d7_KjU() : j10;
        long jM2085getBlack0d7_KjU3 = (i & 1024) != 0 ? Color.INSTANCE.m2085getBlack0d7_KjU() : j11;
        if ((i & 2048) != 0) {
            j12 = Color.INSTANCE.m2096getWhite0d7_KjU();
        }
        return m1296lightColors2qZNXz8(j13, jColor2, jColor3, jColor4, jM2096getWhite0d7_KjU, jM2096getWhite0d7_KjU2, jColor5, jM2096getWhite0d7_KjU3, jM2085getBlack0d7_KjU, jM2085getBlack0d7_KjU2, jM2085getBlack0d7_KjU3, j12);
    }

    public static final void updateColorsFrom(@NotNull Colors colors, @NotNull Colors colors2) {
        colors.m1287setPrimary8_81llA$material_release(colors2.m1275getPrimary0d7_KjU());
        colors.m1288setPrimaryVariant8_81llA$material_release(colors2.m1276getPrimaryVariant0d7_KjU());
        colors.m1289setSecondary8_81llA$material_release(colors2.m1277getSecondary0d7_KjU());
        colors.m1290setSecondaryVariant8_81llA$material_release(colors2.m1278getSecondaryVariant0d7_KjU());
        colors.m1280setBackground8_81llA$material_release(colors2.m1268getBackground0d7_KjU());
        colors.m1291setSurface8_81llA$material_release(colors2.m1279getSurface0d7_KjU());
        colors.m1281setError8_81llA$material_release(colors2.m1269getError0d7_KjU());
        colors.m1284setOnPrimary8_81llA$material_release(colors2.m1272getOnPrimary0d7_KjU());
        colors.m1285setOnSecondary8_81llA$material_release(colors2.m1273getOnSecondary0d7_KjU());
        colors.m1282setOnBackground8_81llA$material_release(colors2.m1270getOnBackground0d7_KjU());
        colors.m1286setOnSurface8_81llA$material_release(colors2.m1274getOnSurface0d7_KjU());
        colors.m1283setOnError8_81llA$material_release(colors2.m1271getOnError0d7_KjU());
        colors.setLight$material_release(colors2.isLight());
    }
}

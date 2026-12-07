package com.oplus.aiunit.vision;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u001a\u0010\u0014\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u001a\u0010\u0016\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0015\u0010\u0004\"\u001a\u0010\u0017\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u001a\u0010\u001c\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0012\u0010\u001b\"\u001a\u0010\u001d\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\t\u0010\u001b\"\u001a\u0010\u001f\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001e\u0010\u001b\"\u001a\u0010\"\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001b\"\u001a\u0010$\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0002\u001a\u0004\b\u000f\u0010\u0004\"\u001a\u0010)\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0001\u0010(\"\u001a\u0010.\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0006\u0010-\"\u001a\u00100\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b\u0019\u0010-\"\u001a\u00103\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\u0004\"\u001a\u00105\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010\u0002\u001a\u0004\b4\u0010\u0004\"\u001a\u00107\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b6\u0010\u0004\"\u001a\u00109\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b8\u0010-\"\u001a\u0010:\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b \u0010-\"\u001a\u0010;\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b&\u0010-\"\u001a\u0010<\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b+\u0010-\"\u001a\u0010=\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b1\u0010\u0004\"\u001a\u0010?\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b#\u0010\u0004\"\u001a\u0010A\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\b/\u0010\u0004\"\u001a\u0010D\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010,\u001a\u0004\bC\u0010-¨\u0006E"}, d2 = {"Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "x", "()F", "FloatWindowTrackerWidth", "b", "w", "FloatWindowTrackerHeight", "c", "k", "FloatWindowHrBarHeight", "d", "j", "FloatWindowHrBarContainerHeight", "e", "g", "FloatWindowDataWidth", "f", "u", "FloatWindowOperationWidth", CmcdData.STREAMING_FORMAT_HLS, "FloatWindowExpandedDataLeft", "FloatWindowCollapsedDataTop", "Landroidx/compose/foundation/shape/RoundedCornerShape;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/foundation/shape/RoundedCornerShape;", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "FloatWindowDataShape", "FloatWindowChromeCapsuleShape", "getFloatWindowOperationShape", "FloatWindowOperationShape", CmcdData.STREAM_TYPE_LIVE, "getFloatWindowShape", "FloatWindowShape", CmcdData.OBJECT_TYPE_MANIFEST, "FloatWindowDataBlurRadius", "Landroidx/compose/ui/graphics/Brush;", "n", "Landroidx/compose/ui/graphics/Brush;", "()Landroidx/compose/ui/graphics/Brush;", "FloatWindowBackgroundBrush", "Landroidx/compose/ui/graphics/Color;", "o", "J", "()J", "FloatWindowChromeCapsuleBackground", TtmlNode.TAG_P, "FloatWindowExpandedDataScrim", "q", "t", "FloatWindowOperationTopIconSize", "r", "FloatWindowOperationPrimaryButtonSize", CmcdData.STREAMING_FORMAT_SS, "FloatWindowOperationPrimaryIconSize", "v", "FloatWindowPrimaryButtonBackground", "FloatWindowOpacitySliderActive", "FloatWindowOpacitySliderInactive", "FloatWindowOpacitySliderThumb", "FloatWindowOpacitySliderWidth", "y", "FloatWindowOpacitySliderHeight", "z", "FloatWindowOpacitySliderThumbSize", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getFloatWindowExpandedBackground", "FloatWindowExpandedBackground", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowContentTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowContentTokens.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowContentTokensKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,57:1\n154#2:58\n154#2:59\n154#2:60\n154#2:61\n154#2:62\n154#2:63\n154#2:64\n154#2:65\n154#2:66\n154#2:67\n154#2:68\n154#2:69\n154#2:70\n154#2:71\n154#2:72\n154#2:73\n*S KotlinDebug\n*F\n+ 1 FloatWindowContentTokens.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowContentTokensKt\n*L\n7#1:58\n8#1:59\n9#1:60\n12#1:61\n14#1:62\n16#1:63\n18#1:64\n20#1:65\n22#1:66\n28#1:67\n36#1:68\n38#1:69\n40#1:70\n50#1:71\n51#1:72\n52#1:73\n*E\n"})
/* loaded from: classes7.dex */
public final class mz7 {
    public static final long A;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    @NotNull
    public static final RoundedCornerShape i;

    @NotNull
    public static final RoundedCornerShape j;

    @NotNull
    public static final RoundedCornerShape k;

    @NotNull
    public static final RoundedCornerShape l;
    public static final float m;

    @NotNull
    public static final Brush n;
    public static final long o;
    public static final long p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final long w;
    public static final float x;
    public static final float y;
    public static final float z;

    static {
        float f2 = 4;
        a = Dp.m4370constructorimpl(f2);
        float fM4370constructorimpl = Dp.m4370constructorimpl(12);
        b = fM4370constructorimpl;
        c = Dp.m4370constructorimpl(6);
        d = fM4370constructorimpl;
        float f3 = 122;
        e = Dp.m4370constructorimpl(f3);
        f = Dp.m4370constructorimpl(f3);
        float f4 = 0;
        g = Dp.m4370constructorimpl(f4);
        h = Dp.m4370constructorimpl(f4);
        float f5 = 18;
        RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5));
        i = roundedCornerShapeM823RoundedCornerShape0680j_4;
        RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5));
        j = roundedCornerShapeM823RoundedCornerShape0680j_42;
        k = roundedCornerShapeM823RoundedCornerShape0680j_42;
        l = roundedCornerShapeM823RoundedCornerShape0680j_4;
        m = Dp.m4370constructorimpl(f2);
        n = pz7.a.a();
        o = ColorKt.Color(2785017856L);
        p = ColorKt.Color(2147483648L);
        q = Dp.m4370constructorimpl(20);
        r = Dp.m4370constructorimpl(48);
        s = Dp.m4370constructorimpl(28);
        t = ColorKt.Color(704643071);
        u = ColorKt.Color(4278223103L);
        v = ColorKt.Color(872415231);
        w = Color.INSTANCE.m2096getWhite0d7_KjU();
        x = Dp.m4370constructorimpl(104);
        y = Dp.m4370constructorimpl(f5);
        z = Dp.m4370constructorimpl(14);
        A = ColorKt.Color(2130706432);
    }

    @NotNull
    public static final Brush a() {
        return n;
    }

    public static final long b() {
        return o;
    }

    @NotNull
    public static final RoundedCornerShape c() {
        return j;
    }

    public static final float d() {
        return h;
    }

    public static final float e() {
        return m;
    }

    @NotNull
    public static final RoundedCornerShape f() {
        return i;
    }

    public static final float g() {
        return e;
    }

    public static final float h() {
        return g;
    }

    public static final long i() {
        return p;
    }

    public static final float j() {
        return d;
    }

    public static final float k() {
        return c;
    }

    public static final long l() {
        return u;
    }

    public static final float m() {
        return y;
    }

    public static final long n() {
        return v;
    }

    public static final long o() {
        return w;
    }

    public static final float p() {
        return z;
    }

    public static final float q() {
        return x;
    }

    public static final float r() {
        return r;
    }

    public static final float s() {
        return s;
    }

    public static final float t() {
        return q;
    }

    public static final float u() {
        return f;
    }

    public static final long v() {
        return t;
    }

    public static final float w() {
        return b;
    }

    public static final float x() {
        return a;
    }
}

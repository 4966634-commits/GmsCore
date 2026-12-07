package com.heytap.sports.cast.floatwindow;

import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.floatwindow.a;
import com.heytap.sports.cast.floatwindow.o;
import com.oplus.aiunit.vision.DesktopSafeInsetsPx;
import com.oplus.aiunit.vision.DragClampContext;
import com.oplus.aiunit.vision.FloatWindowDragClampRanges;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g18;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.tz7;
import com.oplus.aiunit.vision.u08;
import com.oplus.aiunit.vision.v08;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\f\u001a#\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0013\u0010\u0019\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010\u001a\u001a\u0013\u0010$\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b$\u0010\u001a\u001a+\u0010&\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b&\u0010'\u001a+\u0010(\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b(\u0010'\u001a\u001b\u0010,\u001a\u00020+*\u00020\u00002\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010.\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b.\u0010\u001a\u001a+\u0010/\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b/\u0010'\u001a#\u00100\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b0\u0010\u0011\u001a+\u00101\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b1\u0010'\u001a+\u00102\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b2\u0010'\u001a5\u00105\u001a\u000204*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u00103\u001a\u00020\u0007H\u0000¢\u0006\u0004\b5\u00106\u001a+\u00107\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b7\u0010'\u001a\u0013\u00108\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b8\u0010\u001a\u001a\u001f\u0010:\u001a\u00020\u0007*\u00020\u00002\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b:\u0010;\u001a#\u0010=\u001a\u00020<*\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b=\u0010>\u001a/\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00002\u0006\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u0001H\u0000¢\u0006\u0004\bA\u0010B\u001a7\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00002\u0006\u0010C\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\bD\u0010E\u001a\u0013\u0010G\u001a\u00020F*\u00020\u0000H\u0000¢\u0006\u0004\bG\u0010H\u001a\u001b\u0010J\u001a\u000204*\u00020\u00002\u0006\u0010I\u001a\u00020FH\u0000¢\u0006\u0004\bJ\u0010K\u001a)\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n*\u00020\u00002\u0006\u0010I\u001a\u00020FH\u0000¢\u0006\u0004\bL\u0010M\u001a7\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n*\u00020\u00002\u0006\u0010I\u001a\u00020F2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u0007H\u0000¢\u0006\u0004\bQ\u0010R\u001a\u001f\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n*\u00020\u0000H\u0000¢\u0006\u0004\bS\u0010\f\u001a+\u0010T\u001a\u00020+*\u00020\u00002\u0006\u0010I\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u0001H\u0000¢\u0006\u0004\bT\u0010U\u001a+\u0010X\u001a\u000204*\u00020\u00002\u0006\u0010W\u001a\u00020V2\u0006\u0010C\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0000¢\u0006\u0004\bX\u0010Y\u001a\u001f\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u0000H\u0000¢\u0006\u0004\bZ\u0010\f\u001a\u001f\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n*\u00020\u0000H\u0000¢\u0006\u0004\b[\u0010\f\u001a\u001b\u0010]\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\\\u001a\u00020\u0007H\u0000¢\u0006\u0004\b]\u0010\u001d\u001a+\u0010^\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u0007H\u0000¢\u0006\u0004\b^\u0010_\u001a\u0013\u0010`\u001a\u00020)*\u00020\u0000H\u0000¢\u0006\u0004\b`\u0010a\u001a;\u0010e\u001a\u00020N*\u00020\u00002\u0006\u0010b\u001a\u00020V2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0000¢\u0006\u0004\be\u0010f\u001a\u0015\u0010h\u001a\u0004\u0018\u00010g*\u00020\u0000H\u0000¢\u0006\u0004\bh\u0010i\u001a\u001b\u0010j\u001a\u00020+*\u00020\u00002\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\bj\u0010-\u001a\u001b\u0010k\u001a\u00020\u0007*\u00020\u00002\u0006\u0010%\u001a\u00020\u0007H\u0000¢\u0006\u0004\bk\u0010\u001d\u001a\u0013\u0010l\u001a\u000204*\u00020\u0000H\u0000¢\u0006\u0004\bl\u0010m¨\u0006n"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "", TtmlNode.START, TtmlNode.END, "fraction", "z", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;FFF)F", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IIF)I", "Lkotlin/Pair;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)Lkotlin/Pair;", "d", "scale", "density", "g", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;FF)I", "dataX", "dataY", "P", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;II)Lkotlin/Pair;", "windowX", "windowY", "j", "S", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)I", "targetScreenX", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;I)I", "minDataX", "maxDataX", "offsetX", "Q", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;III)Lkotlin/Pair;", ExifInterface.GPS_DIRECTION_TRUE, "R", "screenH", "C", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IFF)I", "x", "", "reason", "", "J", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;)V", "y", "N", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "D", "c", "tolerancePx", "", "u", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IFFI)Z", "r", "q", "offsetY", "o", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/Integer;)I", "Lcom/oplus/aiunit/vision/io5;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IF)Lcom/oplus/aiunit/vision/io5;", "ratioX", "ratioY", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;FF)Lkotlin/Pair;", "screenW", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IFF)Lkotlin/Pair;", "Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;", "f", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;", "mode", "t", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;)Z", "I", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;)Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/rz7;", "ranges", "dataOffsetY", "H", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;Lcom/oplus/aiunit/vision/rz7;I)Lkotlin/Pair;", "G", UserInfo.SEX_FEMALE, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;FF)V", "Lcom/heytap/sports/cast/floatwindow/a$a;", "bounds", "b", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/a$a;II)Z", "k", "B", "screenY", "w", "n", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;FFI)I", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)Ljava/lang/String;", "videoBounds", "dataWidthPx", "windowHeightPx", UserInfo.SEX_OTHER, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/a$a;FIII)Lcom/oplus/aiunit/vision/rz7;", "Lcom/oplus/aiunit/vision/mk6;", "e", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)Lcom/oplus/aiunit/vision/mk6;", "M", "K", "L", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)Z", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowGeometry.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowGeometryKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,735:1\n1#2:736\n*E\n"})
/* loaded from: classes7.dex */
public final class n {
    public static final int A(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return (int) (i + ((i2 - i) * f));
    }

    @NotNull
    public static final Pair<Integer, Integer> B(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Pair<Integer, Integer> pairE;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        if (sportFloatWindowHelper.W().getValue().intValue() == 2) {
            return sportFloatWindowHelper.k2();
        }
        FloatWindowPositionMode floatWindowPositionModeF = f(sportFloatWindowHelper);
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            Pair<Integer, Integer> pairK = k(sportFloatWindowHelper);
            return P(sportFloatWindowHelper, pairK.getFirst().intValue(), pairK.getSecond().intValue());
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = d(sportFloatWindowHelper);
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue, iIntValue2, f, fM, pairD.getSecond().intValue(), n(sportFloatWindowHelper, fM, f, pairD.getSecond().intValue()), false, false, null, null, 960, null);
        if (t(sportFloatWindowHelper, floatWindowPositionModeF)) {
            Pair<Float, Float> pairI = I(sportFloatWindowHelper, floatWindowPositionModeF);
            Intrinsics.checkNotNull(pairI);
            pairE = E(sportFloatWindowHelper, pairI.component1().floatValue(), pairI.component2().floatValue());
        } else {
            pairE = floatWindowPositionModeF == FloatWindowPositionMode.COURSE_VIDEO ? tz7.a.c(floatWindowDragClampRangesP1, pairD.getSecond().intValue()) : k(sportFloatWindowHelper);
        }
        Pair<Integer, Integer> pairP = P(sportFloatWindowHelper, pairE.getFirst().intValue(), pairE.getSecond().intValue());
        int top = m(sportFloatWindowHelper, iIntValue2, f).getTop();
        int iX = x(sportFloatWindowHelper, iIntValue2, f, fM);
        Pair<Float, Float> pairI2 = I(sportFloatWindowHelper, floatWindowPositionModeF);
        Integer cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        Boolean boolValueOf = composeView != null ? Boolean.valueOf(composeView.isAttachedToWindow()) : null;
        f2b.o("SportFloatWindowHelper", "loadPosition: mode=" + floatWindowPositionModeF + " ratio=" + pairI2 + " data=" + pairE + " window=" + pairP + " ranges=" + floatWindowDragClampRangesP1 + " layoutMinusScreen=" + cachedLayoutToScreenDeltaPx + " attached=" + boolValueOf + " offsetY=" + pairD.getSecond());
        boolean zT = t(sportFloatWindowHelper, floatWindowPositionModeF);
        StringBuilder sb = new StringBuilder();
        sb.append("data=");
        sb.append(pairE);
        sb.append(", windowOrigin=");
        sb.append(pairP);
        sb.append(", ranges=");
        sb.append(floatWindowDragClampRangesP1);
        sb.append(", safeTop=");
        sb.append(top);
        sb.append(", layoutMinusUsed=");
        sb.append(iX);
        sb.append(", expectMinWindowY=");
        sb.append(top + iX);
        sb.append(", hasRatio=");
        sb.append(zT);
        t.c(sportFloatWindowHelper, "loadPosition", sb.toString());
        return pairP;
    }

    public static final int C(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        if (!sportFloatWindowHelper.V0().getValue().booleanValue() || !sportFloatWindowHelper.T0().getValue().booleanValue()) {
            i -= m(sportFloatWindowHelper, i, f).getBottom();
        }
        return i - g(sportFloatWindowHelper, f2, f);
    }

    public static final int D(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return (sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue()) ? C(sportFloatWindowHelper, i, f, f2) : C(sportFloatWindowHelper, i, f, f2) + 24;
    }

    @NotNull
    public static final Pair<Integer, Integer> E(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            return TuplesKt.to(54, Integer.valueOf(LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE));
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f3 = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = d(sportFloatWindowHelper);
        boolean z = f(sportFloatWindowHelper) == FloatWindowPositionMode.DESKTOP;
        int iD = z ? tz7.a.d() : pairD.getSecond().intValue();
        return g18.a.b(f, f2, SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue, iIntValue2, f3, fM, iD, n(sportFloatWindowHelper, fM, f3, iD), false, false, null, z ? 0 : null, 448, null), iD);
    }

    public static final void F(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull FloatWindowPositionMode mode, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        hnh hnhVarM = hnh.m("sp_float_window");
        hnhVarM.y(mode.getPrefRatioX(), f);
        hnhVarM.y(mode.getPrefRatioY(), f2);
    }

    @NotNull
    public static final Pair<Float, Float> G(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Float, Float> pairI = I(sportFloatWindowHelper, f(sportFloatWindowHelper));
        return pairI == null ? TuplesKt.to(Float.valueOf(0.05f), Float.valueOf(0.15f)) : pairI;
    }

    @NotNull
    public static final Pair<Float, Float> H(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull FloatWindowPositionMode mode, @NotNull FloatWindowDragClampRanges ranges, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Pair<Float, Float> pairI = I(sportFloatWindowHelper, mode);
        if (pairI != null) {
            return pairI;
        }
        Pair<Integer, Integer> pairC = tz7.a.c(ranges, i);
        return g18.a.d(pairC.component1().intValue(), pairC.component2().intValue(), ranges, ranges, i);
    }

    @Nullable
    public static final Pair<Float, Float> I(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull FloatWindowPositionMode mode) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        hnh hnhVarM = hnh.m("sp_float_window");
        if (hnhVarM.e(mode.getPrefRatioX())) {
            return TuplesKt.to(Float.valueOf(hnhVarM.k(mode.getPrefRatioX(), 0.05f)), Float.valueOf(hnhVarM.k(mode.getPrefRatioY(), 0.15f)));
        }
        return null;
    }

    public static final void J(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String reason) {
        Integer cachedLayoutToScreenDeltaPx;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx() != null && ((cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx()) == null || cachedLayoutToScreenDeltaPx.intValue() != 0)) {
            f2b.o("SportFloatWindowHelper", "resetLayoutToScreenDelta: reason=" + reason + ", cleared=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx());
        }
        sportFloatWindowHelper.u1(0);
    }

    public static final int K(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return tz7.a.e(x(sportFloatWindowHelper, i, sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density, sportFloatWindowHelper.M()), sportFloatWindowHelper.getStableDesktopLayoutMinusScreenY(), true);
    }

    public static final boolean L(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        DragClampContext dragClampContextE;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
        if (courseVideoDragBoundsPx == null || !courseVideoDragBoundsPx.e() || (dragClampContextE = e(sportFloatWindowHelper)) == null) {
            return true;
        }
        return !b(sportFloatWindowHelper, courseVideoDragBoundsPx, dragClampContextE.getScreenW(), dragClampContextE.getScreenH());
    }

    public static final void M(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String reason) {
        Pair<Integer, Integer> pairJ0;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(l(sportFloatWindowHelper), "desktop") && (pairJ0 = sportFloatWindowHelper.j0()) != null) {
            int iX = x(sportFloatWindowHelper, pairJ0.getSecond().intValue(), sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density, sportFloatWindowHelper.M());
            sportFloatWindowHelper.c2(Integer.valueOf(iX));
            f2b.o("SportFloatWindowHelper", "snapshot stable desktop layoutMinus=" + iX + " reason=" + reason);
        }
    }

    public static final int N(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return i - m(sportFloatWindowHelper, i, f).getBottom();
    }

    @NotNull
    public static final FloatWindowDragClampRanges O(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull a.VideoBoundsPx videoBounds, float f, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(videoBounds, "videoBounds");
        int iCeil = (int) Math.ceil(10 * f);
        a aVar = a.a;
        Pair pairC = a.c(aVar, videoBounds, iCeil, i, 0, 0, 24, null);
        int iIntValue = ((Number) pairC.component1()).intValue();
        int iIntValue2 = ((Number) pairC.component2()).intValue();
        Pair<Integer, Integer> pairD = aVar.d(videoBounds, iCeil, i2, i3);
        FloatWindowDragClampRanges floatWindowDragClampRanges = new FloatWindowDragClampRanges(iIntValue, iIntValue2, pairD.component1().intValue(), pairD.component2().intValue());
        qz7.a.b("clamp video min/maxDataX=" + floatWindowDragClampRanges.getMinDataX() + "/" + floatWindowDragClampRanges.getMaxDataX() + " min/maxScreenY=" + floatWindowDragClampRanges.getMinWindowY() + "/" + floatWindowDragClampRanges.getMaxWindowY() + " windowH=" + i2 + " offsetY=" + i3 + " video=[" + videoBounds.getLeft() + Consistents.CONTACT_DOS + videoBounds.getTop() + Consistents.CONTACT_DOS + videoBounds.getRight() + Consistents.CONTACT_DOS + videoBounds.getBottom() + "]");
        return floatWindowDragClampRanges;
    }

    @NotNull
    public static final Pair<Integer, Integer> P(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, int i2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Integer, Integer> pairD = d(sportFloatWindowHelper);
        return TuplesKt.to(Integer.valueOf(i - pairD.getFirst().intValue()), Integer.valueOf(i2 - pairD.getSecond().intValue()));
    }

    @NotNull
    public static final Pair<Integer, Integer> Q(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        int i4 = i - i3;
        return TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(RangesKt.coerceAtLeast(i2 - i3, i4)));
    }

    public static final int R(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return T(sportFloatWindowHelper) + q(sportFloatWindowHelper);
    }

    public static final int S(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && composeView.isAttachedToWindow()) {
            int[] iArr = new int[2];
            composeView.getLocationOnScreen(iArr);
            return iArr[0];
        }
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams != null) {
            return layoutParams.x;
        }
        return 0;
    }

    public static final int T(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && composeView.isAttachedToWindow()) {
            int[] iArr = new int[2];
            composeView.getLocationOnScreen(iArr);
            return iArr[1] - MathKt.roundToInt(composeView.getTranslationY());
        }
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams != null) {
            return layoutParams.y;
        }
        return 0;
    }

    public static final int a(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return i;
        }
        int iS = S(sportFloatWindowHelper);
        u08 u08Var = u08.a;
        if (u08Var.c(layoutParams.x, sportFloatWindowHelper.getPendingTeleportIntendedScreenX(), i)) {
            return layoutParams.x;
        }
        if (u08.e(u08Var, layoutParams.x, iS, 0, 4, null)) {
            layoutParams.x = i;
            sportFloatWindowHelper.Z1(Integer.valueOf(i));
            return layoutParams.x;
        }
        int iB = u08Var.b(u08Var.a(iS, sportFloatWindowHelper.getPendingTeleportIntendedScreenX()), i);
        if (iB != 0) {
            layoutParams.x += iB;
        }
        sportFloatWindowHelper.Z1(Integer.valueOf(i));
        return layoutParams.x;
    }

    public static final boolean b(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull a.VideoBoundsPx bounds, int i, int i2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (!bounds.e()) {
            f2b.v("SportFloatWindowHelper", "videoBounds implausible: invalid bounds=" + bounds);
            return false;
        }
        boolean zA = a.a.a(bounds, i, i2);
        if (!zA) {
            f2b.v("SportFloatWindowHelper", "videoBounds implausible: bounds=" + bounds + ", screen=" + i + "x" + i2);
        }
        return zA;
    }

    public static final int c(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return RangesKt.coerceAtLeast((N(sportFloatWindowHelper, i, f, f2) - D(sportFloatWindowHelper, i, f, f2)) - i(sportFloatWindowHelper, f2, f), 0);
    }

    @NotNull
    public static final Pair<Integer, Integer> d(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        int iFloatValue;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        int iIntValue = s(sportFloatWindowHelper).component1().intValue();
        Float value = sportFloatWindowHelper.t0().getValue();
        if (value != null) {
            iFloatValue = MathKt.roundToInt(value.floatValue() * sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density * sportFloatWindowHelper.M());
        } else if (sportFloatWindowHelper.W0().getValue().booleanValue()) {
            iFloatValue = (int) (sportFloatWindowHelper.s0().getValue().floatValue() * sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density * sportFloatWindowHelper.M());
        } else {
            iFloatValue = 0;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iFloatValue));
    }

    @Nullable
    public static final DragClampContext e(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            return null;
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = d(sportFloatWindowHelper);
        return new DragClampContext(iIntValue, iIntValue2, f, fM, pairD.getSecond().intValue(), n(sportFloatWindowHelper, fM, f, pairD.getSecond().intValue()));
    }

    @NotNull
    public static final FloatWindowPositionMode f(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return tz7.a.g(l(sportFloatWindowHelper));
    }

    public static final int g(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return RangesKt.coerceAtLeast((int) (sportFloatWindowHelper.L0().getValue().floatValue() * f * f2), 1);
    }

    @NotNull
    public static final Pair<Integer, Integer> h(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        int i2 = (int) (16 * f);
        return TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(RangesKt.coerceAtLeast((i - ((int) ((122 * f2) * f))) - i2, i2)));
    }

    public static final int i(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return (int) (sportFloatWindowHelper.e0().getValue().floatValue() * f * f2);
    }

    @NotNull
    public static final Pair<Integer, Integer> j(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, int i2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Integer, Integer> pairD = d(sportFloatWindowHelper);
        return TuplesKt.to(Integer.valueOf(i + pairD.getFirst().intValue()), Integer.valueOf(i2 + pairD.getSecond().intValue()));
    }

    @NotNull
    public static final Pair<Integer, Integer> k(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            return TuplesKt.to(0, 0);
        }
        int iIntValue = pairJ0.component1().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairH = h(sportFloatWindowHelper, iIntValue, f, fM);
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceIn((iIntValue - ((int) ((122 * fM) * f))) - ((int) (16 * f)), pairH.component1().intValue(), pairH.component2().intValue())), Integer.valueOf((int) (20 * f)));
    }

    @NotNull
    public static final String l(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        DragClampContext dragClampContextE = e(sportFloatWindowHelper);
        if (dragClampContextE == null) {
            return "no-context";
        }
        a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
        return (courseVideoDragBoundsPx != null && sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue()) ? b(sportFloatWindowHelper, courseVideoDragBoundsPx, dragClampContextE.getScreenW(), dragClampContextE.getScreenH()) ? MimeTypes.BASE_TYPE_VIDEO : "video-stale" : "desktop";
    }

    @NotNull
    public static final DesktopSafeInsetsPx m(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return new DesktopSafeInsetsPx(RangesKt.coerceIn(oth.g(), 0, i), (int) (f * 24.0f));
    }

    public static final int n(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return RangesKt.coerceAtLeast(i + ((int) (sportFloatWindowHelper.e0().getValue().floatValue() * f * f2)), 1);
    }

    public static final int o(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return R(sportFloatWindowHelper) + (num != null ? num.intValue() : d(sportFloatWindowHelper).getSecond().intValue());
    }

    public static /* synthetic */ int p(SportFloatWindowHelper sportFloatWindowHelper, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return o(sportFloatWindowHelper, num);
    }

    public static final int q(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            return MathKt.roundToInt(composeView.getTranslationY());
        }
        return 0;
    }

    public static final int r(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        int iE;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return i;
        }
        int iD = D(sportFloatWindowHelper, i, f, f2);
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && composeView.isAttachedToWindow()) {
            o.MaxLayoutYResult maxLayoutYResultB = o.a.b(layoutParams.y, T(sportFloatWindowHelper), iD, sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx(), 4, i);
            sportFloatWindowHelper.u1(Integer.valueOf(maxLayoutYResultB.getCachedDeltaToKeep()));
            return maxLayoutYResultB.getMaxLayoutY();
        }
        Integer cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
        if (cachedLayoutToScreenDeltaPx != null) {
            iE = o.a.e(cachedLayoutToScreenDeltaPx.intValue(), i);
        } else {
            iE = 0;
        }
        return iD + iE;
    }

    @NotNull
    public static final Pair<Integer, Integer> s(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return v08.a.a(sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density, sportFloatWindowHelper.M());
    }

    public static final boolean t(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull FloatWindowPositionMode mode) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return hnh.m("sp_float_window").e(mode.getPrefRatioX());
    }

    public static final boolean u(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2, int i2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return T(sportFloatWindowHelper) >= D(sportFloatWindowHelper, i, f, f2) - i2;
    }

    public static /* synthetic */ boolean v(SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 4;
        }
        return u(sportFloatWindowHelper, i, f, f2, i2);
    }

    public static final int w(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i) {
        Pair<Integer, Integer> pairJ0;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        if (sportFloatWindowHelper.W().getValue().intValue() != 2) {
            FloatWindowPositionMode floatWindowPositionModeF = f(sportFloatWindowHelper);
            FloatWindowPositionMode floatWindowPositionMode = FloatWindowPositionMode.DESKTOP;
            if (floatWindowPositionModeF == floatWindowPositionMode && t(sportFloatWindowHelper, floatWindowPositionMode) && (pairJ0 = sportFloatWindowHelper.j0()) != null) {
                return tz7.a.f(i, x(sportFloatWindowHelper, pairJ0.component2().intValue(), sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density, sportFloatWindowHelper.M()));
            }
        }
        return i;
    }

    public static final int x(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            Integer cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
            int iIntValue = cachedLayoutToScreenDeltaPx != null ? cachedLayoutToScreenDeltaPx.intValue() : 0;
            qz7.a.h("delta_path", "path=no_lp, return=" + iIntValue + ", cached=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx() + ", screenH=" + i);
            return iIntValue;
        }
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && composeView.isAttachedToWindow()) {
            int iT = T(sportFloatWindowHelper);
            o oVar = o.a;
            int iE = oVar.e(layoutParams.y - iT, i);
            if (!v(sportFloatWindowHelper, i, f, f2, 0, 8, null)) {
                sportFloatWindowHelper.u1(Integer.valueOf(iE));
            }
            Integer cachedLayoutToScreenDeltaPx2 = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
            Integer numValueOf = cachedLayoutToScreenDeltaPx2 != null ? Integer.valueOf(oVar.e(cachedLayoutToScreenDeltaPx2.intValue(), i)) : null;
            return numValueOf != null ? numValueOf.intValue() : iE;
        }
        Integer cachedLayoutToScreenDeltaPx3 = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
        int iE2 = cachedLayoutToScreenDeltaPx3 != null ? o.a.e(cachedLayoutToScreenDeltaPx3.intValue(), i) : 0;
        qz7.a.h("delta_path", "path=detached_use_cache, return=" + iE2 + ", cached=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx() + ", lp.y=" + layoutParams.y + ", attached=" + (composeView != null ? Boolean.valueOf(composeView.isAttachedToWindow()) : null) + ", viewNull=" + (composeView == null) + ", screenH=" + i);
        return iE2;
    }

    public static final int y(@NotNull SportFloatWindowHelper sportFloatWindowHelper) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams != null) {
            return layoutParams.y - T(sportFloatWindowHelper);
        }
        Integer cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
        if (cachedLayoutToScreenDeltaPx != null) {
            return cachedLayoutToScreenDeltaPx.intValue();
        }
        return 0;
    }

    public static final float z(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        return f + ((f2 - f) * f3);
    }
}

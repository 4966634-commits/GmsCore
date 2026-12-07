package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimeControlGlyph;
import com.heytap.sports.realtimeui.RealtimeControlLabel;
import com.heytap.sports.realtimeui.RealtimeGpsLevel;
import com.heytap.sports.realtimeui.RealtimeLayout;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import com.heytap.sports.realtimeui.RealtimePageSettleDirection;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimePhase;
import com.heytap.sports.realtimeui.RealtimeTheme;
import com.heytap.sports.realtimeui.TabletMetricVariant;
import com.heytap.sports.realtimeui.TabletMetricVerticalAlignment;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001aQ\u0010%\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u000e¢\u0006\u0004\b)\u0010*\u001a-\u0010/\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b/\u00100\u001a5\u00102\u001a\u0002012\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u000e¢\u0006\u0004\b2\u00103\u001a\u0015\u00106\u001a\u0002052\u0006\u00104\u001a\u00020\u000e¢\u0006\u0004\b6\u00107\u001a\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:\u001a\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=\u001a\r\u0010>\u001a\u00020;¢\u0006\u0004\b>\u0010=\u001a\u001f\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bD\u0010E\u001a\u001f\u0010H\u001a\u00020G2\u0006\u00104\u001a\u00020\u000e2\b\b\u0002\u0010F\u001a\u00020+¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010J\u001a\u00020\u000e2\b\b\u0002\u0010F\u001a\u00020+¢\u0006\u0004\bJ\u0010K\u001a'\u0010O\u001a\u00020N2\u0006\u0010L\u001a\u00020C2\u0006\u0010M\u001a\u00020\u000e2\b\b\u0002\u0010F\u001a\u00020+¢\u0006\u0004\bO\u0010P\u001a\u0015\u0010Q\u001a\u00020+2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bQ\u0010R\u001a\u0015\u0010S\u001a\u00020+2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bS\u0010R\u001a\u0015\u0010T\u001a\u00020+2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bT\u0010R\u001a\u0015\u0010U\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bU\u0010V\u001a\u0015\u0010W\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bW\u0010V\u001a\u0015\u0010X\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bX\u0010V\u001a\u0015\u0010Y\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020C¢\u0006\u0004\bY\u0010V\u001a\r\u0010Z\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010\u0015\u001a\u0015\u0010\\\u001a\u00020[2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\b\\\u0010]\u001a\u0015\u0010_\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020\u000e¢\u0006\u0004\b_\u0010`\u001a/\u0010d\u001a\u00020c2\u0006\u0010B\u001a\u00020A2\u0006\u0010a\u001a\u00020+2\u0006\u0010b\u001a\u00020+2\b\b\u0002\u0010@\u001a\u00020?¢\u0006\u0004\bd\u0010e\u001a\u001d\u0010f\u001a\u00020\u00022\u0006\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bf\u0010g\u001a=\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000i0i\"\u0004\b\u0000\u0010h2\f\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00000i2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bk\u0010l\u001a\u001d\u0010p\u001a\u00020\u00022\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u00020\u0002¢\u0006\u0004\bp\u0010q\u001a\u0017\u0010t\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020rH\u0000¢\u0006\u0004\bt\u0010u\u001a\u0017\u0010x\u001a\u00020\u00022\b\u0010w\u001a\u0004\u0018\u00010v¢\u0006\u0004\bx\u0010y\u001a\u0015\u0010{\u001a\u00020z2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b{\u0010|¨\u0006}"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimePanelState;", "panelState", "", "interactionBlocked", "q", "(Lcom/heytap/sports/realtimeui/RealtimePanelState;Z)Lcom/heytap/sports/realtimeui/RealtimePanelState;", "Lcom/heytap/sports/realtimeui/RealtimeAction;", Constants.EXTRA_INTENT_ACTION, "o", "(Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimeAction;)Lcom/heytap/sports/realtimeui/RealtimePanelState;", "Lcom/heytap/sports/realtimeui/RealtimePhase;", TypedValues.CycleType.S_WAVE_PHASE, TtmlNode.TAG_P, "(Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimePhase;)Lcom/heytap/sports/realtimeui/RealtimePanelState;", "", "d", "(Lcom/heytap/sports/realtimeui/RealtimePhase;)F", "pendingAction", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimeAction;)Z", "k", "()F", "b", "(Lcom/heytap/sports/realtimeui/RealtimePanelState;)Z", "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", DBPhysicalMentalAchievement.LEVEL, "Lcom/oplus/aiunit/vision/pof;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;)Lcom/oplus/aiunit/vision/pof;", "initialState", "dragStartHeightPx", "terminalHeightPx", "accumulatedDragXPx", "accumulatedDragYPx", "dragRangePx", "releaseVelocityYPx", "velocityThresholdPx", "n", "(Lcom/heytap/sports/realtimeui/RealtimePanelState;FFFFFFF)Lcom/heytap/sports/realtimeui/RealtimePanelState;", "progress", "Lcom/oplus/aiunit/vision/cof;", "e", "(F)Lcom/oplus/aiunit/vision/cof;", "", "pageIndex", "pageCount", "pageWidthPx", CmcdData.STREAM_TYPE_LIVE, "(FIIF)F", "Lcom/heytap/sports/realtimeui/RealtimePageSettleDirection;", CmcdData.OBJECT_TYPE_MANIFEST, "(FFIIF)Lcom/heytap/sports/realtimeui/RealtimePageSettleDirection;", "viewportHeightDp", "Lcom/oplus/aiunit/vision/drf;", "v", "(F)Lcom/oplus/aiunit/vision/drf;", "Lcom/oplus/aiunit/vision/brf;", "r", "()Lcom/oplus/aiunit/vision/brf;", "Lcom/oplus/aiunit/vision/crf;", "u", "()Lcom/oplus/aiunit/vision/crf;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "profile", "Lcom/heytap/sports/realtimeui/RealtimeLayout;", TtmlNode.TAG_LAYOUT, "Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "z", "(Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;Lcom/heytap/sports/realtimeui/RealtimeLayout;)Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "secondaryRowCount", "Lcom/oplus/aiunit/vision/rjm;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(FI)Lcom/oplus/aiunit/vision/rjm;", "L", "(I)F", "variant", "dataAreaHeightDp", "Lcom/oplus/aiunit/vision/qjm;", "x", "(Lcom/heytap/sports/realtimeui/TabletMetricVariant;FI)Lcom/oplus/aiunit/vision/qjm;", "D", "(Lcom/heytap/sports/realtimeui/TabletMetricVariant;)I", "H", "G", "I", "(Lcom/heytap/sports/realtimeui/TabletMetricVariant;)F", "J", UserInfo.SEX_FEMALE, ExifInterface.LONGITUDE_EAST, "K", "Lcom/oplus/aiunit/vision/rof;", "j", "(Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;)Lcom/oplus/aiunit/vision/rof;", "viewportWidthDp", "t", "(F)F", "itemCount", "columnCount", "Lcom/oplus/aiunit/vision/qof;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/realtimeui/RealtimeLayout;IILcom/heytap/sports/realtimeui/RealtimeLayoutProfile;)Lcom/oplus/aiunit/vision/qof;", "C", "(Lcom/heytap/sports/realtimeui/RealtimeLayout;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;)Z", ExifInterface.GPS_DIRECTION_TRUE, "", "metrics", "c", "(Ljava/util/List;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;Lcom/heytap/sports/realtimeui/RealtimeLayout;)Ljava/util/List;", "Lcom/heytap/sports/realtimeui/RealtimeTheme;", "theme", "systemIsDark", "w", "(Lcom/heytap/sports/realtimeui/RealtimeTheme;Z)Z", "", "value", "g", "(Ljava/lang/String;)F", "Lcom/oplus/aiunit/vision/lof;", "countdown", "B", "(Lcom/oplus/aiunit/vision/lof;)Z", "Lcom/oplus/aiunit/vision/eof;", "f", "(Lcom/heytap/sports/realtimeui/RealtimeAction;)Lcom/oplus/aiunit/vision/eof;", "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimePresentationPolicies.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimePresentationPolicies.kt\ncom/heytap/sports/realtimeui/RealtimePresentationPoliciesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,770:1\n1#2:771\n*E\n"})
/* loaded from: classes7.dex */
public final class vof {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[RealtimePanelState.values().length];
            try {
                iArr[RealtimePanelState.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimePanelState.EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RealtimePanelState.LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RealtimeAction.values().length];
            try {
                iArr2[RealtimeAction.LOCK_INTERACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RealtimeAction.UNLOCK_INTERACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RealtimeAction.REQUEST_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RealtimeAction.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RealtimeAction.RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RealtimeAction.SWITCH_TO_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RealtimeAction.OPEN_SETTINGS.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RealtimeAction.STOP_LOCAL_DISPLAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RealtimeGpsLevel.values().length];
            try {
                iArr3[RealtimeGpsLevel.UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[RealtimeGpsLevel.SEARCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[RealtimeGpsLevel.WEAK.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[RealtimeGpsLevel.MODERATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[RealtimeGpsLevel.STRONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TabletMetricVariant.values().length];
            try {
                iArr4[TabletMetricVariant.NO_MAP_LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[TabletMetricVariant.NO_MAP_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[TabletMetricVariant.MAP_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[TabletMetricVariant.MAP_PORTRAIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[RealtimeLayoutProfile.values().length];
            try {
                iArr5[RealtimeLayoutProfile.TABLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[RealtimeLayoutProfile.TABLET_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[RealtimeLayoutProfile.PHONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[RealtimeTheme.values().length];
            try {
                iArr6[RealtimeTheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[RealtimeTheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[RealtimeTheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    @NotNull
    public static final TabletPortraitMapShellLayout A(float f, int i) {
        Float fValueOf = Float.valueOf(0.0f);
        if (f < 0.0f) {
            throw new IllegalArgumentException("viewportHeightDp must not be negative");
        }
        if (i < 0) {
            throw new IllegalArgumentException("secondaryRowCount must not be negative");
        }
        float fL = L(i) + 206.0f;
        float f2 = (482.0f * f) / 1120.0f;
        Pair pair = (f > 206.0f && fL < f) ? f2 >= fL ? TuplesKt.to(Float.valueOf((f * 638.0f) / 1120.0f), Float.valueOf(f2)) : TuplesKt.to(Float.valueOf(f - fL), Float.valueOf(fL)) : TuplesKt.to(fValueOf, Float.valueOf(f));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fFloatValue2 - 206.0f, 0.0f);
        return new TabletPortraitMapShellLayout(RangesKt.coerceAtLeast(fFloatValue, 0.0f), RangesKt.coerceAtLeast(fFloatValue2, 0.0f), 24.0f, 182.0f, fCoerceAtLeast, x(TabletMetricVariant.MAP_PORTRAIT, fCoerceAtLeast, i));
    }

    public static final boolean B(@Nullable RealtimeCountdownUi realtimeCountdownUi) {
        return realtimeCountdownUi != null;
    }

    public static final boolean C(@NotNull RealtimeLayout layout, @NotNull RealtimeLayoutProfile profile) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(profile, "profile");
        return layout == RealtimeLayout.MAP;
    }

    public static final int D(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        int i = a.$EnumSwitchMapping$3[variant.ordinal()];
        if (i == 1) {
            return 4;
        }
        if (i == 2 || i == 3 || i == 4) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float E(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        return a.$EnumSwitchMapping$3[variant.ordinal()] == 3 ? 24.0f : 120.0f;
    }

    public static final float F(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        return a.$EnumSwitchMapping$3[variant.ordinal()] == 4 ? 20.0f : 60.0f;
    }

    public static final int G(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        int i = a.$EnumSwitchMapping$3[variant.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 3;
        }
        if (i == 4) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int H(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        int i = a.$EnumSwitchMapping$3[variant.ordinal()];
        if (i == 1 || i == 2) {
            return 8;
        }
        if (i == 3) {
            return 6;
        }
        if (i == 4) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float I(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        int i = a.$EnumSwitchMapping$3[variant.ordinal()];
        if (i == 1 || i == 2) {
            return 102.0f;
        }
        if (i == 3 || i == 4) {
            return 89.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float J(@NotNull TabletMetricVariant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        return 76.0f;
    }

    public static final float K() {
        return 182.0f;
    }

    public static final float L(int i) {
        TabletMetricVariant tabletMetricVariant = TabletMetricVariant.MAP_PORTRAIT;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        return I(tabletMetricVariant) + (J(tabletMetricVariant) * fCoerceAtLeast) + (fCoerceAtLeast * F(tabletMetricVariant));
    }

    public static final boolean a(@NotNull RealtimePanelState panelState, @NotNull RealtimePhase phase, @Nullable RealtimeAction realtimeAction) {
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (panelState != RealtimePanelState.LOCKED) {
            return phase == RealtimePhase.DISCONNECTED || realtimeAction == null;
        }
        return false;
    }

    public static final boolean b(@NotNull RealtimePanelState panelState) {
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        return panelState == RealtimePanelState.EXPANDED;
    }

    @NotNull
    public static final <T> List<List<T>> c(@NotNull List<? extends T> metrics, @NotNull RealtimeLayoutProfile profile, @NotNull RealtimeLayout layout) {
        int iH;
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(layout, "layout");
        TabletMetricVariant tabletMetricVariantZ = z(profile, layout);
        if ((tabletMetricVariantZ == null ? -1 : a.$EnumSwitchMapping$3[tabletMetricVariantZ.ordinal()]) == -1) {
            RealtimeLayoutProfile realtimeLayoutProfile = RealtimeLayoutProfile.PHONE;
            if (profile == realtimeLayoutProfile && layout == RealtimeLayout.MAP) {
                iH = 4;
            } else {
                if (profile == realtimeLayoutProfile) {
                    RealtimeLayout realtimeLayout = RealtimeLayout.NO_MAP;
                }
                iH = 6;
            }
        } else {
            iH = H(tabletMetricVariantZ);
        }
        List<List<T>> listChunked = CollectionsKt.chunked(metrics, iH);
        if (listChunked.isEmpty()) {
            listChunked = CollectionsKt.listOf(CollectionsKt.emptyList());
        }
        return listChunked;
    }

    public static final float d(@NotNull RealtimePhase phase) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        return phase == RealtimePhase.DISCONNECTED ? 0.4f : 1.0f;
    }

    @NotNull
    public static final RealtimeControlPanelVisualSpec e(float f) {
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        return new RealtimeControlPanelVisualSpec(0.22f * fCoerceIn, 1.0f - RangesKt.coerceIn(fCoerceIn / 0.35f, 0.0f, 1.0f), RangesKt.coerceIn((fCoerceIn - 0.18f) / 0.54f, 0.0f, 1.0f), 0.0f, 0.0f);
    }

    @NotNull
    public static final RealtimeControlPresentation f(@NotNull RealtimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (a.$EnumSwitchMapping$1[action.ordinal()]) {
            case 1:
                return new RealtimeControlPresentation(RealtimeControlLabel.LOCK, RealtimeControlGlyph.LOCK);
            case 2:
                return new RealtimeControlPresentation(RealtimeControlLabel.UNLOCK, RealtimeControlGlyph.UNLOCK);
            case 3:
                return new RealtimeControlPresentation(RealtimeControlLabel.REQUEST_END, RealtimeControlGlyph.END);
            case 4:
                return new RealtimeControlPresentation(RealtimeControlLabel.PAUSE, RealtimeControlGlyph.PAUSE);
            case 5:
                return new RealtimeControlPresentation(RealtimeControlLabel.RESUME, RealtimeControlGlyph.RESUME);
            case 6:
                return new RealtimeControlPresentation(RealtimeControlLabel.SWITCH_TO_FLOAT, RealtimeControlGlyph.FLOAT);
            case 7:
                return new RealtimeControlPresentation(RealtimeControlLabel.OPEN_SETTINGS, RealtimeControlGlyph.SETTINGS);
            case 8:
                return new RealtimeControlPresentation(RealtimeControlLabel.STOP_LOCAL_DISPLAY, RealtimeControlGlyph.STOP_LOCAL_DISPLAY);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float g(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        switch (value.hashCode()) {
            case 49:
                return !value.equals("1") ? 0.104395606f : 0.76373625f;
            case 50:
                if (value.equals("2")) {
                    return 0.43406594f;
                }
                break;
            case 51:
                value.equals("3");
                return 0.104395606f;
        }
    }

    @NotNull
    public static final RealtimeGpsVisualSpec h(@NotNull RealtimeGpsLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        int i = a.$EnumSwitchMapping$2[level.ordinal()];
        if (i == 1) {
            return new RealtimeGpsVisualSpec(0, 0.18f);
        }
        if (i == 2) {
            return new RealtimeGpsVisualSpec(0, 0.5f);
        }
        if (i == 3) {
            return new RealtimeGpsVisualSpec(1, 0.26f);
        }
        if (i == 4) {
            return new RealtimeGpsVisualSpec(3, 0.26f);
        }
        if (i == 5) {
            return new RealtimeGpsVisualSpec(4, 0.26f);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final RealtimeGridLayoutSpec i(@NotNull RealtimeLayout layout, int i, int i2, @NotNull RealtimeLayoutProfile profile) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (i < 0) {
            throw new IllegalArgumentException("itemCount must not be negative");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("columnCount must be positive");
        }
        TabletMetricVariant tabletMetricVariantZ = z(profile, layout);
        if (tabletMetricVariantZ != null) {
            TabletMetricLayoutResult tabletMetricLayoutResultX = x(tabletMetricVariantZ, Float.MAX_VALUE, G(tabletMetricVariantZ));
            return new RealtimeGridLayoutSpec(tabletMetricLayoutResultX.getPrimaryToSecondaryGapDp(), Float.valueOf((tabletMetricLayoutResultX.getSecondaryHeightDp() * tabletMetricLayoutResultX.getMaxSecondaryRows()) + (tabletMetricLayoutResultX.getRowGapDp() * RangesKt.coerceAtLeast(tabletMetricLayoutResultX.getMaxSecondaryRows() - 1, 0))));
        }
        RealtimeLayout realtimeLayout = RealtimeLayout.MAP;
        if (layout == realtimeLayout && i2 == 2 && i > 2) {
            return new RealtimeGridLayoutSpec(20.0f, Float.valueOf(142.0f));
        }
        if (layout == RealtimeLayout.NO_MAP && i2 == 2 && i > 4) {
            return new RealtimeGridLayoutSpec(40.0f, Float.valueOf(284.0f));
        }
        return new RealtimeGridLayoutSpec(layout != realtimeLayout ? 40.0f : 20.0f, null);
    }

    @NotNull
    public static final RealtimeIndoorMetricCenteringSpec j(@NotNull RealtimeLayoutProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        int i = a.$EnumSwitchMapping$4[profile.ordinal()];
        if (i == 1 || i == 2) {
            return new RealtimeIndoorMetricCenteringSpec(r().getTopBarTopDp(), r().getPlainPageIndicatorBottomDp());
        }
        if (i == 3) {
            return new RealtimeIndoorMetricCenteringSpec(46.0f, 164.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float k() {
        return 106.0f;
    }

    public static final float l(float f, int i, int i2, float f2) {
        return RangesKt.coerceIn(f * (((f <= 0.0f || i != 0) && (f >= 0.0f || i != i2 + (-1))) ? 1.0f : 0.32f), -f2, f2);
    }

    @NotNull
    public static final RealtimePageSettleDirection m(float f, float f2, int i, int i2, float f3) {
        return (Math.abs(f) < RangesKt.coerceAtLeast(f3 * 0.18f, 72.0f) || Math.abs(f) <= Math.abs(f2)) ? RealtimePageSettleDirection.CURRENT : (f >= 0.0f || i >= i2 + (-1)) ? (f <= 0.0f || i <= 0) ? RealtimePageSettleDirection.CURRENT : RealtimePageSettleDirection.PREVIOUS : RealtimePageSettleDirection.NEXT;
    }

    @NotNull
    public static final RealtimePanelState n(@NotNull RealtimePanelState initialState, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        RealtimePanelState realtimePanelState = RealtimePanelState.LOCKED;
        if (initialState == realtimePanelState) {
            return realtimePanelState;
        }
        if (Math.abs(f6) >= f7) {
            return f6 < 0.0f ? RealtimePanelState.EXPANDED : RealtimePanelState.COLLAPSED;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f5 * 0.18f, 72.0f);
        float f8 = f2 - f;
        boolean z = Math.abs(f4) > Math.abs(f3);
        RealtimePanelState realtimePanelState2 = RealtimePanelState.COLLAPSED;
        return (initialState == realtimePanelState2 && z && f8 >= fCoerceAtLeast) ? RealtimePanelState.EXPANDED : (initialState == RealtimePanelState.EXPANDED && z && f8 <= (-fCoerceAtLeast)) ? realtimePanelState2 : initialState;
    }

    @Nullable
    public static final RealtimePanelState o(@NotNull RealtimePanelState panelState, @NotNull RealtimeAction action) {
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(action, "action");
        int i = a.$EnumSwitchMapping$1[action.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return null;
        }
        if (i != 4 && i != 5) {
            if (panelState == RealtimePanelState.EXPANDED) {
                return RealtimePanelState.COLLAPSED;
            }
            return null;
        }
        int i2 = a.$EnumSwitchMapping$0[panelState.ordinal()];
        if (i2 == 1) {
            return RealtimePanelState.EXPANDED;
        }
        if (i2 == 2 || i2 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final RealtimePanelState p(@NotNull RealtimePanelState panelState, @NotNull RealtimePhase phase) {
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return (phase == RealtimePhase.DISCONNECTED && panelState == RealtimePanelState.LOCKED) ? RealtimePanelState.COLLAPSED : panelState;
    }

    @NotNull
    public static final RealtimePanelState q(@NotNull RealtimePanelState panelState, boolean z) {
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        if (z) {
            return panelState;
        }
        int i = a.$EnumSwitchMapping$0[panelState.ordinal()];
        if (i == 1) {
            return RealtimePanelState.EXPANDED;
        }
        if (i == 2) {
            return RealtimePanelState.COLLAPSED;
        }
        if (i == 3) {
            return RealtimePanelState.LOCKED;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final RealtimeTabletLayoutSpec r() {
        return new RealtimeTabletLayoutSpec(412.0f, 40.0f, 380.0f, 64.0f, 80.0f, 162.0f, 2.0f, 104.0f, 28.0f, 201.0f, 150.0f, 152.0f, 48.0f, 514.0f, 40.0f, 36.0f);
    }

    @NotNull
    public static final RealtimeTabletMetricTypeSpec s() {
        return new RealtimeTabletMetricTypeSpec(60, 48, 14, -654311424, -1979711488);
    }

    public static final float t(float f) {
        RealtimeTabletLayoutSpec realtimeTabletLayoutSpecR = r();
        return RangesKt.coerceAtLeast((f - realtimeTabletLayoutSpecR.getMapStartDp()) + realtimeTabletLayoutSpecR.getMapEndOverflowDp(), 0.0f);
    }

    @NotNull
    public static final RealtimeTabletMetricTypeSpec u() {
        return new RealtimeTabletMetricTypeSpec(72, 48, 14, -654311424, -1979711488);
    }

    @NotNull
    public static final RealtimeTrackPhoneLayoutSpec v(float f) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((f - 274.0f) - 164.0f, 0.0f);
        return new RealtimeTrackPhoneLayoutSpec(fCoerceAtLeast, 274.0f, 164.0f, 80.0f, RangesKt.coerceAtLeast(fCoerceAtLeast - 44.0f, 0.0f), 16.0f);
    }

    public static final boolean w(@NotNull RealtimeTheme theme, boolean z) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i = a.$EnumSwitchMapping$5[theme.ordinal()];
        if (i == 1) {
            return z;
        }
        if (i == 2) {
            return false;
        }
        if (i == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final TabletMetricLayoutResult x(@NotNull TabletMetricVariant variant, float f, int i) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        if (f < 0.0f) {
            throw new IllegalArgumentException("dataAreaHeightDp must not be negative");
        }
        if (i < 0) {
            throw new IllegalArgumentException("secondaryRowCount must not be negative");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        float fI = I(variant);
        float fJ = J(variant);
        float F = F(variant);
        float f2 = iCoerceAtLeast;
        float f3 = (f2 * fJ) + fI;
        RealtimeTabletMetricTypeSpec realtimeTabletMetricTypeSpecS = (variant == TabletMetricVariant.MAP_LANDSCAPE || variant == TabletMetricVariant.MAP_PORTRAIT) ? s() : u();
        Pair pair = iCoerceAtLeast == 0 ? TuplesKt.to(Float.valueOf(0.0f), TabletMetricVerticalAlignment.CENTER) : f >= (f2 * F) + f3 ? TuplesKt.to(Float.valueOf(F), TabletMetricVerticalAlignment.CENTER) : TuplesKt.to(Float.valueOf(RangesKt.coerceAtMost(RangesKt.coerceAtLeast((f - f3) / f2, 0.0f), F)), TabletMetricVerticalAlignment.TOP);
        float fFloatValue = ((Number) pair.component1()).floatValue();
        RealtimeTabletMetricTypeSpec realtimeTabletMetricTypeSpec = realtimeTabletMetricTypeSpecS;
        return new TabletMetricLayoutResult(variant, D(variant), H(variant), G(variant), fI, fJ, realtimeTabletMetricTypeSpec.getPrimaryValueFontSizeSp(), realtimeTabletMetricTypeSpec.getSecondaryValueFontSizeSp(), realtimeTabletMetricTypeSpec.getLabelFontSizeSp(), E(variant), 10.0f, F, fFloatValue, fFloatValue, (TabletMetricVerticalAlignment) pair.component2(), 182.0f);
    }

    public static /* synthetic */ TabletMetricLayoutResult y(TabletMetricVariant tabletMetricVariant, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = G(tabletMetricVariant);
        }
        return x(tabletMetricVariant, f, i);
    }

    @Nullable
    public static final TabletMetricVariant z(@NotNull RealtimeLayoutProfile profile, @NotNull RealtimeLayout layout) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(layout, "layout");
        RealtimeLayoutProfile realtimeLayoutProfile = RealtimeLayoutProfile.TABLET;
        if (profile == realtimeLayoutProfile && layout == RealtimeLayout.NO_MAP) {
            return TabletMetricVariant.NO_MAP_LANDSCAPE;
        }
        RealtimeLayoutProfile realtimeLayoutProfile2 = RealtimeLayoutProfile.TABLET_PORTRAIT;
        if (profile == realtimeLayoutProfile2 && layout == RealtimeLayout.NO_MAP) {
            return TabletMetricVariant.NO_MAP_PORTRAIT;
        }
        if (profile == realtimeLayoutProfile && layout == RealtimeLayout.MAP) {
            return TabletMetricVariant.MAP_LANDSCAPE;
        }
        if (profile == realtimeLayoutProfile2 && layout == RealtimeLayout.MAP) {
            return TabletMetricVariant.MAP_PORTRAIT;
        }
        return null;
    }
}

package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u001e\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002GIB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u001aJ/\u0010'\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u001aJ?\u0010,\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-J?\u00101\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\t\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102JG\u00105\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0006\u0010\t\u001a\u000200H\u0002¢\u0006\u0004\b5\u00106JG\u0010>\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00107\u001a\u0002002\u0006\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J'\u0010A\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020;H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010E\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020;H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010K\u001a\u00020J2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020J2\u0006\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020J2\u0006\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010OJ\u0017\u0010Q\u001a\u00020\f2\u0006\u00107\u001a\u000200H\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010V\u001a\u00020\f2\u0006\u0010S\u001a\u0002002\u0006\u0010T\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010I\u001a\u00020;2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\bI\u0010[R\u0014\u0010]\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\\R\u0014\u0010^\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010\\R\u0014\u0010_\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\\R\u0014\u0010`\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\\R\u0014\u0010a\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010\\R\u0014\u0010b\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\\R\u0014\u0010c\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\\R\u0014\u0010d\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0014\u0010e\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\\R\u0014\u0010f\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010\\R\u0014\u0010g\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\\¨\u0006h"}, d2 = {"Lcom/oplus/aiunit/vision/cia;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "quality", "Ljava/io/OutputStream;", "out", "", "iccProfile", "", "d", "(Landroid/graphics/Bitmap;ILjava/io/OutputStream;[B)V", "", "pixels", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "e", "([IIIILjava/io/OutputStream;[B)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;II)[I", "Lcom/oplus/aiunit/vision/cia$b;", "w", "q", "(Lcom/oplus/aiunit/vision/cia$b;)V", "icc", "r", "(Lcom/oplus/aiunit/vision/cia$b;[B)V", "table", "id", "u", "(Lcom/oplus/aiunit/vision/cia$b;[II)V", "(Lcom/oplus/aiunit/vision/cia$b;II)V", "t", "classId", "bits", "values", "v", "(Lcom/oplus/aiunit/vision/cia$b;I[I[I)V", "x", "yQuant", "cQuant", "g", "(Lcom/oplus/aiunit/vision/cia$b;[III[I[I)V", "originX", "originY", "", "n", "([IIIII[F)V", "", "cb", CmcdData.OBJECT_TYPE_MANIFEST, "([IIIIIZ[F)V", "du", "quant", "qdu", "prevDc", "Lcom/oplus/aiunit/vision/cia$a;", "dcTable", "acTable", "f", "(Lcom/oplus/aiunit/vision/cia$b;[F[I[IILcom/oplus/aiunit/vision/cia$a;Lcom/oplus/aiunit/vision/cia$a;)I", "diff", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/cia$b;ILcom/oplus/aiunit/vision/cia$a;)V", "run", "value", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/cia$b;IILcom/oplus/aiunit/vision/cia$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "b", "", CmcdData.STREAM_TYPE_LIVE, "(III)F", "argb", "j", "(I)F", "k", CmcdData.STREAMING_FORMAT_HLS, "([F)V", "buf", TypedValues.CycleType.S_WAVE_OFFSET, RecordCombinedLineChart.KEY_STRIDE, "c", "([FII)V", TtmlNode.RUBY_BASE, "o", "([II)[I", "([I[I)Lcom/oplus/aiunit/vision/cia$a;", "[I", "ZIGZAG", "STD_LUM_QUANT", "STD_CHR_QUANT", "STD_DC_LUM_BITS", "STD_DC_LUM_VAL", "STD_AC_LUM_BITS", "STD_AC_LUM_VAL", "STD_DC_CHR_BITS", "STD_DC_CHR_VAL", "STD_AC_CHR_BITS", "STD_AC_CHR_VAL", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJpegBaseline422Encoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JpegBaseline422Encoder.kt\ncom/heytap/health/watch/watchface/utils/JpegBaseline422Encoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,596:1\n1#2:597\n*E\n"})
/* loaded from: classes2.dex */
public final class cia {

    @NotNull
    public static final cia a = new cia();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final int[] ZIGZAG = {0, 1, 8, 16, 9, 2, 3, 10, 17, 24, 32, 25, 18, 11, 4, 5, 12, 19, 26, 33, 40, 48, 41, 34, 27, 20, 13, 6, 7, 14, 21, 28, 35, 42, 49, 56, 57, 50, 43, 36, 29, 22, 15, 23, 30, 37, 44, 51, 58, 59, 52, 45, 38, 31, 39, 46, 53, 60, 61, 54, 47, 55, 62, 63};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_LUM_QUANT = {16, 11, 10, 16, 24, 40, 51, 61, 12, 12, 14, 19, 26, 58, 60, 55, 14, 13, 16, 24, 40, 57, 69, 56, 14, 17, 22, 29, 51, 87, 80, 62, 18, 22, 37, 56, 68, 109, 103, 77, 24, 35, 55, 64, 81, 104, 113, 92, 49, 64, 78, 87, 103, 121, 120, 101, 72, 92, 95, 98, 112, 100, 103, 99};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_CHR_QUANT = {17, 18, 24, 47, 99, 99, 99, 99, 18, 21, 26, 66, 99, 99, 99, 99, 24, 26, 56, 99, 99, 99, 99, 99, 47, 66, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99};

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_DC_LUM_BITS = {0, 0, 1, 5, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_DC_LUM_VAL = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_AC_LUM_BITS = {0, 0, 2, 1, 3, 3, 2, 4, 3, 5, 5, 4, 4, 0, 0, 1, 125};

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_AC_LUM_VAL = {1, 2, 3, 0, 4, 17, 5, 18, 33, 49, 65, 6, 19, 81, 97, 7, 34, 113, 20, 50, 129, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, 161, 8, 35, 66, 177, 193, 21, 82, 209, 240, 36, 51, 98, 114, 130, 9, 10, 22, 23, 24, 25, 26, 37, 38, 39, 40, 41, 42, 52, 53, 54, 55, 56, 57, 58, 67, 68, 69, 70, 71, 72, 73, 74, 83, 84, 85, 86, 87, 88, 89, 90, 99, 100, 101, 102, 103, 104, 105, 106, 115, 116, 117, 118, 119, 120, 121, 122, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 132, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 134, 135, TsExtractor.TS_STREAM_TYPE_DTS_HD, 137, TsExtractor.TS_STREAM_TYPE_DTS, 146, 147, Opcodes.LCMP, Opcodes.FCMPL, 150, 151, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, 153, Opcodes.IFNE, 162, 163, FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE, 165, 166, 167, 168, 169, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, 178, FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE, 180, 181, 182, 183, 184, 185, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, 194, FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE, 198, 199, 200, 201, 202, 210, 211, 212, 213, 214, 215, 216, 217, 218, 225, 226, ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, 230, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, 241, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, 243, Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER, UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE, 246, 247, 248, 249, 250};

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_DC_CHR_BITS = {0, 0, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0};

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_DC_CHR_VAL = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_AC_CHR_BITS = {0, 0, 2, 1, 2, 4, 4, 3, 4, 7, 5, 4, 4, 0, 1, 2, 119};

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final int[] STD_AC_CHR_VAL = {0, 1, 2, 3, 17, 4, 5, 33, 49, 6, 18, 65, 81, 7, 97, 113, 19, 34, 50, 129, 8, 20, 66, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, 161, 177, 193, 9, 35, 51, 82, 240, 21, 98, 114, 209, 10, 22, 36, 52, 225, 37, 241, 23, 24, 25, 26, 38, 39, 40, 41, 42, 53, 54, 55, 56, 57, 58, 67, 68, 69, 70, 71, 72, 73, 74, 83, 84, 85, 86, 87, 88, 89, 90, 99, 100, 101, 102, 103, 104, 105, 106, 115, 116, 117, 118, 119, 120, 121, 122, 130, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 132, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 134, 135, TsExtractor.TS_STREAM_TYPE_DTS_HD, 137, TsExtractor.TS_STREAM_TYPE_DTS, 146, 147, Opcodes.LCMP, Opcodes.FCMPL, 150, 151, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, 153, Opcodes.IFNE, 162, 163, FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE, 165, 166, 167, 168, 169, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, 178, FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE, 180, 181, 182, 183, 184, 185, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, 194, FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE, 198, 199, 200, 201, 202, 210, 211, 212, 213, 214, 215, 216, 217, 218, 226, ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, 230, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, 243, Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER, UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE, 246, 247, 248, 249, 250};
    public static final int m = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/cia$a;", "", "", "codes", "sizes", "<init>", "([I[I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[I", "()[I", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final int[] codes;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final int[] sizes;

        public a(@NotNull int[] codes, @NotNull int[] sizes) {
            Intrinsics.checkNotNullParameter(codes, "codes");
            Intrinsics.checkNotNullParameter(sizes, "sizes");
            this.codes = codes;
            this.sizes = sizes;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final int[] getCodes() {
            return this.codes;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final int[] getSizes() {
            return this.sizes;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\n\u0010\u000e\u001a\u00020\r\"\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\"¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/cia$b;", "", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "marker", "", "e", "(I)V", "v", "g", "", "bytes", "c", "([I)V", "", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, "f", "([BII)V", "Lcom/oplus/aiunit/vision/cia$a;", "table", "symbol", "d", "(Lcom/oplus/aiunit/vision/cia$a;I)V", "bits", "size", "b", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Ljava/io/OutputStream;", "I", "bitBuf", "bitCount", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJpegBaseline422Encoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JpegBaseline422Encoder.kt\ncom/heytap/health/watch/watchface/utils/JpegBaseline422Encoder$JpegBitWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,596:1\n1#2:597\n*E\n"})
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final OutputStream out;

        /* renamed from: b, reason: from kotlin metadata */
        public int bitBuf;

        /* renamed from: c, reason: from kotlin metadata */
        public int bitCount;

        public b(@NotNull OutputStream out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.out = out;
        }

        public final void a() throws IOException {
            int i = this.bitCount;
            if (i > 0) {
                b((1 << (8 - i)) - 1, 8 - i);
                this.bitCount = 0;
                this.bitBuf = 0;
            }
        }

        public final void b(int bits, int size) throws IOException {
            if (size <= 0) {
                return;
            }
            this.bitBuf = (bits & ((1 << size) - 1)) | (this.bitBuf << size);
            this.bitCount += size;
            while (true) {
                int i = this.bitCount;
                if (i < 8) {
                    return;
                }
                int i2 = i - 8;
                this.bitCount = i2;
                int i3 = (this.bitBuf >> i2) & 255;
                this.out.write(i3);
                if (i3 == 255) {
                    this.out.write(0);
                }
            }
        }

        public final void c(@NotNull int... bytes) throws IOException {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            for (int i : bytes) {
                this.out.write(i & 255);
            }
        }

        public final void d(@NotNull a table, int symbol) throws IOException {
            Intrinsics.checkNotNullParameter(table, "table");
            int i = table.getSizes()[symbol];
            if (i > 0) {
                b(table.getCodes()[symbol], i);
                return;
            }
            throw new IllegalArgumentException(("missing huffman symbol=" + symbol).toString());
        }

        public final void e(int marker) throws IOException {
            a();
            this.out.write(255);
            this.out.write(marker & 255);
        }

        public final void f(@NotNull byte[] bytes, int offset, int length) throws IOException {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            int i = length + offset;
            while (offset < i) {
                this.out.write(bytes[offset] & 255);
                offset++;
            }
        }

        public final void g(int v) throws IOException {
            this.out.write((v >> 8) & 255);
            this.out.write(v & 255);
        }
    }

    public final int a(int v) {
        int i = 0;
        while (v != 0) {
            i++;
            v >>= 1;
        }
        return i;
    }

    public final a b(int[] bits, int[] values) {
        int[] iArr = new int[256];
        int[] iArr2 = new int[256];
        int i = 0;
        int i2 = 0;
        for (int i3 = 1; i3 < 17; i3++) {
            int i4 = bits[i3];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i2 + 1;
                int i7 = values[i2];
                iArr[i7] = i;
                iArr2[i7] = i3;
                i++;
                i5++;
                i2 = i6;
            }
            i <<= 1;
        }
        return new a(iArr, iArr2);
    }

    public final void c(float[] buf, int offset, int stride) {
        double d;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = buf[(i * stride) + offset];
        }
        for (int i2 = 0; i2 < 8; i2++) {
            double dCos = AudioStats.AUDIO_AMPLITUDE_NONE;
            int i3 = 0;
            while (true) {
                d = 0.5d;
                if (i3 >= 8) {
                    break;
                }
                dCos += fArr[i3] * Math.cos((i3 + 0.5d) * 0.39269908169872414d * i2);
                i3++;
            }
            if (i2 == 0) {
                d = 0.35355339059d;
            }
            buf[(i2 * stride) + offset] = (float) (d * dCos);
        }
    }

    public final void d(@NotNull Bitmap bitmap, int quality, @NotNull OutputStream out, @Nullable byte[] iccProfile) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(out, "out");
        if (bitmap.isRecycled()) {
            throw new IllegalArgumentException("recycled bitmap");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            e(i(bitmap, width, height), width, height, quality, out, iccProfile);
            return;
        }
        throw new IllegalArgumentException(("invalid size " + width + "x" + height).toString());
    }

    public final void e(@NotNull int[] pixels, int width, int height, int quality, @NotNull OutputStream out, @Nullable byte[] iccProfile) throws IOException {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        Intrinsics.checkNotNullParameter(out, "out");
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(("invalid size " + width + "x" + height).toString());
        }
        if (pixels.length < width * height) {
            throw new IllegalArgumentException("pixel buffer too small");
        }
        int iCoerceIn = RangesKt.coerceIn(quality, 1, 100);
        int[] iArrO = o(STD_LUM_QUANT, iCoerceIn);
        int[] iArrO2 = o(STD_CHR_QUANT, iCoerceIn);
        b bVar = new b(out);
        bVar.e(216);
        q(bVar);
        r(bVar, iccProfile);
        u(bVar, iArrO, 0);
        u(bVar, iArrO2, 1);
        w(bVar, width, height);
        t(bVar);
        x(bVar);
        g(bVar, pixels, width, height, iArrO, iArrO2);
        bVar.a();
        bVar.e(217);
    }

    public final int f(b w, float[] du, int[] quant, int[] qdu, int prevDc, a dcTable, a acTable) throws IOException {
        h(du);
        for (int i = 0; i < 64; i++) {
            qdu[i] = MathKt.roundToInt(du[i] / quant[i]);
        }
        int i2 = qdu[0];
        s(w, i2 - prevDc, dcTable);
        int i3 = 0;
        for (int i4 = 1; i4 < 64; i4++) {
            int i5 = qdu[ZIGZAG[i4]];
            if (i5 == 0) {
                i3++;
            } else {
                while (i3 > 15) {
                    w.d(acTable, 240);
                    i3 -= 16;
                }
                p(w, i3, i5, acTable);
                i3 = 0;
            }
        }
        if (i3 > 0) {
            w.d(acTable, 0);
        }
        return i2;
    }

    public final void g(b w, int[] pixels, int width, int height, int[] yQuant, int[] cQuant) throws IOException {
        float[] fArr;
        cia ciaVar = this;
        a aVarB = ciaVar.b(STD_DC_LUM_BITS, STD_DC_LUM_VAL);
        a aVarB2 = ciaVar.b(STD_AC_LUM_BITS, STD_AC_LUM_VAL);
        a aVarB3 = ciaVar.b(STD_DC_CHR_BITS, STD_DC_CHR_VAL);
        a aVarB4 = ciaVar.b(STD_AC_CHR_BITS, STD_AC_CHR_VAL);
        float[] fArr2 = new float[64];
        int[] iArr = new int[64];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = height;
            if (i3 >= i5) {
                return;
            }
            int iF = i;
            int iF2 = i2;
            int iF3 = i4;
            int i6 = 0;
            while (true) {
                fArr = fArr2;
                if (i6 < width) {
                    ciaVar.n(pixels, width, i5, i6, i3, fArr);
                    int[] iArr2 = iArr;
                    int i7 = i6;
                    a aVar = aVarB;
                    a aVar2 = aVarB2;
                    int i8 = i3;
                    int iF4 = ciaVar.f(w, fArr, yQuant, iArr2, iF, aVar, aVar2);
                    n(pixels, width, height, i7 + 8, i8, fArr);
                    iF = f(w, fArr, yQuant, iArr2, iF4, aVar, aVar2);
                    m(pixels, width, height, i7, i8, true, fArr);
                    iF2 = f(w, fArr, cQuant, iArr2, iF2, aVarB3, aVarB4);
                    m(pixels, width, height, i7, i8, false, fArr);
                    fArr2 = fArr;
                    iF3 = f(w, fArr2, cQuant, iArr2, iF3, aVarB3, aVarB4);
                    int i9 = i7 + 16;
                    i5 = height;
                    iArr = iArr2;
                    i3 = i8;
                    aVarB = aVar;
                    aVarB2 = aVar2;
                    i6 = i9;
                    ciaVar = this;
                }
            }
            fArr2 = fArr;
            i = iF;
            i2 = iF2;
            i4 = iF3;
            aVarB = aVarB;
            aVarB2 = aVarB2;
            i3 += 8;
            ciaVar = this;
        }
    }

    public final void h(float[] du) {
        for (int i = 0; i < 8; i++) {
            c(du, i * 8, 1);
        }
        for (int i2 = 0; i2 < 8; i2++) {
            c(du, i2, 8);
        }
    }

    public final int[] i(Bitmap bitmap, int width, int height) {
        int i = width * height;
        if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            int[] iArr = new int[i];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return iArr;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int[] iArr2 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 4;
            int iCoerceAtMost = bArrArray[i3] & 255;
            int iCoerceAtMost2 = bArrArray[i3 + 1] & 255;
            int iCoerceAtMost3 = bArrArray[i3 + 2] & 255;
            int i4 = bArrArray[i3 + 3] & 255;
            if (i4 != 255 && i4 != 0) {
                iCoerceAtMost = RangesKt.coerceAtMost((iCoerceAtMost * 255) / i4, 255);
                iCoerceAtMost2 = RangesKt.coerceAtMost((iCoerceAtMost2 * 255) / i4, 255);
                iCoerceAtMost3 = RangesKt.coerceAtMost((iCoerceAtMost3 * 255) / i4, 255);
            }
            iArr2[i2] = (i4 << 24) | (iCoerceAtMost << 16) | (iCoerceAtMost2 << 8) | iCoerceAtMost3;
        }
        return iArr2;
    }

    public final float j(int argb) {
        return ((((argb >> 16) & 255) * (-0.16874f)) - (((argb >> 8) & 255) * 0.33126f)) + ((argb & 255) * 0.5f) + 128.0f;
    }

    public final float k(int argb) {
        return (((((argb >> 16) & 255) * 0.5f) - (((argb >> 8) & 255) * 0.41869f)) - ((argb & 255) * 0.08131f)) + 128.0f;
    }

    public final float l(int r, int g, int b2) {
        return (r * 0.299f) + (g * 0.587f) + (b2 * 0.114f);
    }

    public final void m(int[] pixels, int width, int height, int originX, int originY, boolean cb, float[] out) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int iCoerceIn = RangesKt.coerceIn(originY + i2, 0, height - 1);
            int i3 = 0;
            while (i3 < 8) {
                int i4 = (i3 * 2) + originX;
                int i5 = width - 1;
                int iCoerceIn2 = RangesKt.coerceIn(i4, 0, i5);
                int iCoerceIn3 = RangesKt.coerceIn(i4 + 1, 0, i5);
                int i6 = iCoerceIn * width;
                int i7 = pixels[iCoerceIn2 + i6];
                int i8 = pixels[i6 + iCoerceIn3];
                out[i] = (((cb ? j(i7) : k(i7)) + (cb ? j(i8) : k(i8))) * 0.5f) - 128.0f;
                i3++;
                i++;
            }
        }
    }

    public final void n(int[] pixels, int width, int height, int originX, int originY, float[] out) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int iCoerceIn = RangesKt.coerceIn(originY + i2, 0, height - 1);
            int i3 = 0;
            while (i3 < 8) {
                int i4 = pixels[(iCoerceIn * width) + RangesKt.coerceIn(originX + i3, 0, width - 1)];
                out[i] = l((i4 >> 16) & 255, (i4 >> 8) & 255, i4 & 255) - 128.0f;
                i3++;
                i++;
            }
        }
    }

    public final int[] o(int[] base, int quality) {
        int i = quality < 50 ? 5000 / quality : 200 - (quality * 2);
        int[] iArr = new int[64];
        for (int i2 = 0; i2 < 64; i2++) {
            iArr[i2] = RangesKt.coerceIn(((base[i2] * i) + 50) / 100, 1, 255);
        }
        return iArr;
    }

    public final void p(b w, int run, int value, a table) throws IOException {
        int iA = a(value < 0 ? -value : value);
        w.d(table, (run << 4) | iA);
        if (value < 0) {
            value--;
        }
        w.b(value & ((1 << iA) - 1), iA);
    }

    public final void q(b w) throws IOException {
        w.e(224);
        w.g(16);
        w.c(74, 70, 73, 70, 0);
        w.c(1, 1);
        w.c(0);
        w.g(1);
        w.g(1);
        w.c(0, 0);
    }

    public final void r(b w, byte[] icc) throws IOException {
        int i = 0;
        if (icc == null || icc.length == 0) {
            return;
        }
        int length = (icc.length + 65518) / 65519;
        int i2 = 1;
        while (i < icc.length) {
            int iMin = Math.min(65519, icc.length - i);
            w.e(226);
            w.g(iMin + 16);
            w.c(73, 67, 67, 95, 80, 82, 79, 70, 73, 76, 69, 0);
            w.c(i2, length);
            w.f(icc, i, iMin);
            i += iMin;
            i2++;
        }
    }

    public final void s(b w, int diff, a table) throws IOException {
        int iA = a(diff < 0 ? -diff : diff);
        w.d(table, iA);
        if (iA > 0) {
            if (diff < 0) {
                diff--;
            }
            w.b(diff & ((1 << iA) - 1), iA);
        }
    }

    public final void t(b w) throws IOException {
        v(w, 0, STD_DC_LUM_BITS, STD_DC_LUM_VAL);
        v(w, 16, STD_AC_LUM_BITS, STD_AC_LUM_VAL);
        v(w, 1, STD_DC_CHR_BITS, STD_DC_CHR_VAL);
        v(w, 17, STD_AC_CHR_BITS, STD_AC_CHR_VAL);
    }

    public final void u(b w, int[] table, int id) throws IOException {
        w.e(219);
        w.g(67);
        w.c(id);
        for (int i = 0; i < 64; i++) {
            w.c(table[ZIGZAG[i]]);
        }
    }

    public final void v(b w, int classId, int[] bits, int[] values) throws IOException {
        w.e(FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE);
        w.g(values.length + 19);
        w.c(classId);
        for (int i = 1; i < 17; i++) {
            w.c(bits[i]);
        }
        for (int i2 : values) {
            w.c(i2);
        }
    }

    public final void w(b w, int width, int height) throws IOException {
        w.e(192);
        w.g(17);
        w.c(8);
        w.g(height);
        w.g(width);
        w.c(3);
        w.c(1, 33, 0);
        w.c(2, 17, 1);
        w.c(3, 17, 1);
    }

    public final void x(b w) throws IOException {
        w.e(218);
        w.g(12);
        w.c(3);
        w.c(1, 0);
        w.c(2, 17);
        w.c(3, 17);
        w.c(0, 63, 0);
    }
}

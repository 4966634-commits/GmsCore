package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.ISportHealthDataAPI;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.gymstrengthtraining.StrengthTrainingAction;
import com.heytap.databaseengine.model.metric.MetricData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.health.gpshandler.GpsPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pz4;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pz4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final ISportHealthDataAPI b = SportHealthDataAPI.getInstance();

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\nJ9\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0003¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0004H\u0003¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J+\u00101\u001a\u00020\u00192\n\u0010.\u001a\u00060,j\u0002`-2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102J+\u00105\u001a\u00020\u00192\n\u0010.\u001a\u00060,j\u0002`-2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u00106J;\u0010;\u001a\u00020\u00192\u0006\u00107\u001a\u00020\b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006082\u0006\u0010:\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0003¢\u0006\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010C\u001a\n B*\u0004\u0018\u00010A0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010@R\u0014\u0010F\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010GR\u0014\u0010I\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010G¨\u0006J"}, d2 = {"Lcom/oplus/aiunit/vision/pz4$a;", "", "<init>", "()V", "Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;", "sportRecordData", "", "deviceMac", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;Ljava/lang/String;)Z", "ssoid", "", "workoutStartTime", "", "workoutType", "dataClient", "n", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;Ljava/lang/String;JILjava/lang/String;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "data", "userId", "sportMode", "", "j", "(Lcom/heytap/databaseengine/model/RunExtra;Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;Ljava/lang/String;Ljava/lang/String;I)V", "k", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;Ljava/lang/String;)V", "milliseconds", "g", "(J)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "Lcom/heytap/databaseengine/model/OneTimeSport;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;Ljava/lang/String;)Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/oplus/aiunit/vision/ckk;", "f", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;)Lcom/oplus/aiunit/vision/ckk;", "Lcom/heytap/health/device/sportrecord/bean/SportRecordV2$GpsData;", "e", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2$GpsData;)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "nameType", "support", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/StringBuilder;Ljava/lang/String;Z)V", "timeStamp", "value", "c", "(Ljava/lang/StringBuilder;JI)V", "isAdd", "", "dataMap", "key", "b", "(ZLjava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "d", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;)Z", "TAG", "Ljava/lang/String;", "Lcom/heytap/databaseengine/api/ISportHealthDataAPI;", "kotlin.jvm.PlatformType", "dbApi", "Lcom/heytap/databaseengine/api/ISportHealthDataAPI;", "COMMA", "FILTER_INVALID_GPS_TRUE", "I", "DEFAULT_TRACK_NUMBER", "SPORT_TYPE_FITNESS_SAVE_AS_FITNESS", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataPlatformBridgeV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataPlatformBridgeV2.kt\ncom/heytap/device/data/storage/DataPlatformBridgeV2$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1162:1\n13567#2,3:1163\n13577#2,3:1166\n1869#3,2:1169\n*S KotlinDebug\n*F\n+ 1 DataPlatformBridgeV2.kt\ncom/heytap/device/data/storage/DataPlatformBridgeV2$Companion\n*L\n353#1:1163,3\n404#1:1166,3\n450#1:1169,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.pz4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(StringBuilder sb, String nameType, boolean support) {
            if (support) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(nameType);
            }
        }

        public final void b(boolean isAdd, Map<String, String> dataMap, String key, String value) {
            if (isAdd) {
                dataMap.put(key, value);
            }
        }

        public final void c(StringBuilder sb, long timeStamp, int value) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(timeStamp);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(value);
        }

        @JvmStatic
        public final boolean d(SportRecordV2 data) {
            SportRecordV2.GpsData gpsData = data.getGpsData();
            if (gpsData == null) {
                f2b.o("Data-Sync", " gps data is null");
                return false;
            }
            double[] latitude = gpsData.getLatitude();
            Integer numValueOf = latitude != null ? Integer.valueOf(latitude.length) : null;
            double[] longitude = gpsData.getLongitude();
            Integer numValueOf2 = longitude != null ? Integer.valueOf(longitude.length) : null;
            int[] speed = gpsData.getSpeed();
            Integer numValueOf3 = speed != null ? Integer.valueOf(speed.length) : null;
            long[] timestamp = gpsData.getTimestamp();
            Integer numValueOf4 = timestamp != null ? Integer.valueOf(timestamp.length) : null;
            int[] cog = gpsData.getCog();
            Integer numValueOf5 = cog != null ? Integer.valueOf(cog.length) : null;
            int[] state = gpsData.getState();
            Integer numValueOf6 = state != null ? Integer.valueOf(state.length) : null;
            int[] accuracyVelHorizontal = gpsData.getAccuracyVelHorizontal();
            Integer numValueOf7 = accuracyVelHorizontal != null ? Integer.valueOf(accuracyVelHorizontal.length) : null;
            int[] accuracyPosNorth = gpsData.getAccuracyPosNorth();
            Integer numValueOf8 = accuracyPosNorth != null ? Integer.valueOf(accuracyPosNorth.length) : null;
            int[] accuracyPosEast = gpsData.getAccuracyPosEast();
            Integer numValueOf9 = accuracyPosEast != null ? Integer.valueOf(accuracyPosEast.length) : null;
            int[] accuracyCog = gpsData.getAccuracyCog();
            Integer numValueOf10 = accuracyCog != null ? Integer.valueOf(accuracyCog.length) : null;
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && Intrinsics.areEqual(numValueOf2, numValueOf3) && Intrinsics.areEqual(numValueOf3, numValueOf4) && Intrinsics.areEqual(numValueOf4, numValueOf5) && Intrinsics.areEqual(numValueOf5, numValueOf6) && Intrinsics.areEqual(numValueOf6, numValueOf7) && Intrinsics.areEqual(numValueOf7, numValueOf8) && Intrinsics.areEqual(numValueOf8, numValueOf9) && Intrinsics.areEqual(numValueOf9, numValueOf10)) {
                return true;
            }
            f2b.o("Data-Sync", " gps data is error the data size inconsistent");
            return false;
        }

        public final boolean e(SportRecordV2.GpsData data) {
            long[] timestamp = data.getTimestamp();
            int length = timestamp != null ? timestamp.length : 0;
            double[] latitude = data.getLatitude();
            int length2 = latitude != null ? latitude.length : 0;
            double[] longitude = data.getLongitude();
            int length3 = longitude != null ? longitude.length : 0;
            int[] speed = data.getSpeed();
            int length4 = speed != null ? speed.length : 0;
            int[] state = data.getState();
            return data.getTimestamp() != null && length > 0 && length == length2 && length == length3 && length == length4 && length == (state != null ? state.length : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:213:0x072e  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x073e  */
        /* JADX WARN: Removed duplicated region for block: B:580:0x0eb0  */
        /* JADX WARN: Removed duplicated region for block: B:583:0x0ebc  */
        /* JADX WARN: Removed duplicated region for block: B:584:0x0ec6  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01cc  */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
        @JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final SportRecordDetailBean f(SportRecordV2 data) {
            SportRecordV2 sportRecordV2;
            boolean z;
            long j;
            SportRecordV2.DetailData detailData;
            String str;
            String str2;
            String str3;
            String str4;
            HashMap map;
            String str5;
            int i;
            int iCoerceAtLeast;
            SportRecordV2.SegmentData segmentData;
            int i2;
            int i3;
            String str6;
            String strG;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            boolean z22;
            boolean z23;
            boolean z24;
            boolean z25;
            boolean z26;
            boolean z27;
            boolean z28;
            boolean z29;
            boolean z30;
            boolean z31;
            boolean z32;
            boolean z33;
            boolean z34;
            boolean z35;
            boolean z36;
            boolean z37;
            boolean z38;
            boolean z39;
            boolean z40;
            boolean z41;
            boolean z42;
            boolean z43;
            boolean z44;
            boolean z45;
            boolean z46;
            boolean z47;
            boolean z48;
            boolean z49;
            boolean z50;
            boolean z51;
            boolean z52;
            boolean z53;
            String str7;
            int i4;
            int i5;
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            StringBuilder sb4;
            StringBuilder sb5;
            StringBuilder sb6;
            StringBuilder sb7;
            StringBuilder sb8;
            StringBuilder sb9;
            StringBuilder sb10;
            StringBuilder sb11;
            StringBuilder sb12;
            StringBuilder sb13;
            StringBuilder sb14;
            StringBuilder sb15;
            int gpsVersionInfo;
            int trackNumber;
            double[] latitude;
            boolean z54 = true;
            HashMap map2 = new HashMap();
            StringBuilder sb16 = new StringBuilder("5,time,Lat,Long,state,speed");
            SportRecordV2.GpsData gpsData = data.getGpsData();
            if (gpsData == null) {
                sportRecordV2 = data;
                z = true;
            } else {
                if (!data.getIsIWatchRecord()) {
                    z = true;
                    sportRecordV2 = data;
                    if (pz4.INSTANCE.d(sportRecordV2)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SportRecordV2.GpsData gpsData2 = sportRecordV2.getGpsData();
                        j = 1000;
                        f2b.o("Data-Sync", "Start smooth path, before size = " + ((gpsData2 == null || (latitude = gpsData2.getLatitude()) == null) ? null : Integer.valueOf(latitude.length)));
                        int iA = a45.a(sportRecordV2.getSportType());
                        try {
                            Object objA = nk8.a(sportRecordV2.getExtra(), RunExtra.class);
                            Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
                            gpsVersionInfo = ((RunExtra) objA).getGpsVersionInfo();
                        } catch (Exception unused) {
                            gpsVersionInfo = 0;
                        }
                        try {
                            Object objA2 = nk8.a(sportRecordV2.getExtra(), RunExtra.class);
                            Intrinsics.checkNotNullExpressionValue(objA2, "fromJson(...)");
                            RunExtra runExtra = (RunExtra) objA2;
                            f2b.o("Data-Sync", " trackNumber = " + runExtra.getTrackNumber());
                            trackNumber = runExtra.getTrackNumber();
                        } catch (Exception unused2) {
                            trackNumber = 0;
                        }
                        List<GpsPoint> listG = mi8.INSTANCE.g(gpsData, iA, gpsVersionInfo, trackNumber);
                        f2b.o("Data-Sync", "End smooth path, after size = " + listG.size() + " , costTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        for (GpsPoint gpsPoint : listG) {
                            sb16.append(Consistents.CONTACT_DOS);
                            sb16.append(gpsPoint.getTimestamp() * 1000);
                            sb16.append(Consistents.CONTACT_DOS);
                            sb16.append(gpsPoint.getLatitude());
                            sb16.append(Consistents.CONTACT_DOS);
                            sb16.append(gpsPoint.getLongitude());
                            sb16.append(Consistents.CONTACT_DOS);
                            sb16.append(gpsPoint.getState());
                            sb16.append(Consistents.CONTACT_DOS);
                            sb16.append(gpsPoint.getSpeed());
                        }
                        map2.put("gps", sb16.toString());
                        listG.clear();
                    }
                    detailData = sportRecordV2.getDetailData();
                    if (detailData == null) {
                        StringBuilder sb17 = new StringBuilder("2,time,heartRate");
                        StringBuilder sb18 = new StringBuilder("2,time,frequency");
                        StringBuilder sb19 = new StringBuilder("2,time,pace");
                        StringBuilder sb20 = new StringBuilder("2,time,elevation");
                        StringBuilder sb21 = new StringBuilder("2,time,state");
                        StringBuilder sb22 = new StringBuilder("2,time,distance");
                        StringBuilder sb23 = new StringBuilder("2,time,stride");
                        StringBuilder sb24 = new StringBuilder("2,time,stanceTime");
                        StringBuilder sb25 = new StringBuilder("2,time,verticalOscillation");
                        str4 = Consistents.CONTACT_DOS;
                        StringBuilder sb26 = new StringBuilder("2,time,stanceBalance");
                        str3 = "Data-Sync";
                        StringBuilder sb27 = new StringBuilder("2,time,verticalRatio");
                        StringBuilder sb28 = new StringBuilder("2,time,runningPower");
                        StringBuilder sb29 = new StringBuilder("2,time,badmintonFreq");
                        StringBuilder sb30 = new StringBuilder("2,time,rowingFreq");
                        StringBuilder sb31 = new StringBuilder("2,time,ellipticalFreq");
                        StringBuilder sb32 = new StringBuilder("2,time,heartRateConf");
                        StringBuilder sb33 = new StringBuilder("2,time,steps");
                        StringBuilder sb34 = new StringBuilder("2,time,fatBurningRate");
                        StringBuilder sb35 = new StringBuilder("2,time,pace2");
                        StringBuilder sb36 = new StringBuilder("2,time,strokeFreq");
                        StringBuilder sb37 = new StringBuilder("2,time,climbSpeed");
                        StringBuilder sb38 = new StringBuilder("2,time,treadmillSlope");
                        long[] timestamp = detailData.getTimestamp();
                        Intrinsics.checkNotNull(timestamp);
                        int length = timestamp.length;
                        StringBuilder sb39 = sb29;
                        StringBuilder sb40 = sb38;
                        StringBuilder sb41 = sb28;
                        int iCoerceAtMost = Integer.MAX_VALUE;
                        int iCoerceAtLeast2 = 0;
                        iCoerceAtLeast = 0;
                        boolean z55 = false;
                        boolean z56 = false;
                        boolean z57 = false;
                        boolean z58 = false;
                        boolean z59 = false;
                        boolean z60 = false;
                        boolean z61 = false;
                        boolean z62 = false;
                        boolean z63 = false;
                        boolean z64 = false;
                        boolean z65 = false;
                        boolean z66 = false;
                        boolean z67 = false;
                        boolean z68 = false;
                        boolean z69 = false;
                        boolean z70 = false;
                        boolean z71 = false;
                        boolean z72 = false;
                        boolean z73 = false;
                        boolean z74 = false;
                        boolean z75 = false;
                        boolean z76 = false;
                        StringBuilder sb42 = sb30;
                        int i6 = 0;
                        while (i6 < length) {
                            long[] timestamp2 = detailData.getTimestamp();
                            Intrinsics.checkNotNull(timestamp2);
                            StringBuilder sb43 = sb27;
                            StringBuilder sb44 = sb24;
                            long j2 = timestamp2[i6] * j;
                            int[] heartRate = detailData.getHeartRate();
                            Integer numValueOf = heartRate != null ? Integer.valueOf(heartRate[i6]) : null;
                            int[] frequency = detailData.getFrequency();
                            Integer numValueOf2 = frequency != null ? Integer.valueOf(frequency[i6]) : null;
                            int[] pace = detailData.getPace();
                            Integer numValueOf3 = pace != null ? Integer.valueOf(pace[i6]) : null;
                            int[] elevation = detailData.getElevation();
                            Integer numValueOf4 = elevation != null ? Integer.valueOf(elevation[i6]) : null;
                            int[] state = detailData.getState();
                            Integer numValueOf5 = state != null ? Integer.valueOf(state[i6]) : null;
                            int[] distance = detailData.getDistance();
                            Integer numValueOf6 = distance != null ? Integer.valueOf(distance[i6]) : null;
                            int[] stride = detailData.getStride();
                            Integer numValueOf7 = stride != null ? Integer.valueOf(stride[i6]) : null;
                            int[] stanceTime = detailData.getStanceTime();
                            Integer numValueOf8 = stanceTime != null ? Integer.valueOf(stanceTime[i6]) : null;
                            int[] verticalOscillation = detailData.getVerticalOscillation();
                            Integer numValueOf9 = verticalOscillation != null ? Integer.valueOf(verticalOscillation[i6]) : null;
                            int[] stanceBalance = detailData.getStanceBalance();
                            Integer numValueOf10 = stanceBalance != null ? Integer.valueOf(stanceBalance[i6]) : null;
                            int[] verticalRatio = detailData.getVerticalRatio();
                            Integer numValueOf11 = verticalRatio != null ? Integer.valueOf(verticalRatio[i6]) : null;
                            int[] runningPower = detailData.getRunningPower();
                            Integer numValueOf12 = runningPower != null ? Integer.valueOf(runningPower[i6]) : null;
                            int[] badmintonFreq = detailData.getBadmintonFreq();
                            Integer numValueOf13 = badmintonFreq != null ? Integer.valueOf(badmintonFreq[i6]) : null;
                            int[] rowingFreq = detailData.getRowingFreq();
                            Integer numValueOf14 = rowingFreq != null ? Integer.valueOf(rowingFreq[i6]) : null;
                            int[] ellipticalFreq = detailData.getEllipticalFreq();
                            Integer numValueOf15 = ellipticalFreq != null ? Integer.valueOf(ellipticalFreq[i6]) : null;
                            int[] heartRateConf = detailData.getHeartRateConf();
                            Integer numValueOf16 = heartRateConf != null ? Integer.valueOf(heartRateConf[i6]) : null;
                            int[] steps = detailData.getSteps();
                            Integer numValueOf17 = steps != null ? Integer.valueOf(steps[i6]) : null;
                            int[] fatBurningRate = detailData.getFatBurningRate();
                            Integer numValueOf18 = fatBurningRate != null ? Integer.valueOf(fatBurningRate[i6]) : null;
                            int[] pace2 = detailData.getPace2();
                            Integer numValueOf19 = pace2 != null ? Integer.valueOf(pace2[i6]) : null;
                            int[] strokeFreq = detailData.getStrokeFreq();
                            Integer numValueOf20 = strokeFreq != null ? Integer.valueOf(strokeFreq[i6]) : null;
                            int[] climbSpeed = detailData.getClimbSpeed();
                            Integer numValueOf21 = climbSpeed != null ? Integer.valueOf(climbSpeed[i6]) : null;
                            int[] treadmillSlope = detailData.getTreadmillSlope();
                            Integer numValueOf22 = treadmillSlope != null ? Integer.valueOf(treadmillSlope[i6]) : null;
                            int i7 = i6;
                            if (numValueOf != null) {
                                int iIntValue = numValueOf.intValue();
                                i4 = length;
                                iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, numValueOf.intValue());
                                pz4.INSTANCE.c(sb17, j2, iIntValue);
                                z55 = z;
                            } else {
                                i4 = length;
                            }
                            if (numValueOf2 != null) {
                                int iIntValue2 = numValueOf2.intValue();
                                iCoerceAtLeast = RangesKt.coerceAtLeast(iCoerceAtLeast, numValueOf2.intValue());
                                pz4.INSTANCE.c(sb18, j2, iIntValue2);
                                z56 = z;
                            }
                            if (numValueOf3 != null) {
                                int iIntValue3 = numValueOf3.intValue();
                                if (numValueOf3.intValue() > 0) {
                                    iCoerceAtMost = RangesKt.coerceAtMost(iCoerceAtMost, numValueOf3.intValue());
                                }
                                pz4.INSTANCE.c(sb19, j2, iIntValue3);
                                z57 = z;
                            }
                            if (numValueOf4 != null) {
                                pz4.INSTANCE.c(sb20, j2, numValueOf4.intValue());
                                z58 = z;
                            }
                            if (numValueOf5 != null) {
                                pz4.INSTANCE.c(sb21, j2, numValueOf5.intValue());
                                z59 = z;
                            }
                            if (numValueOf6 != null) {
                                pz4.INSTANCE.c(sb22, j2, numValueOf6.intValue());
                                z60 = z;
                            }
                            if (numValueOf7 != null) {
                                pz4.INSTANCE.c(sb23, j2, numValueOf7.intValue());
                                z61 = z;
                            }
                            if (numValueOf8 != null) {
                                i5 = iCoerceAtLeast2;
                                sb = sb44;
                                pz4.INSTANCE.c(sb, j2, numValueOf8.intValue());
                                z62 = z;
                            } else {
                                i5 = iCoerceAtLeast2;
                                sb = sb44;
                            }
                            if (numValueOf9 != null) {
                                pz4.INSTANCE.c(sb25, j2, numValueOf9.intValue());
                                z63 = z;
                            }
                            if (numValueOf10 != null) {
                                pz4.INSTANCE.c(sb26, j2, numValueOf10.intValue());
                                z64 = z;
                            }
                            if (numValueOf11 != null) {
                                sb2 = sb25;
                                sb3 = sb43;
                                pz4.INSTANCE.c(sb3, j2, numValueOf11.intValue());
                                z65 = z;
                            } else {
                                sb2 = sb25;
                                sb3 = sb43;
                            }
                            if (numValueOf12 != null) {
                                sb4 = sb3;
                                sb5 = sb41;
                                pz4.INSTANCE.c(sb5, j2, numValueOf12.intValue());
                                z66 = z;
                            } else {
                                sb4 = sb3;
                                sb5 = sb41;
                            }
                            if (numValueOf13 != null) {
                                sb41 = sb5;
                                sb6 = sb39;
                                pz4.INSTANCE.c(sb6, j2, numValueOf13.intValue());
                                z67 = z;
                            } else {
                                sb41 = sb5;
                                sb6 = sb39;
                            }
                            if (numValueOf14 != null) {
                                sb39 = sb6;
                                sb7 = sb42;
                                pz4.INSTANCE.c(sb7, j2, numValueOf14.intValue());
                                z68 = z;
                            } else {
                                sb39 = sb6;
                                sb7 = sb42;
                            }
                            if (numValueOf15 != null) {
                                sb42 = sb7;
                                sb8 = sb31;
                                pz4.INSTANCE.c(sb8, j2, numValueOf15.intValue());
                                z69 = z;
                            } else {
                                sb42 = sb7;
                                sb8 = sb31;
                            }
                            if (numValueOf16 != null) {
                                sb31 = sb8;
                                sb9 = sb32;
                                pz4.INSTANCE.c(sb9, j2, numValueOf16.intValue());
                                z70 = z;
                            } else {
                                sb31 = sb8;
                                sb9 = sb32;
                            }
                            if (numValueOf17 != null) {
                                sb32 = sb9;
                                sb10 = sb33;
                                pz4.INSTANCE.c(sb10, j2, numValueOf17.intValue());
                                z71 = z;
                            } else {
                                sb32 = sb9;
                                sb10 = sb33;
                            }
                            if (numValueOf18 != null) {
                                sb33 = sb10;
                                sb11 = sb34;
                                pz4.INSTANCE.c(sb11, j2, numValueOf18.intValue());
                                z72 = z;
                            } else {
                                sb33 = sb10;
                                sb11 = sb34;
                            }
                            if (numValueOf19 != null) {
                                sb34 = sb11;
                                sb12 = sb35;
                                pz4.INSTANCE.c(sb12, j2, numValueOf19.intValue());
                                z73 = z;
                            } else {
                                sb34 = sb11;
                                sb12 = sb35;
                            }
                            if (numValueOf20 != null) {
                                sb35 = sb12;
                                sb13 = sb36;
                                pz4.INSTANCE.c(sb13, j2, numValueOf20.intValue());
                                z74 = z;
                            } else {
                                sb35 = sb12;
                                sb13 = sb36;
                            }
                            if (numValueOf21 != null) {
                                sb36 = sb13;
                                sb14 = sb37;
                                pz4.INSTANCE.c(sb14, j2, numValueOf21.intValue());
                                z75 = z;
                            } else {
                                sb36 = sb13;
                                sb14 = sb37;
                            }
                            if (numValueOf22 != null) {
                                sb37 = sb14;
                                sb15 = sb40;
                                pz4.INSTANCE.c(sb15, j2, numValueOf22.intValue());
                                z76 = z;
                            } else {
                                sb37 = sb14;
                                sb15 = sb40;
                            }
                            i6 = i7 + 1;
                            sb40 = sb15;
                            sb24 = sb;
                            iCoerceAtLeast2 = i5;
                            sb25 = sb2;
                            sb27 = sb4;
                            length = i4;
                        }
                        int i8 = iCoerceAtLeast2;
                        StringBuilder sb45 = sb27;
                        Companion companion = pz4.INSTANCE;
                        String string = sb17.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        map = map2;
                        companion.b(z55, map, RecordCombinedLineChart.KEY_HEART_RATE, string);
                        String string2 = sb18.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        companion.b(z56, map, RecordCombinedLineChart.KEY_STEP_CADENCE, string2);
                        String string3 = sb19.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        str2 = RecordCombinedLineChart.KEY_PACE;
                        companion.b(z57, map, str2, string3);
                        String string4 = sb20.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        companion.b(z58, map, "elevation", string4);
                        String string5 = sb21.toString();
                        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                        companion.b(z59, map, "state", string5);
                        String string6 = sb22.toString();
                        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                        str = "distance";
                        companion.b(z60, map, str, string6);
                        String string7 = sb23.toString();
                        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                        companion.b(z61, map, RecordCombinedLineChart.KEY_STRIDE, string7);
                        String string8 = sb24.toString();
                        Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                        companion.b(z62, map, "stanceTime", string8);
                        String string9 = sb25.toString();
                        Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
                        companion.b(z63, map, "verticalOscillation", string9);
                        String string10 = sb26.toString();
                        Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
                        companion.b(z64, map, "stanceBalance", string10);
                        String string11 = sb45.toString();
                        Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
                        companion.b(z65, map, "verticalRatio", string11);
                        String string12 = sb41.toString();
                        Intrinsics.checkNotNullExpressionValue(string12, "toString(...)");
                        companion.b(z66, map, "runningPower", string12);
                        String string13 = sb39.toString();
                        Intrinsics.checkNotNullExpressionValue(string13, "toString(...)");
                        companion.b(z67, map, "badmintonFreq", string13);
                        String string14 = sb42.toString();
                        Intrinsics.checkNotNullExpressionValue(string14, "toString(...)");
                        companion.b(z68, map, "rowingFreq", string14);
                        String string15 = sb31.toString();
                        Intrinsics.checkNotNullExpressionValue(string15, "toString(...)");
                        companion.b(z69, map, "ellipticalFreq", string15);
                        String string16 = sb32.toString();
                        Intrinsics.checkNotNullExpressionValue(string16, "toString(...)");
                        companion.b(z70, map, "heartRateConf", string16);
                        String string17 = sb33.toString();
                        Intrinsics.checkNotNullExpressionValue(string17, "toString(...)");
                        str5 = DBTableConstants.DBSportDetailTable.STEPS;
                        companion.b(z71, map, str5, string17);
                        String string18 = sb34.toString();
                        Intrinsics.checkNotNullExpressionValue(string18, "toString(...)");
                        companion.b(z72, map, "fatBurningRate", string18);
                        String string19 = sb35.toString();
                        Intrinsics.checkNotNullExpressionValue(string19, "toString(...)");
                        companion.b(z73, map, "pace2", string19);
                        String string20 = sb36.toString();
                        Intrinsics.checkNotNullExpressionValue(string20, "toString(...)");
                        companion.b(z74, map, "strokeFreq", string20);
                        String string21 = sb37.toString();
                        Intrinsics.checkNotNullExpressionValue(string21, "toString(...)");
                        companion.b(z75, map, "climbSpeed", string21);
                        String string22 = sb40.toString();
                        Intrinsics.checkNotNullExpressionValue(string22, "toString(...)");
                        companion.b(z76, map, "treadmillSlope", string22);
                        i = i8;
                    } else {
                        str = "distance";
                        str2 = RecordCombinedLineChart.KEY_PACE;
                        str3 = "Data-Sync";
                        str4 = Consistents.CONTACT_DOS;
                        map = map2;
                        str5 = DBTableConstants.DBSportDetailTable.STEPS;
                        i = 0;
                        iCoerceAtLeast = 0;
                    }
                    segmentData = data.getSegmentData();
                    if (segmentData == null) {
                        ?? r2 = segmentData.getSegType() != null ? z : 0;
                        boolean z77 = segmentData.getInterType() != null ? z : false;
                        boolean z78 = segmentData.getDuration() != null ? z : false;
                        boolean z79 = segmentData.getActiveDuration() != null ? z : false;
                        boolean z80 = segmentData.getStartTime() != null ? z : false;
                        boolean z81 = segmentData.getEndTime() != null ? z : false;
                        boolean z82 = segmentData.getCurrentHr() != null ? z : false;
                        boolean z83 = segmentData.getHrConf() != null ? z : false;
                        boolean z84 = segmentData.getMaxHr() != null ? z : false;
                        boolean z85 = segmentData.getAvgHr() != null ? z : false;
                        if (segmentData.getMinHr() != null) {
                            i2 = i;
                            z2 = z;
                        } else {
                            i2 = i;
                            z2 = false;
                        }
                        if (segmentData.getSteps() != null) {
                            i3 = iCoerceAtLeast;
                            z3 = z;
                        } else {
                            i3 = iCoerceAtLeast;
                            z3 = false;
                        }
                        HashMap map3 = map;
                        boolean z86 = segmentData.getAvgFreq() != null ? z : false;
                        String str8 = str2;
                        boolean z87 = segmentData.getMaxFreq() != null ? z : false;
                        String str9 = str;
                        boolean z88 = segmentData.getAvgStride() != null ? z : false;
                        if (segmentData.getAvgStrideBs() != null) {
                            z4 = z88;
                            z5 = z;
                        } else {
                            z4 = z88;
                            z5 = false;
                        }
                        if (segmentData.getDistance() != null) {
                            z6 = z5;
                            z7 = z;
                        } else {
                            z6 = z5;
                            z7 = false;
                        }
                        if (segmentData.getDistanceBs() != null) {
                            z8 = z7;
                            z9 = z;
                        } else {
                            z8 = z7;
                            z9 = false;
                        }
                        if (segmentData.getSkiDistance() != null) {
                            z10 = z9;
                            z11 = z;
                        } else {
                            z10 = z9;
                            z11 = false;
                        }
                        if (segmentData.getSkiDistanceBs() != null) {
                            z12 = z11;
                            z13 = z;
                        } else {
                            z12 = z11;
                            z13 = false;
                        }
                        if (segmentData.getPace() != null) {
                            z14 = z13;
                            z15 = z;
                        } else {
                            z14 = z13;
                            z15 = false;
                        }
                        if (segmentData.getPaceBs() != null) {
                            z16 = z15;
                            z17 = z;
                        } else {
                            z16 = z15;
                            z17 = false;
                        }
                        if (segmentData.getMaxPace() != null) {
                            z18 = z17;
                            z19 = z;
                        } else {
                            z18 = z17;
                            z19 = false;
                        }
                        if (segmentData.getMaxPaceBs() != null) {
                            z20 = z19;
                            z21 = z;
                        } else {
                            z20 = z19;
                            z21 = false;
                        }
                        if (segmentData.getSpeed() != null) {
                            z22 = z21;
                            z23 = z;
                        } else {
                            z22 = z21;
                            z23 = false;
                        }
                        if (segmentData.getSpeedBs() != null) {
                            z24 = z23;
                            z25 = z;
                        } else {
                            z24 = z23;
                            z25 = false;
                        }
                        if (segmentData.getMaxSpeed() != null) {
                            z26 = z25;
                            z27 = z;
                        } else {
                            z26 = z25;
                            z27 = false;
                        }
                        if (segmentData.getMaxSpeedBs() != null) {
                            z28 = z27;
                            z29 = z;
                        } else {
                            z28 = z27;
                            z29 = false;
                        }
                        if (segmentData.getRepCount() != null) {
                            z30 = z29;
                            z31 = z;
                        } else {
                            z30 = z29;
                            z31 = false;
                        }
                        if (segmentData.getRepSpeed() != null) {
                            z32 = z31;
                            z33 = z;
                        } else {
                            z32 = z31;
                            z33 = false;
                        }
                        if (segmentData.getCal() != null) {
                            z34 = z33;
                            z35 = z;
                        } else {
                            z34 = z33;
                            z35 = false;
                        }
                        if (segmentData.getClimbing() != null) {
                            z36 = z35;
                            z37 = z;
                        } else {
                            z36 = z35;
                            z37 = false;
                        }
                        if (segmentData.getDescent() != null) {
                            z38 = z37;
                            z39 = z;
                        } else {
                            z38 = z37;
                            z39 = false;
                        }
                        if (segmentData.getForeHand() != null) {
                            z40 = z39;
                            z41 = z;
                        } else {
                            z40 = z39;
                            z41 = false;
                        }
                        if (segmentData.getBackHand() != null) {
                            z42 = z41;
                            z43 = z;
                        } else {
                            z42 = z41;
                            z43 = false;
                        }
                        if (segmentData.getOverHand() != null) {
                            z44 = z43;
                            z45 = z;
                        } else {
                            z44 = z43;
                            z45 = false;
                        }
                        if (segmentData.getUnderHand() != null) {
                            z46 = z45;
                            z47 = z;
                        } else {
                            z46 = z45;
                            z47 = false;
                        }
                        if (segmentData.getTennisServe() != null) {
                            z48 = z47;
                            z49 = z;
                        } else {
                            z48 = z47;
                            z49 = false;
                        }
                        if (segmentData.getSwimType() != null) {
                            z50 = z49;
                            z51 = z;
                        } else {
                            z50 = z49;
                            z51 = false;
                        }
                        if (segmentData.getSwolfValue() != null) {
                            z52 = z51;
                            z53 = z;
                        } else {
                            z52 = z51;
                            z53 = false;
                        }
                        int i9 = z77 ? r2 + 1 : r2;
                        if (z78) {
                            i9++;
                        }
                        if (z79) {
                            i9++;
                        }
                        if (z80) {
                            i9++;
                        }
                        if (z81) {
                            i9++;
                        }
                        if (z82) {
                            i9++;
                        }
                        if (z83) {
                            i9++;
                        }
                        if (z84) {
                            i9++;
                        }
                        if (z85) {
                            i9++;
                        }
                        if (z2) {
                            i9++;
                        }
                        if (z3) {
                            i9++;
                        }
                        if (z86) {
                            i9++;
                        }
                        if (z87) {
                            i9++;
                        }
                        if (z4) {
                            i9++;
                        }
                        if (z6) {
                            i9++;
                        }
                        if (z8) {
                            i9++;
                        }
                        if (z10) {
                            i9++;
                        }
                        if (z12) {
                            i9++;
                        }
                        if (z14) {
                            i9++;
                        }
                        if (z16) {
                            i9++;
                        }
                        if (z18) {
                            i9++;
                        }
                        if (z20) {
                            i9++;
                        }
                        if (z22) {
                            i9++;
                        }
                        if (z24) {
                            i9++;
                        }
                        if (z26) {
                            i9++;
                        }
                        if (z28) {
                            i9++;
                        }
                        if (z30) {
                            i9++;
                        }
                        if (z32) {
                            i9++;
                        }
                        if (z34) {
                            i9++;
                        }
                        if (z36) {
                            i9++;
                        }
                        if (z38) {
                            i9++;
                        }
                        if (z40) {
                            i9++;
                        }
                        if (z42) {
                            i9++;
                        }
                        if (z44) {
                            i9++;
                        }
                        if (z46) {
                            i9++;
                        }
                        if (z48) {
                            i9++;
                        }
                        if (z50) {
                            i9++;
                        }
                        if (z52) {
                            i9++;
                        }
                        if (z53) {
                            i9++;
                        }
                        boolean z89 = z53;
                        int i10 = i9;
                        boolean z90 = z87;
                        f2b.o(str3, " supportCount = " + i10);
                        StringBuilder sb46 = new StringBuilder(String.valueOf(i10));
                        Companion companion2 = pz4.INSTANCE;
                        companion2.a(sb46, "segType", r2);
                        companion2.a(sb46, "interType", z77);
                        companion2.a(sb46, "duration", z78);
                        companion2.a(sb46, "activeDuration", z79);
                        companion2.a(sb46, "startTime", z80);
                        companion2.a(sb46, "endTime", z81);
                        companion2.a(sb46, "currentHr", z82);
                        companion2.a(sb46, "hrConf", z83);
                        companion2.a(sb46, "maxHr", z84);
                        companion2.a(sb46, "avgHr", z85);
                        companion2.a(sb46, "minHr", z2);
                        companion2.a(sb46, str5, z3);
                        companion2.a(sb46, "avgFreq", z86);
                        companion2.a(sb46, "maxFreq", z90);
                        companion2.a(sb46, "avgStride", z4);
                        companion2.a(sb46, "avgStrideBs", z6);
                        companion2.a(sb46, str9, z8);
                        companion2.a(sb46, "distanceBs", z10);
                        companion2.a(sb46, "skiDistance", z12);
                        companion2.a(sb46, "skiDistanceBs", z14);
                        companion2.a(sb46, str8, z16);
                        companion2.a(sb46, "paceBs", z18);
                        companion2.a(sb46, "maxPace", z20);
                        companion2.a(sb46, "maxPaceBs", z22);
                        companion2.a(sb46, RecordCombinedLineChart.KEY_SPEED, z24);
                        companion2.a(sb46, "speedBs", z26);
                        companion2.a(sb46, "maxSpeed", z28);
                        companion2.a(sb46, "maxSpeedBs", z30);
                        companion2.a(sb46, "repCount", z32);
                        companion2.a(sb46, "repSpeed", z34);
                        companion2.a(sb46, "cal", z36);
                        companion2.a(sb46, "climbing", z38);
                        companion2.a(sb46, "descent", z40);
                        companion2.a(sb46, "foreHand", z42);
                        companion2.a(sb46, "backHand", z44);
                        companion2.a(sb46, "overHand", z46);
                        companion2.a(sb46, "underHand", z48);
                        companion2.a(sb46, "tennisServe", z50);
                        companion2.a(sb46, "swimType", z52);
                        companion2.a(sb46, "swolfValue", z89);
                        int[] segType = segmentData.getSegType();
                        Intrinsics.checkNotNull(segType);
                        int length2 = segType.length;
                        int i11 = 0;
                        while (i11 < length2) {
                            int[] segType2 = segmentData.getSegType();
                            if (segType2 != null) {
                                int iIntValue4 = Integer.valueOf(segType2[i11]).intValue();
                                str7 = str4;
                                sb46.append(str7);
                                sb46.append(iIntValue4);
                            } else {
                                str7 = str4;
                            }
                            int[] interType = segmentData.getInterType();
                            if (interType != null) {
                                int iIntValue5 = Integer.valueOf(interType[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue5);
                            }
                            int[] duration = segmentData.getDuration();
                            if (duration != null) {
                                int iIntValue6 = Integer.valueOf(duration[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue6);
                            }
                            int[] activeDuration = segmentData.getActiveDuration();
                            if (activeDuration != null) {
                                int iIntValue7 = Integer.valueOf(activeDuration[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue7);
                            }
                            int[] startTime = segmentData.getStartTime();
                            if (startTime != null) {
                                int iIntValue8 = Integer.valueOf(startTime[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue8);
                            }
                            int[] endTime = segmentData.getEndTime();
                            if (endTime != null) {
                                int iIntValue9 = Integer.valueOf(endTime[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue9);
                            }
                            int[] currentHr = segmentData.getCurrentHr();
                            if (currentHr != null) {
                                int iIntValue10 = Integer.valueOf(currentHr[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue10);
                            }
                            int[] hrConf = segmentData.getHrConf();
                            if (hrConf != null) {
                                int iIntValue11 = Integer.valueOf(hrConf[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue11);
                            }
                            int[] maxHr = segmentData.getMaxHr();
                            if (maxHr != null) {
                                int iIntValue12 = Integer.valueOf(maxHr[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue12);
                            }
                            int[] avgHr = segmentData.getAvgHr();
                            if (avgHr != null) {
                                int iIntValue13 = Integer.valueOf(avgHr[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue13);
                            }
                            int[] minHr = segmentData.getMinHr();
                            if (minHr != null) {
                                int iIntValue14 = Integer.valueOf(minHr[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue14);
                            }
                            int[] steps2 = segmentData.getSteps();
                            if (steps2 != null) {
                                int iIntValue15 = Integer.valueOf(steps2[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue15);
                            }
                            int[] avgFreq = segmentData.getAvgFreq();
                            if (avgFreq != null) {
                                int iIntValue16 = Integer.valueOf(avgFreq[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue16);
                            }
                            int[] maxFreq = segmentData.getMaxFreq();
                            if (maxFreq != null) {
                                int iIntValue17 = Integer.valueOf(maxFreq[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue17);
                            }
                            int[] avgStride = segmentData.getAvgStride();
                            if (avgStride != null) {
                                int iIntValue18 = Integer.valueOf(avgStride[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue18);
                            }
                            int[] avgStrideBs = segmentData.getAvgStrideBs();
                            if (avgStrideBs != null) {
                                int iIntValue19 = Integer.valueOf(avgStrideBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue19);
                            }
                            int[] distance2 = segmentData.getDistance();
                            if (distance2 != null) {
                                int iIntValue20 = Integer.valueOf(distance2[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue20);
                            }
                            int[] distanceBs = segmentData.getDistanceBs();
                            if (distanceBs != null) {
                                int iIntValue21 = Integer.valueOf(distanceBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue21);
                            }
                            int[] skiDistance = segmentData.getSkiDistance();
                            if (skiDistance != null) {
                                int iIntValue22 = Integer.valueOf(skiDistance[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue22);
                            }
                            int[] skiDistanceBs = segmentData.getSkiDistanceBs();
                            if (skiDistanceBs != null) {
                                int iIntValue23 = Integer.valueOf(skiDistanceBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue23);
                            }
                            int[] pace3 = segmentData.getPace();
                            if (pace3 != null) {
                                int iIntValue24 = Integer.valueOf(pace3[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue24);
                            }
                            int[] paceBs = segmentData.getPaceBs();
                            if (paceBs != null) {
                                int iIntValue25 = Integer.valueOf(paceBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue25);
                            }
                            int[] maxPace = segmentData.getMaxPace();
                            if (maxPace != null) {
                                int iIntValue26 = Integer.valueOf(maxPace[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue26);
                            }
                            int[] maxPaceBs = segmentData.getMaxPaceBs();
                            if (maxPaceBs != null) {
                                int iIntValue27 = Integer.valueOf(maxPaceBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue27);
                            }
                            int[] speed = segmentData.getSpeed();
                            if (speed != null) {
                                int iIntValue28 = Integer.valueOf(speed[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue28);
                            }
                            int[] speedBs = segmentData.getSpeedBs();
                            if (speedBs != null) {
                                int iIntValue29 = Integer.valueOf(speedBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue29);
                            }
                            int[] maxSpeed = segmentData.getMaxSpeed();
                            if (maxSpeed != null) {
                                int iIntValue30 = Integer.valueOf(maxSpeed[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue30);
                            }
                            int[] maxSpeedBs = segmentData.getMaxSpeedBs();
                            if (maxSpeedBs != null) {
                                int iIntValue31 = Integer.valueOf(maxSpeedBs[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue31);
                            }
                            int[] repCount = segmentData.getRepCount();
                            if (repCount != null) {
                                int iIntValue32 = Integer.valueOf(repCount[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue32);
                            }
                            int[] repSpeed = segmentData.getRepSpeed();
                            if (repSpeed != null) {
                                int iIntValue33 = Integer.valueOf(repSpeed[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue33);
                            }
                            int[] cal = segmentData.getCal();
                            if (cal != null) {
                                int iIntValue34 = Integer.valueOf(cal[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue34);
                            }
                            int[] climbing = segmentData.getClimbing();
                            if (climbing != null) {
                                int iIntValue35 = Integer.valueOf(climbing[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue35);
                            }
                            int[] descent = segmentData.getDescent();
                            if (descent != null) {
                                int iIntValue36 = Integer.valueOf(descent[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue36);
                            }
                            int[] foreHand = segmentData.getForeHand();
                            if (foreHand != null) {
                                int iIntValue37 = Integer.valueOf(foreHand[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue37);
                            }
                            int[] backHand = segmentData.getBackHand();
                            if (backHand != null) {
                                int iIntValue38 = Integer.valueOf(backHand[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue38);
                            }
                            int[] overHand = segmentData.getOverHand();
                            if (overHand != null) {
                                int iIntValue39 = Integer.valueOf(overHand[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue39);
                            }
                            int[] underHand = segmentData.getUnderHand();
                            if (underHand != null) {
                                int iIntValue40 = Integer.valueOf(underHand[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue40);
                            }
                            int[] tennisServe = segmentData.getTennisServe();
                            if (tennisServe != null) {
                                int iIntValue41 = Integer.valueOf(tennisServe[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue41);
                            }
                            int[] swimType = segmentData.getSwimType();
                            if (swimType != null) {
                                int iIntValue42 = Integer.valueOf(swimType[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue42);
                            }
                            int[] swolfValue = segmentData.getSwolfValue();
                            if (swolfValue != null) {
                                int iIntValue43 = Integer.valueOf(swolfValue[i11]).intValue();
                                sb46.append(str7);
                                sb46.append(iIntValue43);
                            }
                            i11++;
                            str4 = str7;
                        }
                        map = map3;
                        map.put("seg", sb46.toString());
                        str6 = str3;
                        f2b.o(str6, " segmentDataBuilder = " + ((Object) sb46));
                    } else {
                        i2 = i;
                        i3 = iCoerceAtLeast;
                        str6 = str3;
                    }
                    if (map.isEmpty()) {
                        strG = nk8.g(map);
                        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
                    } else {
                        strG = "";
                    }
                    f2b.o(str6, "dataJson = " + strG);
                    return new SportRecordDetailBean(strG, i2, i3);
                }
                if (pz4.INSTANCE.e(gpsData)) {
                    long[] timestamp3 = gpsData.getTimestamp();
                    if (timestamp3 != null) {
                        int length3 = timestamp3.length;
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < length3) {
                            long j3 = timestamp3[i12];
                            int i14 = i13 + 1;
                            sb16.append(Consistents.CONTACT_DOS);
                            boolean z91 = z54;
                            long[] jArr = timestamp3;
                            sb16.append(j3 * 1000);
                            sb16.append(Consistents.CONTACT_DOS);
                            double[] latitude2 = gpsData.getLatitude();
                            sb16.append(latitude2 != null ? Double.valueOf(latitude2[i13]) : null);
                            sb16.append(Consistents.CONTACT_DOS);
                            double[] longitude = gpsData.getLongitude();
                            sb16.append(longitude != null ? Double.valueOf(longitude[i13]) : null);
                            sb16.append(Consistents.CONTACT_DOS);
                            int[] state2 = gpsData.getState();
                            sb16.append(state2 != null ? Integer.valueOf(state2[i13]) : null);
                            sb16.append(Consistents.CONTACT_DOS);
                            int[] speed2 = gpsData.getSpeed();
                            sb16.append(speed2 != null ? Integer.valueOf(speed2[i13]) : null);
                            i12++;
                            z54 = z91;
                            i13 = i14;
                            timestamp3 = jArr;
                        }
                        z = z54;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        z = true;
                    }
                    map2.put("gps", sb16.toString());
                } else {
                    z = true;
                    f2b.o("Data-Sync", "Gps data error");
                }
                sportRecordV2 = data;
            }
            j = 1000;
            detailData = sportRecordV2.getDetailData();
            if (detailData == null) {
            }
            segmentData = data.getSegmentData();
            if (segmentData == null) {
            }
            if (map.isEmpty()) {
            }
            f2b.o(str6, "dataJson = " + strG);
            return new SportRecordDetailBean(strG, i2, i3);
        }

        public final String g(long milliseconds) {
            return yfn.a(milliseconds);
        }

        @JvmStatic
        public final String h() {
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            return ssoid;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x01ec  */
        @JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final OneTimeSport i(SportRecordV2 data, String deviceMac) throws JSONException {
            Companion companion;
            SportRecordV2 sportRecordV2;
            String str;
            OneTimeSport oneTimeSport;
            JSONObject jSONObject;
            int[] duration;
            int[] segType;
            Integer orNull;
            int sportType = data.getSportType();
            try {
                companion = this;
                sportRecordV2 = data;
                str = deviceMac;
            } catch (Exception e) {
                e = e;
                companion = this;
                sportRecordV2 = data;
                str = deviceMac;
            }
            try {
                companion.j((RunExtra) nk8.a(data.getExtra(), RunExtra.class), sportRecordV2, h(), str, data.getSportType());
            } catch (Exception e2) {
                e = e2;
                f2b.o("Data-Sync", " runExtra :" + e.getMessage());
                oneTimeSport = new OneTimeSport();
                f2b.o("Data-Sync", "Sport record id = " + sportRecordV2.getSportId());
                if (!TextUtils.isEmpty(sportRecordV2.getSportId())) {
                    f2b.o("Data-Sync", "Set sport record id, sportId = " + sportRecordV2.getSportId());
                    oneTimeSport.setClientDataId(sportRecordV2.getSportId());
                }
                oneTimeSport.setDeviceUniqueId(str);
                oneTimeSport.setStartTimestamp(sportRecordV2.getStartTime() * 1000);
                oneTimeSport.setEndTimestamp(sportRecordV2.getEndTime() * 1000);
                oneTimeSport.setSportMode(sportType);
                oneTimeSport.setDeviceType(oz4.a(str));
                oneTimeSport.setTimezone(sportRecordV2.getTimeZone());
                oneTimeSport.setSsoid(companion.h());
                oneTimeSport.setVersion(100);
                SportRecordDetailBean sportRecordDetailBeanF = companion.f(sportRecordV2);
                oneTimeSport.setData(sportRecordDetailBeanF.getDataJson());
                SportMetaData sportMetaData = new SportMetaData();
                sportMetaData.setTotalCalories(sportRecordV2.getTotalCalories() * 1000);
                sportMetaData.setTrainedCalorie(sportRecordV2.getTotalCalories() * 1000);
                sportMetaData.setTotalDistance(sportRecordV2.getTotalDistance());
                sportMetaData.setTotalTime(sportRecordV2.getTotalTime() * 1000);
                sportMetaData.setTrainedDuration(sportRecordV2.getTotalTime() * 1000);
                if (sportType == 809) {
                }
                sportMetaData.setRunExtra(sportRecordV2.getExtra());
                sportMetaData.setTotalSteps(sportRecordV2.getTotalSteps());
                sportMetaData.setTotalClimb(sportRecordV2.getTotalHeight());
                sportMetaData.setAvgHeartRate(sportRecordV2.getAvgHeartRate());
                sportMetaData.setAvgPace(sportRecordV2.getAvgSpeed());
                sportMetaData.setAvgStepRate(sportRecordV2.getAvgFrequency());
                sportMetaData.setSportType(sportType);
                if (!TextUtils.isEmpty(sportRecordV2.getSportName())) {
                }
                sportMetaData.setMaxHeartRate(sportRecordDetailBeanF.getMaxHeartRate());
                sportMetaData.setBestPace(sportRecordV2.getMaxSpeed());
                sportMetaData.setBestStepRate(sportRecordDetailBeanF.getBestStepRate());
                oneTimeSport.setMetaData(nk8.g(sportMetaData));
                v2b.e("Data-Sync", "recordToOneTimeSport record: " + oneTimeSport);
                f2b.c("Data-Sync", "recordToOneTimeSport record: " + oneTimeSport);
                return oneTimeSport;
            }
            oneTimeSport = new OneTimeSport();
            f2b.o("Data-Sync", "Sport record id = " + sportRecordV2.getSportId());
            if (!TextUtils.isEmpty(sportRecordV2.getSportId()) && y9k.a(str).m()) {
                f2b.o("Data-Sync", "Set sport record id, sportId = " + sportRecordV2.getSportId());
                oneTimeSport.setClientDataId(sportRecordV2.getSportId());
            }
            oneTimeSport.setDeviceUniqueId(str);
            oneTimeSport.setStartTimestamp(sportRecordV2.getStartTime() * 1000);
            oneTimeSport.setEndTimestamp(sportRecordV2.getEndTime() * 1000);
            oneTimeSport.setSportMode(sportType);
            oneTimeSport.setDeviceType(oz4.a(str));
            oneTimeSport.setTimezone(sportRecordV2.getTimeZone());
            oneTimeSport.setSsoid(companion.h());
            oneTimeSport.setVersion(100);
            SportRecordDetailBean sportRecordDetailBeanF2 = companion.f(sportRecordV2);
            oneTimeSport.setData(sportRecordDetailBeanF2.getDataJson());
            SportMetaData sportMetaData2 = new SportMetaData();
            sportMetaData2.setTotalCalories(sportRecordV2.getTotalCalories() * 1000);
            sportMetaData2.setTrainedCalorie(sportRecordV2.getTotalCalories() * 1000);
            sportMetaData2.setTotalDistance(sportRecordV2.getTotalDistance());
            sportMetaData2.setTotalTime(sportRecordV2.getTotalTime() * 1000);
            sportMetaData2.setTrainedDuration(sportRecordV2.getTotalTime() * 1000);
            if (sportType == 809) {
                ArrayList arrayList = new ArrayList();
                SportRecordV2.SegmentData segmentData = sportRecordV2.getSegmentData();
                if (segmentData != null && (duration = segmentData.getDuration()) != null) {
                    int length = duration.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = duration[i];
                        int i4 = i2 + 1;
                        SportRecordV2.SegmentData segmentData2 = sportRecordV2.getSegmentData();
                        if (segmentData2 != null && (segType = segmentData2.getSegType()) != null && (orNull = ArraysKt.getOrNull(segType, i2)) != null && orNull.intValue() == 14) {
                            arrayList.add(Integer.valueOf(i3));
                        }
                        i++;
                        i2 = i4;
                    }
                }
                if (!arrayList.isEmpty()) {
                    try {
                        String extra = sportRecordV2.getExtra();
                        Intrinsics.checkNotNull(extra);
                        jSONObject = new JSONObject(extra);
                    } catch (Exception e3) {
                        f2b.g("Data-Sync", "OPEN_WATER_SWIM parse_kmPace jsonException:" + e3.getMessage());
                        jSONObject = new JSONObject();
                    }
                    f2b.c("Data-Sync", "old kmPace:" + jSONObject.opt("kmPace"));
                    jSONObject.put("kmPace", new JSONArray((Collection) arrayList));
                    sportRecordV2.setExtra(jSONObject.toString());
                    f2b.c("Data-Sync", "new kmPace:" + jSONObject.opt("kmPace"));
                }
            }
            sportMetaData2.setRunExtra(sportRecordV2.getExtra());
            sportMetaData2.setTotalSteps(sportRecordV2.getTotalSteps());
            sportMetaData2.setTotalClimb(sportRecordV2.getTotalHeight());
            sportMetaData2.setAvgHeartRate(sportRecordV2.getAvgHeartRate());
            sportMetaData2.setAvgPace(sportRecordV2.getAvgSpeed());
            sportMetaData2.setAvgStepRate(sportRecordV2.getAvgFrequency());
            sportMetaData2.setSportType(sportType);
            if (!TextUtils.isEmpty(sportRecordV2.getSportName())) {
                sportMetaData2.setSportName(sportRecordV2.getSportName());
            }
            sportMetaData2.setMaxHeartRate(sportRecordDetailBeanF2.getMaxHeartRate());
            sportMetaData2.setBestPace(sportRecordV2.getMaxSpeed());
            sportMetaData2.setBestStepRate(sportRecordDetailBeanF2.getBestStepRate());
            oneTimeSport.setMetaData(nk8.g(sportMetaData2));
            v2b.e("Data-Sync", "recordToOneTimeSport record: " + oneTimeSport);
            f2b.c("Data-Sync", "recordToOneTimeSport record: " + oneTimeSport);
            return oneTimeSport;
        }

        public final void j(RunExtra runExtra, SportRecordV2 data, String userId, String dataClient, int sportMode) {
            if (runExtra == null || ((runExtra.getOriginalIntensity() == 0 && runExtra.getIntensityResInfo() == 0) || data.getTotalTime() <= 0)) {
                f2b.o("Data-Sync", "runExtra is null or intensity and algo result both 0 or duration is 0");
                return;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1079);
            ExerciseIntensity exerciseIntensity = new ExerciseIntensity();
            exerciseIntensity.setSsoid(userId);
            exerciseIntensity.setDataClient(dataClient);
            exerciseIntensity.setClientModel(oz4.a(dataClient));
            exerciseIntensity.setStartTimestamp(data.getStartTime() * 1000);
            exerciseIntensity.setUpdateTimestamp(data.getStartTime() * 1000);
            exerciseIntensity.setSportMode(Integer.valueOf(sportMode));
            exerciseIntensity.setDuration(data.getTotalTime() * 1000);
            exerciseIntensity.setValue(Double.valueOf(runExtra.getOriginalIntensity()));
            exerciseIntensity.setRawExerciseIntensity(Integer.valueOf(runExtra.getOriginalIntensity()));
            exerciseIntensity.setAlgoResult(Integer.valueOf(runExtra.getIntensityResInfo()));
            exerciseIntensity.setFlashId(Integer.valueOf(runExtra.getIntensityFlashIdx()));
            exerciseIntensity.setAlgoExerciseLoad(Integer.valueOf(runExtra.getTrainload()));
            dataInsertOption.setDatas(new ArrayList(CollectionsKt.listOf(exerciseIntensity)));
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            if (u8mVar.a()) {
                return;
            }
            f2b.g("Data-Sync", "saveExerciseIntensity fail, data startTime=" + data.getStartTime());
        }

        public final void k(SportRecordV2 sportRecordData, String deviceMac) {
            Integer fatMode;
            try {
                if (deviceMac.length() == 0) {
                    f2b.o("Data-Sync", "fatmax metric skip: deviceMac empty, startTime=" + sportRecordData.getStartTime());
                    return;
                }
                if (wg7.a.b(deviceMac)) {
                    f2b.o("Data-Sync", "fatmax metric skip: device reported 4.91, startTime=" + sportRecordData.getStartTime());
                    return;
                }
                RunExtra runExtra = (RunExtra) nk8.a(sportRecordData.getExtra(), RunExtra.class);
                if (runExtra != null && (fatMode = runExtra.getFatMode()) != null && fatMode.intValue() == 1) {
                    Integer fatMax = runExtra.getFatMax();
                    if (fatMax != null && new IntRange(40, 220).contains(fatMax.intValue())) {
                        if (sportRecordData.getStartTime() <= 0) {
                            return;
                        }
                        String strH = h();
                        if (strH != null && strH.length() != 0) {
                            DataInsertOption dataInsertOption = new DataInsertOption();
                            dataInsertOption.setDataTable(1087);
                            dataInsertOption.setDatas(CollectionsKt.listOf(new MetricData(strH, deviceMac, sportRecordData.getStartTime() * 1000, 1, fatMax.intValue())));
                            u8m u8mVar = new u8m();
                            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
                            if (u8mVar.a()) {
                                f2b.o("Data-Sync", "save fatmax metric from record, fatMax=" + fatMax + ", startTime=" + g(sportRecordData.getStartTime() * 1000));
                                return;
                            }
                            f2b.g("Data-Sync", "save fatmax metric fail, fatMax=" + fatMax + ", startTime=" + g(sportRecordData.getStartTime() * 1000));
                            return;
                        }
                        f2b.v("Data-Sync", "fatmax metric skip: ssoid empty");
                        return;
                    }
                    f2b.o("Data-Sync", "fatmax metric skip: invalid fatMax=" + fatMax + ", startTime=" + sportRecordData.getStartTime());
                }
            } catch (Exception e) {
                f2b.g("Data-Sync", "save fatmax metric error: " + e.getMessage());
            }
        }

        @JvmStatic
        public final boolean l(@NotNull SportRecordV2 sportRecordData, @NotNull String deviceMac) throws JSONException, InterruptedException {
            Intrinsics.checkNotNullParameter(sportRecordData, "sportRecordData");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            if (sportRecordData.getSportType() == 20 && y9k.a(deviceMac).N2()) {
                boolean zM = m(sportRecordData, deviceMac);
                if (zM) {
                    k(sportRecordData, deviceMac);
                }
                return zM;
            }
            OneTimeSport oneTimeSportI = i(sportRecordData, deviceMac);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            oneTimeSportI.setClientDataId(StringsKt.replace$default(string, "-", "", false, 4, (Object) null));
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1004);
            dataInsertOption.setDatas(CollectionsKt.listOf(oneTimeSportI));
            u8m u8mVar = new u8m();
            if (bfk.e(sportRecordData.getSportType())) {
                pz4.b.insertFitData(dataInsertOption).subscribe(u8mVar);
            } else {
                pz4.b.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            }
            boolean zA = u8mVar.a();
            if (zA) {
                k(sportRecordData, deviceMac);
                String ssoid = oneTimeSportI.getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                return n(sportRecordData, ssoid, oneTimeSportI.getStartTimestamp(), oneTimeSportI.getSportMode(), deviceMac);
            }
            f2b.o("Data-Sync", "Sport record, save fail, startTime=" + g(oneTimeSportI.getStartTimestamp()) + " endTime=" + g(oneTimeSportI.getTimestamp()) + " sportMode=" + oneTimeSportI.getSportMode());
            return zA;
        }

        @JvmStatic
        public final boolean m(SportRecordV2 sportRecordData, String deviceMac) throws InterruptedException {
            try {
                j((RunExtra) nk8.a(sportRecordData.getExtra(), RunExtra.class), sportRecordData, h(), deviceMac, sportRecordData.getSportType());
            } catch (Exception e) {
                f2b.o("Data-Sync", "saveSportRecordV2AsFitnessData runExtra :" + e.getMessage());
            }
            OneTimeSport oneTimeSport = new OneTimeSport();
            oneTimeSport.setStartTimestamp(sportRecordData.getStartTime() * 1000);
            oneTimeSport.setEndTimestamp(sportRecordData.getEndTime() * 1000);
            oneTimeSport.setSportMode(9);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            oneTimeSport.setClientDataId(StringsKt.replace$default(string, "-", "", false, 4, (Object) null));
            oneTimeSport.setSsoid(h());
            oneTimeSport.setVersion(100);
            oneTimeSport.setDeviceUniqueId(deviceMac);
            oneTimeSport.setDeviceType(oz4.a(deviceMac));
            StringBuilder sb = new StringBuilder("2,time,heartRate");
            SportRecordV2.DetailData detailData = sportRecordData.getDetailData();
            int[] heartRate = detailData != null ? detailData.getHeartRate() : null;
            if (heartRate == null || heartRate.length == 0) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(0);
                sb.append(Consistents.CONTACT_DOS);
                sb.append("0");
            } else {
                long jCoerceAtLeast = RangesKt.coerceAtLeast(sportRecordData.getTotalTime() * 1000, 1L) / heartRate.length;
                int length = heartRate.length;
                for (int i = 0; i < length; i++) {
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(i * jCoerceAtLeast);
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(heartRate[i]);
                }
            }
            HashMap map = new HashMap();
            map.put(RecordCombinedLineChart.KEY_HEART_RATE, sb.toString());
            oneTimeSport.setData(nk8.g(map));
            SportMetaData sportMetaData = new SportMetaData();
            sportMetaData.setTrainedDuration(sportRecordData.getTotalTime() * 1000);
            sportMetaData.setTrainedCalorie(sportRecordData.getTotalCalories() * 1000);
            sportMetaData.setAvgHeartRate(sportRecordData.getAvgHeartRate());
            sportMetaData.setRunExtra(sportRecordData.getExtra());
            sportMetaData.setFinishNumber(1);
            sportMetaData.setFitSourceType(2);
            if (!TextUtils.isEmpty(sportRecordData.getSportName())) {
                sportMetaData.setCourseName(sportRecordData.getSportName());
            }
            oneTimeSport.setMetaData(nk8.g(sportMetaData));
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1004);
            dataInsertOption.setDatas(CollectionsKt.listOf(oneTimeSport));
            u8m u8mVar = new u8m();
            pz4.b.insertFitData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.o("Data-Sync", "Fitness record(sportType=20), save fail, startTime=" + g(oneTimeSport.getStartTimestamp()) + " endTime=" + g(oneTimeSport.getTimestamp()));
            }
            return zA;
        }

        public final boolean n(SportRecordV2 sportRecordData, String ssoid, long workoutStartTime, int workoutType, String dataClient) {
            List<StrengthTrainingAction> listA = plk.a(sportRecordData, ssoid, workoutStartTime, workoutType, dataClient);
            List<StrengthTrainingAction> list = listA;
            if (list == null || list.isEmpty()) {
                return true;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1086);
            dataInsertOption.setDatas(new ArrayList(list));
            u8m u8mVar = new u8m();
            pz4.b.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            if (!u8mVar.a()) {
                f2b.g("Data-Sync", "saveStrengthTrainingActions fail, startTime=" + sportRecordData.getStartTime() + ", size=" + listA.size());
            }
            return u8mVar.a();
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean b(@NotNull SportRecordV2 sportRecordV2, @NotNull String str) {
        return INSTANCE.l(sportRecordV2, str);
    }
}

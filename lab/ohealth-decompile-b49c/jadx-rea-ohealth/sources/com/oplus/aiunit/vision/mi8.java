package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.device.protocol.bean.SportRecordData;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.wearable.health.gpshandler.GPSNativeLib;
import com.heytap.wearable.health.gpshandler.GpsAlgInputParams;
import com.heytap.wearable.health.gpshandler.GpsPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/mi8;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class mi8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/mi8$a;", "", "<init>", "()V", "Lcom/heytap/health/device/sportrecord/bean/SportRecordV2$GpsData;", "gpsData", "", "algSportType", "gpsVersionInfo", "trackNumber", "", "Lcom/heytap/wearable/health/gpshandler/GpsPoint;", "g", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2$GpsData;III)Ljava/util/List;", "", "Lcom/heytap/device/protocol/bean/SportRecordData$GpsData;", "f", "(Ljava/util/List;I)Ljava/util/List;", "gpsPoint", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/wearable/health/gpshandler/GpsPoint;)V", "inputData", "", "isEnd", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Z)Ljava/util/List;", "sportType", "d", "(III)V", "", "gpsPoints", "pointSize", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Lcom/heytap/wearable/health/gpshandler/GpsPoint;IZ)[Lcom/heytap/wearable/health/gpshandler/GpsPoint;", "b", "(Lcom/heytap/device/protocol/bean/SportRecordData$GpsData;)Lcom/heytap/wearable/health/gpshandler/GpsPoint;", "index", "c", "(Lcom/heytap/health/device/sportrecord/bean/SportRecordV2$GpsData;I)Lcom/heytap/wearable/health/gpshandler/GpsPoint;", "", "TAG", "Ljava/lang/String;", "GPS_SEGMENT_MAX_SIZE", "I", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGpsHandlerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GpsHandlerHelper.kt\ncom/heytap/device/data/storage/GpsHandlerHelper$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,163:1\n37#2:164\n36#2,3:165\n37#2:168\n36#2,3:169\n*S KotlinDebug\n*F\n+ 1 GpsHandlerHelper.kt\ncom/heytap/device/data/storage/GpsHandlerHelper$Companion\n*L\n97#1:164\n97#1:165,3\n120#1:168\n120#1:169,3\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.mi8$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void e(Companion companion, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 2) != 0) {
                i2 = 0;
            }
            if ((i4 & 4) != 0) {
                i3 = 0;
            }
            companion.d(i, i2, i3);
        }

        public final GpsPoint[] a(GpsPoint[] gpsPoints, int pointSize, boolean isEnd) {
            try {
                GPSNativeLib.Companion companion = GPSNativeLib.INSTANCE;
                companion.processGoldRead(new String[0], 0);
                GpsPoint[] gpsPointArrProcessGps = companion.processGps(gpsPoints, pointSize, isEnd);
                if (gpsPointArrProcessGps == null) {
                    gpsPointArrProcessGps = new GpsPoint[0];
                }
                companion.processDeinit();
                return gpsPointArrProcessGps;
            } catch (Throwable th) {
                GPSNativeLib.INSTANCE.processDeinit();
                throw th;
            }
        }

        public final GpsPoint b(SportRecordData.GpsData gpsData) {
            GpsPoint gpsPoint = new GpsPoint();
            gpsPoint.setLatitude(gpsData.latitude);
            gpsPoint.setLongitude(gpsData.longitude);
            gpsPoint.setSpeed(gpsData.speed);
            gpsPoint.setTimestamp((int) gpsData.timeStamp);
            gpsPoint.setState(gpsData.state);
            gpsPoint.setCog(gpsData.cog);
            return gpsPoint;
        }

        public final GpsPoint c(SportRecordV2.GpsData gpsData, int index) {
            GpsPoint gpsPoint = new GpsPoint();
            double[] latitude = gpsData.getLatitude();
            double d = AudioStats.AUDIO_AMPLITUDE_NONE;
            gpsPoint.setLatitude(latitude != null ? latitude[index] : 0.0d);
            double[] longitude = gpsData.getLongitude();
            if (longitude != null) {
                d = longitude[index];
            }
            gpsPoint.setLongitude(d);
            long[] timestamp = gpsData.getTimestamp();
            gpsPoint.setTimestamp(timestamp != null ? (int) timestamp[index] : 0);
            gpsPoint.setSpeed(gpsData.getSpeed() != null ? r0[index] : 0.0f);
            int[] state = gpsData.getState();
            gpsPoint.setState(state != null ? state[index] : 0);
            gpsPoint.setCog(gpsData.getCog() != null ? r0[index] : 0.0f);
            int[] posHeadingFixStatus = gpsData.getPosHeadingFixStatus();
            gpsPoint.setPosHeadingFixState(posHeadingFixStatus != null ? posHeadingFixStatus[index] : 1);
            return gpsPoint;
        }

        public final void d(int sportType, int gpsVersionInfo, int trackNumber) {
            if (ml0.n()) {
                GPSNativeLib.INSTANCE.processLogInit(1);
            }
            GpsAlgInputParams gpsAlgInputParams = new GpsAlgInputParams();
            gpsAlgInputParams.setVersionInfo(gpsVersionInfo);
            gpsAlgInputParams.setSportType(sportType);
            gpsAlgInputParams.setFilterFlag(0);
            gpsAlgInputParams.setPgRunwayId(trackNumber);
            gpsAlgInputParams.setPlatformType(1);
            gpsAlgInputParams.setHfGpsFileList((String[]) CollectionsKt.emptyList().toArray(new String[0]));
            GPSNativeLib.INSTANCE.processInit(gpsAlgInputParams);
        }

        @JvmStatic
        @NotNull
        public final List<GpsPoint> f(@NotNull List<? extends SportRecordData.GpsData> gpsData, int algSportType) {
            Intrinsics.checkNotNullParameter(gpsData, "gpsData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            e(this, algSportType, 0, 0, 6, null);
            int size = gpsData.size();
            int i = 0;
            while (i < size) {
                GpsPoint gpsPointB = b(gpsData.get(i));
                i(gpsPointB);
                arrayList2.add(gpsPointB);
                boolean z = i == gpsData.size() - 1;
                if (arrayList2.size() == 36000 || z) {
                    arrayList.addAll(h(arrayList2, z));
                    arrayList2.clear();
                }
                i++;
            }
            return arrayList;
        }

        @JvmStatic
        @NotNull
        public final List<GpsPoint> g(@NotNull SportRecordV2.GpsData gpsData, int algSportType, int gpsVersionInfo, int trackNumber) {
            Intrinsics.checkNotNullParameter(gpsData, "gpsData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            d(algSportType, gpsVersionInfo, trackNumber);
            long[] timestamp = gpsData.getTimestamp();
            int length = timestamp != null ? timestamp.length : 0;
            int i = 0;
            while (i < length) {
                GpsPoint gpsPointC = c(gpsData, i);
                i(gpsPointC);
                arrayList2.add(gpsPointC);
                boolean z = i == length + (-1);
                if (arrayList2.size() == 36000 || z) {
                    arrayList.addAll(h(arrayList2, z));
                    arrayList2.clear();
                }
                i++;
            }
            return arrayList;
        }

        public final List<GpsPoint> h(List<GpsPoint> inputData, boolean isEnd) {
            try {
                GpsPoint[] gpsPointArr = (GpsPoint[]) inputData.toArray(new GpsPoint[0]);
                f2b.o("Data-Sync", "GpsHandler input size=" + gpsPointArr.length);
                GpsPoint[] gpsPointArrA = a(gpsPointArr, gpsPointArr.length, isEnd);
                f2b.o("Data-Sync", "GpsHandler output size=" + gpsPointArrA.length);
                return ArraysKt.toList(gpsPointArrA);
            } catch (Exception e) {
                f2b.o("Data-Sync", "GpsHandler call error:" + e.getMessage());
                return inputData;
            }
        }

        public final void i(GpsPoint gpsPoint) {
            if (gpsPoint.getSpeed() != 0.0f) {
                gpsPoint.setSpeed(1000.0f / gpsPoint.getSpeed());
            }
            if (gpsPoint.getCog() == 0.0f) {
                return;
            }
            gpsPoint.setCog(gpsPoint.getCog() / 100.0f);
        }

        public Companion() {
        }
    }
}

package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/jia;", "", "<init>", "()V", "", "jpeg", "Lcom/oplus/aiunit/vision/fia;", "c", "([B)Lcom/oplus/aiunit/vision/fia;", "Lcom/oplus/aiunit/vision/jia$a;", "d", "([B)Lcom/oplus/aiunit/vision/jia$a;", "data", "", "sof", "", "Lcom/oplus/aiunit/vision/jia$b;", "e", "([BI)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Ljava/lang/Integer;", "samples", "", "b", "(Ljava/util/List;)Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJpegSofParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JpegSofParser.kt\ncom/heytap/facekit/platform/JpegSofParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: classes8.dex */
public final class jia {

    @NotNull
    public static final jia a = new jia();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/jia$a;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jia$a, reason: from toString */
    public static final /* data */ class FrameSize {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int height;

        public FrameSize(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: b, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameSize)) {
                return false;
            }
            FrameSize frameSize = (FrameSize) other;
            return this.width == frameSize.width && this.height == frameSize.height;
        }

        public int hashCode() {
            return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
        }

        @NotNull
        public String toString() {
            return "FrameSize(width=" + this.width + ", height=" + this.height + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/jia$b;", "", "", CmcdData.STREAMING_FORMAT_HLS, "v", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jia$b, reason: from toString */
    public static final /* data */ class Sample {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int v;

        public Sample(int i, int i2) {
            this.h = i;
            this.v = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getH() {
            return this.h;
        }

        /* renamed from: b, reason: from getter */
        public final int getV() {
            return this.v;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sample)) {
                return false;
            }
            Sample sample = (Sample) other;
            return this.h == sample.h && this.v == sample.v;
        }

        public int hashCode() {
            return (Integer.hashCode(this.h) * 31) + Integer.hashCode(this.v);
        }

        @NotNull
        public String toString() {
            return "Sample(h=" + this.h + ", v=" + this.v + ")";
        }
    }

    public final Integer a(byte[] data) {
        int length = data.length;
        int i = 0;
        while (i < length - 1) {
            if ((data[i] & 255) != 255) {
                i++;
            } else {
                int i2 = i + 1;
                int i3 = data[i2] & 255;
                if (i3 != 216) {
                    if (i3 != 217) {
                        if (i3 != 255) {
                            if (i3 != 1 && (208 > i3 || i3 >= 216)) {
                                int i4 = i + 3;
                                if (i4 < length) {
                                    int i5 = (data[i4] & 255) | ((data[i + 2] & 255) << 8);
                                    switch (i3) {
                                        case 192:
                                        case 193:
                                        case 194:
                                        case CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE:
                                            if (i + 9 >= length) {
                                                return null;
                                            }
                                            return Integer.valueOf(i);
                                        default:
                                            if (i5 >= 2) {
                                                i += i5 + 2;
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                        } else {
                            i = i2;
                        }
                    }
                    return null;
                }
                i += 2;
            }
        }
        return null;
    }

    public final String b(List<Sample> samples) {
        if (samples.size() < 3) {
            return "unknown";
        }
        Sample sample = samples.get(0);
        Sample sample2 = samples.get(1);
        Sample sample3 = samples.get(2);
        return (sample.getH() == 1 && sample.getV() == 1 && sample2.getH() == 1 && sample2.getV() == 1 && sample3.getH() == 1 && sample3.getV() == 1) ? "YUV444" : (sample.getH() == 2 && sample.getV() == 2 && sample2.getH() == 1 && sample2.getV() == 1 && sample3.getH() == 1 && sample3.getV() == 1) ? "YUV420" : (sample.getH() == 2 && sample.getV() == 1 && sample2.getH() == 1 && sample2.getV() == 1 && sample3.getH() == 1 && sample3.getV() == 1) ? "YUV422" : "unsupported";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JpegSamplingInfo c(@NotNull byte[] jpeg) {
        boolean z;
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        Integer numA = a(jpeg);
        List<Sample> listE = numA != null ? a.e(jpeg, numA.intValue()) : null;
        String strB = listE == null ? "unknown" : b(listE);
        boolean zAreEqual = Intrinsics.areEqual(strB, "YUV422");
        if (numA != null) {
            z = (jpeg[numA.intValue() + 1] & 255) == 194;
        }
        return new JpegSamplingInfo(strB, zAreEqual, z);
    }

    @Nullable
    public final FrameSize d(@NotNull byte[] jpeg) {
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        Integer numA = a(jpeg);
        if (numA != null) {
            int iIntValue = numA.intValue();
            int i = ((jpeg[iIntValue + 5] & 255) << 8) | (jpeg[iIntValue + 6] & 255);
            int i2 = (jpeg[iIntValue + 8] & 255) | ((jpeg[iIntValue + 7] & 255) << 8);
            if (i2 > 0 && i > 0) {
                return new FrameSize(i2, i);
            }
        }
        return null;
    }

    public final List<Sample> e(byte[] data, int sof) {
        int i = data[sof + 9] & 255;
        int i2 = sof + 10;
        ArrayList arrayList = new ArrayList(i);
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (i3 * 3) + i2;
            if (i4 + 2 >= data.length) {
                return null;
            }
            byte b = data[i4 + 1];
            arrayList.add(new Sample(((b & 255) >> 4) & 15, b & 15));
        }
        if (arrayList.size() >= 3) {
            return arrayList;
        }
        return null;
    }
}

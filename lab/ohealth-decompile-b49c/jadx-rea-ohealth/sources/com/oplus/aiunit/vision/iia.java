package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\fR\u001c\u0010\u0011\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/iia;", "", "<init>", "()V", "Ljava/io/InputStream;", "inputStream", "", "onlyXmp", "onlyMpf", "", "Lcom/oplus/aiunit/vision/gia;", "b", "(Ljava/io/InputStream;ZZ)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class iia {

    @NotNull
    public static final iia a = new iia();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Logger logger = Logger.getLogger("JpegSectionParser");

    public static /* synthetic */ List c(iia iiaVar, InputStream inputStream, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return iiaVar.b(inputStream, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a0, code lost:
    
        com.oplus.aiunit.vision.iia.logger.warning("JpegSectionParser, [parse] marker section length error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a7, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Section> a(InputStream inputStream, boolean onlyXmp, boolean onlyMpf) throws IOException {
        int i;
        if (inputStream.read() != 255) {
            logger.warning("JpegSectionParser, [parse] not valid jpeg file");
            return null;
        }
        if (inputStream.read() != 216) {
            logger.warning("JpegSectionParser, [parse] not valid jpeg file, no SOI");
            return null;
        }
        if (inputStream.available() > 104857600) {
            logger.warning("JpegSectionParser, [parse] live photo too large, can not parse");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = 2;
        while (true) {
            int i2 = inputStream.read();
            if (i2 == -1) {
                logger.warning("JpegSectionParser, [parse] no byte for the file");
                return arrayList;
            }
            if (i2 != 255) {
                logger.warning("JpegSectionParser, [parse] no marker");
                return null;
            }
            int i3 = length + 1;
            while (true) {
                i = inputStream.read();
                int i4 = i3 + 1;
                if (i != 255) {
                    break;
                }
                logger.info("JpegSectionParser, [parse] continue to read next byte for marker");
                i3 = i4;
            }
            if (i == 218 && !onlyMpf && !onlyXmp) {
                Section section = new Section();
                section.f(i);
                section.g(i3 - 1);
                section.d(new byte[inputStream.available()]);
                inputStream.read(section.a(), 0, section.a().length);
                section.e(-1);
                arrayList.add(section);
                return arrayList;
            }
            int i5 = inputStream.read();
            int i6 = inputStream.read();
            int i7 = i3 + 3;
            if (i5 == -1 || i6 == -1) {
                break;
            }
            int i8 = (i5 << 8) | i6;
            if (i8 > inputStream.available()) {
                logger.warning("JpegSectionParser, [parse] marker section error, length larger than stream length " + i8 + Consistents.SPLIT_DOS + inputStream.available());
                return null;
            }
            if (i == 225) {
                Section section2 = new Section();
                section2.f(i);
                section2.e(i8);
                section2.g(i3 - 1);
                section2.d(new byte[RangesKt.coerceAtLeast(i8 - 2, 0)]);
                inputStream.read(section2.a(), 0, section2.a().length);
                length = section2.a().length + i7;
                if (onlyMpf) {
                    continue;
                } else if (!onlyXmp) {
                    arrayList.add(section2);
                } else if (kia.a.f(section2.a())) {
                    arrayList.add(section2);
                    return arrayList;
                }
            } else if (i != 226) {
                Section section3 = new Section();
                section3.f(i);
                section3.e(i8);
                section3.g(i3 - 1);
                section3.d(new byte[RangesKt.coerceAtLeast(i8 - 2, 0)]);
                inputStream.read(section3.a(), 0, section3.a().length);
                length = section3.a().length + i7;
                if (!onlyXmp && !onlyMpf) {
                    arrayList.add(section3);
                }
            } else {
                Section section4 = new Section();
                section4.f(i);
                section4.e(i8);
                section4.g(i3 - 1);
                section4.d(new byte[RangesKt.coerceAtLeast(i8 - 2, 0)]);
                inputStream.read(section4.a(), 0, section4.a().length);
                length = section4.a().length + i7;
                if (onlyXmp) {
                    continue;
                } else if (!onlyMpf) {
                    arrayList.add(section4);
                } else if (eia.a.a(section4.a())) {
                    arrayList.add(section4);
                    return arrayList;
                }
            }
        }
    }

    @Nullable
    public final List<Section> b(@NotNull InputStream inputStream, boolean onlyXmp, boolean onlyMpf) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return a(inputStream, onlyXmp, onlyMpf);
    }
}

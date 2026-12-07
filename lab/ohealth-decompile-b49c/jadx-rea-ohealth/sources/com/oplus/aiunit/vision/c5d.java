package com.oplus.aiunit.vision;

import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.PrimaryXmpInfo;
import com.oplus.aiunit.vision.hjc;
import com.oplus.gallery.olive_decoder.reader.JpegOLiveReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u001c\u0010*\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/c5d;", "Lcom/oplus/aiunit/vision/b5d;", "Lcom/oplus/aiunit/vision/c85;", "decodeSource", "<init>", "(Lcom/oplus/aiunit/vision/c85;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "Lcom/oplus/aiunit/vision/d5d;", "c", "()Lcom/oplus/aiunit/vision/d5d;", "Ljava/io/InputStream;", "b", "()Ljava/io/InputStream;", "", "g", "()J", "", "d", "()V", "f", "Lcom/oplus/aiunit/vision/hjc;", "mpfInfo", "Lcom/oplus/aiunit/vision/sxe;", "primaryXmpInfo", "e", "(Lcom/oplus/aiunit/vision/hjc;Lcom/oplus/aiunit/vision/sxe;)V", "originalSize", CmcdData.STREAMING_FORMAT_HLS, "(J)J", "Lcom/oplus/aiunit/vision/c85;", "Lcom/oplus/aiunit/vision/e5d;", "Lcom/oplus/aiunit/vision/e5d;", "oliveReader", "Lcom/oplus/aiunit/vision/sxe;", "Lcom/oplus/aiunit/vision/hjc;", "Lcom/oplus/aiunit/vision/d5d;", "oLivePhoto", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class c5d implements b5d {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final c85 decodeSource;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final e5d oliveReader;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public PrimaryXmpInfo primaryXmpInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public hjc mpfInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public OLivePhoto oLivePhoto;

    /* renamed from: h, reason: from kotlin metadata */
    public final Logger logger;

    public c5d(@NotNull c85 decodeSource) {
        Intrinsics.checkNotNullParameter(decodeSource, "decodeSource");
        this.decodeSource = decodeSource;
        this.oliveReader = new JpegOLiveReader(decodeSource);
        this.logger = Logger.getLogger("OLIVE.OLiveDecodeImpl");
    }

    @Override // com.oplus.aiunit.vision.b5d
    public boolean a() {
        return this.oliveReader.a();
    }

    @Override // com.oplus.aiunit.vision.b5d
    @Nullable
    public InputStream b() throws IOException {
        MicroVideo microVideo;
        InputStream inputStream = this.decodeSource.getInputStream();
        if (inputStream == null) {
            return null;
        }
        OLivePhoto oLivePhoto = this.oLivePhoto;
        MicroVideo microVideo2 = oLivePhoto == null ? null : oLivePhoto.getMicroVideo();
        if (microVideo2 == null) {
            return null;
        }
        long jSkip = inputStream.skip(microVideo2.getOffset());
        if (jSkip == microVideo2.getOffset()) {
            return inputStream;
        }
        this.logger.warning("OLIVE.OLiveDecodeImpl, [getVideoStream] failed with offset:" + microVideo2.getOffset() + ", but:" + jSkip + ", will return default stream.");
        rt9.a(inputStream);
        InputStream inputStream2 = this.decodeSource.getInputStream();
        if (inputStream2 == null) {
            return null;
        }
        try {
            OLivePhoto oLivePhoto2 = this.oLivePhoto;
            InputStream inputStreamC = (oLivePhoto2 == null || (microVideo = oLivePhoto2.getMicroVideo()) == null) ? null : microVideo.c(inputStream2);
            CloseableKt.closeFinally(inputStream2, null);
            return inputStreamC;
        } finally {
        }
    }

    @Override // com.oplus.aiunit.vision.b5d
    @Nullable
    public OLivePhoto c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        OLivePhoto oLivePhoto = this.oLivePhoto;
        if (oLivePhoto != null) {
            return oLivePhoto;
        }
        if (!a()) {
            return null;
        }
        if (this.primaryXmpInfo == null) {
            this.primaryXmpInfo = this.oliveReader.b();
        }
        PrimaryXmpInfo primaryXmpInfo = this.primaryXmpInfo;
        if (primaryXmpInfo == null) {
            this.logger.info("OLIVE.OLiveDecodeImpl, [decode] this live photo has no xmp info.");
            return null;
        }
        if (primaryXmpInfo.n()) {
            d();
        } else if (primaryXmpInfo.o()) {
            f();
        }
        this.logger.info(Intrinsics.stringPlus("OLIVE.OLiveDecodeImpl, [decode] costTime:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return this.oLivePhoto;
    }

    public final void d() {
        List<Image> listA;
        OLivePhoto oLivePhoto = new OLivePhoto(0, null, null, null, null, null, null, 0L, 0L, 511, null);
        oLivePhoto.d(new ArrayList());
        PrimaryXmpInfo primaryXmpInfo = this.primaryXmpInfo;
        oLivePhoto.c(primaryXmpInfo == null ? 0L : primaryXmpInfo.getMotionPhotoPresentationTimestampUs());
        Image image = new Image(null, null, 0L, 0L, 15, null);
        MicroVideo microVideo = new MicroVideo(null, 0L, 0L, 0L, null, null, 63, null);
        image.d(MimeTypes.IMAGE_JPEG);
        image.e(0L);
        image.g(g());
        image.f("Primary");
        OLivePhoto oLivePhoto2 = this.oLivePhoto;
        if (oLivePhoto2 != null && (listA = oLivePhoto2.a()) != null) {
            listA.add(image);
        }
        microVideo.e(MimeTypes.VIDEO_MP4);
        long jG = g();
        PrimaryXmpInfo primaryXmpInfo2 = this.primaryXmpInfo;
        microVideo.f(jG - (primaryXmpInfo2 == null ? 0L : primaryXmpInfo2.getMotionPhotoVideoOffset()));
        PrimaryXmpInfo primaryXmpInfo3 = this.primaryXmpInfo;
        microVideo.d(primaryXmpInfo3 != null ? primaryXmpInfo3.getMotionPhotoVideoOffset() : 0L);
        oLivePhoto.e(microVideo);
        this.oLivePhoto = oLivePhoto;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(hjc mpfInfo, PrimaryXmpInfo primaryXmpInfo) {
        hjc.MPFValue mpfValue;
        List<hjc.b> listA;
        hjc.MPFValue mpfValue2;
        List<hjc.b> listA2;
        hjc.MPFValue mpfValue3;
        List<hjc.b> listA3;
        hjc.MPFValue mpfValue4;
        List<hjc.b> listA4;
        List<PrimaryXmpInfo.b> listA5;
        hjc.MPFValue mpfValue5;
        List<hjc.b> listA6;
        int iF = ((JpegOLiveReader) this.oliveReader).f();
        OLivePhoto oLivePhoto = new OLivePhoto(0, null, null, null, null, null, null, 0L, 0L, 511, null);
        oLivePhoto.g(primaryXmpInfo == null ? 1 : primaryXmpInfo.getOLivePhotoVersion());
        oLivePhoto.i(primaryXmpInfo == null ? null : primaryXmpInfo.getMotionEnable());
        oLivePhoto.j(primaryXmpInfo == null ? null : primaryXmpInfo.getMotionSoundEnable());
        oLivePhoto.f(primaryXmpInfo == null ? null : primaryXmpInfo.getMotionPhotoOwner());
        oLivePhoto.h(primaryXmpInfo == null ? null : primaryXmpInfo.getMotionEditorFlag());
        oLivePhoto.d(new ArrayList());
        oLivePhoto.c(primaryXmpInfo == null ? 0L : primaryXmpInfo.getMotionPhotoPresentationTimestampUs());
        oLivePhoto.k(primaryXmpInfo == null ? -1L : primaryXmpInfo.getMotionPhotoPrimaryPresentationTimestampUs());
        MicroVideo microVideo = new MicroVideo(null, 0L, 0L, 0L, null, null, 63, null);
        if (primaryXmpInfo != null && (listA5 = primaryXmpInfo.a()) != null) {
            int i = 0;
            for (Object obj : listA5) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PrimaryXmpInfo.b bVar = (PrimaryXmpInfo.b) obj;
                if (Intrinsics.areEqual(bVar.getSemantic(), "MotionPhoto")) {
                    microVideo.e(bVar.getMimeType());
                    microVideo.d(bVar.getOrg.simpleframework.xml.strategy.Name.LENGTH java.lang.String());
                    microVideo.i(primaryXmpInfo.getMotionPhotoVideoStart());
                    microVideo.h(primaryXmpInfo.getMotionPhotoVideoEnd());
                    microVideo.g(primaryXmpInfo.getOLiveVideoLength() == 0 ? microVideo.getLength() : primaryXmpInfo.getOLiveVideoLength());
                } else {
                    Image image = new Image(null, null, 0L, 0L, 15, null);
                    hjc.b bVar2 = (mpfInfo == null || (mpfValue5 = mpfInfo.getMpfValue()) == null || (listA6 = mpfValue5.a()) == null) ? null : listA6.get(i);
                    image.d(bVar.getMimeType());
                    image.g(bVar2 == null ? 0 : bVar2.getImageSize());
                    image.f(bVar.getSemantic());
                    if (!Intrinsics.areEqual(image.getSemantic(), "Primary")) {
                        image.e((bVar2 == null ? 0 : bVar2.getImageDataOffset()) + iF);
                    }
                    List<Image> listA7 = oLivePhoto.a();
                    if (listA7 != null) {
                        listA7.add(image);
                    }
                }
                i = i2;
            }
        }
        List<Image> listA8 = oLivePhoto.a();
        if (listA8 != null) {
            if (listA8.size() == 0) {
                this.logger.warning("olive have no image");
                return;
            }
            if (listA8.size() != 1) {
                if ((mpfInfo == null || (mpfValue = mpfInfo.getMpfValue()) == null || (listA = mpfValue.a()) == null || listA.size() != 1) ? false : true) {
                    listA8.get(0).g(h(listA8.get(0).getSize()));
                } else if (((mpfInfo == null || (mpfValue2 = mpfInfo.getMpfValue()) == null || (listA2 = mpfValue2.a()) == null) ? 0 : listA2.size()) > 1 && listA8.size() > 1) {
                    listA8.get(0).g(listA8.get(1).getOffset());
                }
                Image image2 = listA8.get(listA8.size() - 1);
                microVideo.f(image2.getOffset() + image2.getSize());
                if (primaryXmpInfo != null && primaryXmpInfo.getOLivePhotoVersion() >= 2) {
                    if ((mpfInfo == null || (mpfValue3 = mpfInfo.getMpfValue()) == null || (listA3 = mpfValue3.a()) == null || listA3.size() != 1) ? false : true) {
                        microVideo.f(g() - microVideo.getLength());
                        this.logger.info("video.offset:calculate by fileLength minus video size");
                    }
                }
                this.logger.info("video.offset:" + b3d.b(microVideo.getOffset()) + ",size:" + listA8.size() + ",videoLength:" + microVideo.getLength());
                oLivePhoto.e(microVideo);
            } else {
                if (((mpfInfo == null || (mpfValue4 = mpfInfo.getMpfValue()) == null || (listA4 = mpfValue4.a()) == null) ? 0 : listA4.size()) == 0) {
                    microVideo.f(g() - microVideo.getLength());
                }
                oLivePhoto.e(microVideo);
            }
        }
        this.oLivePhoto = oLivePhoto;
    }

    public final void f() {
        PrimaryXmpInfo primaryXmpInfo = this.primaryXmpInfo;
        List<PrimaryXmpInfo.b> listA = primaryXmpInfo == null ? null : primaryXmpInfo.a();
        if (listA == null || listA.isEmpty()) {
            this.logger.info("OLIVE.OLiveDecodeImpl, [decodeV2Spec] xmp containerItems is null or empty.It's not valid, livePhoto v2 at least have primary image and video in XMP.");
            return;
        }
        if (this.mpfInfo == null) {
            this.mpfInfo = this.oliveReader.c();
        }
        e(this.mpfInfo, this.primaryXmpInfo);
    }

    public final long g() {
        return this.decodeSource.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long h(long originalSize) {
        List<Section> listH;
        e5d e5dVar = this.oliveReader;
        Section section = null;
        JpegOLiveReader jpegOLiveReader = e5dVar instanceof JpegOLiveReader ? (JpegOLiveReader) e5dVar : null;
        if (jpegOLiveReader != null && (listH = jpegOLiveReader.h()) != null) {
            Iterator<T> it = listH.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((Section) next).getMarker() == 218) {
                    section = next;
                    break;
                }
            }
            section = section;
        }
        return section == null ? originalSize : hia.a(section, originalSize);
    }
}

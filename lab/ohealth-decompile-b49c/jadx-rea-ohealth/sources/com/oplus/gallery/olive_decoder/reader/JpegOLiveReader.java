package com.oplus.gallery.olive_decoder.reader;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.PrimaryXmpInfo;
import com.oplus.aiunit.vision.Section;
import com.oplus.aiunit.vision.c85;
import com.oplus.aiunit.vision.e5d;
import com.oplus.aiunit.vision.eia;
import com.oplus.aiunit.vision.hjc;
import com.oplus.aiunit.vision.iia;
import com.oplus.aiunit.vision.j0q;
import com.oplus.aiunit.vision.kia;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR#\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012¨\u0006 "}, d2 = {"Lcom/oplus/gallery/olive_decoder/reader/JpegOLiveReader;", "Lcom/oplus/aiunit/vision/e5d;", "Lcom/oplus/aiunit/vision/c85;", "readerSource", "<init>", "(Lcom/oplus/aiunit/vision/c85;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "Lcom/oplus/aiunit/vision/sxe;", "b", "()Lcom/oplus/aiunit/vision/sxe;", "Lcom/oplus/aiunit/vision/hjc;", "c", "()Lcom/oplus/aiunit/vision/hjc;", "", "Lcom/oplus/aiunit/vision/gia;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "", "f", "()I", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/j0q;", "g", "()Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/c85;", "Lkotlin/Pair;", "primaryPaiXmpInfo", "Lkotlin/Lazy;", "e", "jpegSections", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class JpegOLiveReader implements e5d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final c85 readerSource;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Pair<? extends j0q, PrimaryXmpInfo> primaryPaiXmpInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy jpegSections;

    public JpegOLiveReader(@NotNull c85 readerSource) {
        Intrinsics.checkNotNullParameter(readerSource, "readerSource");
        this.readerSource = readerSource;
        this.jpegSections = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<List<Section>>() { // from class: com.oplus.gallery.olive_decoder.reader.JpegOLiveReader$jpegSections$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final List<Section> invoke() {
                InputStream inputStream = this.this$0.readerSource.getInputStream();
                if (inputStream == null) {
                    return null;
                }
                try {
                    List<Section> listC = iia.c(iia.a, inputStream, false, false, 6, null);
                    CloseableKt.closeFinally(inputStream, null);
                    return listC;
                } finally {
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.e5d
    public boolean a() {
        PrimaryXmpInfo second;
        InputStream inputStream = this.readerSource.getInputStream();
        Section section = null;
        if (inputStream != null) {
            try {
                List<Section> listB = iia.a.b(inputStream, true, false);
                Section section2 = listB == null ? null : (Section) CollectionsKt.getOrNull(listB, 0);
                CloseableKt.closeFinally(inputStream, null);
                section = section2;
            } finally {
            }
        }
        if (section == null) {
            return false;
        }
        Pair<j0q, PrimaryXmpInfo> pairG = kia.a.g(section);
        this.primaryPaiXmpInfo = pairG;
        return (pairG == null || (second = pairG.getSecond()) == null || !second.m()) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.e5d
    @Nullable
    public PrimaryXmpInfo b() {
        Pair<j0q, PrimaryXmpInfo> pairG = g();
        if (pairG == null) {
            return null;
        }
        return pairG.getSecond();
    }

    @Override // com.oplus.aiunit.vision.e5d
    @Nullable
    public hjc c() {
        List<Section> listE = e();
        if (listE == null) {
            return null;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            hjc hjcVarC = eia.a.c(((Section) it.next()).a());
            if (hjcVarC != null) {
                return hjcVarC;
            }
        }
        return null;
    }

    public final List<Section> e() {
        return (List) this.jpegSections.getValue();
    }

    public final int f() {
        List<Section> listE = e();
        int i = 0;
        if (listE == null) {
            return 0;
        }
        for (Section section : listE) {
            if (section.getMarker() == 226 && eia.a.a(section.a())) {
                i = section.getAndroidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET java.lang.String() + 8;
            }
        }
        return i;
    }

    public final Pair<j0q, PrimaryXmpInfo> g() {
        Pair pair = this.primaryPaiXmpInfo;
        if (pair != null) {
            return pair;
        }
        List<Section> listE = e();
        if (listE == null) {
            return null;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            Pair<j0q, PrimaryXmpInfo> pairG = kia.a.g((Section) it.next());
            if (pairG != null) {
                return pairG;
            }
        }
        return null;
    }

    @Nullable
    public final List<Section> h() {
        return e();
    }
}

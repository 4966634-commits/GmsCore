package com.heytap.facekit.converter.animation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.platform.JpegYuv422;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import com.oplus.aiunit.vision.JpegEnsureResult;
import com.oplus.aiunit.vision.alb;
import com.oplus.aiunit.vision.jia;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0003+\u001d\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u0004\u0018\u00010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00040!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0011J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0011R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010.R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010.R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010.R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0004068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00107¨\u00069"}, d2 = {"Lcom/heytap/facekit/converter/animation/d;", "", "<init>", "()V", "", "path", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", "", "fps", CmcdData.STREAM_TYPE_LIVE, "(I)V", "quality", "n", "tailFrameAbsPath", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "folders", "tailFrameAbsPaths", "d", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "", "f", "()[B", "e", "()Ljava/lang/String;", "paths", "b", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "g", "(Ljava/util/List;)Ljava/lang/String;", "Lkotlin/Pair;", "j", "()Lkotlin/Pair;", "listerMessage", "k", "rawJpeg", "Lcom/heytap/facekit/converter/animation/d$b;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;[B)Lcom/heytap/facekit/converter/animation/d$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "folder", "I", "jpegQuality", "[B", "payload", "totalFrameCount", "totalWidth", "totalHeight", "totalConvertedFrameCount", "", "Ljava/util/List;", "convertNotes", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVjaPack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VjaPack.kt\ncom/heytap/facekit/converter/animation/VjaPack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n766#2:356\n857#2,2:357\n*S KotlinDebug\n*F\n+ 1 VjaPack.kt\ncom/heytap/facekit/converter/animation/VjaPack\n*L\n295#1:356\n295#1:357,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final List<String> k = CollectionsKt.listOf((Object[]) new String[]{".jpg", ".jpeg"});

    /* renamed from: e, reason: from kotlin metadata */
    public int totalFrameCount;

    /* renamed from: f, reason: from kotlin metadata */
    public int totalWidth;

    /* renamed from: g, reason: from kotlin metadata */
    public int totalHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public int totalConvertedFrameCount;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String folder = "";

    /* renamed from: b, reason: from kotlin metadata */
    public int fps = 30;

    /* renamed from: c, reason: from kotlin metadata */
    public int jpegQuality = 85;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public byte[] payload = new byte[0];

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<String> convertNotes = new ArrayList();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/heytap/facekit/converter/animation/d$a;", "", "<init>", "()V", "", "path", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "", "ACCEPTED_EXTENSIONS", "Ljava/util/List;", "", "BVJA_MAGIC", "I", "BVJA_VERSION", "DEFAULT_FPS", "DEFAULT_JPEG_QUALITY", "HEADER_TAIL_PADDING", "MAX_NOTE_PREVIEW", "QUALITY_MAX", "QUALITY_MIN", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVjaPack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VjaPack.kt\ncom/heytap/facekit/converter/animation/VjaPack$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n1747#2,3:356\n*S KotlinDebug\n*F\n+ 1 VjaPack.kt\ncom/heytap/facekit/converter/animation/VjaPack$Companion\n*L\n352#1:356,3\n*E\n"})
    /* renamed from: com.heytap.facekit.converter.animation.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            List list = d.k;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.endsWith(path, (String) it.next(), true)) {
                    return true;
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/facekit/converter/animation/d$b;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/facekit/converter/animation/d$b$a;", "Lcom/heytap/facekit/converter/animation/d$b$b;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/facekit/converter/animation/d$b$a;", "Lcom/heytap/facekit/converter/animation/d$b;", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.heytap.facekit.converter.animation.d$b$a, reason: from toString */
        public static final /* data */ class Failure extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String errorMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.errorMessage = errorMessage;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.errorMessage, ((Failure) other).errorMessage);
            }

            public int hashCode() {
                return this.errorMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(errorMessage=" + this.errorMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/heytap/facekit/converter/animation/d$b$b;", "Lcom/heytap/facekit/converter/animation/d$b;", "", "jpeg", "", "frameNote", "<init>", "([BLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[B", "b", "()[B", "Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.heytap.facekit.converter.animation.d$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class Success extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final byte[] jpeg;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final String frameNote;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull byte[] jpeg, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(jpeg, "jpeg");
                this.jpeg = jpeg;
                this.frameNote = str;
            }

            @Nullable
            /* renamed from: a, reason: from getter */
            public final String getFrameNote() {
                return this.frameNote;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final byte[] getJpeg() {
                return this.jpeg;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.jpeg, success.jpeg) && Intrinsics.areEqual(this.frameNote, success.frameNote);
            }

            public int hashCode() {
                int iHashCode = Arrays.hashCode(this.jpeg) * 31;
                String str = this.frameNote;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "Success(jpeg=" + Arrays.toString(this.jpeg) + ", frameNote=" + this.frameNote + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/heytap/facekit/converter/animation/d$c;", "", "", TypedValues.CycleType.S_WAVE_OFFSET, "size", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.d$c, reason: from toString */
    public static final /* data */ class FrameIndex {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int offset;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int size;

        public FrameIndex(int i, int i2) {
            this.offset = i;
            this.size = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* renamed from: b, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameIndex)) {
                return false;
            }
            FrameIndex frameIndex = (FrameIndex) other;
            return this.offset == frameIndex.offset && this.size == frameIndex.size;
        }

        public int hashCode() {
            return (Integer.hashCode(this.offset) * 31) + Integer.hashCode(this.size);
        }

        @NotNull
        public String toString() {
            return "FrameIndex(offset=" + this.offset + ", size=" + this.size + ")";
        }
    }

    public final List<String> b(List<String> paths, String tailFrameAbsPath) {
        if (tailFrameAbsPath == null) {
            return paths;
        }
        if (INSTANCE.a(tailFrameAbsPath)) {
            return CollectionsKt.plus((Collection<? extends String>) paths, tailFrameAbsPath);
        }
        return null;
    }

    @Nullable
    public final String c(@Nullable String tailFrameAbsPath) {
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.totalWidth = 0;
        this.totalHeight = 0;
        this.totalConvertedFrameCount = 0;
        this.convertNotes.clear();
        Pair<List<String>, String> pairJ = j();
        List<String> listComponent1 = pairJ.component1();
        String strComponent2 = pairJ.component2();
        if (strComponent2 != null) {
            return strComponent2;
        }
        if (listComponent1 == null || listComponent1.isEmpty()) {
            return "目录内无 jpg 帧: " + this.folder;
        }
        List<String> listB = b(listComponent1, tailFrameAbsPath);
        if (listB != null) {
            return g(listB);
        }
        return "尾帧须为 jpg/jpeg: " + tailFrameAbsPath;
    }

    @Nullable
    public final String d(@NotNull List<String> folders, @NotNull List<String> tailFrameAbsPaths) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(tailFrameAbsPaths, "tailFrameAbsPaths");
        int i = 0;
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.totalWidth = 0;
        this.totalHeight = 0;
        this.totalConvertedFrameCount = 0;
        this.convertNotes.clear();
        if (folders.isEmpty()) {
            return "健康多段素材为空";
        }
        ArrayList arrayList = new ArrayList();
        for (String str : folders) {
            int i2 = i + 1;
            this.folder = str;
            Pair<List<String>, String> pairJ = j();
            List<String> listComponent1 = pairJ.component1();
            String strComponent2 = pairJ.component2();
            if (strComponent2 != null) {
                return strComponent2;
            }
            if (listComponent1 == null || listComponent1.isEmpty()) {
                return "目录内无 jpg 帧: " + str;
            }
            arrayList.addAll(listComponent1);
            if (i < tailFrameAbsPaths.size()) {
                String str2 = tailFrameAbsPaths.get(i);
                if (!INSTANCE.a(str2)) {
                    return "尾帧须为 jpg/jpeg: " + str2;
                }
                arrayList.add(str2);
            }
            i = i2;
        }
        return g(arrayList);
    }

    @NotNull
    public final String e() {
        if (this.convertNotes.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("已自动转换 ");
        sb.append(this.totalConvertedFrameCount);
        sb.append(" 帧为 YUV422 (Y2:1 Cb/Cr1:1):\n");
        for (String str : CollectionsKt.take(this.convertNotes, 5)) {
            sb.append("  ");
            sb.append(str);
            sb.append('\n');
        }
        if (this.convertNotes.size() > 5) {
            sb.append("  ... 共 ");
            sb.append(this.convertNotes.size());
            sb.append(" 条\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final byte[] getPayload() {
        return this.payload;
    }

    public final String g(List<String> paths) {
        ArrayList arrayList = new ArrayList(paths.size());
        ArrayList arrayList2 = new ArrayList(paths.size());
        int width = 0;
        int height = 0;
        int length = 0;
        for (String str : paths) {
            try {
                byte[] bArrH = PlatformFileIO_androidKt.h(str);
                if (bArrH.length == 0) {
                    return "JPEG 数据为空: " + str;
                }
                jia.FrameSize frameSizeD = jia.a.d(bArrH);
                if (frameSizeD == null) {
                    return "无法读取图片: " + str;
                }
                if (width == 0 && height == 0) {
                    width = frameSizeD.getWidth();
                    height = frameSizeD.getHeight();
                } else if (frameSizeD.getWidth() != width || frameSizeD.getHeight() != height) {
                    return "帧尺寸不一致: " + str;
                }
                b bVarH = h(str, bArrH);
                if (bVarH instanceof b.Failure) {
                    return ((b.Failure) bVarH).getErrorMessage();
                }
                if (!(bVarH instanceof b.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                b.Success success = (b.Success) bVarH;
                if (success.getFrameNote() != null) {
                    this.totalConvertedFrameCount++;
                    this.convertNotes.add(success.getFrameNote());
                }
                byte[] jpeg = success.getJpeg();
                if (jpeg.length == 0) {
                    return "JPEG 数据为空: " + str;
                }
                arrayList.add(new FrameIndex(length, jpeg.length));
                arrayList2.add(jpeg);
                length += jpeg.length;
            } catch (Throwable unused) {
                return "无法打开: " + str;
            }
        }
        int size = arrayList.size();
        alb albVar = new alb(null, 1, null);
        albVar.f(1095390786);
        albVar.h(1);
        albVar.h(width);
        albVar.h(height);
        albVar.f(size);
        albVar.h(this.fps);
        albVar.h(0);
        albVar.g(14);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FrameIndex frameIndex = (FrameIndex) it.next();
            albVar.f(frameIndex.getOffset());
            albVar.f(frameIndex.getSize());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            byte[] frameJpeg = (byte[]) it2.next();
            Intrinsics.checkNotNullExpressionValue(frameJpeg, "frameJpeg");
            albVar.d(frameJpeg);
        }
        this.payload = albVar.b();
        this.totalFrameCount = size;
        this.totalWidth = width;
        this.totalHeight = height;
        return null;
    }

    public final b h(String path, byte[] rawJpeg) {
        String str;
        try {
            JpegEnsureResult jpegEnsureResultB = JpegYuv422.a.b(rawJpeg, this.jpegQuality);
            if (jpegEnsureResultB.getConverted()) {
                str = i(path) + ": " + jpegEnsureResultB.getDetail();
            } else {
                str = null;
            }
            return new b.Success(jpegEnsureResultB.getJpeg(), str);
        } catch (IllegalArgumentException unused) {
            return new b.Failure("转 JPEG 失败: " + path);
        } catch (IllegalStateException unused2) {
            return new b.Failure("转 JPEG 失败: " + path);
        }
    }

    public final String i(String path) {
        return StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null);
    }

    public final Pair<List<String>, String> j() {
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(this.folder);
        if (listResultC.getErrorMessage() != null) {
            return TuplesKt.to(null, k(listResultC.getErrorMessage()));
        }
        List<String> listB = listResultC.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (INSTANCE.a((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return TuplesKt.to(arrayList, null);
        }
        return TuplesKt.to(CollectionsKt.emptyList(), "目录内无 jpg 帧: " + this.folder);
    }

    public final String k(String listerMessage) {
        if (StringsKt.startsWith$default(listerMessage, "目录不存在", false, 2, (Object) null)) {
            return "帧目录不存在: " + this.folder;
        }
        if (!StringsKt.startsWith$default(listerMessage, "目录中没有可用帧", false, 2, (Object) null)) {
            return listerMessage;
        }
        return "目录内无 jpg 帧: " + this.folder;
    }

    public final void l(int fps) {
        if (1 <= fps && fps < 31) {
            this.fps = fps;
            return;
        }
        throw new IllegalArgumentException("VjaPack fps 越界：实际=" + fps + ",合法=[1,30]");
    }

    public final void m(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.folder = path;
    }

    public final void n(int quality) {
        this.jpegQuality = RangesKt.coerceIn(quality, 50, 95);
    }
}

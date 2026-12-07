package com.oplus.gallery.olive_decoder.source;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.oplus.aiunit.vision.c85;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/olive_decoder/source/FilePathSourceImpl;", "Lcom/oplus/aiunit/vision/c85;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "Ljava/lang/String;", "Ljava/io/File;", "b", "Ljava/io/File;", "decodeFile", "c", "Lkotlin/Lazy;", Constant.FILE_SIZE, "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FilePathSourceImpl implements c85 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String filePath;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public File decodeFile;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy fileSize;

    public FilePathSourceImpl(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.decodeFile = new File(filePath);
        this.fileSize = LazyKt.lazy(new Function0<Long>() { // from class: com.oplus.gallery.olive_decoder.source.FilePathSourceImpl$fileSize$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                return Long.valueOf(!new File(this.this$0.filePath).exists() ? 0L : new File(this.this$0.filePath).length());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.c85
    public long a() {
        return c();
    }

    public final long c() {
        return ((Number) this.fileSize.getValue()).longValue();
    }

    @Override // com.oplus.aiunit.vision.c85
    @Nullable
    public InputStream getInputStream() {
        if (this.decodeFile.exists()) {
            return new FileInputStream(this.filePath);
        }
        return null;
    }
}

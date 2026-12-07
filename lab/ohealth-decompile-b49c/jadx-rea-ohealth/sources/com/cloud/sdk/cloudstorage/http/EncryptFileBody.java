package com.cloud.sdk.cloudstorage.http;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cloud.sdk.cloudstorage.internal.ICancelHandler;
import com.cloud.sdk.cloudstorage.internal.IProgressHandler;
import com.cloud.sdk.cloudstorage.utils.AESUtil;
import com.cloud.sdk.cloudstorage.utils.FileUtil;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.oplus.aiunit.vision.x22;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0001!BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006\""}, d2 = {"Lcom/cloud/sdk/cloudstorage/http/EncryptFileBody;", "Lokhttp3/RequestBody;", "Ljava/io/File;", "file", "", "aesKey", "Lcom/cloud/sdk/cloudstorage/http/ChecksumBody;", "checksumBody", "Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "progressHandler", "Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "cancelHandler", "", TypedValues.CycleType.S_WAVE_OFFSET, "uploadSize", "<init>", "(Ljava/io/File;Ljava/lang/String;Lcom/cloud/sdk/cloudstorage/http/ChecksumBody;Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;JJ)V", "contentLength", "()J", "Lokhttp3/MediaType;", "contentType", "()Lokhttp3/MediaType;", "Lcom/oplus/aiunit/vision/x22;", "sink", "", "writeTo", "(Lcom/oplus/aiunit/vision/x22;)V", "Ljava/io/File;", "Ljava/lang/String;", "Lcom/cloud/sdk/cloudstorage/http/ChecksumBody;", "Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "J", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class EncryptFileBody extends RequestBody {
    public static final int BLOCK_SIZE = 32768;

    @NotNull
    public static final String TAG = "EncryptFileBody";
    private final String aesKey;
    private final ICancelHandler cancelHandler;
    private final ChecksumBody checksumBody;
    private final File file;
    private final long offset;
    private final IProgressHandler progressHandler;
    private final long uploadSize;

    public /* synthetic */ EncryptFileBody(File file, String str, ChecksumBody checksumBody, IProgressHandler iProgressHandler, ICancelHandler iCancelHandler, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, (i & 4) != 0 ? null : checksumBody, (i & 8) != 0 ? null : iProgressHandler, (i & 16) != 0 ? null : iCancelHandler, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? file.length() : j2);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentLength, reason: from getter */
    public long getUploadSize() {
        return this.uploadSize;
    }

    @Override // okhttp3.RequestBody
    @Nullable
    /* renamed from: contentType */
    public MediaType getContentType() {
        return MediaType.INSTANCE.parse(FileSyncModel.streamMime);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull x22 sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        CRC32 crc32 = new CRC32();
        CheckedOutputStream checkedOutputStream = new CheckedOutputStream(sink.i0(), crc32);
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.file, "r");
        randomAccessFile.seek(this.offset);
        try {
            byte[] bArr = new byte[32768];
            long j = 0;
            do {
                ICancelHandler iCancelHandler = this.cancelHandler;
                if (iCancelHandler != null && iCancelHandler.isCancelled()) {
                    sink.close();
                    throw new ICancelHandler.CancellationException();
                }
                int i = randomAccessFile.read(bArr);
                if (i == -1) {
                    break;
                }
                try {
                    byte[] bArrEncrypt = AESUtil.INSTANCE.encrypt(this.aesKey, bArr, 0, i);
                    checkedOutputStream.write(bArrEncrypt, 0, bArrEncrypt.length);
                    j += i;
                    IProgressHandler iProgressHandler = this.progressHandler;
                    if (iProgressHandler != null) {
                        iProgressHandler.onProgress(this.offset + j, this.file.length());
                    }
                } catch (NumberFormatException unused) {
                    throw new ConfigException("NumberFormatException");
                }
            } while (j < this.uploadSize);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(randomAccessFile, null);
            ChecksumBody checksumBody = this.checksumBody;
            if (checksumBody != null) {
                checksumBody.setCheckSum(crc32.getValue());
            }
            OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.EncryptFileBody.writeTo.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    StringBuilder sb = new StringBuilder();
                    sb.append("offset=");
                    sb.append(EncryptFileBody.this.offset);
                    sb.append(" size=");
                    sb.append(EncryptFileBody.this.uploadSize);
                    sb.append(" checksum=");
                    ChecksumBody checksumBody2 = EncryptFileBody.this.checksumBody;
                    sb.append(checksumBody2 != null ? checksumBody2.getFileCrcValue() : null);
                    sb.append(' ');
                    FileUtil fileUtil = FileUtil.INSTANCE;
                    String absolutePath = EncryptFileBody.this.file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                    sb.append(fileUtil.mosaicEAPLogFileName(absolutePath));
                    return sb.toString();
                }
            });
        } finally {
        }
    }

    public EncryptFileBody(@NotNull File file, @NotNull String aesKey, @Nullable ChecksumBody checksumBody, @Nullable IProgressHandler iProgressHandler, @Nullable ICancelHandler iCancelHandler, long j, long j2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(aesKey, "aesKey");
        this.file = file;
        this.aesKey = aesKey;
        this.checksumBody = checksumBody;
        this.progressHandler = iProgressHandler;
        this.cancelHandler = iCancelHandler;
        this.offset = j;
        this.uploadSize = j2;
    }
}

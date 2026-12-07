package com.cloud.sdk.cloudstorage.internal;

import com.cloud.sdk.cloudstorage.internal.ICancelHandler;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.r58;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.ypi;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/cloud/sdk/cloudstorage/internal/CountingRequestBody;", "Lokhttp3/RequestBody;", "mBody", "Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "mProgress", "Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "mCancelHandler", "<init>", "(Lokhttp3/RequestBody;Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;)V", "", "contentLength", "()J", "Lokhttp3/MediaType;", "contentType", "()Lokhttp3/MediaType;", "Lcom/oplus/aiunit/vision/x22;", "sink", "", "writeTo", "(Lcom/oplus/aiunit/vision/x22;)V", "Lokhttp3/RequestBody;", "Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "CountingSink", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class CountingRequestBody extends RequestBody {
    private final RequestBody mBody;
    private final ICancelHandler mCancelHandler;
    private final IProgressHandler mProgress;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cloud/sdk/cloudstorage/internal/CountingRequestBody$CountingSink;", "Lcom/oplus/aiunit/vision/r58;", "Lcom/oplus/aiunit/vision/ypi;", "delegate", "<init>", "(Lcom/cloud/sdk/cloudstorage/internal/CountingRequestBody;Lcom/oplus/aiunit/vision/ypi;)V", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "mBytesWritten", "J", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public final class CountingSink extends r58 {
        private long mBytesWritten;
        final /* synthetic */ CountingRequestBody this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountingSink(@NotNull CountingRequestBody countingRequestBody, ypi delegate) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.this$0 = countingRequestBody;
        }

        @Override // com.oplus.aiunit.vision.r58, com.oplus.aiunit.vision.ypi
        public void write(@NotNull l22 source, final long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            ICancelHandler iCancelHandler = this.this$0.mCancelHandler;
            if (iCancelHandler != null && iCancelHandler.isCancelled()) {
                source.close();
                throw new ICancelHandler.CancellationException();
            }
            super.write(source, byteCount);
            this.mBytesWritten += byteCount;
            OcsLog.INSTANCE.i("CountingSink", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.internal.CountingRequestBody$CountingSink$write$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "mBytesWritten=" + this.this$0.mBytesWritten + ", contentLength=" + this.this$0.this$0.contentLength() + " byteCount=" + byteCount;
                }
            });
            IProgressHandler iProgressHandler = this.this$0.mProgress;
            if (iProgressHandler != null) {
                iProgressHandler.onProgress(this.mBytesWritten, this.this$0.contentLength());
            }
        }
    }

    public CountingRequestBody(@NotNull RequestBody mBody, @Nullable IProgressHandler iProgressHandler, @Nullable ICancelHandler iCancelHandler) {
        Intrinsics.checkNotNullParameter(mBody, "mBody");
        this.mBody = mBody;
        this.mProgress = iProgressHandler;
        this.mCancelHandler = iCancelHandler;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.mBody.contentLength();
    }

    @Override // okhttp3.RequestBody
    @Nullable
    /* renamed from: contentType */
    public MediaType getContentType() {
        return this.mBody.getContentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull x22 sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        x22 x22VarC = xed.c(new CountingSink(this, sink));
        this.mBody.writeTo(x22VarC);
        x22VarC.flush();
    }
}

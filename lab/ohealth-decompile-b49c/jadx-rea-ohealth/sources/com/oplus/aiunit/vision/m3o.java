package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.health.database.depend.IUploadWork;
import com.health.database.depend.work.UploadWorkImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/m3o;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/health/database/depend/IUploadWork;", "<init>", "()V", "d", "()Lcom/health/database/depend/IUploadWork;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/health/database/depend/work/UploadWorkImpl;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/health/database/depend/work/UploadWorkImpl;", "mWorker", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class m3o implements vo9<IUploadWork> {

    /* renamed from: i, reason: from kotlin metadata */
    public UploadWorkImpl mWorker;

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mWorker = new UploadWorkImpl();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IUploadWork c() {
        UploadWorkImpl uploadWorkImpl = this.mWorker;
        if (uploadWorkImpl != null) {
            return uploadWorkImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mWorker");
        return null;
    }
}

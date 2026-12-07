package com.heytap.health.connect.rawapi;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.vo9;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/connect/rawapi/c;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/connect/rawapi/IHeytap;", "<init>", "()V", "d", "()Lcom/heytap/health/connect/rawapi/IHeytap;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/PrintWriter;", "writer", "", "", "args", "dump", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c implements vo9<IHeytap> {
    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b.INSTANCE.a().g();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b.INSTANCE.a().f(context);
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IHeytap c() {
        return b.INSTANCE.a().d();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void dump(@NotNull PrintWriter writer, @NotNull String[] args) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        b.INSTANCE.a().c(writer, args);
    }
}

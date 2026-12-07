package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0017¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/cmm;", "TResult", "Lcom/oplus/aiunit/vision/mkm;", "<init>", "()V", "result", "", "b", "(Ljava/lang/Object;)V", "", "errorCode", "", "errorMessage", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/ibe;", "pendingResult", "", "addPendingResult", "(Lcom/oplus/aiunit/vision/ibe;)Ljava/lang/Object;", "executePendingResult", "", "canceled", "Z", "completed", "I", "Ljava/lang/String;", "Ljava/lang/Exception;", "exception", "Ljava/lang/Exception;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "pendingResults", "Ljava/util/List;", "Ljava/lang/Object;", "timeout", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskImpl.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 TaskImpl.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl\n*L\n301#1:309,2\n*E\n"})
/* loaded from: classes11.dex */
public final class cmm<TResult> extends mkm<TResult> {
    public volatile boolean b;

    @Nullable
    public volatile TResult c;

    @Nullable
    public volatile String e;

    @NotNull
    public final ReentrantLock a = new ReentrantLock();
    public volatile int d = -1;

    @NotNull
    public final ArrayList f = new ArrayList();

    @Override // com.oplus.aiunit.vision.mkm
    public void a(int errorCode, @Nullable String errorMessage) {
        this.a.lock();
        try {
            this.b = true;
            this.d = errorCode;
            this.e = errorMessage;
            c();
        } finally {
            this.a.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.mkm
    public void b(TResult result) {
        this.a.lock();
        try {
            this.b = true;
            this.c = result;
            c();
        } finally {
            this.a.unlock();
        }
    }

    public final void c() {
        this.a.lock();
        try {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((ibe) it.next()).a(this);
            }
        } finally {
            this.a.unlock();
        }
    }
}

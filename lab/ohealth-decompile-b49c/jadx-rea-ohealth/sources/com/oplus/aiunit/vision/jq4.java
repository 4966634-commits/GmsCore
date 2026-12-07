package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/jq4;", "Lcom/oplus/aiunit/vision/fp4;", "<init>", "()V", "", "readLock", "readUnLock", "writeLock", "writeUnLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "mWriteLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "j", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "mReadLock", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class jq4 implements fp4 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ReentrantReadWriteLock.WriteLock mWriteLock;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ReentrantReadWriteLock.ReadLock mReadLock;

    public jq4() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readLock(...)");
        this.mReadLock = lock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.mWriteLock = writeLock;
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void readLock() {
        this.mReadLock.lock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void readUnLock() {
        this.mReadLock.unlock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeLock() {
        this.mWriteLock.lock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeUnLock() {
        this.mWriteLock.unlock();
    }
}

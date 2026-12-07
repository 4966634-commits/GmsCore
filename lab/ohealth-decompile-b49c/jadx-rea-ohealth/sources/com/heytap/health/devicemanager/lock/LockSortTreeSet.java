package com.heytap.health.devicemanager.lock;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.fp4;
import com.oplus.aiunit.vision.jq4;
import java.util.Comparator;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/devicemanager/lock/LockSortTreeSet;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/TreeSet;", "Lcom/oplus/aiunit/vision/fp4;", "Ljava/util/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "", "readLock", "()V", "readUnLock", "writeLock", "writeUnLock", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LockSortTreeSet<T> extends TreeSet<T> implements fp4 {
    private final /* synthetic */ jq4 $$delegate_0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockSortTreeSet(@NotNull Comparator<? super T> comparator) {
        super(comparator);
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.$$delegate_0 = new jq4();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void readLock() {
        this.$$delegate_0.readLock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void readUnLock() {
        this.$$delegate_0.readUnLock();
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeLock() {
        this.$$delegate_0.writeLock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeUnLock() {
        this.$$delegate_0.writeUnLock();
    }
}

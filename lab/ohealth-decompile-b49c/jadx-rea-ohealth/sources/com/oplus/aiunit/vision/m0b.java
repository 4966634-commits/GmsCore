package com.oplus.aiunit.vision;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/m0b;", "Landroid/os/IInterface;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/RemoteCallbackList;", "Lcom/oplus/aiunit/vision/fp4;", "<init>", "()V", "", "readLock", "readUnLock", "writeLock", "writeUnLock", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class m0b<T extends IInterface> extends RemoteCallbackList<T> implements fp4 {
    public final /* synthetic */ jq4 i = new jq4();

    @Override // com.oplus.aiunit.vision.fp4
    public void readLock() {
        this.i.readLock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void readUnLock() {
        this.i.readUnLock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeLock() {
        this.i.writeLock();
    }

    @Override // com.oplus.aiunit.vision.fp4
    public void writeUnLock() {
        this.i.writeUnLock();
    }
}

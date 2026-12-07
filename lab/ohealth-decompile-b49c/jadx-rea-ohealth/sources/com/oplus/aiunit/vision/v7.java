package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class v7<T> implements pv4<T> {

    @Nullable
    protected final DataHolder mDataHolder;

    public v7(@Nullable DataHolder dataHolder) {
        this.mDataHolder = dataHolder;
    }

    @Override // com.oplus.aiunit.vision.pv4, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        release();
    }

    @Override // com.oplus.aiunit.vision.pv4
    @NonNull
    public abstract T get(int i);

    @Override // com.oplus.aiunit.vision.pv4
    public int getCount() {
        DataHolder dataHolder = this.mDataHolder;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Nullable
    public final Bundle getMetadata() {
        DataHolder dataHolder = this.mDataHolder;
        if (dataHolder == null) {
            return null;
        }
        return dataHolder.getMetadata();
    }

    @Deprecated
    public boolean isClosed() {
        DataHolder dataHolder = this.mDataHolder;
        return dataHolder == null || dataHolder.isClosed();
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<T> iterator() {
        return new qv4(this);
    }

    @Override // com.oplus.aiunit.vision.pv4, com.oplus.aiunit.vision.sug
    public void release() {
        DataHolder dataHolder = this.mDataHolder;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @NonNull
    public Iterator<T> singleRefIterator() {
        return new hli(this);
    }
}

package com.heytap.health.dataShare;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.fitness.data.DataType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;

/* loaded from: classes10.dex */
public abstract class DataStore implements IDataStore {
    protected final String TAG;
    protected Context mContext;
    protected Handler mHandler;
    protected MutableLiveData<Object> mLiveDataRequest;

    public DataStore() {
        this.TAG = getClass().getSimpleName();
        this.mLiveDataRequest = new MutableLiveData<>();
        this.mContext = jf8.a();
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public void updateData(long j, long j2) {
        f2b.o(this.TAG, "Creating a new data insert request.");
    }

    public DataStore(DataType dataType) {
        this();
    }
}

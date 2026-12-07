package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.List;

/* loaded from: classes8.dex */
public interface bx9<V> {
    int b(DataDeleteOption dataDeleteOption);

    int c(List<V> list);

    void read(DataReadOption dataReadOption, IDataReadResultListener iDataReadResultListener) throws RemoteException;
}

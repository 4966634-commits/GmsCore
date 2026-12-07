package com.heytap.accessory.file.sender;

import com.heytap.accessory.file.d;
import com.heytap.accessory.file.model.CancelRequest;
import com.heytap.accessory.file.model.SetupRequest;

/* loaded from: classes3.dex */
public interface b {
    void a(d dVar);

    void a(CancelRequest cancelRequest);

    void a(String str, SetupRequest setupRequest);

    boolean a(long j);

    boolean a(long j, int i);

    int b(long j);

    boolean c(long j);

    String getAgentId(String str, String str2);

    String getAgentPackagename(String str);
}

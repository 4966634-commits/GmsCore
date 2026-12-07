package com.oplus.aiunit.vision;

import com.google.protobuf.StringValue;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.y1f;

/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements y1f.a {
    public final /* synthetic */ ContactSyncProto.ContactSyncBlockNum.Builder a;

    @Override // com.oplus.aiunit.vision.y1f.a
    public final void accept(Object obj) {
        this.a.setOriginalNumber((StringValue) obj);
    }
}

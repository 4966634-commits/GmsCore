package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public class VersionListRspBody {
    private List<Long> modifiedTime;

    public List<Long> getModifiedTime() {
        return this.modifiedTime;
    }

    public void setModifiedTime(List<Long> list) {
        this.modifiedTime = list;
    }
}

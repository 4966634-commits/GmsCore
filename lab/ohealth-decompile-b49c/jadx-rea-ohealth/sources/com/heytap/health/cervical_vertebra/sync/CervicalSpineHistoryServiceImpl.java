package com.heytap.health.cervical_vertebra.sync;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.health.cervicalspine.CervicalSpineHistoryService;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervicalspine/CervicalSpineService")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/cervical_vertebra/sync/CervicalSpineHistoryServiceImpl;", "Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", "<init>", "()V", "", "s3", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpineHistoryServiceImpl implements CervicalSpineHistoryService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.health.cervicalspine.CervicalSpineHistoryService
    public void s3() {
        CervicalSpineSyncUtil.a.e();
    }
}

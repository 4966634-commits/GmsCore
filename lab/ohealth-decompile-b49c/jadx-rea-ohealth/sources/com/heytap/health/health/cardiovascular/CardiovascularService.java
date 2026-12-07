package com.heytap.health.health.cardiovascular;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.AssessmentRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/health/cardiovascular/CardiovascularService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "needCheckAgain", "", "m3", "(Z)V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "assessmentRecord", "H3", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Z", "k0", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface CardiovascularService extends IProvider {
    boolean H3(@NotNull AssessmentRecord assessmentRecord);

    void k0(@NotNull AssessmentRecord assessmentRecord);

    void m3(boolean needCheckAgain);
}
